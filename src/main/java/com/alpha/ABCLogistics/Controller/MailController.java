package com.alpha.ABCLogistics.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABCLogistics.Service.MailService;



@RestController
public class MailController {
	@Autowired
	MailService mailSerivce;
	
	@PostMapping("/sendMail")
	public void sendMail() {
		String tomail="madhusmitaraut89@gmail.com";
		String subject="Heyy! Did You ate?";
		String content="This is a Important message read it.";
		
		mailSerivce.sendMail(tomail,subject,content);
		
	}

}
