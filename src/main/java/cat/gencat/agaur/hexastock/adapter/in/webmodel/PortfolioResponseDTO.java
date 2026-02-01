package cat.gencat.agaur.hexastock.adapter.in.webmodel;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import cat.gencat.agaur.hexastock.application.model.Portfolio;

public record PortfolioResponseDTO(
    String id,
    String ownerName,
    BigDecimal balance,
    LocalDateTime createdAt,
    String lotSelectionPolicy
) {
    public static PortfolioResponseDTO from(Portfolio p) {
        return new PortfolioResponseDTO(
            p.getId(),
            p.getOwnerName(),
            p.getBalance(),
            p.getCreatedAt(),
            p.getLotSelectionPolicy().name()
        );
    }
}
