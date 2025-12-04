package org.springframework.springcore;

public class Message {
	
	private String message;

	public String getMessage() {
		return "My message: " + message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
