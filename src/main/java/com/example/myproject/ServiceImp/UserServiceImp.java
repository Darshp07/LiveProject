package com.example.myproject.ServiceImp;

import com.example.myproject.Entity.users;
import com.example.myproject.Repository.UserRepository;
import com.example.myproject.Request.UpdateUsersRequest;
import com.example.myproject.Request.UserLogInRequest;
import com.example.myproject.Request.deleteriousRequest;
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
        System.out.println("userlist");
        System.out.println(userlist);
        if(userlist.isEmpty()){
            return ResponseBuilder.DataNotFound();
        }else{
        return ResponseBuilder.success(userlist);
        }
    }

    @Override
    public ApiResponse<users> UserLogin(UserLogInRequest req) {

        users userdata= repo.findByUsername(req.getUserName());

        if (userdata == null) {
            return ResponseBuilder.DataNotFound();
        }
        if (!userdata.getPassword().equals(req.getPassWord())) {
            return ResponseBuilder.error("User Password is not valid..!!");
        }

        return ResponseBuilder.success(userdata);
    }

    @Override
    public ApiResponse<String> insertUsers(users userRequest) {
        users  users=repo.save(userRequest);
        if (users.getId() != null) {
           return ResponseBuilder.successResponse("User Save Succesfully..!!");
        }else{
            return ResponseBuilder.error("User Save Failed..!!");
        }
    }

    @Override
    public ApiResponse<String> deleteUsers(deleteriousRequest request) {
try{
    repo.deleteById(request.getId());
    return ResponseBuilder.successResponse("User Delete Successfully..!!");
}catch (Exception e){
    return ResponseBuilder.error("Delete Users Failed..!!");
}
    }

    @Override
    public ApiResponse<String> updateUser(UpdateUsersRequest request) {
        users user = repo.findById(request.getId())
                .orElseThrow();

        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setMobile(request.getMobile());
      System.out.println("updateUser");
        users  users=repo.save(user);
        if (users.getId() != null) {
            return ResponseBuilder.successResponse("User Update Successfully..!!");
        }else{
            return ResponseBuilder.error("User Update Failed..!!");
        }
    }
}