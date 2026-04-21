package my.projects.todoApp.todo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import my.projects.todoApp.user.UserEntity;
import my.projects.todoApp.user.UserRepository;

@Service
public class TodoService {

	private TodoRepository todoRepository ;
	private UserRepository userRepository ; 
	
	public TodoService(TodoRepository todoRepository,UserRepository userRepository) {
		this.todoRepository = todoRepository ;
		this.userRepository = userRepository ;
	}
	
	public Optional<TodoEntity> retriveTodoById(long id) {
		return todoRepository.findById(id);
	}
	
	public List<TodoEntity> retriveTodosByUserId(long userId){
		return todoRepository.findByUserId(userId);
	}
	
	public TodoEntity saveTodo(TodoEntity todo,long userId) {
		UserEntity user = userRepository.findById(userId).get();
		todo.setUser(user);
		todo.setCreatedAt(LocalDateTime.now());
		todo.setFinished(false);
		TodoEntity savedTodo = todoRepository.save(todo);
		return savedTodo ;
		
	}
	
}
