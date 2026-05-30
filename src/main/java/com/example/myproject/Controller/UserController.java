package com.example.myproject.Controller;

import com.example.myproject.Entity.users;
import com.example.myproject.Services.UserService;
import com.example.myproject.Utility.ApIConstant;
import com.example.myproject.Utility.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping(ApIConstant.USER_LINK)
@RequiredArgsConstructor
@Tag(name = "User API")
public class UserController {

    private final UserService service;

    @GetMapping("/gettersUsers")
    public ApiResponse<List<users>> getuser(){
        return  service.getuser();
    }
}