package com.example.myproject.Utility;

public class ResponseBuilder {

    public static <T> ApiResponse<T> success(T data){
        return  new ApiResponse<>(1,"successFull",data);
    }
    public static <T> ApiResponse<T> DataNotFound(){
        return new ApiResponse<>(0,"Data Not Found..!!");
    }
}
