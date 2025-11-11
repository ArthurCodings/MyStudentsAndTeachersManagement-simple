import request from "@/utils/request";//引入request.js

//登录
export const loginApi = (data) =>{
    return request.post('/login',data)
}