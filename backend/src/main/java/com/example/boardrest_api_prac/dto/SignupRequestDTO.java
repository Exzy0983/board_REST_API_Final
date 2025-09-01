package com.example.boardrest_api_prac.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "회원가입 요청 데이터")
public class SignupRequestDTO{

    @Schema(description = "사용자명", example = "testUser")
    private String username;

    @Schema(description = "비밀번호", example = "password1234")
    private String password;

    @Schema(description = "이메일", example = "test@example.com")
    private String email;
}
