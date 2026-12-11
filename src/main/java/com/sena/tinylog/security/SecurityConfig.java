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

    private final DetallesUsuarioService detallesUsuarioService;
    private final PasswordEncoder passwordEncoder;
    private final JwtFilter jwtFilter;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .logout(logout -> logout.disable())
                .requestCache(cache -> cache.disable())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(excepciones -> excepciones
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(jwtAccessDeniedHandler))
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers(
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/v3/api-docs.yaml"
                        ).permitAll()
                        .requestMatchers(HttpMethod.POST, "/auth/login", "/api/auth/login").permitAll()

                        // Registro público: SOLO acudientes.
                        // Docentes y directivos los crea el directivo/admin (con token).
                        .requestMatchers(HttpMethod.POST, "/api/acudientes").permitAll()

                        // Catálogos necesarios para completar el formulario de registro
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/ciudad",
                                "/api/barrio"
                        ).permitAll()

                        // Gestión de directivos (rector / admin)
                        .requestMatchers("/api/directivos/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO")

                        // Administración de usuarios
                        .requestMatchers("/api/usuarios/**")
                        .hasAuthority("ROLE_ADMIN")

                        // Calendario: todos los roles consultan; directivo/admin administra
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

                        // Estudiantes y registro de datos
                        .requestMatchers(HttpMethod.GET,
                                "/api/estudiantes/acudiente/*",
                                "/api/estudiantes/docente/*",
                                "/api/docentes",
                                "/api/docentes/**",
                                "/api/registro-datos/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO", "ROLE_DOCENTE", "ROLE_ACUDIENTE")
                        .requestMatchers(HttpMethod.GET, "/api/estudiantes/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO", "ROLE_DOCENTE")
                        .requestMatchers(
                                "/api/estudiantes/**",
                                "/api/registro-datos/**",
                                "/api/acudientes/**",
                                "/api/docentes/**",
                                "/api/calendario/**"
                        ).hasAnyAuthority("ROLE_ADMIN", "ROLE_DIRECTIVO")

                        .anyRequest().denyAll())
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(detallesUsuarioService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(authenticationProvider());
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of(
                "http://localhost:5173",
                "http://localhost:8080"
        ));
        configuration.setAllowedMethods(List.of(
                "GET",
                "POST",
                "PUT",
                "PATCH",
                "DELETE",
                "OPTIONS"
        ));
        configuration.setAllowedHeaders(List.of(
                "Authorization",
                "Content-Type",
                "Accept"
        ));
        configuration.setExposedHeaders(List.of("WWW-Authenticate"));
        configuration.setAllowCredentials(false);
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilterRegistration() {
        FilterRegistrationBean<JwtFilter> registration =
                new FilterRegistrationBean<>(jwtFilter);
        registration.setEnabled(false);
        return registration;
    }
}