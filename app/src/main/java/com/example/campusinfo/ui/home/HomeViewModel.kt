package com.example.campusinfo.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.campusinfo.model.Announcement

class HomeViewModel : ViewModel() {
    private val _announcements = MutableLiveData<List<Announcement>>()
    val announcements: LiveData<List<Announcement>> = _announcements

    init {
        loadAnnouncements()
    }

    private fun loadAnnouncements() {
        val list = listOf(
            Announcement(1, "Seminar Teknologi 2024", "10 Okt 2024", "Seminar teknologi terbaru di Auditorium Universitas Pertamina."),
            Announcement(2, "Lomba Karya Tulis Ilmiah", "15 Okt 2024", "Pendaftaran LKTI tingkat nasional telah dibuka."),
            Announcement(3, "Beasiswa Prestasi Semester Ganjil", "20 Okt 2024", "Informasi mengenai beasiswa prestasi bagi mahasiswa aktif."),
            Announcement(4, "Workshop Android Development", "25 Okt 2024", "Belajar membangun aplikasi Android modern dengan Kotlin."),
            Announcement(5, "Pameran Seni Kampus", "30 Okt 2024", "Menampilkan karya terbaik dari mahasiswa desain.")
        )
        _announcements.value = list
    }
}
