package com.example.Oauth2.O.handler;
 
import java.io.IOException;
import java.time.LocalDateTime;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
 
import com.example.Oauth2.O.entity.Roles;
import com.example.Oauth2.O.entity.Users;
import com.example.Oauth2.O.repo.UserRepo;
import com.example.Oauth2.O.util.JwtUtil;
 
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
 
 
@Slf4j
@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private JwtUtil jwtUtil;
 
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		
		OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
		OAuth2AuthenticationToken authToken = (OAuth2AuthenticationToken) authentication;
		        
		String name = oAuth2User.getAttribute("name");
		String email = oAuth2User.getAttribute("email");
		String providerId = oAuth2User.getAttribute("sub");
		String picture = oAuth2User.getAttribute("picture"); 
		String provider = authToken.getAuthorizedClientRegistrationId();
		
		Users users = userRepo.findByEmail(email)
				.orElseGet(() ->{
					Users newUsers = new Users();
					newUsers.setName(name);
					newUsers.setEmail(email);
					newUsers.setProviderId(providerId);
					newUsers.setProvider(provider);
					newUsers.setCreatedAt(LocalDateTime.now());
					newUsers.setRole(Roles.USER);
					newUsers.setProfilePicture(picture);
					
					log.info("User Logged in saved to db");
					return userRepo.save(newUsers);
				});
		
		String token = jwtUtil.generateToken(email, users.getRole().name());
		
        String targetUrl = "http://localhost:3000/login-success?token=" + token;
        getRedirectStrategy().sendRedirect(request, response, targetUrl);
	}
}