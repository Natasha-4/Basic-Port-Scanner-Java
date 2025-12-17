A port is a virtual communication endpoint that allows computers to send and receive data for specific services over a network.

A port scanner is a tool that checks which network ports on a host are open or closed to identify available services.

A port scanner is important because it helps identify open ports and services on a system, revealing potential vulnerabilities before attackers can exploit them.

1. Imports
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.Map;


- java.net.Socket → lets us try to connect to a host/port (basic networking).
- java.net.InetSocketAddress → represents the combination of host + port.
- java.util.Map / LinkedHashMap → stores port numbers with their service names (e.g., 80 → HTTP).

2. Common Ports Map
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

- Example: Port 22 → SSH, Port 80 → HTTP.
- Makes the output more meaningful instead of just showing numbers.

3. Main Method
public static void main(String[] args) {
    if (args.length != 1) {
        System.out.println("Usage: java PortScanner <target_host>");
        return;
    }
    String host = args[0];
    int timeoutMs = 500;


- args[0] → takes the host (like localhost or example.com) from the command line.
- Timeout → 500 ms (half a second) to avoid hanging too long on closed ports.
- If no argument is given, it prints usage instructions.

4. Loop Through Ports
for (Map.Entry<Integer, String> entry : COMMON_PORTS.entrySet()) {
    int port = entry.getKey();
    String service = entry.getValue();
    boolean open = isOpen(host, port, timeoutMs);
    System.out.printf("Port %d (%s): %s%n", port, service, open ? "OPEN" : "CLOSED");
    if (open) openCount++;
}

- Loops through each port in the map.
- Calls isOpen() to check if the port is open.
- Prints result: Port 80 (HTTP): OPEN or CLOSED.
- Keeps a count of open ports.

5. Connection Test Method
private static boolean isOpen(String host, int port, int timeoutMs) {
    try (Socket socket = new Socket()) {
        socket.connect(new InetSocketAddress(host, port), timeoutMs);
        return true;
    } catch (Exception e) {
        return false;
    }
}


- Creates a socket → tries to connect to the host/port.
- If connection succeeds → port is OPEN.
- If it fails (exception) → port is CLOSED.
- Uses try-with-resources so the socket closes automatically.

6. Final Output
System.out.println("Open ports: " + openCount);


- Prints the total number of open ports found.

 Summary of What We Used
- Socket programming (Socket, InetSocketAddress) → to test connections.
- Map (LinkedHashMap) → to store port numbers and service names.
- Command-line arguments (args[0]) → to pass the target host.
- Loop + conditional logic → to check each port and print results.
- Timeouts + exception handling → to avoid hanging and handle closed ports gracefully.

So the basic idea is:
- Take a host as input.
- Try connecting to common ports.
- Report which ones are open/closed.
- Show the total open ports.
