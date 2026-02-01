package cat.gencat.agaur.hexastock.application.model.lotselection;

import cat.gencat.agaur.hexastock.application.model.Lot;

import java.util.Comparator;
import java.util.List;

/**
 * HIFO (Highest-In-First-Out) lot selection strategy.
 */
public class HifoLotSelectionStrategy implements LotSelectionStrategy {
    @Override
    public List<Lot> orderLots(List<Lot> lots) {
        return lots.stream()
            .sorted(Comparator.comparing(Lot::getUnitPrice).reversed()
                .thenComparing(Lot::getPurchasedAt))
            .toList();
    }
}
