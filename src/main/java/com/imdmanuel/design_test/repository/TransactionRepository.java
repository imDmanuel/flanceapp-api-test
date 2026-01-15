package com.imdmanuel.design_test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.imdmanuel.design_test.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByWalletId(Long walletId);
}
