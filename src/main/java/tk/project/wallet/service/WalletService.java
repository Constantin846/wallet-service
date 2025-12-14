package tk.project.wallet.service;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tk.project.wallet.dto.WalletCreateDto;
import tk.project.wallet.dto.WalletInfoDto;
import tk.project.wallet.entity.WalletEntity;
import tk.project.wallet.exception.WalletNotFoundException;
import tk.project.wallet.mapper.WalletMapper;
import tk.project.wallet.repository.WalletRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class WalletService {

  private final WalletMapper walletMapper;
  private final WalletRepository walletRepository;

  public UUID create(WalletCreateDto walletCreateDto) {
    WalletEntity walletToSave = walletMapper.toEntity(walletCreateDto);
    WalletEntity savedWallet = walletRepository.save(walletToSave);

    log.debug("Создан счет: {}.", savedWallet);
    return savedWallet.getId();
  }

  public WalletInfoDto getById(UUID walletId) {
    WalletEntity foundWallet =
        walletRepository
            .findById(walletId)
            .orElseThrow(
                () ->
                    new WalletNotFoundException(
                        String.format("Счет с id %s не найден.", walletId)));

    log.debug("Найден счет: {}.", foundWallet);
    return walletMapper.toWalletInfoDto(foundWallet);
  }
}
