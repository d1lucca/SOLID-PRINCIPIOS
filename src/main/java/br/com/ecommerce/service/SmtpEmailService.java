package br.com.ecommerce.service;

public class SmtpEmailService implements EmailService {
    @Override
    public void sendConfirmation(String to) {
        System.out.println("Enviando email via SMTP para " + to);
    }
}