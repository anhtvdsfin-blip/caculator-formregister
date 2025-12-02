package com.example.dssv

import java.io.Serializable

data class Student(
    val studentId: String,       // Mã số sinh viên (MSSV)
    var fullName: String,        // Họ và tên
    var phone: String,           // Số điện thoại (Mới)
    var address: String          // Địa chỉ (Mới)
) : Serializable // Cần thiết để truyền đối tượng qua Intent