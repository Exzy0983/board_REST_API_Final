package com.example.boardrest_api_prac.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    // 1. 비밀키 설정 ( 토큰 암호화)
    private String secretKey = "A7B9C2D4E6F8G1H3I5J7K9L2M4N6O8P1Q3R5S7T9U2V4W6X8Y1Z3A5B7C9D2E4F6";

    // 2. 토큰 유효시간 설정 ( 24시간 = 86400000ms)
    private long tokenExpiration = 86400000;

    // 3. 토큰 생성 메서드
    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username) // 토큰 주인이 누구인지
                .setIssuedAt(new Date()) // 토큰 발급 시간
                .setExpiration(new Date(System.currentTimeMillis() + tokenExpiration)) // 만료 시간
                .signWith(SignatureAlgorithm.HS256, secretKey) // 서명 (위조 방지)
                .compact(); // 최종 토큰 문자열로 반환
    }

    // 4. 토큰에서 username 추출
    public String extractUsername(String token){
        // 토큰에서 Claims(페이로드 정보) 추출
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey) // 우리 비밀키로 검증
                .build()
                .parseClaimsJws(token) // 토큰 파싱
                .getBody(); // 페이로드(Claims) 가져오기
        return claims.getSubject(); // Subject = username
    }

    // 5. 토큰 유효성 검증
    public boolean isTokenValid(String token){
        try{
            // 토큰을 파싱해보기 ( 내부에서 모든 검증 수행)
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            return true; // 예외가 발생하지 않음 = 유효한 토큰
        } catch (Exception e){
            return false;
        }
    }
}
