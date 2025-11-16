package com.example.wealthwiseapplication;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class StorageUtils {

    private static final String PREF_NAME = "WealthWiseData";
    private static final String KEY_INVESTMENTS = "investments";

    public static void saveInvestments(Context context, List<Investment> investments) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(investments);
        editor.putString(KEY_INVESTMENTS, json);
        editor.apply();
    }

    public static List<Investment> loadInvestments(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_INVESTMENTS, null);
        Type type = new TypeToken<ArrayList<Investment>>() {}.getType();
        if (json != null) {
            return new Gson().fromJson(json, type);
        } else {
            return new ArrayList<>();
        }
    }
}

