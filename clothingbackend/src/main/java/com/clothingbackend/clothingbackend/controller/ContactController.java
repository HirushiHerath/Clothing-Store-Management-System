package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.ContactRequest;
import com.clothingbackend.clothingbackend.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = {"http://localhost:3000"}) // CORS එක නිවැරදිව සකසන්න
@RestController
@RequestMapping("/contact")
public class ContactController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/submit")
    public ResponseEntity<Map<String, String>> submitContactForm(@RequestBody ContactRequest contactRequest) {
        try {
            String subject = "New Contact Form Submission from " + contactRequest.getName();
            String body = String.format(
                    "Name: %s\nPhone: %s\nEmail: %s\nComment: %s",
                    contactRequest.getName(),
                    contactRequest.getPhoneNumber(),
                    contactRequest.getEmail(),
                    contactRequest.getComment()
            );

            emailService.sendEmail("theekshanadulanjana35@gmail.com", subject, body);

            // JSON response එකක් ලෙස යැවීම
            Map<String, String> response = new HashMap<>();
            response.put("message", "Email sent successfully!");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error sending email: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse);
        }
    }
}