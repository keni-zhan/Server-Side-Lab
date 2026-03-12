package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public Result<Object> getUser(@PathVariable("id") Long id) {
        // 故意触发算术异常
        int a = 1 / 0;
        String res = "查询成功，正在返回ID为" + id + "的用户信息";
        return Result.success(res);
    }

    @PostMapping
    public Result<Object> createUser(@RequestBody User user) {
        String res = "新增成功，接收到用户：" + user.getName() + "，年龄：" + user.getAge();
        return Result.success("新增用户成功", res); // 成功响应，带信息+数据
    }

    @PutMapping("/{id}")
    public Result<Object> updateUser(@PathVariable("id") Long id, @RequestBody User user) {
        String res = "更新成功，ID" + id + "的用户已修改为：" + user.getName();
        return Result.success(res);
    }

    @DeleteMapping("/{id}")
    public Result<Object> deleteUser(@PathVariable("id") Long id) {
        String res = "删除成功，已移除ID为" + id + "的用户";
        return Result.success(res);
    }
}