package my.projects.todoApp.todo;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import my.projects.todoApp.user.UserEntity;

@Entity
public class TodoEntity {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Long id ;
	
	@Past
	private LocalDateTime createdAt ;
	
	@Past
	private LocalDateTime finishedAt; 
		
	private boolean finished ;
	
	@Size(min=8,max=300,message="Description length should be between 8 and 300")
	private String description ;
	
	@NotNull
	private String title ;
	
	@JsonIgnore
	@ManyToOne
	private UserEntity user;
	
	public TodoEntity() {}

	public TodoEntity(String description, String title) {
		super();
		this.description = description;
		this.title = title;
	}

	public UserEntity getUser() {
		return user;
	}

	public void setUser(UserEntity user) {
		this.user = user;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getFinishedAt() {
		return finishedAt;
	}

	public void setFinishedAt(LocalDateTime finishedAt) {
		this.finishedAt = finishedAt;
	}

	public boolean isFinished() {
		return finished;
	}

	public void setFinished(boolean finished) {
		this.finished = finished;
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
		return "TodoEntity [id=" + id + ", createdAt=" + createdAt + ", finishedAt=" + finishedAt + ", finished=" + finished 
				+ ", description=" + description + ", title=" + title + "]";
	}
	
	
}
