package com.pos.axispos.ServiceEmail;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendEmailCreateAccount(String to, String name, String token) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        String html = """
        <html>
            <body>
                <h2 style="color:blue;">Bienvenido %s</h2>
                <p>Tu cuenta fue creada correctamente.</p>
                <p>Gracias por registrarte en AxisPOS. Confirma tu cuenta <a href='http://localhost:5173/confirm-account/%s'>aquí</a></p>
            </body>
        </html>
        """.formatted(name, token);

        helper.setTo(to);
        helper.setSubject("Bienvenido a AxisPOS");
        helper.setText(html, true); // 🔥 true = HTML
        helper.setFrom("luisrubin55@gmail.com");

        mailSender.send(message);
    }

    public void sendEmailSearchAccountToken(String to, String name, String token) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        String html = """
        <html>
            <body>
                <h2 style="color:blue;">Buen dia  %s</h2>
                <p>Nos ha llegado una solucitud para recuperar tu cuenta.</p>
                <p>Si no fuiste tu puedes omitir este correo. Para recuperar tu cuenta da click <a href='http://localhost:5173/change-password/%s'>aquí</a>🚀</p>
            </body>
        </html>
        """.formatted(name, token);

        helper.setTo(to);
        helper.setSubject("Recupera tu cuenta de AxisPOS");
        helper.setText(html, true); // 🔥 true = HTML
        helper.setFrom("luisrubin55@gmail.com");

        mailSender.send(message);
    }
}
