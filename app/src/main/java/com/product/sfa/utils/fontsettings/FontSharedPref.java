package com.product.sfa.utils.fontsettings;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

public class FontSharedPref {

    private static final String ITEM_CODE_FONT= "itm_code";
    private static final String ITEM_NAME_FONT= "itm_name";
    private static final String PRICE_QTY_FONT= "price_qty";
    private static final String ITEM_FOOTER= "item_footer";

    private static SharedPreferences fontSharedPref;
    private static final String TAG = "fontSharedPref";

    public FontSharedPref() {
    }


    public static void init(Context context) {
        if (fontSharedPref == null) {
            fontSharedPref = context.getSharedPreferences(TAG, Activity.MODE_PRIVATE);
        }
    }

    public static SharedPreferences getFontSharedPref() {
        return fontSharedPref;
    }

    public static void clearSharedPreferences() {
        SharedPreferences.Editor editor = fontSharedPref.edit();
        editor.clear();
        editor.apply();
    }

    public static int getItemCodeFont() {
        return fontSharedPref.getInt(ITEM_CODE_FONT,0);
    }

    public static void setItemCodeFont(int itemCodeFont) {
        SharedPreferences.Editor editor = fontSharedPref.edit();
        editor.putInt(ITEM_CODE_FONT, itemCodeFont);
        editor.apply();
    }


    public static int getItemNameFont() {
        return fontSharedPref.getInt(ITEM_NAME_FONT,0);
    }
    public static void setItemNameFont(int itemNameFont) {
        SharedPreferences.Editor editor = fontSharedPref.edit();
        editor.putInt(ITEM_NAME_FONT, itemNameFont);
        editor.apply();
    }
    public static int getPriceQtyFont() {
        return fontSharedPref.getInt(PRICE_QTY_FONT,0);
    }
    public static void setPriceQtyFont(int priceQtyFont) {
        SharedPreferences.Editor editor = fontSharedPref.edit();
        editor.putInt(PRICE_QTY_FONT, priceQtyFont);
        editor.apply();
    }


    public static int getItemFooterFont() {
        return fontSharedPref.getInt(ITEM_FOOTER,0);
    }
    public static void setItemFooterFont(int itemFooterFont) {
        SharedPreferences.Editor editor = fontSharedPref.edit();
        editor.putInt(ITEM_FOOTER, itemFooterFont);
        editor.apply();
    }














}
