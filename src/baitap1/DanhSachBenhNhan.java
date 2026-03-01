package baitap1;

import java.util.LinkedHashSet;
import java.util.Set;

public class DanhSachBenhNhan {

    public static void main(String[] args) {

        Set<String> danhSachBenhNhan = new LinkedHashSet<>();

        // Input
        danhSachBenhNhan.add("Nguyễn Văn A – Yên Bái");
        danhSachBenhNhan.add("Trần Thị B – Thái Bình");
        danhSachBenhNhan.add("Nguyễn Văn A – Yên Bái"); // trùng → tự loại
        danhSachBenhNhan.add("Lê Văn C – Hưng Yên");

        // Output
        System.out.println("Danh sách gọi khám:");
        for (String benhNhan : danhSachBenhNhan) {
            System.out.println(benhNhan);
        }
    }
}