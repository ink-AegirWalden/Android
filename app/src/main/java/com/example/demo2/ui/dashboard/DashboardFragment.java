package com.example.demo2.ui.dashboard;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.demo2.R;
import com.example.demo2.databinding.FragmentDashboardBinding;

public class DashboardFragment extends Fragment {

    private FragmentDashboardBinding binding;
    private DashboardViewModel dashboardViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        DashboardViewModel dashboardViewModel =
                new ViewModelProvider(this).get(DashboardViewModel.class);

        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        showCustomDialog();
       // final TextView textView = binding.textDashboard;
      //dashboardViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);


        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    public void showCustomDialog(){
        LayoutInflater inflater = LayoutInflater.from(getContext());
        // 2. 加载自定义布局
        View customView = inflater.inflate(R.layout.item_2, null);

        // 3. 初始化对话框中的控件（根据你的布局id修改）
        EditText etUsername = customView.findViewById(R.id.et_username);
        EditText etPassword = customView.findViewById(R.id.et_password);
        Button btnCancel = customView.findViewById(R.id.button_cancel);
        Button btnSignIn = customView.findViewById(R.id.button_ok);

        // 4. 创建AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setView(customView); // 设置自定义布局
        AlertDialog dialog = builder.create();

        // 5. 为按钮设置点击事件
        btnCancel.setOnClickListener(v -> dialog.dismiss()); // 取消按钮：关闭对话框

        btnSignIn.setOnClickListener(v -> {
            // 处理登录逻辑（示例）
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // 简单验证
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(getContext(), "请输入用户名和密码", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "登录成功：" + username, Toast.LENGTH_SHORT).show();
                dialog.dismiss(); // 关闭对话框
            }
        });

        // 6. 显示对话框
        dialog.show();

    }

}