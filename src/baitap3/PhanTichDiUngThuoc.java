package baitap3;

import java.util.HashSet;
import java.util.Set;

public class PhanTichDiUngThuoc {

    public static void main(String[] args) {

        // Set A: Thành phần thuốc mới
        Set<String> thanhPhanThuoc = new HashSet<>();
        thanhPhanThuoc.add("Aspirin");
        thanhPhanThuoc.add("Caffeine");
        thanhPhanThuoc.add("Paracetamol");

        // Set B: Các chất bệnh nhân bị dị ứng
        Set<String> chatDiUng = new HashSet<>();
        chatDiUng.add("Penicillin");
        chatDiUng.add("Aspirin");

        // 1. Tìm giao → Cảnh báo dị ứng
        Set<String> canhBaoDiUng = new HashSet<>(thanhPhanThuoc);
        canhBaoDiUng.retainAll(chatDiUng);

        // 2. Tìm hiệu → Thành phần an toàn
        Set<String> thanhPhanAnToan = new HashSet<>(thanhPhanThuoc);
        thanhPhanAnToan.removeAll(chatDiUng);

        // 3. In kết quả
        System.out.println("Cảnh báo dị ứng: " + canhBaoDiUng);
        System.out.println("Thành phần an toàn: " + thanhPhanAnToan);
    }
}