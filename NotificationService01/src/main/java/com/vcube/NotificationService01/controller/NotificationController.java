package com.vcube.NotificationService01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.NotificationService01.model.Notification;
import com.vcube.NotificationService01.service.NotificationService;



@RestController
@RequestMapping("/notify")
public class NotificationController {	
	
	 @Autowired
	    private NotificationService service;
	
	 @PostMapping
	    public String sendNotification(@RequestBody Notification notification) {
	        return service.sendNotification(notification);
	    }
}
