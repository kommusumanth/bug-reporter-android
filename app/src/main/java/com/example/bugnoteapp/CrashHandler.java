package com.example.bugnoteapp;

import android.content.Context;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;

public class CrashHandler implements Thread.UncaughtExceptionHandler {

    Context context;

    public CrashHandler(Context context){
        this.context = context;
    }

    @Override
    public void uncaughtException(Thread thread, Throwable throwable) {

        try {

            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);

            throwable.printStackTrace(pw);

            String stackTrace = sw.toString();

            File file = new File(context.getFilesDir(),"crash_log.txt");

            FileWriter writer = new FileWriter(file,true);

            writer.write("\n\n----- APP CRASH -----\n");
            writer.write(stackTrace);

            writer.close();

        } catch(Exception e){
            e.printStackTrace();
        }

        android.os.Process.killProcess(android.os.Process.myPid());
        System.exit(1);
    }
}