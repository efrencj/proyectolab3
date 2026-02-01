package cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * TickerJpaEntity represents a unique stock ticker in the database.
 */
@Entity
@Table(name = "ticker")
public class TickerJpaEntity {
    @Id
    private String symbol;

    protected TickerJpaEntity() {}

    public TickerJpaEntity(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}
