package agroconnect.model;

public class User {
    private int userId;
    private String fullName;
    private String phoneNumber;
    private String password;
    private String role;
    private String accountStatus;
    private String location;

    public User() {}

    public User(int userId, String fullName, String phoneNumber, String password,
                String role, String accountStatus, String location) {
        this.userId = userId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.role = role;
        this.accountStatus = accountStatus;
        this.location = location;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getAccountStatus() { return accountStatus; }
    public void setAccountStatus(String accountStatus) { this.accountStatus = accountStatus; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
