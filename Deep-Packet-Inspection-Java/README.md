# Deep Packet Inspection System Using Java

## About the project

This is a small Java project made to demonstrate the basic idea of Deep Packet Inspection (DPI). It reads a set of sample network packets, checks their protocol and port information, examines the sample payload text, and reports activity that may need attention.

The project is designed as a learning/demo application. It uses sample packet records created in the program. It does **not** capture packets from a real network, decrypt HTTPS traffic, or block connections.

## Features

- Displays sample packet information (source/destination IP, protocol, ports and size).
- Identifies TCP and UDP packets.
- Demonstrates checks for possible exposed credentials in readable payload text.
- Flags Telnet traffic and an unusual destination port.
- Demonstrates a basic possible port-scan rule.
- Flags a sample suspicious domain and unusually large packets.
- Exports packet details to a CSV report.

## Tools and concepts

- Java
- Classes and objects
- ArrayList and collections
- Loops and conditional statements
- HashMap and HashSet
- File handling with `FileWriter`

No external libraries are required.

## Requirements

- JDK 8 or later
- Windows, macOS or Linux terminal

## How to run on Windows

1. Extract the ZIP file.
2. Open the project folder in VS Code.
3. Open the terminal in that folder.
4. Run:

```bat
javac -d out src\Main.java
java -cp out Main
```

You can also double-click `run.bat` if Java is added to your system PATH.

## Menu options

1. View sample network packets
2. Inspect network traffic
3. View security alerts
4. Export packet report to CSV
5. Exit

Run option 2 before option 3 to generate the alerts. Option 4 creates `dpi_packet_report.csv` in the project folder.

## How the detection examples work

- **Possible exposed credentials:** looks for text such as `username=` or `password=` in the sample payload.
- **Telnet:** flags destination port 23 because Telnet does not encrypt its session.
- **Unusual port:** flags the example destination port 9999. An unusual port is not automatically malicious.
- **Possible port scan:** flags a source address that connects to three or more different destination ports in this small sample.
- **Large packet:** flags packets larger than 1,400 bytes for demonstration. Large packets are not automatically malicious.
- **Sample domain:** flags the example domain `suspicious-example.test`.

These are simple demonstration rules, not a replacement for a production intrusion detection system. They can produce false positives and should not be used to accuse a real host of malicious activity.

## Project structure

```text
Deep-Packet-Inspection-Java/
|-- src/
|   |-- Main.java
|-- README.md
|-- PROJECT_REPORT.md
|-- run.bat
|-- .gitignore
```

## Possible future improvements

- Read packet captures (PCAP) using a packet-capture library.
- Add a graphical dashboard.
- Add configurable detection rules.
- Store analysis results in a database.
- Add live capture with appropriate permissions and consent.

## Author

Student project. Add your name, roll number, department and college details before submission.
