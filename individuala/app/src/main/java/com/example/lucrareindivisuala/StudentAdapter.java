package com.example.lucrareindivisuala;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class StudentAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<String> names, details, images;

    public StudentAdapter(Context context, ArrayList<String> names, ArrayList<String> details, ArrayList<String> images) {
        this.context = context;
        this.names = names;
        this.details = details;
        this.images = images;
    }

    @Override
    public int getCount() { return names.size(); }
    @Override
    public Object getItem(int position) { return null; }
    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_meniu, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.ivStudentImg);
        TextView name = convertView.findViewById(R.id.tvStudentName);
        TextView detail = convertView.findViewById(R.id.tvStudentGroup);

        name.setText(names.get(position));
        detail.setText(details.get(position));

        String path = images.get(position);
        if (path != null && !path.isEmpty()) {
            img.setImageURI(Uri.parse(path));
        } else {
            img.setImageResource(R.drawable.img);
        }

        return convertView;
    }
}