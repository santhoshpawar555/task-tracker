package com.san.controller;

import com.san.dto.AuthRequest;
import com.san.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.san.auth.AuthService;

import java.util.Collections;
import java.util.Map;


@RestController
@RequestMapping("/v1")
public class AuthController {


	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	
	@Autowired
	private AuthService authService;



	@Autowired
	private PasswordEncoder bCryptPasswordEncoder;






	@PostMapping("signup")
	public User register(@RequestBody User user) {
		logger.info("working");

		String passwordencode =bCryptPasswordEncoder.encode(user.getPassword());
		user.setRoles(Collections.singleton("USER"));
		user.setPassword(passwordencode);


		logger.info("Registering user: {}", user);
		return authService.signup(user);


    }


	@PostMapping("login")
	public ResponseEntity<?> login(@RequestBody AuthRequest request) {
		logger.info("login user: {" + request.getEmail() + "}");
		String token = authService.login(request);


		if ("failure".equals(token)) {
			return ResponseEntity.status(401).body(Collections.singletonMap("error", "Invalid credentials"));
		}

		return ResponseEntity.ok(Map.of(
				"authtoken", token,
				"success", true
		));

	}


	@GetMapping("simple")
	public String simples(SecurityContext context) {
		System.out.println("Accessed /v1/simple endpoint");
		String user= context.getAuthentication().getName().toString();
		//return "working";
		System.getLogger(user);
		logger.info(user);
		return "working";
	}

}

