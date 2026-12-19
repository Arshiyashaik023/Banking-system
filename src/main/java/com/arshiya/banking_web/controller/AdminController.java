
package com.arshiya.banking_web.controller;

import com.arshiya.banking_web.model.AdminLoginRequest;
import com.arshiya.banking_web.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody AdminLoginRequest request) {

        boolean valid = adminService.login(
                request.getUsername(),
                request.getPassword()
        );

        if (valid) {
            return ResponseEntity.ok(
                Map.of("message", "Admin login successful")
            );
        }

        return ResponseEntity.status(401).body(
            Map.of("message", "Invalid username or password")
        );
    }
    @GetMapping("/dashboard/stats")
public ResponseEntity<Map<String, Object>> getDashboardStats() {
    return ResponseEntity.ok(adminService.getDashboardStats());
}
@GetMapping("/customers")
public ResponseEntity<List<Map<String, Object>>> getAllCustomers() {
    return ResponseEntity.ok(adminService.getAllCustomers());
}
@GetMapping("/accounts")
public ResponseEntity<List<Map<String, Object>>> getAllAccounts() {
    return ResponseEntity.ok(adminService.getAllAccounts());
}
@GetMapping("/transactions")
public ResponseEntity<List<Map<String, Object>>> getAllTransactions() {
    return ResponseEntity.ok(adminService.getAllTransactions());
}
}
