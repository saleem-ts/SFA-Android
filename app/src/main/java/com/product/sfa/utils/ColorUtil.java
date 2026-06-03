package com.product.sfa.utils;

import android.graphics.Color;

public class ColorUtil {

    public static String[] GET_HEX_COLORS() {
        return new String[]{
                "#7BD0EB", "#7BD0EB", "#7BD0EB", "#7BD0EB", "#7BD0EB"
        };
    }

    public static String[] GET_HEX_RED_COLORS() {
        return new String[]{
                "#FF0000", "#FF0000", "#FF0000", "#FF0000", "#FF0000"
        };
    }

    public static String[] GET_HEX_GREEN_COLORS() {
        return new String[]{
                "#008000", "#008000", "#008000", "#008000", "#008000"
        };
    }





    /**
     * This method returns a color from string type hex code
     * */
    public int getColor(String hexCode) {
        return Color.parseColor(hexCode);
    }

    /**
     * This method returns a int color from given position
     * */
    public static int getColorFromHEXCOLORS(int pos) {
        return Color.parseColor(GET_HEX_COLORS()[pos % GET_HEX_COLORS().length]);
    }
    public static int getColorFromHEXREDCOLORS(int pos) {
        return Color.parseColor(GET_HEX_RED_COLORS()[pos % GET_HEX_COLORS().length]);
    }
    public static int getColorFromHEXGREENCOLORS(int pos) {
        return Color.parseColor(GET_HEX_GREEN_COLORS()[pos % GET_HEX_COLORS().length]);
    }


}
