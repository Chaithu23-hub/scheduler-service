package com.dev.orderemailnotification.service;

import com.dev.orderemailnotification.exception.EmailNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;

    @Async
    public void sendOrderRemainderEmail(Long orderId,String toEmail) {
        try {
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setFrom("chepatichaithravardhanreddy@gmail.com");
            simpleMailMessage.setTo(toEmail);
            simpleMailMessage.setSubject("⏰ Order Reminder");
            simpleMailMessage.setText("Hello,\n\n" +
                    "Your order with ID " + orderId + " is still pending.\n" +
                    "Please complete the order.\n\n" +
                    "Thanks,\nOrder Team");

            javaMailSender.send(simpleMailMessage);
        } catch (Exception e) {
            throw new EmailNotFoundException("Error Sending Email" + e.getMessage());
        }
    }
}
