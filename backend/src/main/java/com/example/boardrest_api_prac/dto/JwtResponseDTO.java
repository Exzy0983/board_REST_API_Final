package com.example.boardrest_api_prac.dto;

import com.example.boardrest_api_prac.enums.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "JWT 인증 응답 데이터")
public class JwtResponseDTO {

    @Schema(description = "JWT 토큰", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    @Schema(description = "사용자명", example = "testuser")
    private String username;

    @Schema(description = "사용자 권한", example = "USER")
    private Role role;
}
