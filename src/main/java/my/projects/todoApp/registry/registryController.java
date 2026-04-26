package my.projects.todoApp.registry;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import my.projects.todoApp.user.UserEntity;
import my.projects.todoApp.user.UserService;

@RestController
public class registryController {
	
	private UserService userService ;
	public registryController(UserService userService) {
		 this.userService = userService ;
	}

	@PostMapping("/registry")
	public void register(@RequestBody UserEntity userEntity) {
		userService.saveUser(userEntity);
	}
	
	@GetMapping("/users")
	public List<UserEntity> retriveUsers(){
		return userService.retriveUsers();
	}
	
	@GetMapping("/hello-world")
	public String helloWorld() {
		return "Hello World" ;
	}
}
