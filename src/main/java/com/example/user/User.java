package com.example.user;

import com.example.account.Account;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.List;

public class User {

    private int id;
    private String login;
    private List<Account> accountList;

    public User(int id, String login) {
        this.id = id;
        this.login = login;
        this.accountList = new ArrayList<>();
    }

    public void  addAccount(Account account) {
        accountList.add(account);
    }

    public void removeAccount(int accountId) {
        accountList.removeIf(account -> account.getId() == accountId);
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    public int getMoneyAmount(){
        int result = 0;
        for(Account account:accountList){
            result += account.getMoneyAmount();
        }
        return result;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", moneyAmount=" + getMoneyAmount() +
                '}' ;
    }
}
