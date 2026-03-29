package com.san.service;

import com.san.dto.AuthRequest;
import com.san.dto.PasswordDto;
import com.san.entity.User;

public interface UserService {

    User changePassword(Long userId, PasswordDto passwordDto);

}
