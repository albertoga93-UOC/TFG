
package com.tfg.reservadeportivas.passwordreset.service;

import com.tfg.reservadeportivas.exception.exception.InvalidtokenException;
import com.tfg.reservadeportivas.passwordreset.entity.PasswordResetToken;
import com.tfg.reservadeportivas.passwordreset.repository.PasswordResetTokenRepository;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Optional;

@Service
public class PasswordResetService {

    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final SecureRandom secureRandom = new SecureRandom();

    public PasswordResetService(
            PasswordResetTokenRepository passwordResetTokenRepository) {
        this.passwordResetTokenRepository = passwordResetTokenRepository;
    }

    public String generateResetToken() {

        byte[] bytes = new byte[32];

        secureRandom.nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    public String hashToken(String token) {

        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");

            byte[] hash = messageDigest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException(
                    "No se ha podido calcular el hash del token", ex
            );
        }
    }

    public String createPasswordResetToken(User user) {

        String token = generateResetToken();
        String tokenHash = hashToken(token);

        PasswordResetToken resetToken =
                passwordResetTokenRepository.findByUserId(user.getId())
                        .orElse(new PasswordResetToken());

        resetToken.setUser(user);
        resetToken.setTokenHash(tokenHash);

        LocalDateTime now = LocalDateTime.now();

        resetToken.setCreatedAt(now);
        resetToken.setExpiresAt(now.plusMinutes(15));
        resetToken.setUsedAt(null);

        passwordResetTokenRepository.save(resetToken);

        return token;
    }

    public PasswordResetToken isValidtoken(String token){

        String hashToken = hashToken(token);

        Optional<PasswordResetToken> tokenEntity = passwordResetTokenRepository.findByTokenHash(hashToken);

        if(tokenEntity.isEmpty()){
            throw new InvalidtokenException("No se ha podido restablecer la contraseña");
        }

        PasswordResetToken dbToken = tokenEntity.get();

        if(!LocalDateTime.now().isBefore(dbToken.getExpiresAt()) || dbToken.getUsedAt() != null){
            throw new InvalidtokenException("No se ha podido restablecer la contraseña");
        }

        return dbToken;
    }

    public void updateToken(PasswordResetToken token){
        passwordResetTokenRepository.save(token);
    }
}
