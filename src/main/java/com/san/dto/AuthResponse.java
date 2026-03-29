package com.san.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;





@AllArgsConstructor
@Data
@NoArgsConstructor
@Builder
public class AuthResponse {


    private String token;
}
