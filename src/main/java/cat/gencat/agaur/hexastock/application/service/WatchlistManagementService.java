package cat.gencat.agaur.hexastock.application.service;

import cat.gencat.agaur.hexastock.application.model.Watchlist;
import cat.gencat.agaur.hexastock.application.model.WatchlistEntry;
import cat.gencat.agaur.hexastock.application.port.in.WatchlistManagementUseCase;
import cat.gencat.agaur.hexastock.application.port.out.WatchlistPort;
import jakarta.transaction.Transactional;

import java.util.List;

/**
 * WatchlistManagementService implements watchlist management use cases.
 */
@Transactional
public class WatchlistManagementService implements WatchlistManagementUseCase {
    private final WatchlistPort watchlistPort;

    public WatchlistManagementService(WatchlistPort watchlistPort) {
        this.watchlistPort = watchlistPort;
    }

    @Override
    public Watchlist createWatchlist(String ownerName, String name, List<WatchlistEntry> entries) {
        Watchlist watchlist = Watchlist.create(ownerName, name, entries);
        watchlistPort.createWatchlist(watchlist);
        return watchlist;
    }

    @Override
    public List<Watchlist> getAllWatchlists() {
        return watchlistPort.getAllWatchlists();
    }
}
