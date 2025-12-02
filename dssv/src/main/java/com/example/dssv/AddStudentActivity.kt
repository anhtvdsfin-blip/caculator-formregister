package com.example.dssv

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class AddStudentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        val etId: EditText = findViewById(R.id.etNewStudentId)
        val etName: EditText = findViewById(R.id.etNewFullName)
        val etPhone: EditText = findViewById(R.id.etNewPhone)
        val etAddress: EditText = findViewById(R.id.etNewAddress)
        val btnSave: Button = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            val id = etId.text.toString().trim()
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val address = etAddress.text.toString().trim()

            if (id.isEmpty() || name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Tạo đối tượng sinh viên mới
            val newStudent = Student(id, name, phone, address)

            // Đóng Activity và trả kết quả về MainActivity
            val resultIntent = Intent().apply {
                putExtra("new_student", newStudent)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}