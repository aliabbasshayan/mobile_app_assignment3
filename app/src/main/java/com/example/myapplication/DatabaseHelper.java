package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "AppDatabase.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_COURSES = "courses";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_CODE = "code";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_INSTRUCTOR = "instructor";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery = "CREATE TABLE " + TABLE_COURSES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TITLE + " TEXT NOT NULL, " +
                COLUMN_CODE + " TEXT NOT NULL, " +
                COLUMN_CATEGORY + " TEXT, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_INSTRUCTOR + " TEXT);";
        db.execSQL(createTableQuery);

        // Seed initial course data
        seedInitialData(db);
    }

    private void seedInitialData(SQLiteDatabase db) {
        insertSampleCourse(db, "Mobile Application Development", "CS-401", "Computer Science", "Learn Android UI design, Java, XML, Adapters, SQLite, and Navigation Components.", "Prof. Muhammad Azhar");
        insertSampleCourse(db, "Data Structures & Algorithms", "CS-202", "Core CS", "Study of arrays, linked lists, trees, graphs, and algorithmic complexity analysis.", "Dr. Sarah Khan");
        insertSampleCourse(db, "Database Management Systems", "CS-305", "Database Systems", "Relational database concepts, SQL queries, normalization, and SQLite integration.", "Dr. Ahmed Hassan");
        insertSampleCourse(db, "Web Engineering", "CS-310", "Web Dev", "Full-stack web application development using HTML5, CSS3, JavaScript, and APIs.", "Engr. Fatima Ali");
        insertSampleCourse(db, "Software Engineering", "SE-301", "Software Dev", "Software development lifecycle, Agile methodologies, UML modeling, and testing.", "Prof. Usman Tariq");
        insertSampleCourse(db, "Cloud Computing", "CS-420", "Advanced CS", "Introduction to cloud services, microservices architecture, and scalable deployment.", "Dr. Zainab Raza");
    }

    private void insertSampleCourse(SQLiteDatabase db, String title, String code, String category, String description, String instructor) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_CODE, code);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_DESCRIPTION, description);
        values.put(COLUMN_INSTRUCTOR, instructor);
        db.insert(TABLE_COURSES, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSES);
        onCreate(db);
    }

    public List<CourseItem> getAllCourses() {
        List<CourseItem> courseList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_COURSES + " ORDER BY " + COLUMN_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String code = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODE));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String instructor = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INSTRUCTOR));

                courseList.add(new CourseItem(id, title, code, category, description, instructor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return courseList;
    }

    public long insertCourse(CourseItem course) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, course.getTitle());
        values.put(COLUMN_CODE, course.getCode());
        values.put(COLUMN_CATEGORY, course.getCategory());
        values.put(COLUMN_DESCRIPTION, course.getDescription());
        values.put(COLUMN_INSTRUCTOR, course.getInstructor());
        return db.insert(TABLE_COURSES, null, values);
    }

    public int updateCourse(CourseItem course) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, course.getTitle());
        values.put(COLUMN_CODE, course.getCode());
        values.put(COLUMN_CATEGORY, course.getCategory());
        values.put(COLUMN_DESCRIPTION, course.getDescription());
        values.put(COLUMN_INSTRUCTOR, course.getInstructor());
        return db.update(TABLE_COURSES, values, COLUMN_ID + " = ?", new String[]{String.valueOf(course.getId())});
    }

    public int deleteCourse(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_COURSES, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
