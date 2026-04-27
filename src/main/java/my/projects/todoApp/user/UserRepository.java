package my.projects.todoApp.user;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface UserRepository extends JpaRepository<UserEntity,Long> {

	public List<UserEntity> findByUsername(String username);

	public Optional<UserEntity> findByEmail(String email);
	
}
