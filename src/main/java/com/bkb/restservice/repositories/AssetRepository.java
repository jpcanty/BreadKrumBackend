public interface AssetRepository {

    public void insertAsset(String id, String name, String watchlistId);

    public List<Asset> getAllAssets();
}