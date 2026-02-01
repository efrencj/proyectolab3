package cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.springdatarepository;

import cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity.WatchlistJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JpaWatchlistSpringDataRepository provides Spring Data JPA operations for Watchlist entities.
 */
@Repository
public interface JpaWatchlistSpringDataRepository extends JpaRepository<WatchlistJpaEntity, String> {
}
