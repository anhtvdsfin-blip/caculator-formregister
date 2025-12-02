package com.example.dssv

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class DetailActivity : AppCompatActivity() {

    private lateinit var student: Student
    private var position: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Nhận dữ liệu sinh viên và vị trí từ Intent
        student = intent.getSerializableExtra("student") as? Student ?: return
        position = intent.getIntExtra("position", -1)

        val tvId: TextView = findViewById(R.id.tvDetailStudentId)
        val etName: EditText = findViewById(R.id.etDetailFullName)
        val etPhone: EditText = findViewById(R.id.etDetailPhone)
        val etAddress: EditText = findViewById(R.id.etDetailAddress)
        val btnUpdate: Button = findViewById(R.id.btnUpdateDetail)
        val btnDelete: Button = findViewById(R.id.btnDeleteDetail)

        // Hiển thị thông tin
        tvId.text = "MSSV: ${student.studentId}"
        etName.setText(student.fullName)
        etPhone.setText(student.phone)
        etAddress.setText(student.address)

        // --- Xử lý Cập nhật ---
        btnUpdate.setOnClickListener {
            val newName = etName.text.toString().trim()
            val newPhone = etPhone.text.toString().trim()
            val newAddress = etAddress.text.toString().trim()

            if (newName.isEmpty() || newPhone.isEmpty() || newAddress.isEmpty()) {
                Toast.makeText(this, "Thông tin không được để trống.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cập nhật đối tượng và trả về MainActivity
            student.fullName = newName
            student.phone = newPhone
            student.address = newAddress

            val resultIntent = Intent().apply {
                putExtra("updated_student", student)
                putExtra("position", position)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }

        // --- Xử lý Xóa ---
        btnDelete.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra("deleted", true)
                putExtra("position", position)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}