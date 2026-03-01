package baitap4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ThongKeDichTe {

    public static void main(String[] args) {

        // 1. Danh sách ca bệnh trong ngày
        List<String> danhSachCaBenh = new ArrayList<>();
        danhSachCaBenh.add("Cúm A");
        danhSachCaBenh.add("Sốt xuất huyết");
        danhSachCaBenh.add("Cúm A");
        danhSachCaBenh.add("Covid-19");
        danhSachCaBenh.add("Cúm A");
        danhSachCaBenh.add("Sốt xuất huyết");

        // 2. TreeMap để đếm & tự sắp xếp theo Alphabet
        Map<String, Integer> thongKe = new TreeMap<>();

        // 3. Đếm số ca
        for (String benh : danhSachCaBenh) {
            if (thongKe.containsKey(benh)) {
                thongKe.put(benh, thongKe.get(benh) + 1);
            } else {
                thongKe.put(benh, 1);
            }
        }

        // 4. In báo cáo
        System.out.println("BÁO CÁO THỐNG KÊ DỊCH TỄ:");
        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}