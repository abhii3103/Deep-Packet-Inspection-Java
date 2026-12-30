# DEEP PACKET INSPECTION SYSTEM USING JAVA

## 1. Introduction

Computer networks are used every day to share information between computers, servers and other devices. As network usage increases, it becomes important to understand what kind of traffic is moving through a network. Deep Packet Inspection, commonly called DPI, is a technique used to examine packet information and, when the data is readable, parts of the packet content.

This project is a basic Java implementation created to understand the working idea behind DPI. It uses sample packet records and checks them using a few simple rules.

## 2. Problem Statement

Network traffic contains different protocols, ports and data sizes. Looking at this information manually can take time. A simple inspection program can organize packet details and point out patterns that may require further checking.

## 3. Objectives

- To understand the basic structure of network packet information.
- To identify TCP and UDP traffic in sample data.
- To inspect packet ports, sizes and readable sample payloads.
- To demonstrate basic suspicious-traffic detection rules.
- To display alerts and export packet information to a CSV file.

## 4. Scope

The current version is an educational simulation. It works with sample packets stored in the Java program. It does not capture live traffic, decrypt HTTPS, or block network connections. Real-world DPI requires packet capture, protocol parsing, privacy safeguards and more advanced detection methods.

## 5. Technologies Used

- **Programming language:** Java
- **Development environment:** Visual Studio Code or any Java IDE
- **Data structures:** ArrayList, HashMap and HashSet
- **File handling:** Java FileWriter
- **Output format:** Console and CSV

## 6. Working of the Project

First, the program loads sample packet records. Each record contains a packet ID, source IP address, destination IP address, protocol, source port, destination port, packet size and a short payload description.

The user can select an option from the menu. When traffic inspection is selected, the program checks every packet and counts TCP and UDP traffic. It then applies a few basic rules. If a rule matches, the program adds a message to the security-alert list.

The user can view the alerts and export the packet records into a CSV file.

## 7. Detection Rules

1. **Possible exposed credentials:** The program checks readable sample text for `username=` or `password=`.
2. **Telnet traffic:** Destination port 23 is flagged because Telnet does not provide encryption.
3. **Unusual destination port:** The example port 9999 is flagged for review. This does not prove that the traffic is harmful.
4. **Possible port scanning:** A source IP that contacts three or more different destination ports is flagged in the sample.
5. **Large packet:** A packet above 1,400 bytes is flagged as an example rule.
6. **Sample suspicious domain:** A specific test domain in the sample payload is flagged.

## 8. Advantages

- Easy to run and understand.
- Does not require external Java libraries.
- Demonstrates basic packet inspection concepts.
- Shows alerts in a readable format.
- Can export packet records for later review.

## 9. Limitations

- Uses predefined sample packets rather than live network traffic.
- Does not inspect encrypted HTTPS content.
- Detection rules are basic and may produce false positives.
- Does not prevent or block suspicious connections.
- Does not replace professional network-security tools.

## 10. Future Scope

The project can be extended by adding PCAP file reading, a graphical user interface, more protocol checks, configurable rules, database storage and live packet capture through a suitable library. Any live monitoring should be done only on networks where the user has permission.

## 11. Conclusion

This project demonstrates the basic concept of Deep Packet Inspection through a Java application. It organizes sample packet details, identifies TCP and UDP traffic, applies simple inspection rules and creates security alerts. While it is not a full network-monitoring product, it provides a starting point for learning how packet inspection and basic traffic analysis work.
