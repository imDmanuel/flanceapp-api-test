package com.imdmanuel.design_test.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.imdmanuel.design_test.model.BankAccount;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    Optional<BankAccount> findByAccountNo(String accountNo);

    List<BankAccount> findByWalletId(Long walletId);

    Optional<BankAccount> findByAccountNoAndWalletId(String accountNo, Long walletId);
}
