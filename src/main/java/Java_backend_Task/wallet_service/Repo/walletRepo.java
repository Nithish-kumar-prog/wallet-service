package Java_backend_Task.wallet_service.Repo;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import Java_backend_Task.wallet_service.Entity.wallet;

public interface walletRepo extends JpaRepository<wallet, UUID> {

}