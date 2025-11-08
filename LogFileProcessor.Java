import java.util.*;

class LogEntry {
    String logNumber;
    String message;
    boolean isValid;

    LogEntry(String logNumber, String message, boolean isValid) {
        this.logNumber = logNumber;
        this.message = message;
        this.isValid = isValid;
    }
}

public class LogFileProcessor {

    public static void main(String[] args) {
        List<String> rawLogs = Arrays.asList(
            "LOG: 12345, MESSAGE: Error occurred",
            "LOG: 67890, MESSAGE: Warning detected",
            "LOG 24680, MESSAGE: System failure",
            "LOG: 13579 MESSAGE: Data corrupted"
        );

        List<LogEntry> entries = parseLogs(rawLogs);

        System.out.println("=== Annotated Parse Tree (Semantic Analysis) ===");
        for (LogEntry entry : entries) {
            System.out.println("└── Log Entry");
            System.out.println("    ├── LOG Number: " + entry.logNumber);
            System.out.println("    └── MESSAGE: " + entry.message);
            if (entry.isValid) {
                System.out.println("Semantic Analysis: PASSED\n");
            } else {
                System.out.println("Semantic Analysis: FAILED - Invalid log format\n");
            }
        }

        printDivider();
        System.out.println("\n=== Three Address Code (TAC) ===");
        int tempVar = 1;
        List<String> tac = new ArrayList<>();
        for (LogEntry entry : entries) {
            if (entry.isValid) {
                tac.add("T" + tempVar++ + " = \"" + entry.logNumber + "\"");
                tac.add("T" + tempVar++ + " = \"" + entry.message + "\"");
            }
        }
        for (String line : tac) {
            System.out.println(line);
        }

        System.out.println();
        printDivider();
        System.out.println("\n=== Quadruples ===");
        System.out.printf("| %-8s | %-18s | %-4s | %-6s |\n", "Operator", "Arg1", "Arg2", "Result");
        System.out.println("|----------|--------------------|------|--------|");

        tempVar = 1;
        for (LogEntry entry : entries) {
            if (entry.isValid) {
                System.out.printf("| %-8s | %-18s | %-4s | %-6s |\n", "=", "\"" + entry.logNumber + "\"", "", "T" + tempVar++);
                System.out.printf("| %-8s | %-18s | %-4s | %-6s |\n", "=", "\"" + entry.message + "\"", "", "T" + tempVar++);
            }
        }

        System.out.println();
        printDivider();
        System.out.println("\n=== Optimized Code ===");
        tempVar = 1;
        for (LogEntry entry : entries) {
            if (entry.isValid) {
                System.out.println("T" + tempVar++ + " = \"" + entry.logNumber + "\"");
                System.out.println("T" + tempVar++ + " = \"" + entry.message + "\"");
            }
        }
    }

    // Replacement for "=====".repeat(n)
    private static void printDivider() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 50; i++) {
            sb.append("=");
        }
        System.out.println(sb.toString());
    }

    private static List<LogEntry> parseLogs(List<String> logs) {
        List<LogEntry> entries = new ArrayList<>();
        for (String log : logs) {
            if (log.matches("LOG: \\d+, MESSAGE: .+")) {
                String[] parts = log.split(", MESSAGE: ");
                String logNumber = parts[0].split(": ")[1];
                String message = parts[1];
                entries.add(new LogEntry(logNumber, message, true));
            } else {
                // Attempt partial parsing for invalid logs
                String logNumber = log.contains("LOG") ? log.replaceAll(".*LOG[:]? ?", "").split("[ ,]")[0] : "Unknown";
                String message = log.contains("MESSAGE") ? log.replaceAll(".*MESSAGE[:]? ?", "") : "Unknown";
                entries.add(new LogEntry(logNumber, message, false));
            }
        }
        return entries;
    }
}
