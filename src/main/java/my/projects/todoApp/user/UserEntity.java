package my.projects.todoApp.user;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Past;
import my.projects.todoApp.todo.TodoEntity;

@Entity
public class UserEntity {

	@Id 
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long id ;
	
	private String email ;
	
	private String username;
	
	private String password;
	
	@Past
	private LocalDateTime createdAt ;
	
	@JsonIgnore
	@OneToMany(mappedBy = "user" ,fetch=FetchType.LAZY)
	private List<TodoEntity> todos ;

	public UserEntity() {}
	
	public UserEntity( String email, String username, String password) {
		super();
		this.email = email;
		this.username = username;
		this.password = password;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public List<TodoEntity> getTodos() {
		return todos;
	}

	public void setTodos(List<TodoEntity> todos) {
		this.todos = todos;
	}

	@Override
	public String toString() {
		return "UserEntity [id=" + id + ", email=" + email + ", username=" + username + ", password=" + password
				+ ", createdAt=" + createdAt + "]";
	}
	
	
}
