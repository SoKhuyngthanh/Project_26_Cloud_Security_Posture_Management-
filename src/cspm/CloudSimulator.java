package cspm;

import java.util.ArrayList;
import java.util.List;

public class CloudSimulator {
    // Tao du lieu gia lap
    public static List<CloudResource> loadEnvironment() {
        List<CloudResource> list = new ArrayList<>();
        
        // 1. Gia lap S3 Buckets
        for(int i=1; i<=8; i++) {
            list.add(new CloudResource("s3-log-" + i, "Finance-Data-" + i, "S3 Bucket", "us-east-1"));
        }
        
        // 2. Gia lap IAM Users
        for(int i=1; i<=5; i++) {
            list.add(new CloudResource("usr-" + i, "Admin-User-" + i, "IAM User", "global"));
        }
        
        // 3. Gia lap EC2 Instances
        for(int i=1; i<=5; i++) {
            list.add(new CloudResource("vm-" + i, "App-Server-" + i, "EC2 Instance", "ap-southeast-1"));
        }
        
        return list;
    }
}