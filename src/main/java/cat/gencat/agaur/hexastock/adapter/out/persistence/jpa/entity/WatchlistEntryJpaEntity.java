package cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * WatchlistEntryJpaEntity represents a watchlist entry in the database.
 */
@Entity
@Table(name = "watchlist_entry")
public class WatchlistEntryJpaEntity {
    @Id
    private String id;

    private String ticker;

    private BigDecimal thresholdPrice;

    protected WatchlistEntryJpaEntity() {}

    public WatchlistEntryJpaEntity(String id, String ticker, BigDecimal thresholdPrice) {
        this.id = id;
        this.ticker = ticker;
        this.thresholdPrice = thresholdPrice;
    }

    public String getId() {
        return id;
    }

    public String getTicker() {
        return ticker;
    }

    public BigDecimal getThresholdPrice() {
        return thresholdPrice;
    }
}
