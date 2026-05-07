package my.projects.todoApp.todo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import my.projects.todoApp.exception.NoSuchTodoException;
import my.projects.todoApp.user.UserEntity;
import my.projects.todoApp.user.UserService;

@Service
public class TodoService {

	private TodoRepository todoRepository ;
	private UserService userService ; 
	
	public TodoService(TodoRepository todoRepository,UserService userService) {
		this.todoRepository = todoRepository ;
		this.userService = userService ;
	}
	
	public TodoEntity retriveTodoById(long id) throws Exception{
		Optional<TodoEntity> todo = todoRepository.findById(id);
		if(todo.get() == null) {
			throw new NoSuchTodoException("There isn`t todo with such id:"+id);
		}
		return todoRepository.findById(id).get();
	}
	
	public List<TodoEntity> retriveTodosByUserId(long userId) throws Exception{
		UserEntity user = userService.retriveUserById(userId);
		return user.getTodos();
	}
	
	public TodoEntity saveTodo(TodoDto todoDto,long userId) throws Exception {
		UserEntity user = userService.retriveUserById(userId);
		TodoEntity todo = new TodoEntity(todoDto.getDescription(),todoDto.getTitle());
		todo.setUser(user);
		todo.setCreatedAt(LocalDateTime.now());
		todo.setFinished((todoDto.isFinished()!=null ? todoDto.isFinished():false ));
		TodoEntity savedTodo = todoRepository.save(todo);
		return savedTodo ;
		
	}
	
}
