package my.projects.todoApp.exception;

import java.time.LocalDateTime;

public class ErrorDetails {

	private String message ;
	private String description ;
	private LocalDateTime time ;
	
	
	public ErrorDetails(String name, String description, LocalDateTime time) {
		super();
		this.message = name;
		this.description = description;
		this.time = time;
	}
	
	public String getName() {
		return message;
	}
	public void setName(String name) {
		this.message = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDateTime getTime() {
		return time;
	}
	public void setTime(LocalDateTime time) {
		this.time = time;
	}
	
	
}
