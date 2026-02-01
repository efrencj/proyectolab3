package cat.gencat.agaur.hexastock.application.model.lotselection;

import cat.gencat.agaur.hexastock.application.model.Lot;

import java.util.List;

/**
 * FIFO (First-In-First-Out) lot selection strategy.
 */
public class FifoLotSelectionStrategy implements LotSelectionStrategy {
    @Override
    public List<Lot> orderLots(List<Lot> lots) {
        return List.copyOf(lots);
    }
}
