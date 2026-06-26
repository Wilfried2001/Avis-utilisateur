package com.dev.wizzy.avis.services;

import com.dev.wizzy.avis.models.Validation;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final  JavaMailSender javaMailSender;

    public NotificationService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void envoyer(Validation validation) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("wizzyexample.com");
        mailMessage.setTo(validation.getUtilisateur().getEmail());
        mailMessage.setSubject("Validation de votre compte");

       String texte =   String.format("Bonjour %s, \n\nVoici votre code de validation : %s \n\nCe code est valide pendant 10 minutes.", validation.getUtilisateur().getNom(), validation.getCode());
        mailMessage.setText(texte);
        this.javaMailSender.send(mailMessage);
    }
}
