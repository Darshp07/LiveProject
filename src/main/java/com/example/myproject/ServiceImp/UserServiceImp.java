package com.example.myproject.ServiceImp;

import com.example.myproject.Entity.users;
import com.example.myproject.Repository.UserRepository;
import com.example.myproject.Utility.ApiResponse;
import com.example.myproject.Utility.ResponseBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class UserServiceImp implements com.example.myproject.Services.UserService {

    private final UserRepository repo;

    @Override
    public ApiResponse<List<users>> getuser() {
        List<users> userlist = repo.findAll();
        if(userlist.isEmpty()){
            return ResponseBuilder.DataNotFound();
        }else{
        return ResponseBuilder.success(userlist);
        }

    }
}
