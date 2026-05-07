package my.projects.todoApp.user;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class registryController {
	
	private UserService userService ;
	private AuthenticationManager authManager ;
	
	public registryController(UserService userService,AuthenticationManager authManager) {
		 this.userService = userService ;
		 this.authManager = authManager ;
	}

	@PostMapping("/registry")
	public ResponseEntity<Object> register(@Valid @RequestBody UserRegistrationRequest userDto) {
		userService.saveUser(userDto);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/users")
	public List<UserEntity> retriveUsers(){
		return userService.retriveUsers();
	}
	
	@GetMapping("/hello-world")
	public String helloWorld() {
		return "Hello World" ;
	}
	
	@PostMapping("/login")
	public String login(@RequestBody @Valid UserRegistrationRequest userDto) {
		return userService.verify(userDto,authManager);
	}
	
	
}
