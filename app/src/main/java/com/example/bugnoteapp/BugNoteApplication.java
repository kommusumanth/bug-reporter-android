package com.example.bugnoteapp;

import android.app.Application;

public class BugNoteApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        Thread.setDefaultUncaughtExceptionHandler(
                new CrashHandler(getApplicationContext())
        );
    }
}