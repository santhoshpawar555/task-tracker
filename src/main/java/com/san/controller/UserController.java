package com.san.controller;

import com.san.auth.UserPrinciples;
import com.san.dto.AuthRequest;
import com.san.dto.PasswordDto;
import com.san.entity.User;
import com.san.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class UserController {
    @Autowired
    private UserService userService;



    private Long getCurrentUserId() {
        // Assuming you store userId inside your CustomUserDetails
        UserPrinciples principal =(UserPrinciples)
                SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        // return principal.getId();
        return principal.getId();

    }

    @PutMapping("/change-password")
public User passwordschang(@RequestBody PasswordDto passwordDto){
      Long userId=getCurrentUserId();
        return userService.changePassword(userId,passwordDto);
}


}
