package com.kavindu.attendance

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kavindu.attendance.databinding.ActivitySubjectDetailsBinding

class SubjectDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubjectDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubjectDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val subjectName = intent.getStringExtra("subjectName")
        val attendedClasses = intent.getIntExtra("attendedClasses", 0)
        val totalClasses = intent.getIntExtra("totalClasses", 0)

        binding.tvSubjectNameDetails.text = subjectName
        binding.tvAttendedClasses.text = "Attended Classes: $attendedClasses"
        binding.tvTotalClasses.text = "Total Classes: $totalClasses"

        val percentage = if (totalClasses > 0) {
            (attendedClasses.toFloat() / totalClasses.toFloat()) * 100
        } else {
            0f
        }
        binding.tvPercentageDetails.text = "Percentage: ${"%.1f".format(percentage)}%"
    }
}