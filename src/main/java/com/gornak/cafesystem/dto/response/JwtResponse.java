package com.gornak.cafesystem.dto.response;

import com.gornak.cafesystem.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JwtResponse {
    private String token;
    private String email;
    private String name;
    private Role role;
}
