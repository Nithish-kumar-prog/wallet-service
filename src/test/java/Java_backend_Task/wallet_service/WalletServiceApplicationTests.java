package Java_backend_Task.wallet_service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import Java_backend_Task.wallet_service.Entity.wallet;
import Java_backend_Task.wallet_service.Repo.walletRepo;

@SpringBootTest
class WalletServiceApplicationTests {

	@Autowired
	private walletRepo walletRepo;

	@Test

	void shouldSaveAndFetchWallet() {
		UUID walletId = UUID.randomUUID();

		wallet wallet = new wallet();
		wallet.setId(walletId);
		wallet.setBalance(BigDecimal.valueOf(1000));

		walletRepo.save(wallet);

		wallet saved = walletRepo.findById(walletId).orElseThrow();

		assertEquals(BigDecimal.valueOf(1000), saved.getBalance());
	}
}
