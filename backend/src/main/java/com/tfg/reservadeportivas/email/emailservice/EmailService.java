package com.tfg.reservadeportivas.email.emailservice;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender javaMailSender;

    @Value("${app.frontend-url}")
    private String frontUrl;

    @Value("${app.mail.from}")
    private String from;

    public EmailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }


    public void sendPasswordResetEmail(String email, String token) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setFrom(from);
        message.setSubject("Recuperación de contraseña - ReservaMe");

        String resetUrl = frontUrl + "/reset-password?token=" + token;

        message.setText(
                "Hola,\n\n" +
                        "Hemos recibido una solicitud para restablecer tu contraseña.\n\n" +
                        "Para continuar, accede al siguiente enlace:\n" +
                        resetUrl + "\n\n" +
                        "Este enlace caducará en 15 minutos.\n\n" +
                        "Si no has solicitado este cambio, puedes ignorar este correo.\n\n" +
                        "Equipo de ReservaMe"
        );

        javaMailSender.send(message);
    }
}
