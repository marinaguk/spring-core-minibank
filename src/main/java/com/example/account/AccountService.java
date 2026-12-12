package com.example.account;

import com.example.user.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AccountService {
    private final AccountProperties accountProperties;

    private final Map<Integer, Account> accounts =  new HashMap<>();

    private int lastId = 1;

    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
    }

    public Account create(User user, int amount) {
        int id = lastId++;
        Account account = new Account(id, user.getId(), amount);
        accounts.put(id, account);
        user.addAccount(account);
        return account;
    }

    public int deposit(int id, int amount) {
        checkAccountExistById(id);
        return accounts.get(id).deposit(amount);
    }

    public int withdraw(int id, int amount) {
        checkAccountExistById(id);
        checkEnoughAmount(id, amount);
        return accounts.get(id).withdraw(amount);
    }

    public double transfer(int fromId, int toId, int amount) {
        checkAccountExistById(fromId);
        checkAccountExistById(toId);
        checkEnoughAmount(fromId, amount);
        withdraw(fromId, amount);

        if (accounts.get(fromId).getUserId() == accounts.get(toId).getUserId()) {
            deposit(toId, amount);
            return 0;
        } else {

            deposit(toId, (int) (amount * (1 - accountProperties.getTransferCommission())));
            return accountProperties.getTransferCommission();
        }
    }

    public int close(int id) {
        checkAccountExistById(id);
        int userId = accounts.get(id).getUserId();

        List<Integer> userAccounts = new ArrayList<>();

        for (Map.Entry<Integer, Account> account : accounts.entrySet()) {
            if (account.getValue().getUserId() == userId
                    && account.getKey() != id) {
                userAccounts.add(account.getKey());
            }
        }

        if (userAccounts.isEmpty()) {
            throw new RuntimeException("Only account cannot be closed");
        }

        int firstAccountId = Collections.min(userAccounts);

        deposit(firstAccountId, accounts.get(id).getMoneyAmount());

        accounts.remove(id);

        return userId;
    }

    public void checkAccountExistById(int id) {
        if (!accounts.containsKey(id)) {
            throw new IllegalStateException("Account with id " + id + " does not exist");
        }
    }

    private void checkEnoughAmount(int id, int amount) {
        int nowMoneyAmount = accounts.get(id).getMoneyAmount();
        if (nowMoneyAmount < amount) {
            throw new IllegalStateException("Insufficient amount, you balance " + nowMoneyAmount);
        }
    }
}
