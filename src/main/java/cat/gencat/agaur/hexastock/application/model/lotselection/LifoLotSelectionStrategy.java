package cat.gencat.agaur.hexastock.application.model.lotselection;

import cat.gencat.agaur.hexastock.application.model.Lot;

import java.util.Comparator;
import java.util.List;

/**
 * LIFO (Last-In-First-Out) lot selection strategy.
 */
public class LifoLotSelectionStrategy implements LotSelectionStrategy {
    @Override
    public List<Lot> orderLots(List<Lot> lots) {
        return lots.stream()
            .sorted(Comparator.comparing(Lot::getPurchasedAt).reversed())
            .toList();
    }
}
