package com.example.dssv

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.widget.Toolbar
import android.content.Intent
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts


// Khai báo yêu cầu
class MainActivity : AppCompatActivity() {

    private lateinit var recyclerViewStudents: RecyclerView
    private lateinit var studentAdapter: StudentAdapter
    private val studentList = ArrayList<Student>()

    // Khai báo Activity Result Launcher
    private val addStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val student = result.data?.getSerializableExtra("new_student") as? Student
            student?.let {
                studentList.add(it)
                studentAdapter.notifyItemInserted(studentList.size - 1)
                Toast.makeText(this, "Đã thêm sinh viên ${it.fullName}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private val detailStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val updatedStudent = result.data?.getSerializableExtra("updated_student") as? Student
            val position = result.data?.getIntExtra("position", -1) ?: -1

            if (updatedStudent != null && position != -1) {
                // Cập nhật thông tin trong danh sách và notify Adapter
                studentList[position] = updatedStudent
                studentAdapter.notifyItemChanged(position)
                Toast.makeText(this, "Đã cập nhật sinh viên ${updatedStudent.fullName}", Toast.LENGTH_SHORT).show()
            } else if (result.data?.getBooleanExtra("deleted", false) == true) {
                // Xử lý nếu DetailActivity gửi yêu cầu xóa
                val deletePosition = result.data?.getIntExtra("position", -1) ?: -1
                if (deletePosition != -1) {
                    studentList.removeAt(deletePosition)
                    studentAdapter.notifyItemRemoved(deletePosition)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar) // Đặt Toolbar này là ActionBar chính

        recyclerViewStudents = findViewById(R.id.recyclerViewStudents)
        setupRecyclerView()
        addSampleData()
    }

    private fun setupRecyclerView() {
        // Cần đảm bảo StudentAdapter được điều chỉnh để xử lý click
        studentAdapter = StudentAdapter(
            students = studentList,
            onDeleteClicked = { student -> deleteStudent(student) },
            onItemClicked = { student -> navigateToDetail(student) } // Sửa logic này
        )
        recyclerViewStudents.layoutManager = LinearLayoutManager(this)
        recyclerViewStudents.adapter = studentAdapter
    }

    // Điều hướng đến Activity chi tiết (sửa lại)
    private fun navigateToDetail(student: Student) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("student", student)
            // Truyền vị trí để biết sinh viên nào cần cập nhật/xóa
            putExtra("position", studentList.indexOf(student))
        }
        detailStudentLauncher.launch(intent)
    }

    // Xóa sinh viên (giữ nguyên hoặc dùng logic DetailActivity)
    private fun deleteStudent(student: Student) {
        val position = studentList.indexOf(student)
        if (position != -1) {
            studentList.removeAt(position)
            studentAdapter.notifyItemRemoved(position)
            Toast.makeText(this, "Đã xóa sinh viên ${student.fullName}.", Toast.LENGTH_SHORT).show()
        }
    }

    // Thêm dữ liệu mẫu (bổ sung SĐT, Địa chỉ)
    private fun addSampleData() {
        studentList.add(Student("20200001", "Nguyễn Văn A", "0912345678", "Hà Nội"))
        studentList.add(Student("20200002", "Trần Thị B", "0987654321", "TP.HCM"))
        // ... thêm các sinh viên khác
        studentAdapter.notifyDataSetChanged()
    }

    // --- Option Menu ---

    // Tạo menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Xử lý sự kiện click menu
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_add_student -> {
                val intent = Intent(this, AddStudentActivity::class.java)
                addStudentLauncher.launch(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}