<template>
  <div>
    <h1>여기는 상세 페이지입니다</h1>
    <button type="button" @click="gotolist">목록으로 돌아가기</button>
    <ul>
      <li>제목 : {{ post.title }}</li>
      <li>작성자 : {{ post.author }}</li>
      <li>내용 : {{ post.content }}</li>
      <li>생성일 : {{ formatDate(post.createTime) }}</li>
      <li>수정일 : {{ formatDate(post.updateTime) }}</li>
    </ul>
    <button type="button" @click="goToEdit">수정</button>
    <button type="button" @click="deletePost">삭제</button>
  </div>
</template>

<script setup>
import { onMounted, ref } from "vue";
import { useRouter, useRoute } from "vue-router";
import { boardAPI } from "@/api/board";

const router = useRouter();
const route = useRoute();
const post = ref({});
const postId = route.params.id;

// 게시글 정보들 출력
const getPostDetail = async () => {
  try {
    const response = await boardAPI.getDetail(postId);
    post.value = response.data;
  } catch (error) {
    console.log("게시글의 데이터가 존재하지 않습니다.", error);
  }
};

//onMounted
onMounted(() => {
  getPostDetail();
});

// 날짜 포맷팅 함수
const formatDate = (dateTime) => {
  return dateTime ? dateTime.split("T")[0] : "날짜 없음";
};

// 목록으로 돌아가기
const gotolist = () => {
  router.push("/");
};

// 수정 클릭시 수정 페이지로 이동
const goToEdit = () => {
  router.push(`/posts/${postId}/edit`);
};

// 게시글 삭제 기능
const deletePost = async () => {
  if (confirm("정말 삭제하시겠습니까?")) {
    try {
      await boardAPI.delete(postId);
      alert("게시글이 성공적으로 삭제되었습니다.");
      router.push("/");
    } catch (error) {
      console.log("게시글 삭제 실패:", error);
    }
  }
};
</script>

<style scoped></style>
