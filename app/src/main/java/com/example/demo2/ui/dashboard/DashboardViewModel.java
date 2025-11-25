package com.example.demo2.ui.dashboard;

import android.app.AlertDialog;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DashboardViewModel extends ViewModel {

    public final MutableLiveData<String> mText;

    public DashboardViewModel() {
        mText = new MutableLiveData<>();
       // mText.setValue("This is dashboard fragment");


    }

    public LiveData<String> getText() {
        return mText;
    }
}