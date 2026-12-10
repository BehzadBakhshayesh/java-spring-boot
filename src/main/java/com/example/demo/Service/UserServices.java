package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class UserServices {


    public String createUser( String name) {
        return  "created" + name;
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

    public String editUser( int id) {
        return "edit user" + id;
    }
}
