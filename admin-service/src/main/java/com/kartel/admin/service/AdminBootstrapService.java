
package com.kartel.admin.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.kartel.admin.dto.AdminBootstrapRequest;
import com.kartel.admin.dto.AdminBootstrapResponse;
import com.kartel.admin.entity.Admin;
import com.kartel.admin.entity.AdminBootstrapState;
import com.kartel.admin.repository.AdminBootstrapStateRepository;
import com.kartel.admin.repository.AdminRepository;

@Service
public class AdminBootstrapService {

    private final AdminRepository adminRepository;
    private final AdminBootstrapStateRepository stateRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.bootstrap.secret}")
    private String bootstrapSecret;

    public AdminBootstrapService(
            AdminRepository adminRepository,
            AdminBootstrapStateRepository stateRepository,
            PasswordEncoder passwordEncoder) {

        this.adminRepository = adminRepository;
        this.stateRepository = stateRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AdminBootstrapResponse bootstrap(
            String providedSecret,
            AdminBootstrapRequest request) {

        // Validate bootstrap secret
        if (providedSecret == null ||
            !MessageDigest.isEqual(
                bootstrapSecret.getBytes(StandardCharsets.UTF_8),
                providedSecret.getBytes(StandardCharsets.UTF_8))) {

            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Invalid bootstrap key"
            );
        }

        // Lock bootstrap state
        AdminBootstrapState state =
                stateRepository.findForUpdate(1L)
                    .orElseThrow(() -> new IllegalStateException(
                        "Bootstrap state not initialized"
                    ));

        if (state.isCompleted() || adminRepository.count() > 0) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Admin bootstrap has already been completed"
            );
        }

        String username = request.username().trim();
        String email = request.email().trim()
                .toLowerCase(Locale.ROOT);

        if (adminRepository.existsByUsername(username) ||
            adminRepository.existsByEmail(email)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Administrator already exists"
            );
        }

        // BCrypt accepts a maximum of 72 UTF-8 bytes
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Password exceeds BCrypt's 72-byte limit"
            );
        }

        Admin admin = new Admin();

        admin.setUsername(username);
        admin.setEmail(email);
        admin.setPasswordHash(
            passwordEncoder.encode(request.password())
        );

        Admin savedAdmin = adminRepository.saveAndFlush(admin);

        // Permanently close bootstrap
        state.setCompleted(true);

        return new AdminBootstrapResponse(
            savedAdmin.getId(),
            savedAdmin.getUsername(),
            savedAdmin.getEmail(),
            savedAdmin.getCreatedAt()
        );
    }
}
