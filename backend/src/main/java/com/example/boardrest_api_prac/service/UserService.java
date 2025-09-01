package com.example.boardrest_api_prac.service;

import com.example.boardrest_api_prac.config.JwtUtil;
import com.example.boardrest_api_prac.dto.JwtResponseDTO;
import com.example.boardrest_api_prac.dto.LoginRequestDTO;
import com.example.boardrest_api_prac.dto.SignupRequestDTO;
import com.example.boardrest_api_prac.entity.User;
import com.example.boardrest_api_prac.enums.Role;
import com.example.boardrest_api_prac.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // 1. 회원 가입 처리
    public User signup(SignupRequestDTO signupRequestDTO) {

        // 1. username 중복 체크
        if (userRepository.existsByUsername(signupRequestDTO.getUsername())) {
            throw new RuntimeException("이미 존재하는 사용자명입니다.");
        }

        // 2. email 중복 체크
        if (userRepository.existsByEmail(signupRequestDTO.getEmail())) {
            throw new RuntimeException("이미 존재하는 이메일입니다.");
        }

        // 3. 비밀번호 암호화
        String encodedPassword = passwordEncoder.encode(signupRequestDTO.getPassword());

        // 4. 새 User 객체 생성 및 저장
        User newUser = new User();
        newUser.setUsername(signupRequestDTO.getUsername());
        newUser.setEmail(signupRequestDTO.getEmail());
        newUser.setPassword(encodedPassword);
        newUser.setRole(Role.USER);

        return userRepository.save(newUser);
    }


    // 2. 로그인 처리
    public JwtResponseDTO login(LoginRequestDTO loginRequestDTO) {
        // 1. username으로 사용자 찾기
        User user = userRepository.findByUsername(loginRequestDTO.getUsername())
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        // 2. 비밀번호 확인
        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("비밀번호가 일치하지 않습니다.");
        }

        // 3. JWT 토큰 생성
        String token = jwtUtil.generateToken(user.getUsername());

        // 4. 응답 DTO 생성 및 반환
        JwtResponseDTO response = new JwtResponseDTO();
        response.setToken(token);
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());

        return response;
    }
}
