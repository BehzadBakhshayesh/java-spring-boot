package com.example.demo.Service;

import com.example.demo.dto.UserRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class UserServices {


    public UserRequest createUser(UserRequest request) {
        return  request;
    }

    public String getUserList(){
        return  "USERS";
    }

    public String getUser (int id){
        return "user" + id;
    }

    public String deleteUser(int id){
        return "delete user" + id;
    }

    public String editUser(int id,UserRequest request) {
        return "edit user" + id;
    }
}
