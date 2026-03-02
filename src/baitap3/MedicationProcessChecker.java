package baitap3;

import java.util.Stack;

public class MedicationProcessChecker {

    private Stack<String> stack = new Stack<>();

    public boolean checkProcess(String[] actions) {
        reset();

        for (int i = 0; i < actions.length; i++) {
            String action = actions[i];

            if (action.equalsIgnoreCase("PUSH")) {
                stack.push("MED");
                System.out.println("✔ PUSH – Phát thuốc");

            } else if (action.equalsIgnoreCase("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("LỖI tại bước " + (i + 1)
                            + ": POP khi Stack rỗng");
                    return false;
                }
                stack.pop();
                System.out.println("✔ POP – Hoàn tất phát thuốc");

            } else {
                System.out.println("⚠ Hành động không hợp lệ: " + action);
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println(" LỖI: Kết thúc ca trực nhưng còn "
                    + stack.size() + " thuốc chưa hoàn tất");
            return false;
        }

        System.out.println(" QUY TRÌNH HỢP LỆ");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}