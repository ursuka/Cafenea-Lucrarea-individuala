package com.example.lucrareindivisuala;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AddStudentActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private EditText etName;
    private Spinner spGroups;
    private TextView tvDate, tvTime;
    private RadioGroup rgAge;
    private CheckBox cbScholar;
    private ToggleButton tbActive;
    private ImageView ivPreview;
    private String selectedImagePath = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        db = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        spGroups = findViewById(R.id.spFaculties);
        tvDate = findViewById(R.id.tvSelectedDate);
        tvTime = findViewById(R.id.tvSelectedTime);
        rgAge = findViewById(R.id.rgCourse);
        cbScholar = findViewById(R.id.cbScholar);
        tbActive = findViewById(R.id.tbActive);
        ivPreview = findViewById(R.id.ivPreview);
        Button btnSave = findViewById(R.id.btnSave);


        String[] categories = {"Cafea", "Băuturi Reci", "Patiserie", "Deserturi"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        if (spGroups != null) spGroups.setAdapter(adapter);


        findViewById(R.id.btnPickDate).setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> tvDate.setText(d + "/" + (m+1) + "/" + y),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        findViewById(R.id.btnPickTime).setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(this, (view, h, min) -> tvTime.setText(h + ":" + min),
                    c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });


        findViewById(R.id.btnPickImage).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, 101);
        });

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                etName.setError("Introdu denumirea produsului!");
                return;
            }

            String category = spGroups.getSelectedItem().toString();
            String date = tvDate.getText().toString();
            String time = tvTime.getText().toString();
            int active = (tbActive != null && tbActive.isChecked()) ? 1 : 0;
            int inStock = (cbScholar != null && cbScholar.isChecked()) ? 1 : 0;

            int price = 20;
            int id = rgAge.getCheckedRadioButtonId();
            if (id == R.id.rbCourse2) price = 30;
            else if (id == R.id.rbCourse3) price = 40;
            else if (id == R.id.rbCourse4) price = 50;

            try {
                db.addCopil(name, category, price, date, time, active, inStock, selectedImagePath);
                Toast.makeText(this, "Produs adăugat!", Toast.LENGTH_SHORT).show();
                finish();
            } catch (Exception e) {
                Toast.makeText(this, "Eroare: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101 && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            selectedImagePath = uri.toString();
            ivPreview.setImageURI(uri);
        }
    }
}