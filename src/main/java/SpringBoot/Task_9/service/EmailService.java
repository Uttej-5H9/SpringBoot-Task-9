package SpringBoot.Task_9.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendEmail(String to, String subject, String body) {

        System.out.println("Sending email to " + to + ": " + body);
    }
}

