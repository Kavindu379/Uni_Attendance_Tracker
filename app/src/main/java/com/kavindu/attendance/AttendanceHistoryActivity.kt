package com.kavindu.attendance

import android.os.Bundle
import android.view.View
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
    private val subjectViewModel: SubjectViewModel by viewModels {
        SubjectViewModelFactory((application as AttendanceApplication).subjectRepository)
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
            binding.summaryLayout.visibility = View.VISIBLE
            viewModel.getRecordsWithSubjectForSubject(subjectId).observe(this) { records ->
                records?.let { adapter.submitList(it) }
            }
            subjectViewModel.getSubjectById(subjectId).observe(this) { subject ->
                subject?.let {
                    binding.tvSubjectName.text = it.name
                    val percentage = if (it.totalClasses > 0) {
                        (it.attendedClasses.toFloat() / it.totalClasses.toFloat()) * 100
                    } else {
                        0f
                    }
                    binding.tvAttendanceSummary.text = "Attended: ${it.attendedClasses} / Total: ${it.totalClasses} (${String.format("%.1f", percentage)}%)"
                }
            }
        } else {
            binding.summaryLayout.visibility = View.GONE
            viewModel.getAllRecordsWithSubject().observe(this) { records ->
                records?.let { adapter.submitList(it) }
            }
        }
    }
}
