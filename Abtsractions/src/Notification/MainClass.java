package Notification;

public class MainClass {
	public static void main(String[] args) {
		NotificationSystem e = new Email();
		e.sendmessage();
		
		NotificationSystem s = new SMS();
		s.sendmessage();
		
		NotificationSystem w = new WhatApp();
		w.sendmessage();
		
	}

}
