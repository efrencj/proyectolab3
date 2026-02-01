package cat.gencat.agaur.hexastock.adapter.in.webmodel;

import java.util.List;

public record CreateWatchlistDTO(String ownerName, String name, List<WatchlistEntryDTO> entries) {}
