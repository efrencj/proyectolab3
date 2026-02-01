package cat.gencat.agaur.hexastock.application.model;

import cat.gencat.agaur.hexastock.application.model.exception.InvalidAmountException;

import java.math.BigDecimal;

/**
 * WatchlistEntry represents a ticker and its target threshold price.
 */
public class WatchlistEntry {
    private final Ticker ticker;
    private final BigDecimal thresholdPrice;

    public WatchlistEntry(Ticker ticker, BigDecimal thresholdPrice) {
        if (thresholdPrice == null || thresholdPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Threshold price must be positive");
        }
        this.ticker = ticker;
        this.thresholdPrice = thresholdPrice;
    }

    public Ticker getTicker() {
        return ticker;
    }

    public BigDecimal getThresholdPrice() {
        return thresholdPrice;
    }
}
