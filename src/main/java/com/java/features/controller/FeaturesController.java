package com.java.features.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FeaturesController {

	@GetMapping("/hello")
	public String getHello() {
		return "Hello from Java Features!";
	}

	@GetMapping("/status")
	public Status getStatus() {
		return new Status("running", 200);
	}

	// Inner class for JSON response
	public static class Status {
		private String message;
		private int code;

		public Status(String message, int code) {
			this.message = message;
			this.code = code;
		}

		public String getMessage() {
			return message;
		}

		public int getCode() {
			return code;
		}
	}
}

