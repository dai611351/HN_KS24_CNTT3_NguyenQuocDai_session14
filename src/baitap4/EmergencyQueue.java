package baitap4;

import java.util.LinkedList;
import java.util.Queue;

public class EmergencyQueue {

    private Queue<EmergencyPatient> emergencyQueue = new LinkedList<>();
    private Queue<EmergencyPatient> normalQueue = new LinkedList<>();

    public void addPatient(EmergencyPatient p) {
        if (p.getPriority() == 1) {
            emergencyQueue.offer(p);
            System.out.println("Thêm bệnh nhân CẤP CỨU: " + p);
        } else {
            normalQueue.offer(p);
            System.out.println("➕ Thêm bệnh nhân THƯỜNG: " + p);
        }
    }

    public EmergencyPatient callNextPatient() {
        if (!emergencyQueue.isEmpty()) {
            EmergencyPatient p = emergencyQueue.poll();
            System.out.println("➡ Gọi khám (CẤP CỨU): " + p);
            return p;
        }

        if (!normalQueue.isEmpty()) {
            EmergencyPatient p = normalQueue.poll();
            System.out.println("➡ Gọi khám (THƯỜNG): " + p);
            return p;
        }

        System.out.println(" Không còn bệnh nhân");
        return null;
    }

    public void displayQueue() {
        System.out.println("\n DANH SÁCH CHỜ KHÁM");

        if (emergencyQueue.isEmpty() && normalQueue.isEmpty()) {
            System.out.println(" Không có bệnh nhân");
            return;
        }

        System.out.println("🚑 CẤP CỨU:");
        for (EmergencyPatient p : emergencyQueue) {
            System.out.println(p);
        }

        System.out.println("THÔNG THƯỜNG:");
        for (EmergencyPatient p : normalQueue) {
            System.out.println(p);
        }
    }
}