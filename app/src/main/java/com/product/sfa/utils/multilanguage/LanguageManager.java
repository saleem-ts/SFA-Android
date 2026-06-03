package com.product.sfa.utils.multilanguage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;

import java.util.Locale;

public class LanguageManager {

    private Context mContext;
    private SharedPreferences sharedPreferences;

    public LanguageManager(Context mContext) {
        this.mContext = mContext;
        sharedPreferences = mContext.getSharedPreferences("LANG",Context.MODE_PRIVATE);
    }

    public void updateResources(String code){

        Locale locale = new Locale(code);
        Locale.setDefault(locale);
        Resources resources = mContext.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration,resources.getDisplayMetrics());
        setLang(code);
    }

    public void setLang(String code){

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("lang",code);
        editor.commit();
    }

    public String  getLang(){
        return  sharedPreferences.getString("lang","en");
    }
}

