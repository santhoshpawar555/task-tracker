package com.san.service;

import com.san.dto.AuthRequest;
import com.san.dto.PasswordDto;
import com.san.entity.User;
import com.san.repo.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private Userrepository userrepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

  // private User user;



    @Override
    public User changePassword(Long userId, PasswordDto passwordDto) {

      User user=userrepository.findById(userId).orElseThrow(() -> new RuntimeException("Did not find User Id - " + userId));
        if (passwordDto.getPassword() != null){
            if(!bCryptPasswordEncoder.matches(passwordDto.getPassword(), user.getPassword())){
                throw new RuntimeException("Incorrect current password");
            }
            if(passwordDto.getNewPassword()!=null&&!passwordDto.getNewPassword().isEmpty()){
                user.setPassword(bCryptPasswordEncoder.encode(passwordDto.getNewPassword()));
            }else {
                throw new RuntimeException("New password must not be empty");
            }


        }

        return userrepository.save(user);
    }
}
