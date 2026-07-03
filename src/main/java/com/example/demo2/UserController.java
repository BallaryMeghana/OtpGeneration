package com.example.demo2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String display() {
        return "index";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        userService.register(user);

        System.out.println("Registration Successful");

        return "login";
    }

    @GetMapping("/login")
    public String displayLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password) {

        boolean status =
                userService.loginAndGenerateOtp(email, password);

        if (status) {
            return "otp";
        }

        return "loginfailed";
    }

    @PostMapping("/verifyotp")
    public String verifyOtp(@RequestParam String otp) {

        boolean status = userService.verifyOtp(otp);

        if (status) {
            return "homepage";
        } else {
            return "otpexpire";
        }
    }
}