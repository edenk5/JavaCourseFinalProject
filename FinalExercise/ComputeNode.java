public class ComputeNode extends CloudResource {

    private int cpuCores;

    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);
        this.cpuCores = cpuCores;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Allocating " + gigabytes + " GB RAM for compute inference tasks.");
    }

    @Override
    public String generateHealthReport() {
        if (isActive) {
            return "ComputeNode [" + resourceId + "] — Status: Healthy | CPU Cores: " + cpuCores + " | Uptime: " + getUptime() + "h";
        }
        return "ComputeNode [" + resourceId + "] — Status: Unhealthy (node is offline)";
    }

    @Override
    public int getUptime() {
        return 24;
    }
}
