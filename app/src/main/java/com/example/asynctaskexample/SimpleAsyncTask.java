package com.example.asynctaskexample;

import android.os.AsyncTask;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Random;

public class SimpleAsyncTask extends AsyncTask<Void, Void, String> {

    // Sử dụng WeakReference để tránh rò rỉ bộ nhớ (Memory Leak)
    private WeakReference<TextView> mTextView;

    public SimpleAsyncTask(TextView tv) {
        mTextView = new WeakReference<>(tv);
    }

    @Override
    protected String doInBackground(Void... voids) {
        // Tạo một số ngẫu nhiên từ 0 đến 10
        Random r = new Random();
        int n = r.nextInt(11);
        int s = n * 200; // Đổi sang mili giây (ngủ từ 0 đến 2 giây)

        try {
            // Cho thread ngầm tạm dừng (ngủ) một lúc
            Thread.sleep(s);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Kết quả này sẽ được trả về và truyền vào hàm onPostExecute phía dưới
        return "Đã hoàn thành sau khi ngủ " + s + " ms!";
    }

    @Override
    protected void onPostExecute(String result) {
        // Đã quay trở lại UI Thread - cập nhật kết quả lên màn hình
        if (mTextView.get() != null) {
            mTextView.get().setText(result);
        }
    }
}