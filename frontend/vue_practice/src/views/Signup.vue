<template>
  <div>
    <h1>회원가입</h1>
    <form @submit.prevent="handleSignup">
      <input
        type="text"
        v-model="signupData.username"
        placeholder="사용자명"
        required
      />
      <input
        type="email"
        v-model="signupData.email"
        placeholder="이메일"
        required
      />
      <input
        type="password"
        v-model="signupData.password"
        placeholder="비밀번호"
        required
      />
      <button type="submit">가입하기</button>
      <router-link to="/login">로그인으로 이동</router-link>
    </form>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { authAPI } from "@/api/auth";
import { useRouter } from "vue-router";

const router = useRouter();

const signupData = ref({
  username: "",
  email: "",
  password: "",
});

const handleSignup = async () => {
  try {
    await authAPI.signup(signupData.value);
    alert("회원가입 성공!");
    router.push("/login");
  } catch (error) {
    alert("회원가입 실패!");
    console.log(error);
  }
};
</script>

<style scoped></style>
