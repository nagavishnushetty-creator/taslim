package com.example.demo.service;
import org.springframework.stereotype.Service;
@Service("greetingService")
public class GreetingService implements MessageService {
	@Override
	public String getMessage() {
		return "hellow world";
	}
}
