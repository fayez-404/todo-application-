package my.projects.todoApp.user;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import my.projects.todoApp.exception.NoSuchUserException;
import my.projects.todoApp.security.jwt.JwtService;

@Service
public class UserService implements UserDetailsService{

	private UserRepository userRepository; 
	private PasswordEncoder passwordEncoder ;
	private JwtService jwtService ;
	
	public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder,JwtService jwtService ) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService ;
	}
	
	public List<UserEntity> retriveUsers(){
		return userRepository.findAll();
	}
	
	public UserEntity retriveUserById(long userId) throws Exception{
		Optional<UserEntity> user = userRepository.findById(userId) ;
		if (user.get()==null) {
			throw new NoSuchUserException("There isn`t such user with this id:"+userId) ;
		}
		return userRepository.findById(userId).get();
	}
	
	public UserEntity saveUser(UserRegistrationRequest userDto) {
		UserEntity user = new UserEntity(userDto.getEmail(),userDto.getUsername(),userDto.getPassword());
		user.setCreatedAt(LocalDateTime.now());
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}
	
	public String verify(UserRegistrationRequest userDto,AuthenticationManager authManager) {
		Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(userDto.getEmail(),userDto.getPassword()));
		if (authentication.isAuthenticated()) {
			return jwtService.generateToken(userDto.getEmail());
		}
		else 
			return "fail" ;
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
