package com.example.SpringbootEmailApp.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;

import com.example.SpringbootEmailApp.utill.EmailUtil;

@Component
public class TestEmailRunner implements CommandLineRunner {
    @Autowired
    private EmailUtil emailUtil;
    
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		FileSystemResource file = new FileSystemResource("R:\\OneDrive\\Documents\\timetable.jpg");
		//45.03
		
	boolean flag  =	emailUtil.send("rajmasa06@gmail.com",
				   new String[] {
						   "rajmishra82931@gmail.com",
						    "chuntigupta800@gmail.com",
						    "rams4526288@gmail.com",
				   },
				   new String[] {
						   "pm727184@gmail.com"
				   },
				   "SAMPLE",
				   "<html><body><h1>HELLO DATA !</h1>"
				   + "<img src='https://my.alfred.edu/zoom/_images/foster-lake.jpg'/>"
				   + "</body></html><",
				     file);
		if(flag) {
			System.out.println("success");
		}
		else {
			System.out.println("fail");
		}
	}

}
