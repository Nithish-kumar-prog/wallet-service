package Java_backend_Task.wallet_service.Controller;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Java_backend_Task.wallet_service.Enumdto.walletRequest;
import Java_backend_Task.wallet_service.Enumdto.walletresponse;
import Java_backend_Task.wallet_service.Service.WalletService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    public ResponseEntity<walletresponse> operation(@Valid @RequestBody walletRequest request) {
        walletresponse response = walletService.processOperation(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/wallets/{walletId}")
    public ResponseEntity<walletresponse> createWallet(@PathVariable UUID walletId,
            @RequestParam BigDecimal initialBalance) {
        walletresponse response = walletService.createWallet(initialBalance);
        return ResponseEntity.ok(response);
    }
}
