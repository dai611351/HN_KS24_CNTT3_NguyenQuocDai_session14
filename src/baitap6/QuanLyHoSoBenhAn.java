package baitap6;
import java.util.*;

public class QuanLyHoSoBenhAn {

    public static void main(String[] args) {

        // 1. Danh sách bệnh nhân ban đầu
        List<Patient> danhSachBenhNhan = new ArrayList<>();
        danhSachBenhNhan.add(new Patient("Lan", 30, "Tim mạch"));
        danhSachBenhNhan.add(new Patient("Hùng", 45, "Nội tiết"));
        danhSachBenhNhan.add(new Patient("Mai", 28, "Tim mạch"));

        // 2. Map gom nhóm theo khoa
        Map<String, List<Patient>> benhNhanTheoKhoa = new HashMap<>();

        // 3. Gom nhóm
        for (Patient p : danhSachBenhNhan) {
            String khoa = p.getDepartment();

            if (!benhNhanTheoKhoa.containsKey(khoa)) {
                benhNhanTheoKhoa.put(khoa, new ArrayList<>());
            }
            benhNhanTheoKhoa.get(khoa).add(p);
        }

        // 4. In cấu trúc Map
        System.out.println("DANH SÁCH BỆNH NHÂN THEO KHOA:");
        for (Map.Entry<String, List<Patient>> entry : benhNhanTheoKhoa.entrySet()) {
            System.out.println("Khoa \"" + entry.getKey() + "\" -> " + entry.getValue());
        }

        // 5. Tìm khoa đông bệnh nhân nhất
        String khoaDongNhat = null;
        int max = 0;

        for (Map.Entry<String, List<Patient>> entry : benhNhanTheoKhoa.entrySet()) {
            int soLuong = entry.getValue().size();
            if (soLuong > max) {
                max = soLuong;
                khoaDongNhat = entry.getKey();
            }
        }

        // 6. Kết luận
        System.out.println("\nPhân tích:");
        System.out.println("Khoa " + khoaDongNhat + " đang đông nhất (" + max + " bệnh nhân).");
    }
}