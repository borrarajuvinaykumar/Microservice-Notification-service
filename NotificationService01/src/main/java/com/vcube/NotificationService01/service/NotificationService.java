package com.vcube.NotificationService01.service;

import org.springframework.stereotype.Service;

import com.vcube.NotificationService01.model.Notification;

@Service
public class NotificationService {

	
	  public String sendNotification(Notification notification) {
	        return "Notification Sent: " + notification.getMessage();
	    }
	
}




