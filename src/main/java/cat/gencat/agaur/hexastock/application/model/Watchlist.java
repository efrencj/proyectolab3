package cat.gencat.agaur.hexastock.application.model;

import cat.gencat.agaur.hexastock.application.model.exception.EntityExistsException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Watchlist aggregate root for tracking tickers and threshold prices.
 */
public class Watchlist {
    private String id;
    private String ownerName;
    private String name;
    private final List<WatchlistEntry> entries = new ArrayList<>();

    protected Watchlist() {}

    public Watchlist(String id, String ownerName, String name) {
        this.id = id;
        this.ownerName = ownerName;
        this.name = name;
    }

    public static Watchlist create(String ownerName, String name, List<WatchlistEntry> entries) {
        Watchlist watchlist = new Watchlist(UUID.randomUUID().toString(), ownerName, name);
        if (entries != null) {
            entries.forEach(watchlist::addEntry);
        }
        return watchlist;
    }

    public void addEntry(WatchlistEntry entry) {
        boolean exists = entries.stream().anyMatch(existing -> existing.getTicker().equals(entry.getTicker()));
        if (exists) {
            throw new EntityExistsException("Ticker already exists in watchlist: " + entry.getTicker().value());
        }
        entries.add(entry);
    }

    public String getId() {
        return id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getName() {
        return name;
    }

    public List<WatchlistEntry> getEntries() {
        return List.copyOf(entries);
    }
}
