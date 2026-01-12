package com.example.studentmanagement

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "StudentDB", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE student(" +
                    "regNo INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "course TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS student")
        onCreate(db)
    }

    fun insertStudent(name: String, course: String) {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("course", course)
        db.insert("student", null, values)
    }

    fun getAllStudents(): List<Student> {
        val list = mutableListOf<Student>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM student", null)

        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Student(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun updateStudent(regNo: Int, name: String, course: String) {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("course", course)
        db.update("student", values, "regNo = ?", arrayOf(regNo.toString()))
    }

    fun deleteStudent(regNo: Int) {
        val db = writableDatabase
        db.delete("student", "regNo = ?", arrayOf(regNo.toString()))
    }
}
