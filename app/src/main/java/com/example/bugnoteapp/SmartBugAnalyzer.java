package com.example.bugnoteapp;

public class SmartBugAnalyzer {

    public static String analyze(String description, String crashLog){

        if(description == null){
            description = "";
        }

        description = description.toLowerCase();

        if(description.contains("crash") || crashLog.contains("exception")){
            return "Problem: Application crash detected.\n\n"
                    + "Possible Cause:\n"
                    + "- NullPointerException\n"
                    + "- Invalid object reference\n\n"
                    + "Suggested Fix:\n"
                    + "- Check object initialization\n"
                    + "- Add null checks before usage.";
        }

        if(description.contains("login")){
            return "Problem: Login failure.\n\n"
                    + "Possible Cause:\n"
                    + "- Authentication API issue\n\n"
                    + "Suggested Fix:\n"
                    + "- Verify login API response.";
        }

        if(description.contains("network")){
            return "Problem: Network issue.\n\n"
                    + "Suggested Fix:\n"
                    + "- Check INTERNET permission\n"
                    + "- Verify API connectivity.";
        }

        if(description.contains("slow")){
            return "Problem: Performance issue.\n\n"
                    + "Suggested Fix:\n"
                    + "- Move heavy tasks to background thread.";
        }

        if(description.contains("button") || description.contains("click")){
            return "Problem: UI click issue.\n\n"
                    + "Suggested Fix:\n"
                    + "- Check setOnClickListener implementation.";
        }

        return "Problem unclear.\n\n"
                + "Suggested Fix:\n"
                + "- Reproduce the bug\n"
                + "- Check logs and stack trace.";
    }
}