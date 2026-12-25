package com.Anonymous.journal.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {
    @Autowired
    private EmailService emailService;

    @Test
    void testSendEmail(){
        emailService.sendEmail("yourmail@gmail.com",
                "Testing java mail sender",
                "This is test Email from Spring-Boot MyJournal App");
    }
}
