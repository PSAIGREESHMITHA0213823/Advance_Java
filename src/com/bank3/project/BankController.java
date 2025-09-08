package com.bank3.project;

import com.bank.project.BankAccountDTO;

public class BankController {
    BankDAO dao = new BankDAO();

    public void showAccount(long accountId) {
        dao.showAccount(accountId);
    }

    public void deposit(long accountId, double deposit) {
        BankAccountDTO dto = dao.getAccountId(accountId);
        if (dto == null) {
            System.out.println("Account not found.");
            return;
        }
        if (deposit <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        dto.setBalance(dto.getBalance() + deposit);
        dao.updateAccount(dto);
    }

    public void withdraw(long accountId, double withdraw) {
        BankAccountDTO dto = dao.getAccountId(accountId);
        if (dto == null) {
            System.out.println("Account not found.");
            return;
        }
        if (withdraw <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        if (dto.getBalance() < withdraw) {
            System.out.println("Insufficient balance.");
            return;
        }
        dto.setBalance(dto.getBalance() - withdraw); // ✅ Correct subtraction
        dao.updateAccount(dto);
    }

    public void printAllAccounts() {
        dao.printAll();
    }

    public void createAccount(Long id, String name, Double deposit) {
        if (deposit < 0) {
            System.out.println("Initial deposit cannot be negative.");
            return;
        }
        BankAccountDTO account = new BankAccountDTO(id, name, deposit);
        dao.createAccount(account);
    }

    public void deleteAccount(Long id) {
        dao.deleteAccount(id);
    }
}
