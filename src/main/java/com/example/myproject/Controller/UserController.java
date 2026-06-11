package com.example.myproject.Controller;

import com.example.myproject.Entity.users;
import com.example.myproject.Request.UpdateUsersRequest;
import com.example.myproject.Request.UserLogInRequest;

import com.example.myproject.Request.deleteriousRequest;
import com.example.myproject.Services.UserService;
import com.example.myproject.Utility.ApIConstant;
import com.example.myproject.Utility.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@RequestMapping(ApIConstant.USER_LINK)
@RequiredArgsConstructor
@Tag(name = "User API")
public class UserController {

    private final UserService service;

    @PostMapping("/LogInUser")
    public ApiResponse<users> UserLogin(@RequestBody UserLogInRequest req){
        return service.UserLogin(req);
    }

    @GetMapping("/getUsers")
    public ApiResponse<List<users>> getuser(){

        return  service.getuser();
    }
    @PostMapping("/deleteUser")
    public ApiResponse<String> deleteUsers(@RequestBody deleteriousRequest Request){
        return service.deleteUsers(Request);
    }

    @PostMapping("/UpdateUser")
    public ApiResponse<String> updateUser(@RequestBody UpdateUsersRequest request){
        return service.updateUser(request);
    }

    @PostMapping("/saveUser")
    public ApiResponse<String> insertUsers(@RequestBody users userRequest){
        return service.insertUsers(userRequest);
    }
}