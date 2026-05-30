package com.example.myproject.Services;


import com.example.myproject.Entity.users;
import com.example.myproject.Utility.ApiResponse;

import java.util.List;

public interface UserService   {


    ApiResponse<List<users>> getuser();
}
