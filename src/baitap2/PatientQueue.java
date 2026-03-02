package baitap2;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {

    private Queue<Patient> queue = new LinkedList<>();

    // enqueue
    public void addPatient(Patient p) {
        queue.offer(p);
        System.out.println("✔ Thêm bệnh nhân: " + p);
    }

    // dequeue
    public Patient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println(" Không còn bệnh nhân chờ");
            return null;
        }
        Patient p = queue.poll();
        System.out.println("➡ Gọi khám: " + p);
        return p;
    }

    // peek
    public Patient peekNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống");
            return null;
        }
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println(" Không có bệnh nhân chờ");
            return;
        }
        System.out.println(" DANH SÁCH BỆNH NHÂN ĐANG CHỜ:");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}