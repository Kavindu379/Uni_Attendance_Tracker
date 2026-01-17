package com.kavindu.attendance

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kavindu.attendance.databinding.ItemAttendanceRecordBinding
import java.text.SimpleDateFormat
import java.util.*

class AttendanceRecordAdapter : ListAdapter<AttendanceRecordWithSubject, AttendanceRecordAdapter.AttendanceRecordViewHolder>(AttendanceRecordDiffCallback) {

    inner class AttendanceRecordViewHolder(private val binding: ItemAttendanceRecordBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

        fun bind(recordWithSubject: AttendanceRecordWithSubject) {
            binding.tvSubjectName.text = recordWithSubject.subject.name
            binding.tvDate.text = dateFormat.format(Date(recordWithSubject.attendanceRecord.date))
            binding.tvStatus.text = recordWithSubject.attendanceRecord.status
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AttendanceRecordViewHolder {
        val binding = ItemAttendanceRecordBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AttendanceRecordViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AttendanceRecordViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object AttendanceRecordDiffCallback : DiffUtil.ItemCallback<AttendanceRecordWithSubject>() {
        override fun areItemsTheSame(oldItem: AttendanceRecordWithSubject, newItem: AttendanceRecordWithSubject): Boolean {
            return oldItem.attendanceRecord.id == newItem.attendanceRecord.id
        }

        override fun areContentsTheSame(oldItem: AttendanceRecordWithSubject, newItem: AttendanceRecordWithSubject): Boolean {
            return oldItem == newItem
        }
    }
}