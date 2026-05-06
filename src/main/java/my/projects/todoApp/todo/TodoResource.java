package my.projects.todoApp.todo;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponents;

import jakarta.validation.Valid;

@RestController
public class TodoResource {

	private TodoService service ;
	
	public TodoResource(TodoService service) {
		this.service = service ;
	}
	
	@GetMapping("/users/{userId}/todos")
	public ResponseEntity<List<TodoEntity>> retriveTodos(@PathVariable long userId) throws Exception{
		List<TodoEntity> todos=  service.retriveTodosByUserId(userId);
		return ResponseEntity.ok(todos);
	}
	
	@GetMapping("/users/{userId}/todos/{todoId}")
	public ResponseEntity<TodoEntity> retriveTodo(@PathVariable long userId,@PathVariable long todoId) throws Exception {
		TodoEntity todo= service.retriveTodoById(todoId);
		return ResponseEntity.ok(todo);
		
	}
	
	@PostMapping("/users/{userId}/todos")
	public ResponseEntity<Object> postTodo(@PathVariable long userId , @Valid@RequestBody TodoEntity todo) throws Exception {
		TodoEntity savedTodo = service.saveTodo(todo,userId);
		UriComponents uriComponents = ServletUriComponentsBuilder.fromCurrentRequest()
																.path("/{todoId}")
																.buildAndExpand(savedTodo.getId());
																
		URI uri = uriComponents.toUri();
		return ResponseEntity.created(uri).build();
	}
	
	
}
