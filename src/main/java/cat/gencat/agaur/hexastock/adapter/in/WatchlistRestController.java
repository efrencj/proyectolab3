package cat.gencat.agaur.hexastock.adapter.in;

import cat.gencat.agaur.hexastock.adapter.in.webmodel.CreateWatchlistDTO;
import cat.gencat.agaur.hexastock.adapter.in.webmodel.WatchlistEntryDTO;
import cat.gencat.agaur.hexastock.adapter.in.webmodel.WatchlistResponseDTO;
import cat.gencat.agaur.hexastock.application.model.Ticker;
import cat.gencat.agaur.hexastock.application.model.Watchlist;
import cat.gencat.agaur.hexastock.application.model.WatchlistEntry;
import cat.gencat.agaur.hexastock.application.port.in.WatchlistManagementUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * WatchlistRestController exposes watchlist management operations as REST endpoints.
 */
@RestController
@RequestMapping("/api/watchlists")
public class WatchlistRestController {
    private final WatchlistManagementUseCase watchlistManagementUseCase;

    public WatchlistRestController(WatchlistManagementUseCase watchlistManagementUseCase) {
        this.watchlistManagementUseCase = watchlistManagementUseCase;
    }

    @PostMapping
    public ResponseEntity<WatchlistResponseDTO> createWatchlist(@RequestBody CreateWatchlistDTO request) {
        List<WatchlistEntryDTO> entryRequests = request.entries() == null ? List.of() : request.entries();
        List<WatchlistEntry> entries = entryRequests.stream()
            .map(entry -> new WatchlistEntry(Ticker.of(entry.ticker()), entry.thresholdPrice()))
            .toList();
        Watchlist watchlist = watchlistManagementUseCase.createWatchlist(request.ownerName(), request.name(), entries);
        return new ResponseEntity<>(WatchlistResponseDTO.from(watchlist), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<WatchlistResponseDTO>> getWatchlists() {
        List<WatchlistResponseDTO> watchlists = watchlistManagementUseCase.getAllWatchlists().stream()
            .map(WatchlistResponseDTO::from)
            .toList();
        return ResponseEntity.ok(watchlists);
    }
}
