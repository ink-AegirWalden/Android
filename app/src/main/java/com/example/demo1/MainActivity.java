package com.example.demo1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    // 底部导航按钮
    private Button navHome, navCategory, navDiscovery, navMine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); // 关联布局文件

        // 处理系统窗口Insets（保持原有的边缘适配逻辑）
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 初始化导航按钮
        initNavigationButtons();
    }

    // 初始化底部导航按钮并设置点击监听
    private void initNavigationButtons() {
        navHome = findViewById(R.id.nav_home);
        navCategory = findViewById(R.id.nav_category);
        navDiscovery = findViewById(R.id.nav_discovery);
        navMine = findViewById(R.id.nav_mine);

        // 设置点击事件监听
        navHome.setOnClickListener(this);
        navCategory.setOnClickListener(this);
        navDiscovery.setOnClickListener(this);
        navMine.setOnClickListener(this);

        // 默认选中首页
        setNavButtonSelected(navHome);
    }

    @Override
    public void onClick(View v) {
        // 重置所有按钮状态
        resetAllNavButtons();

        // 根据点击的按钮执行对应操作
        int id = v.getId();
        if (id == R.id.nav_home) {
            setNavButtonSelected(navHome);
            switchToHome();
        } else if (id == R.id.nav_category) {
            setNavButtonSelected(navCategory);
            switchToCategory();
        } else if (id == R.id.nav_discovery) {
            setNavButtonSelected(navDiscovery);
            switchToDiscovery();
        } else if (id == R.id.nav_mine) {
            setNavButtonSelected(navMine);
            switchToMine();
        }
    }

    // 设置导航按钮选中状态
    private void setNavButtonSelected(Button button) {
        button.setTextColor(getResources().getColor(android.R.color.holo_blue_bright)); // 选中文字颜色
        button.setSelected(true);
    }

    // 重置所有导航按钮为未选中状态
    private void resetAllNavButtons() {
        // 未选中文字颜色
        int normalColor = getResources().getColor(android.R.color.darker_gray);

        navHome.setTextColor(normalColor);
        navCategory.setTextColor(normalColor);
        navDiscovery.setTextColor(normalColor);
        navMine.setTextColor(normalColor);

        navHome.setSelected(false);
        navCategory.setSelected(false);
        navDiscovery.setSelected(false);
        navMine.setSelected(false);
    }

    // 切换到首页
    private void switchToHome() {
        showToast("切换到首页");
        // 实际项目中可添加Fragment切换逻辑
    }

    // 切换到分类页
    private void switchToCategory() {
        showToast("切换到分类");
        // 实际项目中可添加Fragment切换逻辑
    }

    // 切换到发现页
    private void switchToDiscovery() {
        showToast("切换到发现");
        // 实际项目中可添加Fragment切换逻辑
    }

    // 切换到我的页面
    private void switchToMine() {
        showToast("切换到我的");
        // 实际项目中可添加Fragment切换逻辑
    }

    // 显示提示信息
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}