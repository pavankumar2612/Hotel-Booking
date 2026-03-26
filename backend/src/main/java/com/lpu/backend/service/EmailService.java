package com.lpu.backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendBookingConfirmation(String toEmail, String confirmationNumber, String hotelName, String checkIn, String checkOut) {
        logger.info("Sending booking confirmation email to {}", toEmail);
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("noreply@hotelbooking.com");
            message.setTo(toEmail);
            message.setSubject("Your Booking Confirmation - " + confirmationNumber);
            message.setText("Dear Guest,\n\n" +
                    "Your booking at " + hotelName + " has been successfully confirmed!\n\n" +
                    "Confirmation Number: " + confirmationNumber + "\n" +
                    "Check-In: " + checkIn + "\n" +
                    "Check-Out: " + checkOut + "\n\n" +
                    "Thank you for booking with us.");

            mailSender.send(message);
            logger.info("Email successfully sent to {}", toEmail);
        } catch (Exception e) {
            logger.error("Failed to send email to {}", toEmail, e);
        }
    }

    @Async
    public void sendBookingCancellation(String toEmail, String confirmationNumber, String hotelName) {
        logger.info("Sending booking cancellation email to {}", toEmail);
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("noreply@hotelbooking.com");
            message.setTo(toEmail);
            message.setSubject("Your Booking Cancellation - " + confirmationNumber);
            message.setText("Dear Guest,\n\n" +
                    "Your booking at " + hotelName + " has been successfully cancelled.\n\n" +
                    "Confirmation Number: " + confirmationNumber + "\n\n" +
                    "We hope to welcome you again soon.");

            mailSender.send(message);
            logger.info("Cancellation email successfully sent to {}", toEmail);
        } catch (Exception e) {
            logger.error("Failed to send cancellation email to {}", toEmail, e);
        }
    }
}
