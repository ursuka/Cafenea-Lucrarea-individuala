package com.example.lucrareindivisuala;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "CafeShop.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE products (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "category TEXT, " +
                "price INTEGER, " +
                "date TEXT, " +
                "time TEXT, " +
                "is_active INTEGER, " +
                "stock INTEGER, " +
                "image_path TEXT)");

        db.execSQL("INSERT INTO products (name, category, price) VALUES ('Espresso', 'Cafea', 25)");
        db.execSQL("INSERT INTO products (name, category, price) VALUES ('Croissant', 'Patiserie', 30)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS products");
        onCreate(db);
    }

    public void addCopil(String name, String group, int age, String date, String time, int active, int bursa, String selectedImagePath) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("category", group);
        cv.put("price", age);
        cv.put("date", date);
        cv.put("time", time);
        cv.put("is_active", active);
        cv.put("stock", bursa);
        cv.put("image_path", selectedImagePath);
        db.insert("products", null, cv);
    }

    public Cursor getAllProducts() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM products", null);
    }

    public Cursor getCopii(String groupName, String query, String sortOrder) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = "category = ?";
        String[] selectionArgs;

        if (query != null && !query.isEmpty()) {
            selection += " AND name LIKE ?";
            selectionArgs = new String[]{ groupName, "%" + query + "%" };
        } else {
            selectionArgs = new String[]{ groupName };
        }

        return db.query("products", null, selection, selectionArgs, null, null, sortOrder);
    }
}