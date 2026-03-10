package com.example.bugnoteapp;

import android.net.Uri;

public class Bug {

    String title;
    String comment;
    String analysis;
    String date;
    String device;
    String priority;
    String status;
    String crashLog;

    Uri screenshot;
    Uri pdf;
    Uri video;

    public Bug(String title,
               String comment,
               String analysis,
               String date,
               String device,
               Uri screenshot,
               Uri pdf,
               Uri video,
               String priority,
               String crashLog){

        this.title = title;
        this.comment = comment;
        this.analysis = analysis;
        this.date = date;
        this.device = device;

        this.screenshot = screenshot;
        this.pdf = pdf;
        this.video = video;

        this.priority = priority;
        this.crashLog = crashLog;

        this.status = "OPEN";
    }

    public String getTitle(){ return title; }
    public String getComment(){ return comment; }
    public String getAnalysis(){ return analysis; }
    public String getDate(){ return date; }
    public String getDevice(){ return device; }
    public String getPriority(){ return priority; }
    public String getStatus(){ return status; }
    public String getCrashLog(){ return crashLog; }

    public void setStatus(String status){
        this.status = status;
    }
}