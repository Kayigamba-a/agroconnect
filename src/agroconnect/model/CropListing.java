package agroconnect.model;

public class CropListing {
    private int listingId;
    private int sellerId;
    private String categoryName;
    private String cropName;
    private int quantity;
    private String unitType;
    private int pricePerUnit;

    public CropListing() {}

    public CropListing(int listingId, int sellerId, String categoryName, String cropName,
                       int quantity, String unitType, int pricePerUnit) {
        this.listingId = listingId;
        this.sellerId = sellerId;
        this.categoryName = categoryName;
        this.cropName = cropName;
        this.quantity = quantity;
        this.unitType = unitType;
        this.pricePerUnit = pricePerUnit;
    }

    public int getListingId() { return listingId; }
    public void setListingId(int listingId) { this.listingId = listingId; }
    public int getSellerId() { return sellerId; }
    public void setSellerId(int sellerId) { this.sellerId = sellerId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getUnitType() { return unitType; }
    public void setUnitType(String unitType) { this.unitType = unitType; }
    public int getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(int pricePerUnit) { this.pricePerUnit = pricePerUnit; }
}
