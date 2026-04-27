package my.projects.todoApp.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserRegistrationRequest {
    @Email
    @NotNull
    private String email;

    @Size(min=5, max=50)
    @NotNull
    private String username;

    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z\\d]).{8,50}$",
        message = "Password must contain upper, lower, digit, and special character"
    )
    @NotNull
    private String password;

	public UserRegistrationRequest(@Email @NotNull String email, @Size(min = 5, max = 50) @NotNull String username,
			@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z\\d]).{8,50}$", message = "Password must contain upper, lower, digit, and special character") @NotNull String password) {
		super();
		this.email = email;
		this.username = username;
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "UserRegistrationRequest [email=" + email + ", username=" + username + ", password=" + password + "]";
	}
    
	
}