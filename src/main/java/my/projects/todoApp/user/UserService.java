package my.projects.todoApp.user;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService{

	private UserRepository userRepository; 
	private PasswordEncoder passwordEncoder ;
	
	public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public List<UserEntity> retriveUsers(){
		return userRepository.findAll();
	}
	
	public UserEntity retriveUserById(long userId) {
		return userRepository.findById(userId).get();
	}
	
	public UserEntity saveUser(UserEntity user) {
		user.setCreatedAt(LocalDateTime.now());
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		UserEntity user = userRepository.findByEmail(email).get();
		UserDetails userDetails = User.withUsername(user.getEmail())
									  .password(user.getPassword())
									  .authorities(List.of(new SimpleGrantedAuthority("ROLE_USER")))
									  .build();
		return userDetails ;
	}
}
