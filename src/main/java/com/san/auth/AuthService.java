package com.san.auth;

import com.san.dto.AuthRequest;
import com.san.security.Jwtservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.san.entity.User;
import com.san.repo.Userrepository;

@Service
public class AuthService {

	@Autowired
	private Userrepository userrepo;

	@Autowired
	private AuthenticationManager manager;

	@Autowired
	private Jwtservice jwtService;
	
	
	
	public AuthService(Userrepository theuserrepo) {
		userrepo = theuserrepo;
	}



	public User signup(User user) 
	{
		return userrepo.save(user);
	}


	public String login(AuthRequest request){

		Authentication authentication= manager.authenticate(new
				UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));

		if(authentication.isAuthenticated())
			return jwtService.generateToken(request.getEmail());


		return "failure";
	}
}
