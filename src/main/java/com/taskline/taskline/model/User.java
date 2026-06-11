package com.taskline.taskline.model;

//사용자 클래스
public class User {
    private String id;          //아이디
    private String password;    //패스워드

    //생성자
    public User(String id, String password){
        this.id = id;
        this.password = password;
    }

    public String getID(){
        return id;
    }
    public String getPassword(){
        return password;
    }
}
