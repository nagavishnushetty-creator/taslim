package com.example.demo.Controller;
import com.example.demo.service.MessageService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;
@RestController
public class MessageController {
	private final MessageService messageService;
	public MessageController(@Qualifier("greetingService")MessageService messageService) {
		this.messageService=messageService;}
	@GetMapping("/greet")
	public String greet() {
		return messageService.getMessage();}
	@Autowired
	@Qualifier("farewellService")
	private MessageService farewellService;
	@GetMapping("/farewell")
	public String farewell() {
		return farewellService.getMessage();
	}
}	