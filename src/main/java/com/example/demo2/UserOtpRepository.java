package com.example.demo2;

import org.springframework.data.jpa.repository.JpaRepository;


public interface UserOtpRepository extends JpaRepository<Userotp,Integer>{

	Userotp findByOtp(String otp);
}

