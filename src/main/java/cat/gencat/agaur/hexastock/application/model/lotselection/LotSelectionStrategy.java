package cat.gencat.agaur.hexastock.application.model.lotselection;

import cat.gencat.agaur.hexastock.application.model.Lot;

import java.util.List;

/**
 * LotSelectionStrategy defines the ordering of lots when selling shares.
 */
public interface LotSelectionStrategy {
    List<Lot> orderLots(List<Lot> lots);
}
