package com.example.spinner;

import java.util.ArrayList;
import java.util.List;

/**
 * Lớp tiện ích để cung cấp dữ liệu mẫu cho danh sách Sinh viên.
 */
public class StudentDataUtils {

    /**
     * Tạo và trả về một danh sách các đối tượng Sinh viên mẫu.
     * @return List<Student> danh sách sinh viên.
     */
    public static List<Student> getStudents() {
        // Khởi tạo một danh sách ArrayList để chứa các đối tượng Student
        List<Student> list = new ArrayList<>();

        // Thêm các sinh viên cụ thể với hình ảnh đại diện riêng biệt
        // (Lưu ý: Bạn cần thêm các file avatar_boy, avatar_girl vào thư mục drawable)
        list.add(new Student("Nguyễn Văn Huy Tuân", "CNTT1A", 8.5, R.drawable.avatar_boy));
        list.add(new Student("Trần Thị Bé", "CNTT1A", 7.0, R.drawable.avatar_girl));
        list.add(new Student("Lê Văn Cường", "CNTT1A", 9.2, R.drawable.avatar_boy));

        // Trả về danh sách đã chứa dữ liệu
        return list;
    }
}
