package com.example.account;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AccountProperties {

    private final int defaultAmount;
    private final double transferCommission;

    public AccountProperties(@Value("${account.default-amount}") int defaultAmount
            , @Value("${account.transfer-commission}") double transferCommission) {

        if (defaultAmount < 0 || transferCommission < 0 || transferCommission >= 1) {
            throw  new IllegalArgumentException("defaultAmount must be must be >= 0 and transferCommission must be between 0 and 1");
        }

        this.defaultAmount = defaultAmount;
        this.transferCommission = transferCommission;
    }

    public int getDefaultAmount() {
        return defaultAmount;
    }

    public double getTransferCommission() {
        return transferCommission;
    }
}
