package com.example.lucrareindivisuala;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class StudentListActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private ListView lvItems;
    private ArrayList<String> currentList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        db = new DatabaseHelper(this);
        lvItems = findViewById(R.id.lvStudents);

        String groupName = "Grupa Mică";
        String query = "";
        String currentSort = "name ASC";

        loadData(groupName, query, currentSort);
    }

    private void loadData(String groupName, String query, String currentSort) {
        currentList = new ArrayList<>();

        Cursor cursor = db.getCopii(groupName, query, currentSort);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String item = cursor.getString(1) + " - " + cursor.getString(3) + " MDL";
                currentList.add(item);
            } while (cursor.moveToNext());
            cursor.close();
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, currentList);
        lvItems.setAdapter(adapter);
    }
}