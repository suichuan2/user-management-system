package com.example.demo;

import com.fasterxml.jackson.annotation.JsonProperty;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

public class User {
    //注:Integer是int的包装类，可以避免id为0时无法判断是否赋值的情况（默认值为空）
    @TableId(type = IdType.AUTO)//改为自增，例如按顺序123
    private Integer id;
    private String name;
    private Integer age;
    private String username;
    // 密码只允许写入，不允许读出
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    //新加权限Role，用于判断用户权限
    private String role;

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    // MyBatis 实体必须有无参构造器，否则会用有参构造器按列顺序映射导致类型错位
    public User() {
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
