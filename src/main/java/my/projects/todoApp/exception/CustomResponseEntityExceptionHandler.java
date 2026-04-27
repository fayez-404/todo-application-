package my.projects.todoApp.exception;

import java.time.LocalDateTime;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class CustomResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(NoSuchUserException.class)
	public  ResponseEntity<ErrorDetails> handleNoSuchUserException(Exception ex, WebRequest request) throws Exception{
		ErrorDetails errorDetails = new ErrorDetails(ex.getMessage(),request.getDescription(false),LocalDateTime.now());
		return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(NoSuchTodoException.class)
	public ResponseEntity<ErrorDetails> handleNoSuchTodoException(Exception ex, WebRequest request) throws Exception{
		ErrorDetails errorDetails = new ErrorDetails(ex.getMessage(),request.getDescription(false),LocalDateTime.now());
		return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
	}
	
	protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		ErrorDetails errorDetails = new ErrorDetails(ex.getFieldError().getDefaultMessage(),request.getDescription(false),LocalDateTime.now());
		return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
	}
}
