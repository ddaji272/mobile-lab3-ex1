package com.example.lab3ex1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration // Đã thêm thư viện kẻ ngang
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        val layoutManager = LinearLayoutManager(this)
        recyclerView.layoutManager = layoutManager

        // --- ĐOẠN CODE THÊM VÁCH NGĂN ---
        val dividerItemDecoration = DividerItemDecoration(
            recyclerView.context,
            layoutManager.orientation
        )
        recyclerView.addItemDecoration(dividerItemDecoration)
        // --------------------------------

        // Tạo 100 data mẫu
        val userList = generateSampleData(100)

        // Gắn Adapter
        val adapter = UserAdapter(userList)
        recyclerView.adapter = adapter
    }

    // Hàm tạo data ảo
    private fun generateSampleData(count: Int): List<User> {
        val users = mutableListOf<User>()
        val firstNames = listOf("Harry", "Marla", "Sarah", "John", "Emily", "Michael", "Olivia", "William", "Emma")
        val cities = listOf("San Diego", "San Francisco", "San Marco", "Seattle", "Portland", "Las Vegas", "Austin", "Miami")

        for (i in 0 until count) {
            val firstName = firstNames.random()
            val lastName = if (Random.nextBoolean()) "Smith" else "Johnson"
            val fullName = "$firstName $lastName"
            val city = cities.random()

            // Dùng icon hệ thống làm ảnh đại diện
            users.add(User(R.drawable.ic_profile_silhouette, fullName, city))
        }
        return users
    }
}