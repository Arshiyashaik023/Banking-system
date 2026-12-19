
package com.arshiya.banking_web.repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdminRepository {

    private final JdbcTemplate jdbcTemplate;

    public AdminRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean existsByUsername(String username) {
        String sql = "SELECT COUNT(*) FROM admins WHERE username = ?";

        Integer count = jdbcTemplate.queryForObject(
            sql, Integer.class, username
        );

        return count != null && count > 0;
    }

    public void save(String username, String encodedPassword) {
        String sql = """
            INSERT INTO admins (username, password)
            VALUES (?, ?)
            """;

        jdbcTemplate.update(sql, username, encodedPassword);
    }

    public String findPasswordByUsername(String username) {
        String sql = "SELECT password FROM admins WHERE username = ?";

        return jdbcTemplate.queryForObject(
            sql, String.class, username
        );
    }
    public int countCustomers() {
    String sql = "SELECT COUNT(*) FROM customers";
    return jdbcTemplate.queryForObject(sql, Integer.class);
}

public int countAccounts() {
    String sql = "SELECT COUNT(*) FROM accounts";
    return jdbcTemplate.queryForObject(sql, Integer.class);
}

public int countTransactions() {
    String sql = "SELECT COUNT(*) FROM transactions";
    return jdbcTemplate.queryForObject(sql, Integer.class);
}

public BigDecimal getTotalBalance() {
    String sql = "SELECT COALESCE(SUM(balance), 0) FROM accounts";
    return jdbcTemplate.queryForObject(sql, BigDecimal.class);
}
public List<Map<String, Object>> getAllCustomers() {

    String sql = """
        SELECT
            c.customer_id,
            c.name,
            a.account_number,
            a.balance
        FROM customers c
        LEFT JOIN accounts a
        ON c.customer_id = a.customer_id
        ORDER BY c.customer_id
        """;

    return jdbcTemplate.queryForList(sql);
}
public List<Map<String, Object>> getAllAccounts() {

    String sql = """
        SELECT
            a.account_id,
            a.customer_id,
            c.name,
            a.account_number,
            a.balance
        FROM accounts a
        LEFT JOIN customers c
        ON a.customer_id = c.customer_id
        ORDER BY a.account_id
        """;

    return jdbcTemplate.queryForList(sql);
}
public List<Map<String, Object>> getAllTransactions() {

    String sql = """
        SELECT
            t.transaction_id,
            a.account_number,
            c.name,
            t.transaction_type,
            t.amount,
            t.description,
            t.created_at
        FROM transactions t
        JOIN accounts a
        ON t.account_id = a.account_id
        LEFT JOIN customers c
        ON a.customer_id = c.customer_id
        ORDER BY t.transaction_id DESC
        """;

    return jdbcTemplate.queryForList(sql);
}
}
