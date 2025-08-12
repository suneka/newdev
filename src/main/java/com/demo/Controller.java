package com.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping(value="/get")
	public String get() {
		return ("Hello World");
	}
	@GetMapping("/name")
	public String name() {
		return ("Suneka");
	}
	@GetMapping("/word")
	public String word() {
		return ("Hello Word");
	}
}
