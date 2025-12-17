import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.Map;

public class PortScanner {
    private static final Map<Integer, String> COMMON_PORTS = new LinkedHashMap<>() {{
        put(21, "FTP");
        put(22, "SSH");
        put(23, "Telnet");
        put(25, "SMTP");
        put(53, "DNS");
        put(80, "HTTP");
        put(110, "POP3");
        put(143, "IMAP");
        put(443, "HTTPS");
        put(3389, "RDP");
    }};

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java PortScanner <target_host>");
            return;
        }
        String host = args[0];
        int timeoutMs = 500;

        System.out.println("Scanning host: " + host);
        int openCount = 0;

        for (Map.Entry<Integer, String> entry : COMMON_PORTS.entrySet()) {
            int port = entry.getKey();
            String service = entry.getValue();
            boolean open = isOpen(host, port, timeoutMs);
            System.out.printf("Port %d (%s): %s%n", port, service, open ? "OPEN" : "CLOSED");
            if (open) openCount++;
        }

        System.out.println("Open ports: " + openCount);
    }

    private static boolean isOpen(String host, int port, int timeoutMs) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), timeoutMs);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}