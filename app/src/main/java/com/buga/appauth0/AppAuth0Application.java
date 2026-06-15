package com.buga.appauth0;

import android.app.Application;

import com.google.android.material.color.DynamicColors;

public class AppAuth0Application extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        DynamicColors.applyToActivitiesIfAvailable(this);
    }
}
