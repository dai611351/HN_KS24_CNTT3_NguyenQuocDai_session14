package baitap3;

public class Main {
    public static void main(String[] args) {

        MedicationProcessChecker checker = new MedicationProcessChecker();

        System.out.println("=== CA TRỰC 1 ===");
        String[] case1 = {"PUSH", "PUSH", "POP", "POP"};
        checker.checkProcess(case1);

        System.out.println("\n=== CA TRỰC 2 ===");
        String[] case2 = {"POP", "PUSH"};
        checker.checkProcess(case2);

        System.out.println("\n=== CA TRỰC 3 ===");
        String[] case3 = {"PUSH", "PUSH", "POP"};
        checker.checkProcess(case3);
    }
}