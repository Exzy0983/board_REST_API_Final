<template>
  <div>
    <h1>여기는 게시글 생성 페이지입니다</h1>
    제목 입력 : <input type="text" v-model="title">
    작성자 입력 : <input type="text" v-model="author">
    내용 입력 : <textarea v-model="content"></textarea>
    <button type="submit" @click="addPost">작성 완료 버튼</button>
    <button type="button" @click="gotohome">홈으로 돌아가기</button>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { boardAPI } from '@/api/board';

const router = useRouter();
const title = ref('');
const author = ref('');
const content = ref('');

// 게시글 작성 후 추가 메서드
const addPost = async () => {
  try {
    // API 호출할 데이터 객체 생성
    const postData = {
    title: title.value,
    author: author.value,
    content: content.value
    }

    // API 호출
    await boardAPI.create(postData);
    alert("게시글이 성공적으로 추가되었습니다!");
    router.push('/');

  } catch (error) {
    console.log('게시글 생성 실패: ',error);
  
  }
}
// 홈으로 이동 메서드
const gotohome = () =>{
  router.push('/');
}
</script>

<style scoped>

</style>