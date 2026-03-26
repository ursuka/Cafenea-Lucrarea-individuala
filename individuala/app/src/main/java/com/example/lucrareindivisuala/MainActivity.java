package com.example.lucrareindivisuala;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private ListView lvFaculties;
    private Button btnAddStudent;
    private TextView tvUserInfo;
    private boolean isAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        lvFaculties = findViewById(R.id.lvFaculties);
        btnAddStudent = findViewById(R.id.btnAddStudent);
        tvUserInfo = findViewById(R.id.tvUserInfo);

        isAdmin = getIntent().getBooleanExtra("IS_ADMIN", false);

        if (isAdmin) {
            tvUserInfo.setText("Meniu Cafenea (Mod Admin)");
            btnAddStudent.setVisibility(View.VISIBLE);
        } else {
            tvUserInfo.setText("Meniu Cafenea (Mod Client)");
            btnAddStudent.setVisibility(View.GONE);
        }

        btnAddStudent.setOnClickListener(v -> {
            startActivity(new Intent(this, AddStudentActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshMenu();
    }

    private void refreshMenu() {
        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> details = new ArrayList<>();
        ArrayList<String> images = new ArrayList<>();

        Cursor cursor = db.getAllProducts();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                names.add(cursor.getString(1));
                details.add(cursor.getString(2) + " | " + cursor.getString(3) + " MDL");
                images.add(cursor.getString(8));
            } while (cursor.moveToNext());
            cursor.close();
        }

        StudentAdapter adapter = new StudentAdapter(this, names, details, images);
        lvFaculties.setAdapter(adapter);
    }
}