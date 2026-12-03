package com.example.user;

import com.example.account.Account;
import com.example.account.AccountProperties;
import com.example.account.AccountService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private final Map<Integer, User> users =  new HashMap<>();
    private final AccountService accountService;
    private final AccountProperties accountProperties;

    private int lastId = 1;

    public UserService(AccountService accountService,  AccountProperties accountProperties) {
        this.accountService = accountService;
        this.accountProperties = accountProperties;
    }

    public User createUser(String login) {
        checkUserExistByLogin(login);

        User user = new User(lastId++, login);
        accountService.create(user, accountProperties.getDefaultAmount());
        users.put(user.getId(), user);
        return user;
    }

    public List<User> showAllUsers() {
        return users.values().stream().toList();
    }

    private void checkUserExistByLogin(String login) {
        for (User user : users.values()) {
            if (user.getLogin().equals(login)) {
                throw new IllegalStateException("User with login " + login + " already exists");
            }
        }
    }

    private void isUserNotExistById(int id) {
        if  (!users.containsKey(id)) {
            throw new IllegalStateException("User with id " + id + " does not exist");
        }
    }

    public Account addAccount(int id) {
        isUserNotExistById(id);
        return accountService.create(users.get(id), 0);
    }

    public void closeAccount(int id) {
        int userId = accountService.close(id);
        users.get(userId).removeAccount(id);
    }

}
