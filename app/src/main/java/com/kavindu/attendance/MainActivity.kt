package com.kavindu.attendance

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.kavindu.attendance.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: SubjectAdapter
    private val subjectViewModel: SubjectViewModel by viewModels {
        SubjectViewModelFactory((application as AttendanceApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = SubjectAdapter(
            onPresentClick = { subject ->
                val updatedSubject = subject.copy(
                    attendedClasses = subject.attendedClasses + 1,
                    totalClasses = subject.totalClasses + 1
                )
                subjectViewModel.insert(updatedSubject)
            },
            onAbsentClick = { subject ->
                val updatedSubject = subject.copy(
                    totalClasses = subject.totalClasses + 1
                )
                subjectViewModel.insert(updatedSubject)
            },
            onUndoPresentClick = { subject ->
                if (subject.attendedClasses > 0 && subject.totalClasses > 0) {
                    val updatedSubject = subject.copy(
                        attendedClasses = subject.attendedClasses - 1,
                        totalClasses = subject.totalClasses - 1
                    )
                    subjectViewModel.insert(updatedSubject)
                }
            },
            onUndoAbsentClick = { subject ->
                if (subject.totalClasses > subject.attendedClasses) {
                    val updatedSubject = subject.copy(
                        totalClasses = subject.totalClasses - 1
                    )
                    subjectViewModel.insert(updatedSubject)
                }
            },
            onDeleteClick = { subject ->
                showDeleteDialog(subject)
            },
            onItemClick = { subject ->
                val intent = Intent(this, SubjectDetailsActivity::class.java).apply {
                    putExtra("subjectName", subject.name)
                    putExtra("attendedClasses", subject.attendedClasses)
                    putExtra("totalClasses", subject.totalClasses)
                }
                startActivity(intent)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        subjectViewModel.allSubjects.observe(this) { subjects ->
            subjects?.let { adapter.submitList(it) }
        }

        binding.fabAdd.setOnClickListener {
            showAddSubjectDialog()
        }
    }

    private fun showAddSubjectDialog() {
        val input = EditText(this)
        AlertDialog.Builder(this)
            .setTitle("Add New Subject")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val name = input.text.toString()
                if (name.isNotEmpty()) {
                    val newSubject = Subject(name = name)
                    subjectViewModel.insert(newSubject)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteDialog(subject: Subject) {
        AlertDialog.Builder(this)
            .setTitle("Delete ${subject.name}?")
            .setPositiveButton("Delete") { _, _ ->
                subjectViewModel.delete(subject)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}