package com.example.demo2.ui.actionMode;

import android.os.Bundle;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.demo2.R;
import com.example.demo2.databinding.FragmentActionmodeBinding;

import java.util.ArrayList;
import java.util.List;

public class ActionModeFragment extends Fragment {

    private FragmentActionmodeBinding binding;
    private ListView listView;
    private List<String> dataList;
    private CustomAdapter adapter;
    private List<String> selectedItems;
    private ActionMode actionMode;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        // 如果不需要ViewModel，可以注释掉
        // ActionModeViewModel notificationsViewModel =
        //         new ViewModelProvider(this).get(ActionModeViewModel.class);

        binding = FragmentActionmodeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        initData();
        initView();

        return root;
    }

    private void initData() {
        dataList = new ArrayList<>();
        dataList.add("One");
        dataList.add("Two");
        dataList.add("Three");
        dataList.add("Four");
        dataList.add("Five");

        selectedItems = new ArrayList<>();
    }

    private void initView() {
        // 获取ListView
        listView = binding.listView;

        // 创建适配器
        adapter = new CustomAdapter(getActivity(), R.layout.list_item, dataList, selectedItems);
        listView.setAdapter(adapter);

        // 设置多选模式监听器
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE_MODAL);
        listView.setMultiChoiceModeListener(new AbsListView.MultiChoiceModeListener() {

            @Override
            public void onItemCheckedStateChanged(ActionMode mode, int position, long id, boolean checked) {
                String item = dataList.get(position);
                if (checked) {
                    selectedItems.add(item);
                } else {
                    selectedItems.remove(item);
                }

                // 更新选中数量
                mode.setTitle(selectedItems.size() + " selected");
                adapter.notifyDataSetChanged();
            }

            @Override
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                // 加载上下文菜单
                menu.clear();
                MenuInflater inflater = mode.getMenuInflater();
                inflater.inflate(R.menu.context_menu, menu);
                actionMode = mode;

                for (int i = 0; i < menu.size(); i++) {
                    MenuItem item = menu.getItem(i);
                    item.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
                }
                return true;
            }

            @Override
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                return false;
            }


            @Override
            public boolean onActionItemClicked(ActionMode mode, MenuItem menuItem) {
                int itemId = menuItem.getItemId();

                if (itemId == R.id.menu_delete) {
                    // 删除选中的项
                    for (String item : selectedItems) {
                        dataList.remove(item);
                    }
                    adapter.notifyDataSetChanged();
                    Toast.makeText(getActivity(), "删除选中项", Toast.LENGTH_SHORT).show();
                    mode.finish();
                    return true;

                } else if (itemId == R.id.menu_share) {
                    Toast.makeText(getActivity(), "分享选中项", Toast.LENGTH_SHORT).show();
                    return true;

                } else if (itemId == R.id.menu_copy) {
                    Toast.makeText(getActivity(), "复制选中项", Toast.LENGTH_SHORT).show();
                    return true;

                } else if (itemId == R.id.menu_more) {
                    Toast.makeText(getActivity(), "更多操作", Toast.LENGTH_SHORT).show();
                    return true;
                }

                return false;
            }

            @Override
            public void onDestroyActionMode(ActionMode mode) {
                // 清除选中状态
                selectedItems.clear();
                adapter.notifyDataSetChanged();
                actionMode = null;
            }
        });

        // 设置长按监听（可选，用于触发多选模式）
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                listView.setItemChecked(position, true);
                return true;
            }
        });

        // 设置普通点击监听（可选）
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (actionMode == null) {
                    // 普通点击时的操作
                    String item = dataList.get(position);
                    Toast.makeText(getActivity(), "点击了: " + item, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}