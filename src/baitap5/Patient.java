package baitap5;
class Patient {
    private String name;
    private int severity;      // 1: Nguy kịch, 2: Nặng, 3: Nhẹ
    private int arrivalTime;   // ví dụ: 800 = 8:00, 815 = 8:15

    public Patient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    public int getSeverity() {
        return severity;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public String toString() {
        String mucDo = switch (severity) {
            case 1 -> "Nguy kịch";
            case 2 -> "Nặng";
            default -> "Nhẹ";
        };
        return name + " (Mức " + severity + " - " + mucDo + ", đến lúc " + arrivalTime + ")";
    }
}