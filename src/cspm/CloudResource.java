package cspm;

import java.util.Random;

public class CloudResource {
    private String id;
    private String name;
    private String type; 
    private String region;
    private String complianceStatus; 
    
    // Thuoc tinh bao mat (Security Properties)
    private boolean isEncrypted;       // Lien quan Chapter 3 (Encryption)
    private boolean isMfaEnabled;      // Lien quan Chapter 5 (Authentication)
    private boolean isPubliclyExposed; // Lien quan Chapter 1 (Access Control)

    public CloudResource(String id, String name, String type, String region) {
        this.id = id; 
        this.name = name; 
        this.type = type; 
        this.region = region;
        this.complianceStatus = "Unknown";
        
        // Gia lap du lieu (Mocking)
        Random rand = new Random();
        this.isEncrypted = rand.nextBoolean(); 
        this.isMfaEnabled = rand.nextBoolean();
        this.isPubliclyExposed = rand.nextDouble() < 0.3; 
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getRegion() { return region; }
    public String getComplianceStatus() { return complianceStatus; }
    public void setComplianceStatus(String status) { this.complianceStatus = status; }
    
    public boolean isEncrypted() { return isEncrypted; }
    public void setEncrypted(boolean encrypted) { isEncrypted = encrypted; }
    
    public boolean isMfaEnabled() { return isMfaEnabled; }
    public void setMfaEnabled(boolean mfaEnabled) { isMfaEnabled = mfaEnabled; }
    
    public boolean isPubliclyExposed() { return isPubliclyExposed; }
    public void setPubliclyExposed(boolean publiclyExposed) { isPubliclyExposed = publiclyExposed; }
}