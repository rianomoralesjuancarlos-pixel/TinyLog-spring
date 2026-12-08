package com.sena.tinylog.servicesImplement;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tinylog.models.auth.UsuarioAuth;
import com.sena.tinylog.repositoryes.UsuarioAuthRepository;
import com.sena.tinylog.services.IntentosLoginService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IntentosLoginServiceImpl implements IntentosLoginService {

    private final UsuarioAuthRepository usuarioAuthRepository;

    // Número máximo de intentos permitidos
    @Value("${security.auth.max-attempts}")
    private int maxIntentos;

    // Duración del bloqueo en minutos
    @Value("${security.auth.lock-duration}")
    private long duracionBloqueo;

    // ==================================================
    // 1. REGISTRAR INTENTO FALLIDO
    // ==================================================

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void registrarIntentoFallido(String username) {

        UsuarioAuth usuario = usuarioAuthRepository
                .findByUserForUpdate(username)
                .orElse(null);

        // Si no existe o está deshabilitado, no hacer nada
        if (usuario == null || !usuario.isHabilitado()) {
            return;
        }

        LocalDateTime ahora = LocalDateTime.now();

        if (usuario.getBloqueadoHasta() != null) {

            // Si el bloqueo sigue vigente, no modificarlo
            if (usuario.getBloqueadoHasta().isAfter(ahora)) {
                return;
            }

            // Si el bloqueo terminó, reiniciar
            usuario.setIntentosFallidos(0);
            usuario.setBloqueadoHasta(null);
        }

        int intentos = usuario.getIntentosFallidos() == null
                ? 0
                : usuario.getIntentosFallidos();

        intentos++;
        usuario.setIntentosFallidos(intentos);

        if (intentos >= maxIntentos) {
            usuario.setBloqueadoHasta(ahora.plusMinutes(duracionBloqueo));
        }

        usuarioAuthRepository.save(usuario);
    }

    // ==================================================
    // 2. REINICIAR INTENTOS
    // ==================================================

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void reiniciarIntentos(String username) {

        UsuarioAuth usuario = usuarioAuthRepository
                .findByUserForUpdate(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario no encontrado"));

        if (!usuario.isHabilitado()) {
            throw new DisabledException(
                    "La cuenta se encuentra deshabilitada");
        }

        // No eliminar un bloqueo vigente
        if (usuario.getBloqueadoHasta() != null
                && usuario.getBloqueadoHasta().isAfter(LocalDateTime.now())) {
            throw new LockedException(
                    "La cuenta se encuentra bloqueada");
        }

        usuario.setIntentosFallidos(0);
        usuario.setBloqueadoHasta(null);

        usuarioAuthRepository.save(usuario);
    }
}