package com.jinlong.hotel.controller;

import com.jinlong.hotel.common.Result;
import com.jinlong.hotel.dto.LoginDTO;
import com.jinlong.hotel.service.AdminService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Resource
    private AdminService adminService;

    @PostMapping("/login")
    public Result<?> login(@Valid @RequestBody LoginDTO dto) {
        try {
            String token = adminService.login(dto.getUsername(), dto.getPassword());
            Map<String, String> data = new HashMap<>();
            data.put("token", token);
            return Result.ok(data);
        } catch (RuntimeException e) {
            return Result.fail(401, e.getMessage());
        }
    }
}
