package baitap1;

import java.util.Stack;

public class MedicalRecordHistory {

    private Stack<EditAction> history = new Stack<>();

    // push
    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("`Thêm chỉnh sửa: " + action);
    }

    // pop (Undo)
    public EditAction undoEdit() {
        if (history.isEmpty()) {
            System.out.println("Không có chỉnh sửa để undo");
            return null;
        }
        EditAction action = history.pop();
        System.out.println(" Undo: " + action);
        return action;
    }

    // peek
    public EditAction getLatestEdit() {
        if (history.isEmpty()) {
            System.out.println(" Stack rỗng");
            return null;
        }
        return history.peek();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println(" Lịch sử trống");
            return;
        }
        System.out.println(" Lịch sử chỉnh sửa:");
        for (EditAction action : history) {
            System.out.println(action);
        }
    }
}