package StringBuffers;

import java.util.Scanner;

class TransactionReport {

    static StringBuffer createHeader(String title) {
        StringBuffer sb = new StringBuffer();
        sb.append("TRANSACTION REPORT: ").append(title).append("\n");
        sb.append("========================================\n");
        return sb;
    }

    static void addTransaction(StringBuffer report, String id, String user, double amount) {
        report.append("ID: ").append(id).append(" | ");
        report.append("USER: ").append(user).append(" | ");
        report.append("AMOUNT: ").append(amount).append("\n");
    }

    static void maskUser(StringBuffer report, String user) {
        int index;
        while ((index = report.indexOf(user)) != -1) {
            report.replace(index, index + user.length(), "*****");
        }
    }

    static void removeNegativeAmounts(StringBuffer report) {
        int index;
        while ((index = report.indexOf("-")) != -1) {
            int end = report.indexOf("\n", index);
            if (end == -1) end = report.length();
            report.delete(index, end);
        }
    }

    static void normalizeSpacing(StringBuffer report) {
        for (int i = 0; i < report.length() - 1; i++) {
            if (report.charAt(i) == ' ' && report.charAt(i + 1) == ' ') {
                report.deleteCharAt(i);
                i--;
            }
        }
    }

    static void insertSummary(StringBuffer report, int count) {
        report.append("\n");
        report.append("TOTAL TRANSACTIONS: ").append(count).append("\n");
    }

    static void uppercaseReport(StringBuffer report) {
        for (int i = 0; i < report.length(); i++) {
            char c = report.charAt(i);
            if (c >= 'a' && c <= 'z') {
                report.setCharAt(i, (char)(c - 32));
            }
        }
    }

    static void removeTransaction(StringBuffer report, String id) {
        int start = report.indexOf("ID: " + id);
        if (start != -1) {
            int end = report.indexOf("\n", start);
            if (end == -1) end = report.length();
            report.delete(start, end + 1);
        }
    }

    static void addTimestamp(StringBuffer report, String time) {
        report.insert(0, "GENERATED ON: " + time + "\n\n");
    }

    static void reverseReport(StringBuffer report) {
        report.reverse();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StringBuffer report = createHeader("DAILY PAYMENTS");

        addTransaction(report, "TX101", "alice", 5000);
        addTransaction(report, "TX102", "bob", 12000);
        addTransaction(report, "TX103", "charlie", -3000);
        addTransaction(report, "TX104", "alice", 8000);

        maskUser(report, "alice");

        removeNegativeAmounts(report);

        normalizeSpacing(report);

        insertSummary(report, 4);

        addTimestamp(report, "2026-01-16 12:30");

        System.out.println("ORIGINAL REPORT\n");
        System.out.println(report);

        removeTransaction(report, "TX102");

        uppercaseReport(report);

        System.out.println("\nMODIFIED REPORT\n");
        System.out.println(report);

        reverseReport(report);

        System.out.println("\nREVERSED REPORT\n");
        System.out.println(report);

        sc.close();
    }
}

