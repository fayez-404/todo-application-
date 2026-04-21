package my.projects.todoApp.user;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {

	private UserRepository userRepository; 
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public List<UserEntity> retriveUsers(){
		return userRepository.findAll();
	}
	
	public UserEntity retriveUserById(long userId) {
		return userRepository.findById(userId).get();
	}
	
	public UserEntity saveUser(UserEntity user) {
		user.setCreatedAt(LocalDateTime.now());
		return userRepository.save(user);
	}
}
