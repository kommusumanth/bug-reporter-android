package com.example.bugnoteapp;

import android.content.Context;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class CrashLogReader {

    public static String getCrashLog(Context context){

        try {

            File file = new File(context.getFilesDir(),"crash_log.txt");

            if(!file.exists()){
                return "No crash log available.";
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            StringBuilder builder = new StringBuilder();
            String line;

            while((line = reader.readLine()) != null){
                builder.append(line).append("\n");
            }

            reader.close();

            return builder.toString();

        } catch(Exception e){
            return "Error reading crash log.";
        }
    }
}