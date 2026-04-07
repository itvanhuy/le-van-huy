package com.example.spinner;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

/**
 * Adapter tùy chỉnh để hiển thị danh sách Quốc gia với giao diện đẹp (CardView).
 */
public class CountryAdapter extends BaseAdapter {

    private Context context;
    private int layout;
    private List<Country> countryList;

    public CountryAdapter(Context context, int layout, List<Country> countryList) {
        this.context = context;
        this.layout = layout;
        this.countryList = countryList;
    }

    @Override
    public int getCount() {
        return countryList.size(); // Trả về tổng số lượng quốc gia trong danh sách
    }

    @Override
    public Object getItem(int i) {
        return countryList.get(i); // Lấy đối tượng quốc gia tại vị trí i
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        // Nạp giao diện cho từng dòng
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = inflater.inflate(layout, null);

        // Ánh xạ các thành phần giao diện trong layout_item_country.xml
        TextView tvName = view.findViewById(R.id.tv_country_name);
        TextView tvPopulation = view.findViewById(R.id.tv_population);
        ImageView imgFlag = view.findViewById(R.id.img_flag);
        ImageButton btnDelete = view.findViewById(R.id.btn_delete); // NÚT XÓA

        // Lấy dữ liệu quốc gia hiện tại
        Country country = countryList.get(i);

        // Đổ dữ liệu vào các View
        tvName.setText(country.getName());
        tvPopulation.setText("Dân số: " + country.getPopulation());
        imgFlag.setImageResource(country.getFlag());

        // XỬ LÝ SỰ KIỆN XÓA KHI BẤM VÀO NÚT THÙNG RÁC
        btnDelete.setOnClickListener(v -> {
            // Hiển thị hộp thoại xác nhận trước khi xóa
            new AlertDialog.Builder(context)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc chắn muốn xóa " + country.getName() + " không?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        // 1. Xóa khỏi danh sách dữ liệu (List)
                        countryList.remove(i);
                        // 2. Thông báo cho Adapter biết dữ liệu đã thay đổi để cập nhật ListView
                        notifyDataSetChanged();
                        // 3. Thông báo cho người dùng
                        Toast.makeText(context, "Đã xóa " + country.getName(), Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });

        return view;
    }
}
