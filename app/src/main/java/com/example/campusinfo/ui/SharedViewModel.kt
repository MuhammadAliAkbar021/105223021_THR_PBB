package com.example.campusinfo.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.campusinfo.model.Announcement

class SharedViewModel : ViewModel() {
    private val _lastViewedAnnouncement = MutableLiveData<Announcement>()
    val lastViewedAnnouncement: LiveData<Announcement> = _lastViewedAnnouncement

    fun setLastViewedAnnouncement(announcement: Announcement) {
        _lastViewedAnnouncement.value = announcement
    }
}
