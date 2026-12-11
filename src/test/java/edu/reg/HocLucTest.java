package edu.reg;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HocLucTest {

    @ParameterizedTest(name = "diem={0} -> {1}")
    @CsvSource({
        // Biên 0
        "-0.01, Không hợp lệ", "0.0, Yếu", "0.01, Yếu",
        // Biên 2.0
        "1.99, Yếu", "2.0, Trung bình", "2.01, Trung bình",
        // Biên 2.5
        "2.49, Trung bình", "2.5, Khá", "2.51, Khá",
        // Biên 3.2
        "3.19, Khá", "3.2, Giỏi", "3.21, Giỏi",
        // Biên 3.6
        "3.59, Giỏi", "3.6, Xuất sắc", "3.61, Xuất sắc",
        // Biên 4
        "3.99, Xuất sắc", "4.0, Xuất sắc", "4.01, Không hợp lệ",
        // Giá trị không hợp lệ xa biên
        "-1, Không hợp lệ", "5, Không hợp lệ"
    })
    void xepLoaiHocLuc_BVA(double diem, String mongDoi) {
        // Act
        String thucTe = HocLuc.xepLoaiHocLuc(diem);
        // Assert
        assertEquals(mongDoi, thucTe);
    }
}
