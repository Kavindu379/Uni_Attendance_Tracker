package com.kavindu.attendance

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.kavindu.attendance.databinding.ActivityAttendanceHistoryBinding

class AttendanceHistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAttendanceHistoryBinding
    private lateinit var adapter: AttendanceRecordAdapter
    private val viewModel: AttendanceHistoryViewModel by viewModels {
        AttendanceHistoryViewModelFactory((application as AttendanceApplication).attendanceHistoryRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAttendanceHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = AttendanceRecordAdapter()
        binding.rvAttendanceHistory.layoutManager = LinearLayoutManager(this)
        binding.rvAttendanceHistory.adapter = adapter

        val subjectId = intent.getIntExtra("subjectId", -1)

        if (subjectId != -1) {
            viewModel.getRecordsForSubject(subjectId).observe(this) { records ->
                records?.let { adapter.submitList(it) }
            }
        } else {
            viewModel.getAllRecords().observe(this) { records ->
                records?.let { adapter.submitList(it) }
            }
        }
    }
}
