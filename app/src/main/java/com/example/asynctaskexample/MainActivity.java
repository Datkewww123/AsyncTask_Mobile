package com.example.asynctaskexample;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView mTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ TextView từ giao diện XML vào mã Java
        mTextView = findViewById(R.id.textView);
    }

    // Hàm này sẽ tự động chạy khi bạn click vào Button nhờ thuộc tính android:onClick="startTask"
    public void startTask(View view) {
        mTextView.setText("Đang xử lý tác vụ ngầm...");

        // Khởi chạy AsyncTask
        new SimpleAsyncTask(mTextView).execute();
    }
}