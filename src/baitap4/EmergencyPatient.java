package baitap4;

public class EmergencyPatient {
    private String id;
    private String name;
    private int priority; // 1: Cấp cứu, 2: Thường

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        String level = (priority == 1) ? "CẤP CỨU" : "THƯỜNG";
        return "ID: " + id + " | Tên: " + name + " | Mức độ: " + level;
    }
}