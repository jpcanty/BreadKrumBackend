package com.bkb.restservice.repositories;

import com.bkb.restservice.ApplicationConfiguration;
import com.bkb.restservice.models.Asset;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component(ApplicationConfiguration.SQLITE_ASSET_RESPOSITORY)
public interface SQLiteWatchlistRepository extends AssetRepository, JpaRepository<Asset, String> {
    @Override
    @Modifying
    @Transactional
    @Query("INSERT INTO Asset (id, name, watchlistId) VALUES(:id, :name , :watchlistId)")
    public void insertAsset(@Param("id") String id, @Param("name") String name,
            @Param("watchlistId") String watchlistId);

    @Override
    @Query("SELECT b FROM Asset b")
    public List<Asset> getAllAssets);

}
