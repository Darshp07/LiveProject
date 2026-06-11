package com.example.myproject.Request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserLogInRequest {

  private String userName;
  private String passWord;
}