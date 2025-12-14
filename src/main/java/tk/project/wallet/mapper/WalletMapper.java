package tk.project.wallet.mapper;

import org.mapstruct.Mapper;
import tk.project.wallet.dto.WalletCreateDto;
import tk.project.wallet.dto.WalletInfoDto;
import tk.project.wallet.entity.WalletEntity;

@Mapper(componentModel = "spring")
public interface WalletMapper {

  WalletEntity toEntity(WalletCreateDto wallet);

  WalletInfoDto toWalletInfoDto(WalletEntity wallet);
}
