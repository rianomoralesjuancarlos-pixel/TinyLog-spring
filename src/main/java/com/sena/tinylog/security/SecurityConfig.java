package com.sena.tinylog.security;

import java.util.List;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

        // Servicio encargado de consultar usuarios y roles
        private final DetallesUsuarioService detallesUsuarioService;

        // Componente encargado de verificar las contraseñas
        private final PasswordEncoder passwordEncoder;

        // Filtro encargado de procesar los JWT
        private final JwtFilter jwtFilter;

        // Manejador de errores de autenticación - HTTP 401
        private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

        // Manejador de errores de autorización - HTTP 403
        private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

        // ==================================================
        // 1. CONFIGURACIÓN DE LA CADENA DE SEGURIDAD
        // ==================================================

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http)
                        throws Exception {

                http

                                // Configuración de CORS
                                .cors(cors -> cors
                                                .configurationSource(corsConfigurationSource()))

                                // Se utilizan expresiones lambda explícitas para
                                // evitar advertencias asociadas a referencias de métodos
                                // durante el análisis estático de nulabilidad.

                                // Desactivar CSRF para autenticación Bearer
                                .csrf(csrf -> csrf.disable())

                                // Desactivar formulario de inicio de sesión
                                .formLogin(form -> form.disable())

                                // Desactivar autenticación HTTP Basic
                                .httpBasic(basic -> basic.disable())

                                // Desactivar cierre de sesión basado en sesión HTTP
                                .logout(logout -> logout.disable())

                                // Desactivar almacenamiento de solicitudes en sesión
                                .requestCache(cache -> cache.disable())

                                // No utilizar sesiones HTTP para la autenticación
                                .sessionManagement(session -> session
                                                .sessionCreationPolicy(
                                                                SessionCreationPolicy.STATELESS))

                                // Configurar los manejadores de excepciones
                                .exceptionHandling(excepciones -> excepciones

                                                .authenticationEntryPoint(
                                                                jwtAuthenticationEntryPoint)

                                                .accessDeniedHandler(
                                                                jwtAccessDeniedHandler))

                                // Registrar el proveedor de autenticación
                                .authenticationProvider(authenticationProvider())

                                // ==========================================
                                // REGLAS DE AUTORIZACIÓN
                                // ==========================================

                                .authorizeHttpRequests(auth -> auth
						.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
						.requestMatchers("/swagger-ui.html", "/swagger-ui/**",
								"/v3/api-docs", "/v3/api-docs/**", "/v3/api-docs.yaml")
						.permitAll()
						.requestMatchers(HttpMethod.POST, "/auth/login").permitAll()

						// Registro publico (solo para desarrollo)
						.requestMatchers(HttpMethod.POST, "/api/acudientes", "/api/docentes", "/api/directivos")
						.permitAll()

						// Solo el administrador
						.requestMatchers("/api/usuarios/**", "/api/directivos/**")
						.hasAuthority("ROLE_ADMIN")

						// Calendario: todos consultan, direccion administra
						.requestMatchers(HttpMethod.GET, "/api/calendario/**")
						.hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO", "ROLE_DOCENTE", "ROLE_ACUDIENTE")

						// Justificaciones
						.requestMatchers(HttpMethod.POST, "/api/justificaciones")
						.hasAuthority("ROLE_ACUDIENTE")
						.requestMatchers(HttpMethod.GET, "/api/justificaciones/acudiente/*")
						.hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO", "ROLE_DOCENTE", "ROLE_ACUDIENTE")
						.requestMatchers(HttpMethod.PUT, "/api/justificaciones/aprobar")
						.hasAuthority("ROLE_DOCENTE")
						.requestMatchers(HttpMethod.GET, "/api/justificaciones/**")
						.hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO", "ROLE_DOCENTE")

						// Asistencia y reportes
						.requestMatchers("/api/asistencias/**", "/api/reportes/**")
						.hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO", "ROLE_DOCENTE")

						// El docente solo consulta estas secciones
						.requestMatchers(HttpMethod.GET, "/api/estudiantes/**", "/api/registro-datos/**")
						.hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO", "ROLE_DOCENTE")

						.requestMatchers("/api/estudiantes/**", "/api/registro-datos/**",
								"/api/acudientes/**", "/api/docentes/**", "/api/calendario/**")
						.hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO")

						.anyRequest().denyAll())

				// Registrar nuestro filtro JWT
                                .addFilterBefore(
                                                jwtFilter,
                                                UsernamePasswordAuthenticationFilter.class);

                return http.build();
        }

        // ==================================================
        // 2. PROVEEDOR DE AUTENTICACIÓN
        // ==================================================

        @Bean
        public DaoAuthenticationProvider authenticationProvider() {

                // Establecer el servicio encargado de consultar usuarios
                DaoAuthenticationProvider provider = new DaoAuthenticationProvider(
                                detallesUsuarioService);

                // Establecer el mecanismo de verificación de contraseñas
                provider.setPasswordEncoder(passwordEncoder);

                return provider;
        }

        // ==================================================
        // 3. ADMINISTRADOR DE AUTENTICACIÓN
        // ==================================================

        @Bean
        public AuthenticationManager authenticationManager() {

                return new ProviderManager(
                                authenticationProvider());
        }

        // ==================================================
        // 4. CONFIGURACIÓN DE CORS
        // ==================================================

        @Bean
        public CorsConfigurationSource corsConfigurationSource() {

                CorsConfiguration configuration = new CorsConfiguration();

                // Orígenes autorizados para consumir nuestra API
                configuration.setAllowedOrigins(List.of(
                                // el frontend de react se ejecuta en el puerto 5173 y el backend en el puerto
                                // 6031
                                "http://localhost:5173",
                                "http://localhost:6031"));

                // Métodos HTTP permitidos
                configuration.setAllowedMethods(List.of(
                                "GET",
                                "POST",
                                "PUT",
                                "PATCH",
                                "DELETE",
                                "OPTIONS"));

                // Encabezados permitidos en las solicitudes
                configuration.setAllowedHeaders(List.of(
                                "Authorization",
                                "Content-Type",
                                "Accept"));

                // Encabezados disponibles para el frontend
                configuration.setExposedHeaders(List.of(
                                "WWW-Authenticate"));

                // No utilizaremos cookies para la autenticación
                configuration.setAllowCredentials(false);

                // Tiempo de almacenamiento de la respuesta preflight
                configuration.setMaxAge(3600L);

                // Aplicar la configuración a todas las rutas
                UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

                source.registerCorsConfiguration(
                                "/**",
                                configuration);

                return source;
        }

        // ==================================================
        // 5. EVITAR EL REGISTRO DUPLICADO DEL FILTRO JWT
        // ==================================================

        @Bean
        public FilterRegistrationBean<JwtFilter> jwtFilterRegistration() {

                FilterRegistrationBean<JwtFilter> registration = new FilterRegistrationBean<>(jwtFilter);

                // Evitar que el contenedor Servlet registre
                // automáticamente nuestro filtro
                registration.setEnabled(false);

                return registration;
        }
}