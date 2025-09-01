<template>
  <div>

    <div class="main-container">
      <button type="button" @click="goToCreatePost">게시글 작성으로 이동</button>
      <table>
        <thead>
          <tr>
            <th>번호</th>
            <th>제목</th>
            <th>작성자</th>
            <th>생성일</th>
            <th>수정일</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="post in posts" :key="post.id">
            <td>{{ post.id }}</td>
            <td><router-link :to="`/posts/${post.id}`">{{ post.title }}</router-link></td>
            <td>{{ post.author }}</td>
            <td>{{ formatDate(post.createTime) }}</td>
            <td>{{ formatDate(post.updateTime) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

  </div>
</template>

<script setup>

// 1. vue 함수들 import
import {ref, onMounted} from 'vue';
import { useRouter } from 'vue-router';

// 2. api 함수 import
import { boardAPI } from '@/api/board';

// 3. 반응형 데이터 생성
const posts = ref([]);

// 4. 라우터 사용
const router = useRouter();

// 5. 게시글 목록 조회 함수
const getPosts = async () =>{
  try {
    const response = await boardAPI.getList();
    console.log('받은 데이터:', response.data);
    
    posts.value = response.data; // API 응답에서 데이터 추출
  } catch (error) {
    console.log('게시글 조회 실패:', error);
  }
}

// 6. 페이지 이동 함수
const goToCreatePost = () => {
  router.push('/posts/create');
}

// 7. 페이지 로드시 게시글 목록 조회
onMounted(()=>{
  getPosts();
})

// 8. 날짜 형식 포맷팅 함수
const formatDate = (dateTime) => {
  return dateTime ? dateTime.split('T')[0] : '날짜 없음';
}
</script>

<style scoped>
table {
  border: 1px solid #ccc;
  border-collapse: collapse;
  width: 100%;
}
th, td{
  border: 1px solid #ccc;
  padding: 8px;
  text-align: left;
}
th{
  background-color: #f5f5f5;
}
</style>