package agroconnect.model;

public class GovSupplyRequest {
    private int requestId;
    private int farmerId;
    private String supplyType;
    private String details;
    private int quantityNeeded;
    private String requestStatus;

    public GovSupplyRequest() {}

    public GovSupplyRequest(int requestId, int farmerId, String supplyType, String details,
                            int quantityNeeded, String requestStatus) {
        this.requestId = requestId;
        this.farmerId = farmerId;
        this.supplyType = supplyType;
        this.details = details;
        this.quantityNeeded = quantityNeeded;
        this.requestStatus = requestStatus;
    }

    public int getRequestId() { return requestId; }
    public void setRequestId(int requestId) { this.requestId = requestId; }
    public int getFarmerId() { return farmerId; }
    public void setFarmerId(int farmerId) { this.farmerId = farmerId; }
    public String getSupplyType() { return supplyType; }
    public void setSupplyType(String supplyType) { this.supplyType = supplyType; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public int getQuantityNeeded() { return quantityNeeded; }
    public void setQuantityNeeded(int quantityNeeded) { this.quantityNeeded = quantityNeeded; }
    public String getRequestStatus() { return requestStatus; }
    public void setRequestStatus(String requestStatus) { this.requestStatus = requestStatus; }
}
