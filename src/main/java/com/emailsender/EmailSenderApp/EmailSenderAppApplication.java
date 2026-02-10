package com.emailsender.EmailSenderApp;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Properties;

@SpringBootApplication
public class EmailSenderAppApplication {
	public static void main(String[] args) {

		SpringApplication.run(EmailSenderAppApplication.class, args);

		System.out.println("preparing to send messaage...");
		String message = "Heyy atharv this is our first mail sending application..";
		String subject = "Email checking..";
		String to = "atharvj00@gmail.com";
		String from = "viki40546@gmail.com";

		sendEmail(message,subject,to,from);
	}

	private  static void sendEmail(String message,String subject,String to, String from){

		//variable for gmail
		String host = "smtp.gmail.com";

		//get the system properties
		Properties properties = System.getProperties();
		System.out.println("Properties"+properties);

		//setting important information to properties object

		//host set
		properties.put("mail.smtp.host",host);
		properties.put("mail.smtp.port","465");
		properties.put("mail.smtp.ssl.enable","true");
		properties.put("mail.smtp.auth","true");

		// 1. to get the session object
		Session session = Session.getInstance(properties, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication("viki40546@gmail.com","xyzl ckwq szgu klui");
			}
		});

		session.setDebug(true);

		// 2. compose the message ex.text photo video doc
		MimeMessage m = new MimeMessage(session);
		try{
			//from mail
			m.setFrom(from);

			//add receipient
			m.addRecipient(Message.RecipientType.TO, new InternetAddress((to)));

			//adding subject to
			m.setSubject(subject);

			//adding text to msg
			m.setText(message);

			//step 3
			//send using transport class
			Transport.send(m);
			System.out.println("sent.......");


		}catch (Exception e){
			e.printStackTrace();
		}





	}

}
