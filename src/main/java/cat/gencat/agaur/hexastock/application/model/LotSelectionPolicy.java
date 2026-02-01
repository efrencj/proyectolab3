package cat.gencat.agaur.hexastock.application.model;

import cat.gencat.agaur.hexastock.application.model.lotselection.FifoLotSelectionStrategy;
import cat.gencat.agaur.hexastock.application.model.lotselection.HifoLotSelectionStrategy;
import cat.gencat.agaur.hexastock.application.model.lotselection.LifoLotSelectionStrategy;
import cat.gencat.agaur.hexastock.application.model.lotselection.LotSelectionStrategy;

import java.util.Locale;

/**
 * LotSelectionPolicy defines how lots are selected when selling shares.
 *
 * <p>The policy is configured at portfolio creation time and remains immutable
 * throughout the portfolio lifecycle.</p>
 */
public enum LotSelectionPolicy {
    FIFO(new FifoLotSelectionStrategy()),
    LIFO(new LifoLotSelectionStrategy()),
    HIFO(new HifoLotSelectionStrategy());

    private final LotSelectionStrategy strategy;

    LotSelectionPolicy(LotSelectionStrategy strategy) {
        this.strategy = strategy;
    }

    public LotSelectionStrategy strategy() {
        return strategy;
    }

    public static LotSelectionPolicy from(String value) {
        if (value == null || value.isBlank()) {
            return FIFO;
        }
        return LotSelectionPolicy.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }
}
