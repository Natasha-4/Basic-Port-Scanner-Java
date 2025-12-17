function scanPorts() {
  const host = document.getElementById("host").value;
  if (!host) {
    alert("Please enter a host to scan.");
    return;
  }

  document.getElementById("results").innerHTML = "<p>Scanning " + host + "...</p>";

  // Simulated common ports (later connect to backend for real results)
  const ports = [
    { port: 21, service: "FTP" },
    { port: 22, service: "SSH" },
    { port: 80, service: "HTTP" },
    { port: 443, service: "HTTPS" },
    { port: 3389, service: "RDP" }
  ];

  // Simulate results (random open/closed for demo)
  let output = "<table><tr><th>Port</th><th>Service</th><th>Status</th></tr>";
  ports.forEach(p => {
    const status = Math.random() > 0.5 ? "OPEN" : "CLOSED";
    output += `<tr><td>${p.port}</td><td>${p.service}</td><td>${status}</td></tr>`;
  });
  output += "</table>";

  document.getElementById("results").innerHTML = output;
}