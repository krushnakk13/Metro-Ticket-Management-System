package com.metro.service;

public interface WalletService {

    void addMoney(Integer userId, int amount);

    int getBalance(Integer userId);
}