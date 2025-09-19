package io.github.guilhermemonte21.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class MailSender {
    public void SendMail(String mensagem){
        System.out.println("Enviando email: " + mensagem);
    }
}
