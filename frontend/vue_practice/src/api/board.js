import api from './index'

export const boardAPI = {
  /**
   * create : 객체의 속성(메서드) 이름
   * => JS 화살표 함수
   * (data) : 매개변수
   * api : 개발자가 만든 axios의 인스턴스 변수명
   * .post : axios에서 기본제공하는 HTTP 메서드
   */
  // 게시글 작성
  create : (data) => api.post('/posts', data),

  // 게시글 1개 조회
  getDetail : (id) => api.get(`/posts/${id}`),

  // 게시글 전체 조회
  getList : () => api.get('/posts'),

  // 게시글 수정
  update : (id, data) => api.put(`/posts/${id}`, data),

  // 게시글 삭제
  delete : (id) => api.delete(`/posts/${id}`)
}