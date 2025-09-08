package com.bank3.project;

import java.util.HashMap;
import java.util.Map;

import com.bank.project.BankAccountDTO;

public class BankDAO {
    private Map<Long, BankAccountDTO> accountMap = new HashMap<>();

    // creating account
    public void createAccount(BankAccountDTO account) {
        accountMap.put(account.getAccountId(), account);
        System.out.println("A new account is created");
    }

    // show account
    public void showAccount(long accountId) {
        if (accountMap.containsKey(accountId)) {
            BankAccountDTO dto = accountMap.get(accountId);
            System.out.println(accountId + " => " + dto);
        } else {
            System.out.println("Account with ID " + accountId + " not found.");
        }
    }

    // get account by ID
    public BankAccountDTO getAccountId(long accountId) {
        return accountMap.get(accountId);
    }

    // updating account balance
    public void updateAccount(BankAccountDTO dto) {
        accountMap.put(dto.getAccountId(), dto);
        System.out.println("After the deposit, new balance: " + dto.getBalance());
    }

    // print all accounts
    public void printAll() {
        if (accountMap.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("All Bank Accounts:");
        for (Map.Entry<Long, BankAccountDTO> entry : accountMap.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }

    // delete account
    public void deleteAccount(Long id) {
        if (accountMap.containsKey(id)) {
            accountMap.remove(id);
            System.out.println("Account with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Account with ID " + id + " not found.");
        }
    }
}
