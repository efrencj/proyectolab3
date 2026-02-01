package cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.repository;

import cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity.WatchlistJpaEntity;
import cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.mapper.WatchlistMapper;
import cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.springdatarepository.JpaWatchlistSpringDataRepository;
import cat.gencat.agaur.hexastock.application.model.Watchlist;
import cat.gencat.agaur.hexastock.application.port.out.WatchlistPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * JpaWatchlistRepository implements watchlist persistence using JPA.
 */
@Component
@Profile("jpa")
public class JpaWatchlistRepository implements WatchlistPort {
    private final JpaWatchlistSpringDataRepository jpaWatchlistSpringDataRepository;

    public JpaWatchlistRepository(JpaWatchlistSpringDataRepository jpaWatchlistSpringDataRepository) {
        this.jpaWatchlistSpringDataRepository = jpaWatchlistSpringDataRepository;
    }

    @Override
    public void createWatchlist(Watchlist watchlist) {
        WatchlistJpaEntity jpaEntity = WatchlistMapper.toJpaEntity(watchlist);
        jpaWatchlistSpringDataRepository.save(jpaEntity);
    }

    @Override
    public List<Watchlist> getAllWatchlists() {
        return jpaWatchlistSpringDataRepository.findAll().stream()
            .map(WatchlistMapper::toModelEntity)
            .toList();
    }
}
