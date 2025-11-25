package com.example.demo2.ui.notifications;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.demo2.R;
import com.example.demo2.databinding.FragmentNotificationsBinding;

public class NotificationsFragment extends Fragment {

    private FragmentNotificationsBinding binding;
    private TextView testTextView;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        NotificationsViewModel notificationsViewModel =
                new ViewModelProvider(this).get(NotificationsViewModel.class);

        binding = FragmentNotificationsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

//        final TextView textView = binding.textNotifications;
//        notificationsViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        testTextView=binding.testTextView;
        setHasOptionsMenu(true);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        // 清除原有的菜单项（如果有的话）
        menu.clear();
        // 加载我们的菜单
        inflater.inflate(R.menu.words_menu, menu);
        super.onCreateOptionsMenu(menu, inflater);
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.menu_normal) {
            // 普通菜单项 - 显示Toast提示
            Toast.makeText(getContext(), "您点击了普通菜单项", Toast.LENGTH_SHORT).show();
            return true;

        } else if (itemId == R.id.font_small) {
            // 小字体 - 10号字
            if (testTextView != null) {
                testTextView.setTextSize(10);
            }
            return true;

        } else if (itemId == R.id.font_medium) {
            // 中字体 - 16号字
            if (testTextView != null) {
                testTextView.setTextSize(16);
            }
            return true;

        } else if (itemId == R.id.font_big) {
            // 大字体 - 20号字
            if (testTextView != null) {
                testTextView.setTextSize(20);
            }
            return true;

        } else if (itemId == R.id.color_red) {
            // 红色字体
            if (testTextView != null) {
                testTextView.setTextColor(Color.RED);
            }
            return true;

        } else if (itemId == R.id.color_black) {
            // 黑色字体
            if (testTextView != null) {
                testTextView.setTextColor(Color.BLACK);
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}