package baitap5;

public class Main {
    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        // Bệnh nhân vào Queue
        EmergencyCase case1 = new EmergencyCase(
                new Patient("BN01", "Nguyễn Văn A", 35)
        );
        EmergencyCase case2 = new EmergencyCase(
                new Patient("BN02", "Trần Thị B", 28)
        );

        queue.addCase(case1);
        queue.addCase(case2);

        // Xử lý bệnh nhân đầu tiên
        EmergencyCase current = queue.getNextCase();
        if (current != null) {
            current.addStep(new TreatmentStep("Tiếp nhận", "08:30"));
            current.addStep(new TreatmentStep("Chẩn đoán", "08:40"));
            current.addStep(new TreatmentStep("Điều trị", "09:00"));

            current.displaySteps();

            System.out.println("\n⚠ Phát hiện sai sót – Undo:");
            current.undoStep();

            current.displaySteps();
        }
    }
}