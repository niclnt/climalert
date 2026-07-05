package com.climalert.climalert.service;

import com.climalert.climalert.model.Clima;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    private final String[] destinatarios = {
            "admin@clima.com",
            "emergencias@clima.com",
            "meteorologia@clima.com"
    };
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    @Async
    public void enviarAlertaClimatica(Clima climaCritico) {
        System.out.println("Iniciando envio Asincronico de mails...");
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destinatarios);
        mensaje.setSubject("ALERTA CLIMATICA DETECTADA");

        String cuerpo = "Se han detectado condiciones climáticas extremas \n\n" +
                        "Detalle actual: \n" +
                climaCritico.toString()+ "\n\n" +
                "Por favor, tomar las medidas necesarias";
        mensaje.setText(cuerpo);

        try{
            mailSender.send(mensaje);
            System.out.println("Envio Asincronico de mails alerta enviado con exito a las autoridades");
        }catch(Exception excepcion){
            System.err.println("fallo el envio de correos"+ excepcion.getMessage());
        }

    }

}
