package com.example.studentmanagement

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var etRegNo: EditText
    private lateinit var etName: EditText
    private lateinit var etCourse: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnView: Button
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button
    private lateinit var tvStudents: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)
        etRegNo = findViewById(R.id.etId) // Still using etId from the layout
        etName = findViewById(R.id.etName)
        etCourse = findViewById(R.id.etCourse)
        btnAdd = findViewById(R.id.btnAdd)
        btnView = findViewById(R.id.btnView)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)
        tvStudents = findViewById(R.id.tvStudents)

        btnAdd.setOnClickListener {
            val name = etName.text.toString()
            val course = etCourse.text.toString()
            if (name.isNotEmpty() && course.isNotEmpty()) {
                db.insertStudent(name, course)
                clearFields()
                showStudents()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        btnView.setOnClickListener {
            showStudents()
        }

        btnUpdate.setOnClickListener {
            val regNo = etRegNo.text.toString()
            val name = etName.text.toString()
            val course = etCourse.text.toString()
            if (regNo.isNotEmpty() && name.isNotEmpty() && course.isNotEmpty()) {
                db.updateStudent(regNo.toInt(), name, course)
                clearFields()
                showStudents()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        btnDelete.setOnClickListener {
            val regNo = etRegNo.text.toString()
            if (regNo.isNotEmpty()) {
                db.deleteStudent(regNo.toInt())
                clearFields()
                showStudents()
            } else {
                Toast.makeText(this, "Please enter a Registration Number", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showStudents() {
        val studentList = db.getAllStudents()
        if (studentList.isEmpty()) {
            tvStudents.text = "No students found."
            return
        }
        val stringBuilder = StringBuilder()
        for (student in studentList) {
            stringBuilder.append("${student.name} - ${student.regNo} - ${student.course}\n")
        }
        tvStudents.text = stringBuilder.toString()
    }

    private fun clearFields() {
        etRegNo.text.clear()
        etName.text.clear()
        etCourse.text.clear()
    }
}
