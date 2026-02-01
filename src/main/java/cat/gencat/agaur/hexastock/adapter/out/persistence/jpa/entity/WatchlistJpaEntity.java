package cat.gencat.agaur.hexastock.adapter.out.persistence.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.CascadeType.ALL;

/**
 * WatchlistJpaEntity represents the watchlist aggregate in the database.
 */
@Entity
@Table(name = "watchlist")
public class WatchlistJpaEntity {
    @Id
    private String id;

    private String ownerName;

    private String name;

    @OneToMany(mappedBy = "watchlist", cascade = ALL, orphanRemoval = true)
    private Set<WatchlistEntryJpaEntity> entries = new HashSet<>();

    protected WatchlistJpaEntity() {}

    public WatchlistJpaEntity(String id, String ownerName, String name) {
        this.id = id;
        this.ownerName = ownerName;
        this.name = name;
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

    public Set<WatchlistEntryJpaEntity> getEntries() {
        return entries;
    }

    public void setEntries(Set<WatchlistEntryJpaEntity> entries) {
        this.entries = entries;
    }
}
