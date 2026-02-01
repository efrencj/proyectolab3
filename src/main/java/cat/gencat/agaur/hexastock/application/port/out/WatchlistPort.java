package cat.gencat.agaur.hexastock.application.port.out;

import cat.gencat.agaur.hexastock.application.model.Watchlist;

import java.util.List;

/**
 * WatchlistPort defines persistence operations for watchlists.
 */
public interface WatchlistPort {
    void createWatchlist(Watchlist watchlist);

    List<Watchlist> getAllWatchlists();
}
