package com.example.boardrest_api_prac.controller;

import com.example.boardrest_api_prac.dto.JwtResponseDTO;
import com.example.boardrest_api_prac.dto.LoginRequestDTO;
import com.example.boardrest_api_prac.dto.SignupRequestDTO;
import com.example.boardrest_api_prac.entity.User;
import com.example.boardrest_api_prac.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "인증" , description = "회원가입 및 로그인 API")
public class AuthController {
    private final UserService userService;

    // 회원가입 API
    @PostMapping("/signup")
    @Operation(summary = "회원가입", description = "새로운 사용자를 등록합니다")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "회원가입 성공"),
            @ApiResponse(responseCode = "400", description = "잘못된 요청 데이터"),
            @ApiResponse(responseCode = "409", description = "이미 존재하는 사용자명 또는 이메일")
    })
    public ResponseEntity<?> signup(@RequestBody SignupRequestDTO signupRequestDTO){
        User newUser = userService.signup(signupRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }


    // 로그인 API
    @PostMapping("/login")
    @Operation(summary = "로그인", description = "사용자 인증 후 JWT 토큰을 발급합니다")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "로그인 성공"),
            @ApiResponse(responseCode = "401", description = "인증 실패 (잘못된 사용자명 또는 비밀번호)")
    })
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO loginRequestDTO){
        JwtResponseDTO jwtResponse = userService.login(loginRequestDTO);
        return ResponseEntity.ok(jwtResponse);
    }
}
