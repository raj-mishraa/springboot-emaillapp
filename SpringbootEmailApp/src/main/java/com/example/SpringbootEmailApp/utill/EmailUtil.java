 package com.example.SpringbootEmailApp.utill;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;

@Component
public class EmailUtil{
	@Autowired
	private JavaMailSenderImpl sender;
	public boolean send(String to,
			           String cc[],
			           String bcc[],
			           String subject,
			           String text,
			           Resource file
			           ){
		boolean flag =false;
		try {  
			// create empty message
			
			MimeMessage message = sender.createMimeMessage();
			
			//use  helper class object
			MimeMessageHelper helper = new MimeMessageHelper(message,file!=null?true:false); 
			
			//set details
			
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(text); // false send as text in html
			helper.setText(text,true);// send as html data
			
			if(cc!=null && cc.length>0)
				helper.setCc(cc);
			if(bcc!=null) {
				helper.setBcc(bcc);
			}
			
			if(file!=null) {
				helper.addAttachment(file.getFilename(), file);
			}
			// send message
			sender.send(message);
			flag=true;
		}
		catch(Exception e) {
			flag=false;
			e.printStackTrace();
		
		
		}

	return flag;
	}
	

}
