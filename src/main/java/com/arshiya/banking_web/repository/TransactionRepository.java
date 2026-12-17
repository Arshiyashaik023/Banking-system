
package com.arshiya.banking_web.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class TransactionRepository {

    private final JdbcTemplate jdbcTemplate;

    public TransactionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean accountExists(long accountNumber) {

        String sql = """
                SELECT COUNT(*)
                FROM accounts
                WHERE account_number = ?
                """;

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, accountNumber);

        return count != null && count > 0;
    }

    public List<Map<String, Object>> getTransactions(long accountNumber) {

        String sql = """
                SELECT
                    t.transaction_id,
                    t.amount,
                    t.transaction_type,
                    t.description,
                    t.created_at
                FROM transactions t
                JOIN accounts a
                    ON t.account_id = a.account_id
                WHERE a.account_number = ?
                ORDER BY t.created_at DESC, t.transaction_id DESC
                LIMIT 20
                """;

        return jdbcTemplate.queryForList(sql, accountNumber);
    }
}
