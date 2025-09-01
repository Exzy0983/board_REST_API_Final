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
@Schema(description = "로그인 요청 데이터")
public class LoginRequestDTO {

    @Schema(description = "사용자명", example = "testUser")
    private String username;

    @Schema(description = "비밀번호", example = "password1234")
    private String password;
}
