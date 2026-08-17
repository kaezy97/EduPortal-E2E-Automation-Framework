package com.tka.mapper;

import com.tka.model.User;

import java.util.Map;

public class UserMapper {

    public static User map(
            Map<String,String> data) {

        return new User(
                data.get("#"),
                data.get("Username"),
                data.get("Email"),
                data.get("Mobile"),
                data.get("Course"),
                data.get("Gender"),
                data.get("State")
        );
    }
}