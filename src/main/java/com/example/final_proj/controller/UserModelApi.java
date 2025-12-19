package com.example.final_proj.controller;

import com.example.final_proj.model.UserModel;
import com.example.final_proj.service.Impl.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserModelApi {

    private final UserService myUserService;

    @PostMapping("/registr")
    public void registr(@RequestBody UserModel model) {
        myUserService.registr(model);
    }
}