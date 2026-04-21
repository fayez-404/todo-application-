package my.projects.todoApp.todo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TodoResource {

	private TodoService service ;
	
	public TodoResource(TodoService service) {
		this.service = service ;
	}
	
	@GetMapping("/users/{userId}/todos")
	public List<TodoEntity> retriveTodos(@PathVariable long userId){
		return service.retriveTodosByUserId(userId);
	}
	
	@GetMapping("/users/{userId}/todos/{todoId}")
	public TodoEntity retriveTodo(@PathVariable long userId,@PathVariable long todoId) {
		return service.retriveTodoById(todoId).get();
	}
	
	@PostMapping("/users/{userId}/todos")
	public void postTodo(@PathVariable long userId , @RequestBody TodoEntity todo) {
		service.saveTodo(todo,userId);
	}
	
	
}
