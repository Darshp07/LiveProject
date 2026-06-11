package com.example.myproject.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateUsersRequest {

private Integer id;
private  String username;
private String password;
private String email;
private String mobile;
}
