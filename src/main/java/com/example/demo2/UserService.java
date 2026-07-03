package com.example.demo2;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserOtpRepository userOtpRepository;
    private final JavaMailSender mailSender;

    public UserService(UserRepository userRepository,
                       UserOtpRepository userOtpRepository,
                       JavaMailSender mailSender) {

        this.userRepository = userRepository;
        this.userOtpRepository = userOtpRepository;
        this.mailSender = mailSender;
    }

    // Register User
    public void register(User user) {
        userRepository.save(user);
    }

    // Login and Generate OTP
    public boolean loginAndGenerateOtp(String email, String password) {

        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {

            // Generate 6-digit OTP
            String otp = String.valueOf(
                    100000 + new Random().nextInt(900000));

            System.out.println("Generated OTP : " + otp);

            // Save OTP in DB
            Userotp userotp = new Userotp();

            userotp.setOtp(otp);
            userotp.setUserId(user.getId());
            userotp.setCurrentTime(LocalDateTime.now());

            userOtpRepository.save(userotp);

            // Send OTP Email
            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom("punkod98765@gmail.com");
            message.setTo(email);
            message.setSubject("OTP Verification");
            message.setText("Your OTP is : " + otp);

            try {

                mailSender.send(message);

                System.out.println("Email Sent Successfully");

            } catch (Exception e) {

                System.out.println("Email Sending Failed");
                e.printStackTrace();

                return false;
            }

            return true;
        }

        return false;
    }

    // Verify OTP
    public boolean verifyOtp(String otp) {

        Userotp userotp = userOtpRepository.findByOtp(otp);

        if (userotp == null) {

            System.out.println("Invalid OTP");

            return false;
        }

        LocalDateTime otpTime = userotp.getCurrentTime();

        // OTP expires after 5 minutes
        if (otpTime.plusMinutes(5).isBefore(LocalDateTime.now())) {

            System.out.println("OTP Expired");

            return false;
        }

        System.out.println("OTP Verified Successfully");

        return true;
    }
}