package com.example.myproject.Services;


import com.example.myproject.Entity.users;
import com.example.myproject.Request.UpdateUsersRequest;
import com.example.myproject.Request.UserLogInRequest;
import com.example.myproject.Request.deleteriousRequest;
import com.example.myproject.Utility.ApiResponse;

import java.util.List;

public interface UserService   {


    ApiResponse<List<users>> getuser();

    ApiResponse<users> UserLogin(UserLogInRequest req);

    ApiResponse<String> insertUsers(users userRequest);

    ApiResponse<String> deleteUsers(deleteriousRequest request);

    ApiResponse<String> updateUser(UpdateUsersRequest request);
}
