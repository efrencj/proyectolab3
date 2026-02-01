package cat.gencat.agaur.hexastock.application.model;

import java.math.BigDecimal;

/**
 * BuySignal represents a watchlist trigger when the current price meets the threshold.
 */
public record BuySignal(
    String ownerName,
    String watchlistName,
    Ticker ticker,
    BigDecimal thresholdPrice,
    BigDecimal currentPrice
) {}
