import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        DatacenterConfig.printSop();

        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("DB-01", 2048);

        List<CloudResource> infrastructure = new ArrayList<>();
        infrastructure.add(node1);
        infrastructure.add(node2);

        System.out.println("--- Phase 1: Power Toggle ---");
        for (CloudResource resource : infrastructure) {
            resource.togglePower();
        }
        System.out.println();

        System.out.println("--- Phase 2: Memory Allocation ---");
        for (CloudResource resource : infrastructure) {
            resource.allocateMemory(32);
        }
        System.out.println();

        System.out.println("--- Phase 3: Health Reports ---");
        for (CloudResource resource : infrastructure) {
            System.out.println(resource.generateHealthReport());
        }
        System.out.println();

        System.out.println("--- Bonus: Uptime via Monitorable Interface ---");
        List<Monitorable> monitorables = new ArrayList<>(infrastructure);
        for (Monitorable m : monitorables) {
            System.out.println("Uptime: " + m.getUptime() + " hours");
        }
    }
}
