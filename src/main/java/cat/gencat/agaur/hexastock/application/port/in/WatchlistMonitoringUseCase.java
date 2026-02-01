package cat.gencat.agaur.hexastock.application.port.in;

import cat.gencat.agaur.hexastock.application.model.BuySignal;

import java.util.List;

/**
 * WatchlistMonitoringUseCase defines the market monitoring operation.
 */
public interface WatchlistMonitoringUseCase {
    List<BuySignal> evaluateWatchlists();
}
