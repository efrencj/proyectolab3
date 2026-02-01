package cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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

    @ManyToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.MERGE)
    @JoinColumn(name = "ticker_symbol", nullable = false)
    private TickerJpaEntity ticker;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "watchlist_id", nullable = false)
    private WatchlistJpaEntity watchlist;

    private BigDecimal thresholdPrice;

    protected WatchlistEntryJpaEntity() {}

    public WatchlistEntryJpaEntity(String id, TickerJpaEntity ticker, WatchlistJpaEntity watchlist, BigDecimal thresholdPrice) {
        this.id = id;
        this.ticker = ticker;
        this.watchlist = watchlist;
        this.thresholdPrice = thresholdPrice;
    }

    public String getId() {
        return id;
    }

    public TickerJpaEntity getTicker() {
        return ticker;
    }

    public WatchlistJpaEntity getWatchlist() {
        return watchlist;
    }

    public BigDecimal getThresholdPrice() {
        return thresholdPrice;
    }
}
