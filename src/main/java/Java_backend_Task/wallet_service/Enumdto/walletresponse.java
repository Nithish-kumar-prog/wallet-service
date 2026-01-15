package Java_backend_Task.wallet_service.Enumdto;

import java.math.BigDecimal;
import java.util.UUID;

public class walletresponse {
    private UUID walletId;
    private BigDecimal balance;

    public walletresponse(UUID walletId, BigDecimal balance) {
        this.walletId = walletId;
        this.balance = balance;
    }

}
