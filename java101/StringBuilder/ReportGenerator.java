package StringBuilder;

import java.util.Scanner;

class ReportGenerator {

    static StringBuilder buildHeader(String title) {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORT TITLE: ").append(title).append("\n");
        sb.append("====================================\n");
        return sb;
    }

    static void addSection(StringBuilder report, String section, String content) {
        report.append("\n");
        report.append("SECTION: ").append(section).append("\n");
        report.append("------------------------------------\n");
        report.append(content).append("\n");
    }

    static void maskWord(StringBuilder report, String word) {
        int index;
        while ((index = report.indexOf(word)) != -1) {
            report.replace(index, index + word.length(), "*****");
        }
    }

    static void removeExtraSpaces(StringBuilder report) {
        for (int i = 0; i < report.length() - 1; i++) {
            if (report.charAt(i) == ' ' && report.charAt(i + 1) == ' ') {
                report.deleteCharAt(i);
                i--;
            }
        }
    }

    static void insertFooter(StringBuilder report) {
        report.append("\n");
        report.append("====================================\n");
        report.append("END OF REPORT\n");
    }

    static void reverseReport(StringBuilder report) {
        report.reverse();
    }

    static void capitalize(StringBuilder report) {
        for (int i = 0; i < report.length(); i++) {
            char c = report.charAt(i);
            if (c >= 'a' && c <= 'z') {
                report.setCharAt(i, (char)(c - 32));
            }
        }
    }

    static void removeSection(StringBuilder report, String section) {
        int start = report.indexOf("SECTION: " + section);
        if (start != -1) {
            int end = report.indexOf("SECTION:", start + 1);
            if (end == -1) {
                end = report.length();
            }
            report.delete(start, end);
        }
    }

    static void insertTimestamp(StringBuilder report, String time) {
        report.insert(0, "GENERATED AT: " + time + "\n\n");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StringBuilder report = buildHeader("SYSTEM AUDIT");

        addSection(report, "USER DETAILS", "User admin accessed the system");
        addSection(report, "SECURITY", "Password admin123 was changed");
        addSection(report, "ACTIVITY LOG", "admin logged in at 10:30 AM");

        maskWord(report, "admin");
        maskWord(report, "admin123");

        removeExtraSpaces(report);

        insertFooter(report);

        insertTimestamp(report, "2026-01-16 12:00");

        System.out.println("ORIGINAL REPORT\n");
        System.out.println(report);

        removeSection(report, "SECURITY");

        capitalize(report);

        System.out.println("\nMODIFIED REPORT\n");
        System.out.println(report);

        reverseReport(report);

        System.out.println("\nREVERSED REPORT\n");
        System.out.println(report);

        sc.close();
    }
}

