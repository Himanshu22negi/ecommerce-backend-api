package com.himanshu.ecommerce_backend.controller;

import com.himanshu.ecommerce_backend.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users") // Protected by your SecurityConfig!
@RequiredArgsConstructor
public class AdminUserController {

    private final AdminUserService adminUserService;

    @PutMapping("/{id}/ban")
    public ResponseEntity<String> toggleUserBan(@PathVariable Long id) {
        String responseMessage = adminUserService.toggleUserBan(id);
        return ResponseEntity.ok(responseMessage);
    }
}