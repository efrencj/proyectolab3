package cat.gencat.agaur.hexastock.adapter.in.webmodel;

import cat.gencat.agaur.hexastock.application.model.Watchlist;

import java.util.List;

public record WatchlistResponseDTO(
    String id,
    String ownerName,
    String name,
    List<WatchlistEntryDTO> entries
) {
    public static WatchlistResponseDTO from(Watchlist watchlist) {
        return new WatchlistResponseDTO(
            watchlist.getId(),
            watchlist.getOwnerName(),
            watchlist.getName(),
            watchlist.getEntries().stream()
                .map(entry -> new WatchlistEntryDTO(entry.getTicker().value(), entry.getThresholdPrice()))
                .toList()
        );
    }
}
