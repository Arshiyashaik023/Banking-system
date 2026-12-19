
package com.arshiya.banking_web.service;

import com.arshiya.banking_web.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean login(String username, String password) {

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {
            return false;
        }

        if (!adminRepository.existsByUsername(username)) {
            return false;
        }

        String storedHash =
                adminRepository.findPasswordByUsername(username);

        return passwordEncoder.matches(password, storedHash);
    }
    public Map<String, Object> getDashboardStats() {
    Map<String, Object> stats = new LinkedHashMap<>();

    stats.put("totalCustomers", adminRepository.countCustomers());
    stats.put("totalAccounts", adminRepository.countAccounts());
    stats.put("totalTransactions", adminRepository.countTransactions());
    stats.put("totalBalance", adminRepository.getTotalBalance());

    return stats;
}
public List<Map<String, Object>> getAllCustomers() {
    return adminRepository.getAllCustomers();
}
public List<Map<String, Object>> getAllAccounts() {
    return adminRepository.getAllAccounts();
}
public List<Map<String, Object>> getAllTransactions() {
    return adminRepository.getAllTransactions();
}
}
