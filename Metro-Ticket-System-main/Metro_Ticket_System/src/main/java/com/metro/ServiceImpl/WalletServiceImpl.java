package com.metro.ServiceImpl;

import org.springframework.stereotype.Service;

import com.metro.entity.User;
import com.metro.entity.UserWallet;
import com.metro.repository.UserRepository;
import com.metro.repository.UserWalletRepository;
import com.metro.service.WalletService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final UserWalletRepository walletRepository;
    private final UserRepository userRepository;

    @Override
    public void addMoney(Integer userId, int amount) {

        UserWallet wallet = walletRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId).orElseThrow();
                    return walletRepository.save(new UserWallet(null, 0, user));
                });

        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);
    }

    @Override
    public int getBalance(Integer userId) {

        UserWallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow();

        return wallet.getBalance();
    }
}