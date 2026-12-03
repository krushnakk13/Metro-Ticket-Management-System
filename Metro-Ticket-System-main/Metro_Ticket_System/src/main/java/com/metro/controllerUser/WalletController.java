package com.metro.controllerUser;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.metro.service.WalletService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user/wallet")
@RequiredArgsConstructor
public class WalletController {

	private final WalletService walletService;

	@PostMapping("/add/{userId}/{amount}")
	public ResponseEntity<String> addMoney(@PathVariable Integer userId, @PathVariable int amount) {

		walletService.addMoney(userId, amount);
		return ResponseEntity.ok("Money Added Successfully");
	}

	@GetMapping("/balance/{userId}")
	public ResponseEntity<Integer> getBalance(@PathVariable Integer userId) {

		return ResponseEntity.ok(walletService.getBalance(userId));
	}
}