package cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.mapper;

import cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity.WatchlistEntryJpaEntity;
import cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity.WatchlistJpaEntity;
import cat.gencat.agaur.hexastock.application.model.Ticker;
import cat.gencat.agaur.hexastock.application.model.Watchlist;
import cat.gencat.agaur.hexastock.application.model.WatchlistEntry;

import java.util.UUID;
import java.util.stream.Collectors;

/**
 * WatchlistMapper handles conversion between Watchlist domain objects and JPA entities.
 */
public class WatchlistMapper {
    public static Watchlist toModelEntity(WatchlistJpaEntity jpaEntity) {
        Watchlist watchlist = new Watchlist(jpaEntity.getId(), jpaEntity.getOwnerName(), jpaEntity.getName());
        for (WatchlistEntryJpaEntity entry : jpaEntity.getEntries()) {
            watchlist.addEntry(new WatchlistEntry(Ticker.of(entry.getTicker()), entry.getThresholdPrice()));
        }
        return watchlist;
    }

    public static WatchlistJpaEntity toJpaEntity(Watchlist watchlist) {
        WatchlistJpaEntity jpaEntity = new WatchlistJpaEntity(watchlist.getId(), watchlist.getOwnerName(), watchlist.getName());
        jpaEntity.setEntries(
            watchlist.getEntries().stream()
                .map(entry -> new WatchlistEntryJpaEntity(UUID.randomUUID().toString(), entry.getTicker().value(), entry.getThresholdPrice()))
                .collect(Collectors.toSet())
        );
        return jpaEntity;
    }
}
