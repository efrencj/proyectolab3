package cat.gencat.agaur.hexastock.application.service;

import cat.gencat.agaur.hexastock.application.model.BuySignal;
import cat.gencat.agaur.hexastock.application.model.StockPrice;
import cat.gencat.agaur.hexastock.application.model.Ticker;
import cat.gencat.agaur.hexastock.application.model.Watchlist;
import cat.gencat.agaur.hexastock.application.model.WatchlistEntry;
import cat.gencat.agaur.hexastock.application.port.in.WatchlistMonitoringUseCase;
import cat.gencat.agaur.hexastock.application.port.out.StockPriceProviderPort;
import cat.gencat.agaur.hexastock.application.port.out.WatchlistPort;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * WatchlistMonitoringService evaluates watchlists against current market data.
 */
public class WatchlistMonitoringService implements WatchlistMonitoringUseCase {
    private final WatchlistPort watchlistPort;
    private final StockPriceProviderPort stockPriceProviderPort;

    public WatchlistMonitoringService(WatchlistPort watchlistPort, StockPriceProviderPort stockPriceProviderPort) {
        this.watchlistPort = watchlistPort;
        this.stockPriceProviderPort = stockPriceProviderPort;
    }

    @Override
    public List<BuySignal> evaluateWatchlists() {
        List<Watchlist> watchlists = watchlistPort.getAllWatchlists();
        Map<Ticker, StockPrice> prices = new HashMap<>();
        List<BuySignal> signals = new ArrayList<>();

        for (Watchlist watchlist : watchlists) {
            for (WatchlistEntry entry : watchlist.getEntries()) {
                StockPrice stockPrice = prices.computeIfAbsent(entry.getTicker(), stockPriceProviderPort::fetchStockPrice);
                BigDecimal currentPrice = BigDecimal.valueOf(stockPrice.price());
                if (currentPrice.compareTo(entry.getThresholdPrice()) <= 0) {
                    signals.add(new BuySignal(
                        watchlist.getOwnerName(),
                        watchlist.getName(),
                        entry.getTicker(),
                        entry.getThresholdPrice(),
                        currentPrice
                    ));
                }
            }
        }

        return signals;
    }
}
