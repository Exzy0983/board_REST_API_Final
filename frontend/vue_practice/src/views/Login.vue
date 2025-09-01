<template>
  <div>
    <h1>로그인</h1>
    <form @submit.prevent="handleLogin">
      <input
        type="text"
        v-model="loginData.username"
        placeholder="사용자명"
        required
      />
      <input
        type="password"
        v-model="loginData.password"
        placeholder="비밀번호"
        required
      />
      <button type="submit">로그인</button>
      <router-link to="/signup">회원가입으로 이동</router-link>
    </form>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { authAPI, tokenManager } from "@/api/auth";
import { useRouter } from "vue-router";

const router = useRouter();

const loginData = ref({
  username: "",
  password: "",
});

const handleLogin = async () => {
  try {
    const response = await authAPI.login(loginData.value);
    
    // JWT 토큰 저장
    tokenManager.setToken(response.token);
    
    alert(`로그인 성공! 환영합니다 ${response.username}님`);
    router.push("/");  // 홈으로 이동
  } catch (error) {
    alert("로그인 실패!");
    console.log(error);
  }
};
</script>

<style scoped></style>