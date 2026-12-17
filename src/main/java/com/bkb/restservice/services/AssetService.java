
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AssetService {
    @Autowired
    private WatchlistService watchlistService;
    @Autowired
    @Qualifier(ApplicationConfiguration.SQLITE_ASSET_RESPOSITORY)
    private AssetRepository assetRepository;


    public CompletionStage<Void> hydrateWatchlist(String watchlistName) {
        watchlistService.
    }



    public CompletionStage<Void> postAsset(AssetRecord asset) {
        return CompletableFuture.runAsync(() -> {
            assetRepository.insertAsset(asset.id(), asset.name(), asset.watchlistId());
        });
    }
}
