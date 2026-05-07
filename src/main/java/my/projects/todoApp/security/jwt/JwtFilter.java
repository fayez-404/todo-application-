package my.projects.todoApp.security.jwt;

import java.io.IOException;

import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import my.projects.todoApp.user.UserService;

@Component
public class JwtFilter extends OncePerRequestFilter{
	
	private JwtService jwtService ;
	private ApplicationContext context ;
	
	public JwtFilter(JwtService jwtService,ApplicationContext context) {
		this.jwtService = jwtService ;
		this.context = context ;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ5b3Vzc2VmIiwiaWF0IjoxNzc4MDc1MDE0LCJleHAiOjE3NzgwNzUxOTR9.6othQxnRA8WinaZnsYWW62-xnL6k1zYfT1PTYVeMY1o
		String authHeader = request.getHeader("Authorization");
		String token = null ;
		String username = null ;
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			token = authHeader.substring(7);
			username = jwtService.extractUsername(token);
		}
		if (username != null && SecurityContextHolder.getContext().getAuthentication() ==null) {
			UserDetails userDetails = context.getBean(UserService.class).loadUserByUsername(username);
			if (jwtService.validateToken(token,userDetails)) {
				UsernamePasswordAuthenticationToken authToken= UsernamePasswordAuthenticationToken.authenticated(userDetails,null,userDetails.getAuthorities()); 
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authToken);
			}
		}
		filterChain.doFilter(request, response);
	}

}
