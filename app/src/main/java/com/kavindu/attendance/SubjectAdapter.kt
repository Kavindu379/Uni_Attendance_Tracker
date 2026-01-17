package com.kavindu.attendance

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kavindu.attendance.databinding.ItemSubjectBinding

class SubjectAdapter(
    private val onPresentClick: (Subject) -> Unit,
    private val onAbsentClick: (Subject) -> Unit,
    private val onUndoPresentClick: (Subject) -> Unit,
    private val onUndoAbsentClick: (Subject) -> Unit,
    private val onDeleteClick: (Subject) -> Unit,
    private val onItemClick: (Subject) -> Unit
) : ListAdapter<Subject, SubjectAdapter.SubjectViewHolder>(SubjectDiffCallback) {

    inner class SubjectViewHolder(private val binding: ItemSubjectBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(subject: Subject) {
            binding.tvSubjectName.text = subject.name
            binding.tvStats.text =
                "Attended: ${subject.attendedClasses} / Total: ${subject.totalClasses}"

            val percentage = if (subject.totalClasses > 0) {
                (subject.attendedClasses.toFloat() / subject.totalClasses.toFloat()) * 100
            } else {
                0f
            }
            binding.tvPercentage.text = "${"%.1f".format(percentage)}%"
            binding.progressBar.progress = percentage.toInt()

            // Eligibility Logic
            if (percentage >= 80) {
                val percentageAfterMissingOne = if (subject.totalClasses + 1 > 0) {
                    (subject.attendedClasses.toFloat() / (subject.totalClasses + 1).toFloat()) * 100
                } else {
                    0f
                }
                if (percentageAfterMissingOne >= 80) {
                    binding.tvEligibilityStatus.text = "Eligible"
                    binding.tvEligibilityStatus.setTextColor(Color.GREEN)
                    binding.tvClassesNeeded.visibility = View.GONE
                } else {
                    binding.tvEligibilityStatus.text = "Eligible (At Risk)"
                    binding.tvEligibilityStatus.setTextColor(Color.parseColor("#FFC107")) // Amber
                    binding.tvClassesNeeded.visibility = View.VISIBLE
                    binding.tvClassesNeeded.text = "Cannot miss the next class"
                }
            } else {
                binding.tvEligibilityStatus.text = "Not Eligible"
                binding.tvEligibilityStatus.setTextColor(Color.RED)
                binding.tvClassesNeeded.visibility = View.VISIBLE

                val classesNeeded = (0.80 * subject.totalClasses - subject.attendedClasses) / 0.20
                val roundedClassesNeeded = kotlin.math.ceil(classesNeeded).toInt()
                if (roundedClassesNeeded > 0) {
                    binding.tvClassesNeeded.text = "Attend the next $roundedClassesNeeded classes to be eligible"
                } else {
                    binding.tvClassesNeeded.visibility = View.GONE
                }
            }

            binding.btnPresent.setOnClickListener {
                onPresentClick(subject)
            }

            binding.btnAbsent.setOnClickListener {
                onAbsentClick(subject)
            }

            binding.btnUndoPresent.setOnClickListener {
                onUndoPresentClick(subject)
            }

            binding.btnUndoAbsent.setOnClickListener {
                onUndoAbsentClick(subject)
            }

            binding.root.setOnClickListener {
                onItemClick(subject)
            }

            binding.root.setOnLongClickListener {
                onDeleteClick(subject)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val binding =
            ItemSubjectBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SubjectViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object SubjectDiffCallback : DiffUtil.ItemCallback<Subject>() {
        override fun areItemsTheSame(oldItem: Subject, newItem: Subject): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Subject, newItem: Subject): Boolean {
            return oldItem == newItem
        }
    }
}