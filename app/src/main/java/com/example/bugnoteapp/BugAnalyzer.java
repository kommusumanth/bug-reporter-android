package com.example.bugnoteapp;

public class BugAnalyzer {

    public static String analyze(String description){

        if(description == null || description.isEmpty()){
            return "No bug description provided.";
        }

        description = description.toLowerCase();

        if(description.contains("crash") ||
                description.contains("exception")){

            return "Problem: App crash detected.\n\nSuggested Fix: Check for NullPointerException, array index issues or invalid object references.";
        }

        if(description.contains("login") ||
                description.contains("signin")){

            return "Problem: Login not working.\n\nSuggested Fix: Verify authentication API, validate credentials and check server response.";
        }

        if(description.contains("network") ||
                description.contains("internet")){

            return "Problem: Network issue.\n\nSuggested Fix: Check INTERNET permission and verify API connectivity.";
        }

        if(description.contains("slow") ||
                description.contains("lag")){

            return "Problem: Performance issue.\n\nSuggested Fix: Avoid heavy operations on main thread and optimize loops.";
        }

        if(description.contains("button") ||
                description.contains("click")){

            return "Problem: UI interaction issue.\n\nSuggested Fix: Verify click listeners and ensure correct view IDs.";
        }

        return "Problem unclear.\n\nSuggested Fix: Check logs, reproduce bug and analyze stack trace.";
    }
}