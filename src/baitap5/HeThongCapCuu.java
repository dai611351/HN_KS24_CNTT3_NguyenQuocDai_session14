package baitap5;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class HeThongCapCuu {

    public static void main(String[] args) {

        // Comparator ưu tiên:
        // 1. severity tăng dần
        // 2. arrivalTime tăng dần
        Comparator<Patient> triageComparator = (p1, p2) -> {
            if (p1.getSeverity() != p2.getSeverity()) {
                return p1.getSeverity() - p2.getSeverity();
            }
            return p1.getArrivalTime() - p2.getArrivalTime();
        };

        // TreeSet với Comparator
        Set<Patient> hangDoiCapCuu = new TreeSet<>(triageComparator);

        // Thêm bệnh nhân
        hangDoiCapCuu.add(new Patient("Bệnh nhân A", 3, 800));
        hangDoiCapCuu.add(new Patient("Bệnh nhân B", 1, 815));
        hangDoiCapCuu.add(new Patient("Bệnh nhân C", 1, 805));

        // In thứ tự xử lý
        System.out.println("THỨ TỰ XỬ LÝ CẤP CỨU:");
        for (Patient p : hangDoiCapCuu) {
            System.out.println(p);
        }
    }
}