package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity


public class userEntity {
	
	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;
	
	private String userName;
	private Double userSal;
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Double getUserSal() {
		return userSal;
	}
	public void setUserSal(Double userSal) {
		this.userSal = userSal;
	}
	@Override
	public String toString() {
		return "userEntity [userId=" + userId + ", userName=" + userName + ", userSal=" + userSal + "]";
	}
	
	

}
