package com.project.taskmanagement.controller;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.taskmanagement.payload.LoginDto;
import com.project.taskmanagement.payload.UserDto;
import com.project.taskmanagement.security.JwtUtil;
import com.project.taskmanagement.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;

	
	//Post method :to store the data in db
	@PostMapping("/register")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto  userDto) {
		return new ResponseEntity<>(userService.createUser(userDto),HttpStatus.CREATED);
	}
	
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody LoginDto loginDto) {
	    try {
	        Authentication authentication = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                loginDto.getEmail(),
	                loginDto.getPassword()
	            )
	        );

	        SecurityContextHolder.getContext().setAuthentication(authentication);

	        // Generate JWT using email
	        String token = jwtUtil.generateToken(loginDto.getEmail());

	        // Return token as response
	        return ResponseEntity.ok(new HashMap<String, String>() {{
	            put("token", token);
	        }});

	    } catch (Exception ex) {
	        return new ResponseEntity<>("Invalid email or password", HttpStatus.UNAUTHORIZED);
	    }
	}

	

}
