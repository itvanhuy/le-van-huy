package com.example.spinner;

/**
 * Lớp đại diện cho một đối tượng Sinh viên.
 */
public class Student {
    private String name;    // Tên sinh viên
    private String clazz;   // Tên lớp
    private double score;   // Điểm trung bình
    private int image;      // Resource ID của ảnh đại diện (ví dụ: R.drawable.avatar)

    public Student(String name, String clazz, double score, int image) {
        this.name = name;
        this.clazz = clazz;
        this.score = score;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getClazz() {
        return clazz;
    }

    public double getScore() {
        return score;
    }

    public int getImage() {
        return image;
    }

    /**
     * Phương thức này quyết định nội dung hiển thị mặc định trên Spinner (khi dùng ArrayAdapter cơ bản).
     */
    @Override
    public String toString() {
        return name + " - Lớp: " + clazz;
    }
}
