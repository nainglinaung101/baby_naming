package com.example.babynames;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class MyDatabaseManager {

    private final MyDatabaseHelper helper;

    public MyDatabaseManager(Context context) {
        helper = new MyDatabaseHelper(context);
    }

    // ---------- baby table ----------
    public long insertBaby(int year, String gender, String day, String info) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(MyDatabaseHelper.BABY_YEAR, year);
        values.put(MyDatabaseHelper.BABY_GENDER, gender);
        values.put(MyDatabaseHelper.BABY_DAY, day);
        values.put(MyDatabaseHelper.BABY_Info, info);

        long id = db.insert(MyDatabaseHelper.TABLE_BABY, null, values);
        db.close();
        return id;
    }
    public Baby getOneBaby() {
        SQLiteDatabase db = helper.getReadableDatabase();
        Baby baby = null;

        Cursor cursor = db.query(
                MyDatabaseHelper.TABLE_BABY,
                null,   // all columns
                null,   // no WHERE (gets first row)
                null,
                null,
                null,
                null,
                "1"     // LIMIT 1
        );

        if (cursor.moveToFirst()) {
            int year = cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.BABY_YEAR));
            String gender = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.BABY_GENDER));
            String day = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.BABY_DAY));
            String Info = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.BABY_Info));
            baby = new Baby(year, gender, day,Info);
        }

        cursor.close();
        db.close();
        return baby;
    }

    public boolean isBabyTableNotEmpty() {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + MyDatabaseHelper.TABLE_BABY, null);
        boolean hasRows = false;

        if (cursor.moveToFirst()) {
            int count = cursor.getInt(0);
            hasRows = count > 0; // true if count > 0
        }

        cursor.close();
        db.close();
        return hasRows;
    }

    public int updateBaby(int year,String info) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(MyDatabaseHelper.BABY_Info, info);

        int rows = db.update(MyDatabaseHelper.TABLE_BABY, values,
                MyDatabaseHelper.BABY_YEAR + "=?",
                new String[]{String.valueOf(year)});
        db.close();
        return rows;
    }

    public void deleteBaby( ) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.delete(MyDatabaseHelper.TABLE_BABY, null, null);
        db.close();
    }
    public String[] getOneBabyRow() {
        SQLiteDatabase db = helper.getReadableDatabase();
        String[] babyRow = null;

        Cursor cursor = db.rawQuery("SELECT * FROM " + MyDatabaseHelper.TABLE_BABY + " LIMIT 1", null);
        if (cursor.moveToFirst()) {
            int year = cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.BABY_YEAR));
            String gender = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.BABY_GENDER));
            String day = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.BABY_DAY));


            babyRow = new String[]{ String.valueOf(year), gender, day };
        }

        cursor.close();
        db.close();
        return babyRow;
    }

    // ---------- names table ----------


    public List<FeedItem> getMale(String[] descriptions) {
        List<FeedItem> items = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();

        // Build IN clause for multiple descriptions
        StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < descriptions.length; i++) {
            if (i > 0) placeholders.append(", ");
            placeholders.append("?");
        }

        // WHERE description IN (?, ?, ...)
        String whereClause = MyDatabaseHelper.NAMES_DESCRIPTION + " IN (" + placeholders.toString() + ")";

        Cursor cursor = db.query(
                MyDatabaseHelper.TABLE_MALE,
                new String[]{MyDatabaseHelper.NAMES_NAME, MyDatabaseHelper.NAMES_DESCRIPTION}, // select both
                whereClause,
                descriptions,
                null, null, null
        );

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.NAMES_NAME));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.NAMES_DESCRIPTION));
                items.add(new FeedItem(name, desc));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return items;
    }

    public List<FeedItem> getFemale(String[] descriptions) {
        List<FeedItem> items = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();

        // Build WHERE clause with placeholders
        StringBuilder whereClause = new StringBuilder();
        for (int i = 0; i < descriptions.length; i++) {
            if (i > 0) whereClause.append(" OR ");
            whereClause.append(MyDatabaseHelper.NAMES_DESCRIPTION).append(" = ?");
        }

        Cursor cursor = db.query(
                MyDatabaseHelper.TABLE_FEMALE,  // ✅ Correct table
                new String[]{MyDatabaseHelper.NAMES_NAME, MyDatabaseHelper.NAMES_DESCRIPTION},
                whereClause.toString(),
                descriptions,
                null, null, null
        );

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.NAMES_NAME));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.NAMES_DESCRIPTION));
                items.add(new FeedItem(name, desc));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return items;
    }
    public List<FeedItem> getAllFavourites() {
        List<FeedItem> favList = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor cursor = db.query(
                MyDatabaseHelper.TABLE_FAVOURITE,
                new String[]{MyDatabaseHelper.FAV_NAME, MyDatabaseHelper.FAV_DESCRIPTION},
                null,       // no WHERE clause
                null,
                null, null, null
        );

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.FAV_NAME));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.FAV_DESCRIPTION));
                favList.add(new FeedItem(name, desc));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return favList;
    }



    // ---------- favourite table ----------
    public void insertFavourite(String name, String description) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(MyDatabaseHelper.FAV_NAME, name);

        values.put(MyDatabaseHelper.FAV_DESCRIPTION, description);
        long id = db.insert(MyDatabaseHelper.TABLE_FAVOURITE, null, values);
        db.close();

    }

    public int deleteFavourite(String name) {
        SQLiteDatabase db = helper.getWritableDatabase();
        int rows = db.delete(MyDatabaseHelper.TABLE_FAVOURITE,
                MyDatabaseHelper.FAV_NAME + "=?",
                new String[]{name});
        db.close();
        return rows;
    }

    public boolean isInFav(String name) {
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor cursor = db.query(
                MyDatabaseHelper.TABLE_FAVOURITE,
                new String[]{MyDatabaseHelper.FAV_NAME},   // columns
                MyDatabaseHelper.FAV_NAME + "=?",          // WHERE
                new String[]{name},                        // WHERE args
                null, null, null);

        boolean exists = (cursor.getCount() > 0);

        cursor.close();
        db.close();

        return exists;
    }

}
