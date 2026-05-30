package com.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.authservice.dto.APIResponse;
import com.authservice.dto.LoginDto;
import com.authservice.dto.UserDto;
import com.authservice.entities.User;
import com.authservice.repository.UserRepository;
import com.authservice.service.AuthService;
import com.authservice.service.JwtService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	@Autowired
	private AuthService authService;
	@Autowired
	private UserRepository userrepository;
	
	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private JwtService jwtService;


	@PostMapping("/register")
    public ResponseEntity<APIResponse<String>> register(@RequestBody UserDto userDto) {
        APIResponse<String> response = authService.register(userDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatusCode()));
    }
	@PostMapping("/login")
	 public ResponseEntity<APIResponse<String>> loginCheck(@RequestBody LoginDto loginDto){
		
		 APIResponse<String> response = new APIResponse<>();
		
		 UsernamePasswordAuthenticationToken token = 
				 new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());

		 
		 try {
			 Authentication authenticate = authManager.authenticate(token);
			 
			 if(authenticate.isAuthenticated()) {
				 
				 
				 //2)here i need to generate a jwt token
				 String jwtToken = jwtService.generateToken(loginDto.getUsername(), 
						authenticate.getAuthorities().iterator().next().getAuthority());

				        response.setMessage("Login Successful");
			            response.setStatusCode(200);
			            response.setData(jwtToken);  // return JWT
			            return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatusCode()));


			 }


		} catch (Exception e) 
		 {
			e.printStackTrace();
		 }
		
		 response.setMessage("Failed");
		 response.setStatusCode(401);
		 response.setData("Un-Authorized Access");
		 return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatusCode()));
	 }
	@GetMapping("/get-user")
	public User getUserByUsername(@RequestParam String username)
	{
		User user = userrepository.findByUsername(username);
		return user;
	}

	}

