package baitap1;

public class Main {
    public static void main(String[] args) {

        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Cập nhật chẩn đoán", "08:30"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm", "09:00"));
        history.addEdit(new EditAction("Sửa đơn thuốc", "09:30"));

        System.out.println("\n Chỉnh sửa gần nhất:");
        System.out.println(history.getLatestEdit());

        System.out.println("\n Danh sách lịch sử:");
        history.displayHistory();

        System.out.println("\n Thực hiện Undo:");
        history.undoEdit();

        System.out.println("\n Sau khi Undo:");
        history.displayHistory();
    }
}