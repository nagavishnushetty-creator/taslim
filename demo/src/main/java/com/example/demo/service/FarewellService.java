package com.example.demo.service;
import org.springframework.stereotype.Service;
@Service("farewellService")
public class FarewellService implements MessageService{
	@Override
	public String getMessage() {
		return "hellow";
	}

}
