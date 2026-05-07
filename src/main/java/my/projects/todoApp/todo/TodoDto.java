package my.projects.todoApp.todo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TodoDto {
	@Size(min=8,max=300,message="Description length should be between 8 and 300")
	private String description ;
	
	@NotNull
	private String title ;
	
	private Boolean finished ;
	
	public TodoDto(String description, String title) {
		super();
		this.description = description;
		this.title = title;
	}
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	@Override
	public String toString() {
		return "TodoDto [description=" + description + ", title=" + title + "]";
	}

	public Boolean isFinished() {
		return finished;
	}

	public void setFinished(boolean finished) {
		this.finished = finished;
	}
	
}
