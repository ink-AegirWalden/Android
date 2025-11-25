package com.example.demo2.ui.actionMode;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.demo2.R;

import java.util.List;

public class CustomAdapter extends ArrayAdapter<String> {

    private int resourceId;
    private List<String> selectedItems;

    public CustomAdapter(Context context, int resource, List<String> objects, List<String> selectedItems) {
        super(context, resource, objects);
        this.resourceId = resource;
        this.selectedItems = selectedItems;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        String item = getItem(position);
        View view;
        ViewHolder viewHolder;

        if (convertView == null) {
            view = LayoutInflater.from(getContext()).inflate(resourceId, parent, false);
            viewHolder = new ViewHolder();
            viewHolder.textView = view.findViewById(R.id.textView);
            view.setTag(viewHolder);
        } else {
            view = convertView;
            viewHolder = (ViewHolder) view.getTag();
        }

        viewHolder.textView.setText(item);

        // 设置选中状态的背景色
        if (selectedItems.contains(item)) {
            view.setBackgroundColor(getContext().getResources().getColor(android.R.color.holo_blue_light));
        } else {
            view.setBackgroundColor(getContext().getResources().getColor(android.R.color.transparent));
        }

        return view;
    }

    class ViewHolder {
        TextView textView;
    }
}