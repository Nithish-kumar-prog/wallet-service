package Java_backend_Task.wallet_service.Service;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Java_backend_Task.wallet_service.Entity.wallet;
import Java_backend_Task.wallet_service.Enumdto.operations;
import Java_backend_Task.wallet_service.Enumdto.walletRequest;
import Java_backend_Task.wallet_service.Enumdto.walletresponse;
import Java_backend_Task.wallet_service.Repo.walletRepo;

@Service
public class WalletService {

    private final walletRepo walletRepo;

    public WalletService(walletRepo walletRepo) {
        this.walletRepo = walletRepo;
    }

    @Transactional
    public walletresponse processOperation(walletRequest request) {
        wallet wallet = walletRepo.findById(request.getWalletId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        if (request.getOperationType() == operations.DEPOSIT) {
            wallet.setBalance(wallet.getBalance().add(request.getAmount()));
        } else if (request.getOperationType() == operations.WITHDRAW) {
            if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
                throw new RuntimeException("Insufficient funds");
            }
            wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));
        }

        wallet savedWallet = walletRepo.save(wallet);
        return new walletresponse(savedWallet.getId(), savedWallet.getBalance());
    }

    @Transactional
    public walletresponse createWallet(BigDecimal initialBalance) {
        wallet wallet = new wallet();
        wallet.setId(UUID.randomUUID());
        wallet.setBalance(initialBalance);
        walletRepo.save(wallet);
        return new walletresponse(wallet.getId(), wallet.getBalance());
    }
}
