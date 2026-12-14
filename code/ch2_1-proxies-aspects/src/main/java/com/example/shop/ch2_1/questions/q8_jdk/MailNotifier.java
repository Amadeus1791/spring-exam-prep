package com.example.shop.ch2_1.questions.q8_jdk;

import org.springframework.stereotype.Component;

@Component
public class MailNotifier implements Notifier {
    @Override
    public void send(String text) { System.out.println("mail: " + text); }
}
