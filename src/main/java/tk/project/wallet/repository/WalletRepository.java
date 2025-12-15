package tk.project.wallet.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tk.project.wallet.entity.WalletEntity;

@Repository
public interface WalletRepository extends JpaRepository<WalletEntity, UUID> {

  @Query(
      value =
          """
          SELECT *
          FROM wallet w
          WHERE w.id = :walletId
          FOR UPDATE
          """,
      nativeQuery = true)
  Optional<WalletEntity> findByIdForUpdate(@Param("walletId") UUID walletId);
}
