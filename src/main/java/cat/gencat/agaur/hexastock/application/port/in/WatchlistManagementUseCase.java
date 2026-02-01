package cat.gencat.agaur.hexastock.application.port.in;

import cat.gencat.agaur.hexastock.application.model.Watchlist;
import cat.gencat.agaur.hexastock.application.model.WatchlistEntry;

import java.util.List;

/**
 * WatchlistManagementUseCase defines watchlist management operations.
 */
public interface WatchlistManagementUseCase {
    Watchlist createWatchlist(String ownerName, String name, List<WatchlistEntry> entries);

    List<Watchlist> getAllWatchlists();
}
