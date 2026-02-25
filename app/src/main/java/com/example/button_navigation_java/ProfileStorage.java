package com.example.button_navigation_java;

import android.content.Context;
import android.content.SharedPreferences;

public class ProfileStorage {
    private static final String PREFS = "perfil_prefs";
    private static final String KEY_NOMBRE = "nombre";
    private static final String KEY_FOTO_URI = "foto_uri";

    public static void save(Context context, String nombre, String fotoUri) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit()
                .putString(KEY_NOMBRE, nombre)
                .putString(KEY_FOTO_URI, fotoUri)
                .apply();
    }

    public static String getNombre(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getString(KEY_NOMBRE, "");
    }

    public static String getFotoUri(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getString(KEY_FOTO_URI, "");
    }
}