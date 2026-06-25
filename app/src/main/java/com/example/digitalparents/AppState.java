package com.example.digitalparents;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatDelegate;
import java.util.Locale;

public class AppState {
    private static AppState instance;

    // Preferences Keys
    private static final String PREFS_NAME = "DigiParentsPrefs";
    private static final String KEY_LANG = "language";
    private static final String KEY_DARK_MODE = "dark_mode";
    private static final String KEY_LOGGED_IN = "logged_in";

    private String language = "en"; // "en" or "mr"
    private boolean isDarkMode = false;
    private boolean isLoggedIn = false;

    // Student Info (Mock Data)
    public static final String STUDENT_NAME = "Rahul Sharma";
    public static final String STUDENT_CLASS = "10th A";
    public static final String STUDENT_ROLL = "25";
    public static final String ACADEMIC_YEAR = "2025-26";
    public static final String SCHOOL_NAME = "Little Flowers High School";
    public static final String PARENT_NAME = "Amit Sharma";
    public static final String PARENT_MOBILE = "+91 98765 43210";
    public static final String PARENT_EMAIL = "amit.sharma@example.com";

    private AppState() {}

    public static synchronized AppState getInstance() {
        if (instance == null) {
            instance = new AppState();
        }
        return instance;
    }

    public void init(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        language = prefs.getString(KEY_LANG, "en");
        isDarkMode = prefs.getBoolean(KEY_DARK_MODE, false);
        isLoggedIn = prefs.getBoolean(KEY_LOGGED_IN, false);
        
        applyTheme();
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(Context context, String lang) {
        this.language = lang;
        SharedPreferences.Editor editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        editor.putString(KEY_LANG, lang);
        editor.apply();
        applyLocale(context);
    }

    public boolean isDarkMode() {
        return isDarkMode;
    }

    public void setDarkMode(Context context, boolean darkMode) {
        this.isDarkMode = darkMode;
        SharedPreferences.Editor editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        editor.putBoolean(KEY_DARK_MODE, darkMode);
        editor.apply();
        applyTheme();
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void setLoggedIn(Context context, boolean loggedIn) {
        this.isLoggedIn = loggedIn;
        SharedPreferences.Editor editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        editor.putBoolean(KEY_LOGGED_IN, loggedIn);
        editor.apply();
    }

    public void applyTheme() {
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
    }

    public Context applyLocale(Context context) {
        Locale locale = new Locale(language);
        Locale.setDefault(locale);
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration);
    }
}
