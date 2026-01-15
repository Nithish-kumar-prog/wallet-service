package Java_backend_Task.wallet_service.Enumdto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class walletRequest {
    @NotNull
    private UUID walletId;

    public UUID getWalletId() {
        return walletId;
    }

    public void setWalletId(UUID walletId) {
        this.walletId = walletId;
    }

    public operations getOperationType() {
        return operationType;
    }

    public void setOperationType(operations operationType) {
        this.operationType = operationType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    @NotNull
    private operations operationType;

    @NotNull
    @Positive
    private BigDecimal amount;

}
