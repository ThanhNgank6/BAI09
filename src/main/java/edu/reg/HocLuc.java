package edu.reg;

public class HocLuc {
    public static String xepLoaiHocLuc(double diem) {
        if (diem < 0 || diem > 4) return "Không hợp lệ";
        if (diem >= 3.6) return "Xuất sắc";
        if (diem >= 3.2) return "Giỏi";
        if (diem >= 2.5) return "Khá";
        if (diem >= 2.0) return "Trung bình";
        return "Yếu";
    }
}
