public class DatacenterConfig {

    public static final String DEFAULT_REGION = "us-east-1";

    public static void printSop() {
        System.out.println("=============================================================");
        System.out.println("  DATACENTER STANDARD OPERATING PROCEDURES");
        System.out.println("  Region: " + DEFAULT_REGION);
        System.out.println("=============================================================");
        System.out.println("  SOP-1: All nodes MUST be toggled ON before memory allocation.");
        System.out.println("  SOP-2: Health reports MUST be generated after every power cycle.");
        System.out.println("  SOP-3: Minimum uptime threshold for production nodes is 12 hours.");
        System.out.println("=============================================================");
        System.out.println();
    }
}
