package cspm;

public class ComplianceScanner {
    
    // Ham Quet (Scan Logic)
    public static String scanAsset(CloudResource asset) {
        // Rule 1: Kiem tra Ma hoa (Confidentiality - Chapter 3)
        if (asset.getType().equals("S3 Bucket")) {
            if (!asset.isEncrypted()) {
                return "FAIL: Du lieu chua ma hoa (NIST SC-28)";
            }
            if (asset.isPubliclyExposed()) {
                return "CRITICAL: Bucket dang Public (OWASP)";
            }
        }
        
        // Rule 2: Kiem tra Xac thuc (Authentication - Chapter 5)
        if (asset.getType().equals("IAM User")) {
            if (!asset.isMfaEnabled()) {
                return "HIGH: Tai khoan chua bat MFA (CIS 1.2)";
            }
        }
        
        // Rule 3: Kiem tra Mang
        if (asset.getType().equals("EC2 Instance")) {
            if (asset.isPubliclyExposed()) {
                return "MEDIUM: Server lo IP Public truc tiep";
            }
        }

        return "PASS: An toan";
    }

    // Ham Tu dong sua loi (Auto-Remediation)
    public static String remediateAsset(CloudResource asset) {
        String log = "";
        
        if (asset.getType().equals("S3 Bucket") && !asset.isEncrypted()) {
            asset.setEncrypted(true);
            log = " -> Da bat ma hoa AES-256";
        }
        
        if (asset.getType().equals("IAM User") && !asset.isMfaEnabled()) {
            asset.setMfaEnabled(true);
            log = " -> Da kich hoat MFA";
        }
        
        if (asset.isPubliclyExposed()) {
            asset.setPubliclyExposed(false);
            log += " -> Da dong Public Access";
        }
        
        if (log.isEmpty()) return "Khong can sua.";
        
        asset.setComplianceStatus("SECURE (Auto-Fixed)");
        return "FIXED: " + log;
    }
}

