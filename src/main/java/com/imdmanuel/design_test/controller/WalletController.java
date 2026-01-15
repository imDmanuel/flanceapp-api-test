package com.imdmanuel.design_test.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.imdmanuel.design_test.dto.CreateWalletRequest;
import com.imdmanuel.design_test.dto.FundWalletRequest;
import com.imdmanuel.design_test.dto.LinkBankAccountRequest;
import com.imdmanuel.design_test.model.BankAccount;
import com.imdmanuel.design_test.model.Transaction;
import com.imdmanuel.design_test.model.Wallet;
import com.imdmanuel.design_test.service.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public ResponseEntity<Wallet> createWallet(@Valid @RequestBody CreateWalletRequest createWalletRequest) {
        return ResponseEntity.ok(walletService.createWallet(createWalletRequest));
    }

    @GetMapping("/{email}")
    public ResponseEntity<Wallet> getWallet(@PathVariable String email) {
        return ResponseEntity.ok(walletService.getWalletByEmail(email));
    }

    @PostMapping("/{walletId}/banks")
    public ResponseEntity<BankAccount> linkBank(@PathVariable Long walletId,
            @Valid @RequestBody LinkBankAccountRequest linkBankAccountRequest) {
        return ResponseEntity.ok(walletService.linkBankAccount(walletId, linkBankAccountRequest));
    }

    @GetMapping("/{walletId}/banks")
    public ResponseEntity<List<BankAccount>> getBanks(@PathVariable Long walletId) {
        return ResponseEntity.ok(walletService.getBanksByWallet(walletId));
    }

    @PostMapping("/{walletId}/fund")
    public ResponseEntity<Transaction> fundWallet(@PathVariable Long walletId,
            @Valid @RequestBody FundWalletRequest fundWalletRequest) {
        return ResponseEntity.ok(walletService.fundWallet(walletId, fundWalletRequest));
    }

    @PostMapping("/{walletId}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable Long walletId) {
        return ResponseEntity.ok(walletService.getTransactions(walletId));
    }

}
