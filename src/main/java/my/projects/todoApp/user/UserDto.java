package my.projects.todoApp.user;

import java.time.LocalDateTime;
import java.util.List;

import my.projects.todoApp.todo.TodoEntity;

public class UserDto {

	private long id ;
	
	private String email ;
	
	private String username;
		
	private LocalDateTime createdAt ;
	
	public UserDto(long id, String email, String username, LocalDateTime createdAt, List<TodoEntity> todos) {
		super();
		this.id = id;
		this.email = email;
		this.username = username;
		this.createdAt = createdAt;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	@Override
	public String toString() {
		return "UserDto [id=" + id + ", email=" + email + ", username=" + username + ", createdAt=" + createdAt + "]";
	}
	
	
}
