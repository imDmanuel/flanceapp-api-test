package com.imdmanuel.design_test.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.imdmanuel.design_test.dto.CreateWalletRequest;
import com.imdmanuel.design_test.dto.FundWalletRequest;
import com.imdmanuel.design_test.dto.LinkBankAccountRequest;
import com.imdmanuel.design_test.exception.BankAccountNotFoundException;
import com.imdmanuel.design_test.exception.DuplicateBankAccountException;
import com.imdmanuel.design_test.exception.DuplicateEmailException;
import com.imdmanuel.design_test.exception.UnsupportedPaymentGatewayException;
import com.imdmanuel.design_test.exception.WalletNotFoundException;
import com.imdmanuel.design_test.model.BankAccount;
import com.imdmanuel.design_test.model.Transaction;
import com.imdmanuel.design_test.model.Wallet;
import com.imdmanuel.design_test.payment.PaymentGateway;
import com.imdmanuel.design_test.repository.BankAccountRepository;
import com.imdmanuel.design_test.repository.TransactionRepository;
import com.imdmanuel.design_test.repository.WalletRepository;

import lombok.NonNull;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    private final BankAccountRepository bankAccountRepository;
    private final TransactionRepository transactionRepository;
    private final Map<String, PaymentGateway> paymentGateways;

    public WalletService(WalletRepository walletRepository, BankAccountRepository bankAccountRepository,
            TransactionRepository transactionRepository, Map<String, PaymentGateway> paymentGateways) {
        this.walletRepository = walletRepository;
        this.bankAccountRepository = bankAccountRepository;
        this.transactionRepository = transactionRepository;
        this.paymentGateways = paymentGateways;
    }

    public Wallet createWallet(CreateWalletRequest createWalletRequest) {
        walletRepository.findByEmail(createWalletRequest.getEmail()).ifPresent(w -> {
            throw new DuplicateEmailException("Email already exists");
        });

        Wallet wallet = new Wallet();
        wallet.setEmail(createWalletRequest.getEmail());
        wallet.setPhoneNo(createWalletRequest.getPhoneNo());

        return walletRepository.save(wallet);
    }

    public Wallet getWalletByEmail(String email) {
        return walletRepository.findByEmail(email).orElseThrow(() -> new WalletNotFoundException("Wallet not found"));
    }

    public BankAccount linkBankAccount(@NonNull Long walletId, LinkBankAccountRequest linkBankAccountRequest) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        bankAccountRepository.findByAccountNo(linkBankAccountRequest.getAccountNo()).ifPresent(b -> {
            throw new DuplicateBankAccountException("Bank account already exists");
        });

        BankAccount bankAccount = new BankAccount();
        bankAccount.setAccountName(linkBankAccountRequest.getAccouneName());
        bankAccount.setAccountNo(linkBankAccountRequest.getAccountNo());
        bankAccount.setBankName(linkBankAccountRequest.getBankName());
        bankAccount.setWallet(wallet);

        return bankAccountRepository.save(bankAccount);
    }

    public List<BankAccount> getBanksByWallet(Long walletId) {
        return bankAccountRepository.findByWalletId(walletId);
    }

    @Transactional
    public Transaction fundWallet(@NonNull Long walletId, FundWalletRequest fundWalletRequest) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        BankAccount bankAccount = bankAccountRepository
                .findByAccountNoAndWalletId(fundWalletRequest.getAccountNo(), walletId)
                .orElseThrow(
                        () -> new BankAccountNotFoundException("Bank account provided is not linked with this wallet"));

        PaymentGateway paymentGateway = paymentGateways.get(fundWalletRequest.getPaymentGateway().toUpperCase());
        if (paymentGateway == null) {
            throw new UnsupportedPaymentGatewayException("Unsupported payment gateway");
        }

        paymentGateway.processPayment(bankAccount.getAccountNo(), fundWalletRequest.getAmount());

        wallet.setBalance(wallet.getBalance().add(fundWalletRequest.getAmount()));
        walletRepository.save(wallet);

        Transaction transaction = new Transaction();
        transaction.setAmount(fundWalletRequest.getAmount());
        transaction.setPaymentGateway(fundWalletRequest.getPaymentGateway());
        transaction.setWallet(wallet);
        transaction.setBankAccount(bankAccount);
        transaction.setType(Transaction.TransactionType.CREDIT);

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactions(Long walletId) {
        return transactionRepository.findByWalletId(walletId);
    }
}
