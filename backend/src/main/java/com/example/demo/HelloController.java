package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import  java.util.List;

@RestController
public class HelloController {
    @Autowired
    private UserMapper userMapper;
    private static final
            // BCryptPasswordEncoder 是 Spring Security 提供的密码加密工具
    org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder PASSWORD_ENCODER = new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();

    @Autowired
    private JwtUtil jwtUtil;
    @GetMapping("/hello")
    public String hello() {
        return "Hello World! 我是河北科技工程职业技术大学的学生！";
    }
    @GetMapping("/users")
    public Result<List<User>> getUsers()
    {
        List<User> list = userMapper.selectList(null);
        return Result.success(list);
    }
    @PostMapping("/users")
    public String addUser(@RequestBody User user) {
        userMapper.insert(user);
        return "user新增成功";
    }
    //修改用户接口
    @PutMapping ("/users")
    public String updateUser(@RequestBody User user) {
        userMapper.updateById(user);
        return "user修改成功";
    }
    //删除用户接口
    // 小知识：什么是 @PathVariable？
    //你看删除的路径是 /users/{id}，
    // 这个 {id} 是个占位符。比如你请求 /users/1，
    // @PathVariable 就会把那个 1 抓出来，赋值给方法里的 Integer id。
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userMapper.deleteById(id);//删除指定id的用户
        return "user删除成功";

    }
    //用户登录接口
    @PostMapping("/login")
    public Result<String> login(@RequestBody User user) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User> queryWrapper = new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        queryWrapper.eq("username", user.getUsername());
        User dbUser = userMapper.selectOne(queryWrapper);
        //2.判断有没有找到
        if (dbUser == null || !PASSWORD_ENCODER.matches(user.getPassword(), dbUser.getPassword())) {
            return Result.error(400, "用户不存在:账号或密码错误");
        }
        //3.登录成功，生成token
        String token = jwtUtil.generateToken(dbUser.getUsername());
        return Result.success(token);

    }
    //注册接口，不要直接给代码
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        //1.判断用户是否已存在
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User> queryWrapper = new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        queryWrapper.eq("username", user.getUsername());
        if (userMapper.selectOne(queryWrapper) != null) {
            return Result.error(400, "用户已存在");
        }
        //2.把明文密码加密再存数据库
        user.setPassword(PASSWORD_ENCODER.encode(user.getPassword()));
        //3.插入数据库
        userMapper.insert(user);
        return Result.success("注册成功");
    }
}
