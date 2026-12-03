package com.metro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.metro.entity.UserWallet;

public interface UserWalletRepository extends JpaRepository<UserWallet, Integer> {

    Optional<UserWallet> findByUserId(Integer userId);
}