package cat.gencat.agaur.hexastock.adapter.in;

import cat.gencat.agaur.hexastock.application.model.BuySignal;
import cat.gencat.agaur.hexastock.application.port.in.WatchlistMonitoringUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * MarketSentinelScheduler triggers watchlist evaluation on a schedule.
 */
@Component
public class MarketSentinelScheduler {
    private static final Logger LOGGER = LoggerFactory.getLogger(MarketSentinelScheduler.class);

    private final WatchlistMonitoringUseCase watchlistMonitoringUseCase;

    public MarketSentinelScheduler(WatchlistMonitoringUseCase watchlistMonitoringUseCase) {
        this.watchlistMonitoringUseCase = watchlistMonitoringUseCase;
    }

    @Scheduled(fixedDelayString = "${watchlist.monitor.interval-ms:60000}")
    public void scanWatchlists() {
        List<BuySignal> signals = watchlistMonitoringUseCase.evaluateWatchlists();
        for (BuySignal signal : signals) {
            LOGGER.info(
                "[BUY SIGNAL] User: {} | List: {} | Ticker: {} | Target price: {} | Current price: {}",
                signal.ownerName(),
                signal.watchlistName(),
                signal.ticker().value(),
                signal.thresholdPrice(),
                signal.currentPrice()
            );
        }
    }
}
