package com.example.lr_2_1;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity{
    @Override
    protected void attachBaseContext(Context newBase) {
        // Получаем сохраненный язык из настроек
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(newBase);
        String lang = prefs.getString("Locale.Helper.Selected.Language", "ru"); // "ru" по умолчанию

        // Применяем язык к контексту
        super.attachBaseContext(LocaleHelper.setLocale(newBase, lang));
    }
}
