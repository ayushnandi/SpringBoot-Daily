package com.example.Springweek1;

import com.example.Springweek1.lmp.EmailMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Springweek1Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Springweek1Application.class, args);
	}

	Notificationmethod notificationmethod ;
	public Springweek1Application(
			@Qualifier("sms") Notificationmethod notificationmethod){
		this.notificationmethod = notificationmethod;
	}

	public void run(String... args)throws Exception {
		notificationmethod.send("Hello ayush");
	}
}
