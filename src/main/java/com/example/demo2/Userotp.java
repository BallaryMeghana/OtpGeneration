package com.example.demo2;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_otp")
public class Userotp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int otpId;

    @Column
    String otp;

    @Column
    int userId;

    @Column(name = "created_time")
    LocalDateTime currentTime;

	public Userotp() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Userotp(int otpId, String otp, int userId, LocalDateTime currentTime) {
		super();
		this.otpId = otpId;
		this.otp = otp;
		this.userId = userId;
		this.currentTime = currentTime;
	}

	public int getOtpId() {
		return otpId;
	}

	public void setOtpId(int otpId) {
		this.otpId = otpId;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public LocalDateTime getCurrentTime() {
		return currentTime;
	}

	public void setCurrentTime(LocalDateTime currentTime) {
		this.currentTime = currentTime;
	}
}
