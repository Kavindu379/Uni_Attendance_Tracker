package com.kavindu.attendance

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kavindu.attendance.databinding.ItemAttendanceRecordBinding
import java.text.SimpleDateFormat
import java.util.*

class AttendanceRecordAdapter : ListAdapter<AttendanceRecord, AttendanceRecordAdapter.AttendanceRecordViewHolder>(AttendanceRecordDiffCallback) {

    inner class AttendanceRecordViewHolder(private val binding: ItemAttendanceRecordBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

        fun bind(record: AttendanceRecord) {
            binding.tvDate.text = dateFormat.format(Date(record.date))
            binding.tvStatus.text = record.status
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AttendanceRecordViewHolder {
        val binding = ItemAttendanceRecordBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AttendanceRecordViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AttendanceRecordViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object AttendanceRecordDiffCallback : DiffUtil.ItemCallback<AttendanceRecord>() {
        override fun areItemsTheSame(oldItem: AttendanceRecord, newItem: AttendanceRecord): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: AttendanceRecord, newItem: AttendanceRecord): Boolean {
            return oldItem == newItem
        }
    }
}