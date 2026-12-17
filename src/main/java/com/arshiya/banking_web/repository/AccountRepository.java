
package com.arshiya.banking_web.repository;

import com.arshiya.banking_web.model.Account;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class AccountRepository {

    private final JdbcTemplate jdbcTemplate;

    public AccountRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Find account using account number
    public Optional<Account> findByAccountNumber(long accountNumber) {

        String sql = """
                SELECT account_id, customer_id, account_number, balance
                FROM accounts
                WHERE account_number = ?
                """;

        List<Account> accounts = jdbcTemplate.query(
                sql,
                (resultSet, rowNumber) -> {
                    Account account = new Account();

                    account.setAccountId(resultSet.getInt("account_id"));
                    account.setCustomerId(resultSet.getInt("customer_id"));
                    account.setAccountNumber(resultSet.getLong("account_number"));
                    account.setBalance(resultSet.getBigDecimal("balance"));

                    return account;
                },
                accountNumber
        );

        return accounts.stream().findFirst();
    }

    // Deposit money
    public int depositBalance(long accountNumber, BigDecimal amount) {

        String sql = """
                UPDATE accounts
                SET balance = balance + ?
                WHERE account_number = ?
                """;

        return jdbcTemplate.update(sql, amount, accountNumber);
    }

    // Save deposit transaction
    public int saveDepositTransaction(long accountNumber, BigDecimal amount) {

        String sql = """
                INSERT INTO transactions
                (account_id, amount, transaction_type, description)
                SELECT account_id, ?, 'DEPOSIT', 'Money deposited'
                FROM accounts
                WHERE account_number = ?
                """;

        return jdbcTemplate.update(sql, amount, accountNumber);
    }

    // Withdraw money only when sufficient balance exists
    public int withdrawBalance(long accountNumber, BigDecimal amount) {

        String sql = """
                UPDATE accounts
                SET balance = balance - ?
                WHERE account_number = ?
                AND balance >= ?
                """;

        return jdbcTemplate.update(sql, amount, accountNumber, amount);
    }

    // Save withdrawal transaction
    public int saveWithdrawTransaction(long accountNumber, BigDecimal amount) {

        String sql = """
                INSERT INTO transactions
                (account_id, amount, transaction_type, description)
                SELECT account_id, ?, 'WITHDRAW', 'Money withdrawn'
                FROM accounts
                WHERE account_number = ?
                """;

        return jdbcTemplate.update(sql, amount, accountNumber);
    }
    public int transferOut(long accountNumber, BigDecimal amount) {

    String sql = """
            UPDATE accounts
            SET balance = balance - ?
            WHERE account_number = ?
            AND balance >= ?
            """;

    return jdbcTemplate.update(sql, amount, accountNumber, amount);
}
public int transferIn(long accountNumber, BigDecimal amount) {

    String sql = """
            UPDATE accounts
            SET balance = balance + ?
            WHERE account_number = ?
            """;

    return jdbcTemplate.update(sql, amount, accountNumber);
}
public int saveTransferTransaction(
        long accountNumber,
        BigDecimal amount,
        String type,
        String description) {

    String sql = """
            INSERT INTO transactions
            (account_id, amount, transaction_type, description)
            SELECT account_id, ?, ?, ?
            FROM accounts
            WHERE account_number = ?
            """;

    return jdbcTemplate.update(
            sql, amount, type, description, accountNumber);
}

public boolean verifyPin(long accountNumber, int pin) {

    String sql = """
            SELECT COUNT(*)
            FROM accounts
            WHERE account_number = ?
            AND pin = ?
            """;

    Integer count = jdbcTemplate.queryForObject(
            sql,
            Integer.class,
            accountNumber,
            pin
    );

    return count != null && count > 0;
}

}
