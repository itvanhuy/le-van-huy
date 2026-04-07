package com.example.spinner;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private LinearLayout layoutSpinner, layoutBasicLV, layoutCustomLV;
    private Button btnSpinner, btnBasicLV, btnCustomLV, btnAddCountry, btnDeleteStudent, btnEditStudent;

    // Spinner Buổi 7
    private Spinner spinnerStudent;
    private TextView tvStudentInfo;
    private ImageView imgStudentAvatar;
    private List<Student> studentList;
    private ArrayAdapter<Student> studentAdapter;

    // Basic LV
    private ListView lvSubjects;
    private ArrayList<String> subjectList;

    // Custom LV
    private ListView lvCountries;
    private List<Country> countryList;
    private CountryAdapter countryAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        layoutSpinner = findViewById(R.id.layout_spinner);
        layoutBasicLV = findViewById(R.id.layout_basic_lv);
        layoutCustomLV = findViewById(R.id.layout_custom_lv);

        btnSpinner = findViewById(R.id.btn_spinner);
        btnBasicLV = findViewById(R.id.btn_basic_lv);
        btnCustomLV = findViewById(R.id.btn_custom_lv);
        btnAddCountry = findViewById(R.id.btn_add_country);
        btnDeleteStudent = findViewById(R.id.btn_delete_student);
        btnEditStudent = findViewById(R.id.btn_edit_student);

        btnSpinner.setOnClickListener(v -> showLayout(layoutSpinner));
        btnBasicLV.setOnClickListener(v -> showLayout(layoutBasicLV));
        btnCustomLV.setOnClickListener(v -> showLayout(layoutCustomLV));

        btnAddCountry.setOnClickListener(v -> showCountryDialog(null, -1));

        initSpinnerLesson();
        initBasicLVLesson();
        initCustomLVLesson();
    }

    private void showLayout(LinearLayout selectedLayout) {
        layoutSpinner.setVisibility(View.GONE);
        layoutBasicLV.setVisibility(View.GONE);
        layoutCustomLV.setVisibility(View.GONE);
        selectedLayout.setVisibility(View.VISIBLE);
    }

    private void initSpinnerLesson() {
        spinnerStudent = findViewById(R.id.spinner_student);
        tvStudentInfo = findViewById(R.id.tv_student_info);
        imgStudentAvatar = findViewById(R.id.img_student_avatar);

        studentList = new ArrayList<>(StudentDataUtils.getStudents());
        studentAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, studentList);
        studentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStudent.setAdapter(studentAdapter);

        spinnerStudent.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Student s = (Student) parent.getItemAtPosition(position);
                tvStudentInfo.setText("Họ tên: " + s.getName() + "\nLớp: " + s.getClazz() + "\nĐiểm: " + s.getScore());
                imgStudentAvatar.setImageResource(s.getImage());
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnDeleteStudent.setOnClickListener(v -> {
            int position = spinnerStudent.getSelectedItemPosition();
            if (position != AdapterView.INVALID_POSITION && !studentList.isEmpty()) {
                Student s = studentList.get(position);
                new AlertDialog.Builder(this)
                        .setTitle("Xóa sinh viên")
                        .setMessage("Bạn có chắc muốn xóa " + s.getName() + "?")
                        .setPositiveButton("Xóa", (dialog, which) -> {
                            studentList.remove(position);
                            studentAdapter.notifyDataSetChanged();
                            Toast.makeText(this, "Đã xóa", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Hủy", null).show();
            }
        });

        btnEditStudent.setOnClickListener(v -> {
            int position = spinnerStudent.getSelectedItemPosition();
            if (position != AdapterView.INVALID_POSITION && !studentList.isEmpty()) {
                showEditStudentDialog(studentList.get(position), position);
            }
        });
    }

    private void showEditStudentDialog(Student student, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_edit_student, null);
        builder.setView(view);

        EditText edtName = view.findViewById(R.id.edt_student_name);
        EditText edtClazz = view.findViewById(R.id.edt_student_clazz);
        EditText edtScore = view.findViewById(R.id.edt_student_score);

        edtName.setText(student.getName());
        edtClazz.setText(student.getClazz());
        edtScore.setText(String.valueOf(student.getScore()));

        builder.setPositiveButton("Cập nhật", (dialog, which) -> {
            String name = edtName.getText().toString();
            String clazz = edtClazz.getText().toString();
            String scoreStr = edtScore.getText().toString();

            if (!name.isEmpty() && !clazz.isEmpty() && !scoreStr.isEmpty()) {
                double score = Double.parseDouble(scoreStr);
                Student updatedStudent = new Student(name, clazz, score, student.getImage());
                studentList.set(position, updatedStudent);
                studentAdapter.notifyDataSetChanged();
                tvStudentInfo.setText("Họ tên: " + name + "\nLớp: " + clazz + "\nĐiểm: " + score);
                Toast.makeText(this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Hủy", null).show();
    }

    private void initBasicLVLesson() {
        lvSubjects = findViewById(R.id.lv_subjects);
        subjectList = new ArrayList<>();
        subjectList.add("Toán cao cấp");
        subjectList.add("Lập trình Android");
        subjectList.add("Cấu trúc dữ liệu");
        subjectList.add("Mạng máy tính");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, subjectList);
        lvSubjects.setAdapter(adapter);
    }

    private void initCustomLVLesson() {
        lvCountries = findViewById(R.id.lv_countries);
        countryList = new ArrayList<>();
        countryList.add(new Country("Việt Nam", "98,000,000", R.drawable.flag_vietnam));
        countryList.add(new Country("Hoa Kỳ", "331,000,000", R.drawable.flag_usa));
        countryList.add(new Country("Nhật Bản", "125,000,000", R.drawable.flag_japan));

        countryAdapter = new CountryAdapter(this, R.layout.layout_item_country, countryList);
        lvCountries.setAdapter(countryAdapter);

        lvCountries.setOnItemLongClickListener((parent, view, position, id) -> {
            new AlertDialog.Builder(this)
                    .setTitle("Xóa quốc gia")
                    .setMessage("Bạn có chắc chắn muốn xóa " + countryList.get(position).getName() + "?")
                    .setPositiveButton("Có", (dialog, which) -> {
                        countryList.remove(position);
                        countryAdapter.notifyDataSetChanged();
                        Toast.makeText(this, "Đã xóa thành công", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Không", null)
                    .show();
            return true;
        });

        lvCountries.setOnItemClickListener((parent, view, position, id) -> {
            showCountryDialog(countryList.get(position), position);
        });
    }

    private void showCountryDialog(Country country, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_add_country, null);
        builder.setView(view);

        EditText edtName = view.findViewById(R.id.edt_name);
        EditText edtPopulation = view.findViewById(R.id.edt_population);
        Spinner spinnerFlag = view.findViewById(R.id.spinner_flag);

        // Danh sách tên lá cờ để người dùng chọn
        String[] flagNames = {"Việt Nam", "Hoa Kỳ", "Nhật Bản"};
        int[] flagResources = {R.drawable.flag_vietnam, R.drawable.flag_usa, R.drawable.flag_japan};

        ArrayAdapter<String> flagAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, flagNames);
        flagAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFlag.setAdapter(flagAdapter);

        if (country != null) {
            builder.setTitle("Cập nhật Quốc gia");
            edtName.setText(country.getName());
            edtPopulation.setText(country.getPopulation());
            
            // Set vị trí spinner tương ứng với lá cờ cũ
            for (int i = 0; i < flagResources.length; i++) {
                if (flagResources[i] == country.getFlag()) {
                    spinnerFlag.setSelection(i);
                    break;
                }
            }
        } else {
            builder.setTitle("Thêm Quốc gia mới");
        }

        builder.setPositiveButton("Lưu", (dialog, which) -> {
            String name = edtName.getText().toString();
            String population = edtPopulation.getText().toString();
            int selectedFlag = flagResources[spinnerFlag.getSelectedItemPosition()];

            if (name.isEmpty() || population.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (country == null) {
                // Thêm mới với lá cờ đã chọn
                countryList.add(new Country(name, population, selectedFlag));
                Toast.makeText(this, "Đã thêm quốc gia mới", Toast.LENGTH_SHORT).show();
            } else {
                // Cập nhật với lá cờ đã chọn
                countryList.set(position, new Country(name, population, selectedFlag));
                Toast.makeText(this, "Đã cập nhật thông tin", Toast.LENGTH_SHORT).show();
            }
            countryAdapter.notifyDataSetChanged();
        });

        builder.setNegativeButton("Hủy bỏ", null);
        builder.create().show();
    }
}
