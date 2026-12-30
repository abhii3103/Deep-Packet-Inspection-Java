import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/*
 * Deep Packet Inspection System - Java Mini Project
 * This project uses sample packet data to demonstrate DPI concepts.
 * It does not capture or block real network traffic.
 */
public class Main {

    static class Packet {
        int id;
        String sourceIp;
        String destinationIp;
        String protocol;
        int sourcePort;
        int destinationPort;
        int size;
        String payload;

        Packet(int id, String sourceIp, String destinationIp, String protocol,
               int sourcePort, int destinationPort, int size, String payload) {
            this.id = id;
            this.sourceIp = sourceIp;
            this.destinationIp = destinationIp;
            this.protocol = protocol;
            this.sourcePort = sourcePort;
            this.destinationPort = destinationPort;
            this.size = size;
            this.payload = payload;
        }
    }

    static List<Packet> packets = new ArrayList<Packet>();
    static List<String> alerts = new ArrayList<String>();

    public static void main(String[] args) {
        loadSamplePackets();

        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("==============================================");
        System.out.println("       DEEP PACKET INSPECTION SYSTEM");
        System.out.println("                 Java Project");
        System.out.println("==============================================");

        do {
            System.out.println("\n--------------- MAIN MENU ----------------");
            System.out.println("1. View sample network packets");
            System.out.println("2. Inspect network traffic");
            System.out.println("3. View security alerts");
            System.out.println("4. Export packet report to CSV");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a number from 1 to 5: ");
                scanner.next();
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    showPackets();
                    break;
                case 2:
                    inspectTraffic();
                    break;
                case 3:
                    showAlerts();
                    break;
                case 4:
                    exportReport();
                    break;
                case 5:
                    System.out.println("Thank you for using the DPI System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static void loadSamplePackets() {
        packets.add(new Packet(1, "192.168.1.10", "142.250.183.14",
                "TCP", 51520, 443, 850, "TLS encrypted application data"));
        packets.add(new Packet(2, "192.168.1.10", "8.8.8.8",
                "UDP", 53001, 53, 90, "DNS query: example.com"));
        packets.add(new Packet(3, "192.168.1.15", "192.168.1.20",
                "TCP", 50010, 80, 420, "GET /home HTTP/1.1"));
        packets.add(new Packet(4, "192.168.1.25", "192.168.1.30",
                "TCP", 50100, 8080, 1200, "POST username=admin password=12345"));
        packets.add(new Packet(5, "192.168.1.25", "192.168.1.30",
                "TCP", 50101, 22, 300, "SSH connection attempt"));
        packets.add(new Packet(6, "192.168.1.25", "192.168.1.30",
                "TCP", 50102, 23, 280, "Telnet connection attempt"));
        packets.add(new Packet(7, "192.168.1.40", "203.0.113.8",
                "UDP", 54000, 9999, 720, "Unknown UDP application data"));
        packets.add(new Packet(8, "192.168.1.50", "8.8.4.4",
                "UDP", 53002, 53, 110, "DNS query: suspicious-example.test"));
        packets.add(new Packet(9, "192.168.1.10", "198.51.100.9",
                "TCP", 51530, 443, 1600, "TLS encrypted application data"));
    }

    private static void showPackets() {
        System.out.println("\nSAMPLE PACKET DETAILS");
        System.out.printf("%-5s %-16s %-16s %-7s %-8s %-8s %-7s%n",
                "ID", "SOURCE IP", "DESTINATION IP", "PROTO", "SRC PORT", "DST PORT", "SIZE");
        System.out.println("--------------------------------------------------------------------------");

        for (Packet packet : packets) {
            System.out.printf("%-5d %-16s %-16s %-7s %-8d %-8d %-7d%n",
                    packet.id, packet.sourceIp, packet.destinationIp,
                    packet.protocol, packet.sourcePort,
                    packet.destinationPort, packet.size);
        }
        System.out.println("\nTotal packets available: " + packets.size());
    }

    private static void inspectTraffic() {
        alerts.clear();

        int tcpCount = 0;
        int udpCount = 0;
        int totalBytes = 0;

        System.out.println("\nINSPECTING PACKETS...");
        System.out.println("--------------------------------------------------");

        for (Packet packet : packets) {
            totalBytes += packet.size;

            if ("TCP".equalsIgnoreCase(packet.protocol)) {
                tcpCount++;
            } else if ("UDP".equalsIgnoreCase(packet.protocol)) {
                udpCount++;
            }

            System.out.println("Packet " + packet.id + ": "
                    + packet.protocol + " | "
                    + packet.sourceIp + " -> " + packet.destinationIp
                    + " | Destination port: " + packet.destinationPort);

            checkPacket(packet);
        }

        checkForPortScanning();

        System.out.println("\n--------------- ANALYSIS SUMMARY ---------------");
        System.out.println("Total packets inspected : " + packets.size());
        System.out.println("TCP packets             : " + tcpCount);
        System.out.println("UDP packets             : " + udpCount);
        System.out.println("Total data size         : " + totalBytes + " bytes");
        System.out.println("Security alerts found   : " + alerts.size());

        if (alerts.isEmpty()) {
            System.out.println("Result: No suspicious activity found in sample data.");
        } else {
            System.out.println("Result: Suspicious activity needs attention.");
        }
    }

    private static void checkPacket(Packet packet) {
        String payload = packet.payload.toLowerCase();

        // Check for text that may indicate credentials in unencrypted HTTP data.
        if (payload.contains("password=") || payload.contains("username=")) {
            addAlert("Possible exposed credentials in packet " + packet.id
                    + " from " + packet.sourceIp);
        }

        // Check for commonly used services that may be risky when exposed.
        if (packet.destinationPort == 23) {
            addAlert("Telnet traffic detected in packet " + packet.id
                    + ". Telnet is not encrypted.");
        }

        if (packet.destinationPort == 9999) {
            addAlert("Traffic using an unusual destination port (9999) in packet "
                    + packet.id);
        }

        // A simple demonstration rule for unusually large packets.
        if (packet.size > 1400) {
            addAlert("Large packet detected: packet " + packet.id
                    + " (" + packet.size + " bytes)");
        }

        if (payload.contains("suspicious-example.test")) {
            addAlert("Request to a sample suspicious domain found in packet "
                    + packet.id);
        }
    }

    private static void checkForPortScanning() {
        Map<String, Set<Integer>> sourcePorts = new HashMap<String, Set<Integer>>();

        for (Packet packet : packets) {
            if (!sourcePorts.containsKey(packet.sourceIp)) {
                sourcePorts.put(packet.sourceIp, new HashSet<Integer>());
            }
            sourcePorts.get(packet.sourceIp).add(packet.destinationPort);
        }

        for (String sourceIp : sourcePorts.keySet()) {
            if (sourcePorts.get(sourceIp).size() >= 3) {
                addAlert("Possible port scanning behaviour from " + sourceIp
                        + " (connections to " + sourcePorts.get(sourceIp).size()
                        + " different destination ports)");
            }
        }
    }

    private static void addAlert(String message) {
        if (!alerts.contains(message)) {
            alerts.add(message);
        }
    }

    private static void showAlerts() {
        System.out.println("\nSECURITY ALERTS");
        System.out.println("----------------------------------------------");

        if (alerts.isEmpty()) {
            System.out.println("No alerts are available yet.");
            System.out.println("Choose option 2 to inspect the sample traffic first.");
            return;
        }

        for (int i = 0; i < alerts.size(); i++) {
            System.out.println((i + 1) + ". " + alerts.get(i));
        }
        System.out.println("\nTotal alerts: " + alerts.size());
    }

    private static void exportReport() {
        try {
            FileWriter writer = new FileWriter("dpi_packet_report.csv");
            writer.write("Packet ID,Source IP,Destination IP,Protocol,Source Port,"
                    + "Destination Port,Size (Bytes),Payload Description\n");

            for (Packet packet : packets) {
                writer.write(packet.id + "," + packet.sourceIp + ","
                        + packet.destinationIp + "," + packet.protocol + ","
                        + packet.sourcePort + "," + packet.destinationPort + ","
                        + packet.size + ",\"" + packet.payload + "\"\n");
            }

            writer.close();
            System.out.println("Report exported successfully: dpi_packet_report.csv");
        } catch (IOException e) {
            System.out.println("Could not export the report: " + e.getMessage());
        }
    }
}
