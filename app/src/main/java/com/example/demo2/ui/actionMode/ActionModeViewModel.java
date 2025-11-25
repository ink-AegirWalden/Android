package com.example.demo2.ui.actionMode;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ActionModeViewModel extends ViewModel {

    private final MutableLiveData<String> mText;
    public ActionModeViewModel(){
        mText = new MutableLiveData<>();
    }

    public LiveData<String> getText() {
        return mText;
    }
}
