package com.example.demo2;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.demo2.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private ListView lv;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_dashboard, R.id.navigation_notifications,
                R.id.navigation_actionMode)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);
        setMap();

    }
    public void setMap(){
        lv=findViewById(R.id.lv_qq);

        // 准备数据
        List<Map<String, Object>> data = new ArrayList<>();

        Map<String, Object> item1 = new HashMap<>();
        item1.put("avatar", R.drawable.lion);  // 头像资源ID
        item1.put("name", "Lion");
        data.add(item1);

        Map<String, Object> item2 = new HashMap<>();
        item2.put("avatar", R.drawable.tiger);
        item2.put("name", "Tiger");
        data.add(item2);

        Map<String, Object> item3 = new HashMap<>();
        item3.put("avatar", R.drawable.monkey);
        item3.put("name", "Monkey");
        data.add(item3);

        Map<String, Object> item4 = new HashMap<>();
        item4.put("avatar", R.drawable.dog);
        item4.put("name", "Dog");
        data.add(item4);

        Map<String, Object> item5 = new HashMap<>();
        item5.put("avatar", R.drawable.cat);
        item5.put("name", "Cat");
        data.add(item5);

        Map<String, Object> item6 = new HashMap<>();
        item6.put("avatar", R.drawable.elephant);
        item6.put("name", "Elephant");
        data.add(item6);

        // 定义数据源的key和布局控件ID的对应关系
        String[] from = {"avatar", "name"};  // Map中的key
        int[] to = {R.id.iv_avatar, R.id.tv_name};  // 布局中的控件ID

// 创建SimpleAdapter
        SimpleAdapter adapter = new SimpleAdapter(
                this,  // 上下文（如Activity）
                data,  // 数据源
                R.layout.item_1,  // 列表项布局
                from,  // key数组
                to     // 控件ID数组
        );

        // 设置适配器
        lv.setAdapter(adapter);

        // 添加列表项点击事件
        lv.setOnItemClickListener((parent, view, position, id) -> {
            Map<String, Object> item = (Map<String, Object>) parent.getItemAtPosition(position);
            String name = (String) item.get("name");
            Toast.makeText(MainActivity.this,   name, Toast.LENGTH_SHORT).show();
        });
    }


}