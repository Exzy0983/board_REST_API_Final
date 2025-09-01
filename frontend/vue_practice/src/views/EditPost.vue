<template>
  <div>
    <h1>여기는 게시글 수정 페이지입니다</h1>
    제목 입력 : <input type="text" v-model="title" /> 작성자 입력 :
    <input type="text" v-model="author" /> 내용 입력 :
    <textarea v-model="content"></textarea>

    <button type="button" @click="updatePost">수정완료</button>
    <button type="button" @click="resetPost">취소</button>
  </div>
</template>

<script setup>
import { boardAPI } from "@/api/board";
import { ref, onMounted } from "vue";
import { useRoute, useRouter } from "vue-router";

const router = useRouter();
const route = useRoute();

const postId = route.params.id;

const title = ref("");
const author = ref("");
const content = ref("");

const updatePost = async () => {
  const data = {
    title: title.value,
    author: author.value,
    content: content.value,
  };

  await boardAPI.update(postId, data);
  router.push(`/posts/${postId}`);
};

const getPostDetails = async () => {
  try {
    const response = await boardAPI.getDetail(postId);
    console.log("받은 상세 데이터:", response.data);

    // 받아온 데이터를 입력 폼에 미리 채우기
    title.value = response.data.title;
    author.value = response.data.author;
    content.value = response.data.content;

    console.log("할당 후 값들:");
    console.log("title:", title.value);
    console.log("author:", author.value);
    console.log("content:", content.value);
  } catch (error) {}
};

const resetPost = () => {
  router.push(`/posts/${postId}`);
};

onMounted(() => {
  getPostDetails();
});
</script>

<style scoped></style>
