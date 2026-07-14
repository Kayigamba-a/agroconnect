package agroconnect.model;

public class AgriJob {
    private int jobId;
    private int posterId;
    private String serviceType;
    private String description;
    private int budget;
    private String status;

    public AgriJob() {}

    public AgriJob(int jobId, int posterId, String serviceType, String description, int budget, String status) {
        this.jobId = jobId;
        this.posterId = posterId;
        this.serviceType = serviceType;
        this.description = description;
        this.budget = budget;
        this.status = status;
    }

    public int getJobId() { return jobId; }
    public void setJobId(int jobId) { this.jobId = jobId; }
    public int getPosterId() { return posterId; }
    public void setPosterId(int posterId) { this.posterId = posterId; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getBudget() { return budget; }
    public void setBudget(int budget) { this.budget = budget; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
