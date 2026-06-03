package com.product.sfa.utils.fontsettings;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

public class FontFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners {

    Context mContext;
    View view;
    RelativeLayout rlSmall, rlMedium, rlLarge,rlExtraLarge;
    ImageView ivSmallSelected, ivSmallUnSelect, ivMediumSelect, ivMediumUnSelect, ivLargeSelect, ivLargeUnselect, ivExtraLargeSelect, ivExtraLargeUnselect;
    int selectedRadio = 0;
    ImageView ivCancel;
    private static String itemCode = "itemCode";
    private static String itemName = "itemName";
    private static String priceQty = "priceQty";
    private static String itemFooter = "itemFooter";
    String fontVariant;
    TextView tvFontSize;
    FontFragmentListener listener;
    public FontFragment() {

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        this.listener = (FontFragmentListener) context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {

            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_font, container, false);
        getDialog().setCanceledOnTouchOutside(true);
        fontVariant = getArguments().getString("fontVariant");

        ivSmallSelected = view.findViewById(R.id.iv_small_selected);
        ivSmallUnSelect = view.findViewById(R.id.iv_small_un_selected);
        ivMediumSelect = view.findViewById(R.id.iv_medium_select);
        ivMediumUnSelect = view.findViewById(R.id.iv_medium_un_select);
        ivLargeSelect = view.findViewById(R.id.iv_large_select);
        ivLargeUnselect = view.findViewById(R.id.iv_large_un_select);
        ivExtraLargeSelect = view.findViewById(R.id.iv_extra_large_select);
        ivExtraLargeUnselect = view.findViewById(R.id.iv_extra_large_un_select);
        rlSmall = view.findViewById(R.id.rl_small);
        rlMedium = view.findViewById(R.id.rl_Medium);
        rlLarge = view.findViewById(R.id.rl_Large);
        rlExtraLarge = view.findViewById(R.id.rl_ExtraLarge);
        tvFontSize = view.findViewById(R.id.tv_font_size);
        ivCancel = view.findViewById(R.id.iv_close_font_size);

        initView();
        return view;
    }

    public void initView() {
        if (fontVariant.equals(itemCode)) {
            selectedRadio = FontSharedPref.getItemCodeFont();
            tvFontSize.setText(getResources().getString(R.string.Font_Size_Item_Code));
        } else if (fontVariant.equals(itemName)) {
            selectedRadio = FontSharedPref.getItemNameFont();
            tvFontSize.setText(getResources().getString(R.string.Font_Size_Item_Name));
        }else if (fontVariant.equals(priceQty)) {
            selectedRadio = FontSharedPref.getPriceQtyFont();
            tvFontSize.setText(getResources().getString(R.string.Font_Size_Price_qty));
        }else if (fontVariant.equals(itemFooter)) {
            selectedRadio = FontSharedPref.getItemFooterFont();
            tvFontSize.setText(getResources().getString(R.string.Font_Size_item_footer));
        }

        toggleRadiobutton(selectedRadio);

        rlSmall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(selectedRadio != 0){
                    selectedRadio = 0;
                    if (fontVariant.equals(itemCode)) {
                        FontSharedPref.setItemCodeFont(selectedRadio);
                    } else if (fontVariant.equals(itemName)) {
                        FontSharedPref.setItemNameFont(selectedRadio);
                    }else if (fontVariant.equals(priceQty)) {
                        FontSharedPref.setPriceQtyFont(selectedRadio);
                    }else if (fontVariant.equals(itemFooter)) {
                        FontSharedPref.setItemFooterFont(selectedRadio);
                    }
                    toggleRadiobutton(selectedRadio);
                    listener.onClick();
                    dismiss();
                }
            }
        });
        rlMedium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(selectedRadio != 1){
                    selectedRadio = 1;
                    if (fontVariant.equals(itemCode)) {
                        FontSharedPref.setItemCodeFont(selectedRadio);
                    } else if (fontVariant.equals(itemName)) {
                        FontSharedPref.setItemNameFont(selectedRadio);
                    }else if(fontVariant.equals(priceQty)){
                        FontSharedPref.setPriceQtyFont(selectedRadio);
                    }else if(fontVariant.equals(itemFooter)){
                        FontSharedPref.setItemFooterFont(selectedRadio);
                    }
                    toggleRadiobutton(selectedRadio);
                    listener.onClick();
                    dismiss();
                }
            }
        });
        rlLarge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(selectedRadio != 2){
                    selectedRadio = 2;
                    if (fontVariant.equals(itemCode)) {
                        FontSharedPref.setItemCodeFont(selectedRadio);
                    } else if (fontVariant.equals(itemName)) {
                        FontSharedPref.setItemNameFont(selectedRadio);
                    }else if (fontVariant.equals(priceQty)) {
                        FontSharedPref.setPriceQtyFont(selectedRadio);
                    }else if (fontVariant.equals(itemFooter)) {
                        FontSharedPref.setItemFooterFont(selectedRadio);
                    }
                    toggleRadiobutton(selectedRadio);
                    listener.onClick();
                    dismiss();
                }
            }
        });
        rlExtraLarge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(selectedRadio != 3){
                    selectedRadio = 3;
                    if (fontVariant.equals(itemCode)) {
                        FontSharedPref.setItemCodeFont(selectedRadio);
                    } else if (fontVariant.equals(itemName)) {
                        FontSharedPref.setItemNameFont(selectedRadio);
                    }else if (fontVariant.equals(priceQty)) {
                        FontSharedPref.setPriceQtyFont(selectedRadio);
                    }else if (fontVariant.equals(itemFooter)) {
                        FontSharedPref.setItemFooterFont(selectedRadio);
                    }
                    toggleRadiobutton(selectedRadio);
                    listener.onClick();
                    dismiss();
                }
            }
        });
        ivCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void toggleRadiobutton(int pos) {
        if (pos == 0) {
            ivSmallSelected.setVisibility(View.VISIBLE);
            ivSmallUnSelect.setVisibility(View.INVISIBLE);
            ivLargeSelect.setVisibility(View.INVISIBLE);
            ivLargeUnselect.setVisibility(View.VISIBLE);
            ivMediumSelect.setVisibility(View.INVISIBLE);
            ivMediumUnSelect.setVisibility(View.VISIBLE);
            ivExtraLargeSelect.setVisibility(View.INVISIBLE);
            ivExtraLargeUnselect.setVisibility(View.VISIBLE);
        } else if (pos == 1) {
            ivSmallSelected.setVisibility(View.INVISIBLE);
            ivSmallUnSelect.setVisibility(View.VISIBLE);
            ivLargeSelect.setVisibility(View.INVISIBLE);
            ivLargeUnselect.setVisibility(View.VISIBLE);
            ivMediumSelect.setVisibility(View.VISIBLE);
            ivMediumUnSelect.setVisibility(View.INVISIBLE);
            ivExtraLargeSelect.setVisibility(View.INVISIBLE);
            ivExtraLargeUnselect.setVisibility(View.VISIBLE);
        } else if (pos == 2) {
            ivSmallSelected.setVisibility(View.INVISIBLE);
            ivSmallUnSelect.setVisibility(View.VISIBLE);
            ivLargeSelect.setVisibility(View.VISIBLE);
            ivLargeUnselect.setVisibility(View.INVISIBLE);
            ivMediumSelect.setVisibility(View.INVISIBLE);
            ivMediumUnSelect.setVisibility(View.VISIBLE);
            ivExtraLargeSelect.setVisibility(View.INVISIBLE);
            ivExtraLargeUnselect.setVisibility(View.VISIBLE);
        } else if (pos == 3) {
            ivSmallSelected.setVisibility(View.INVISIBLE);
            ivSmallUnSelect.setVisibility(View.VISIBLE);
            ivLargeSelect.setVisibility(View.INVISIBLE);
            ivLargeUnselect.setVisibility(View.VISIBLE);
            ivMediumSelect.setVisibility(View.INVISIBLE);
            ivMediumUnSelect.setVisibility(View.VISIBLE);
            ivExtraLargeSelect.setVisibility(View.VISIBLE);
            ivExtraLargeUnselect.setVisibility(View.INVISIBLE);
        }else if (pos == 4) {
            ivSmallSelected.setVisibility(View.INVISIBLE);
            ivSmallUnSelect.setVisibility(View.VISIBLE);
            ivLargeSelect.setVisibility(View.INVISIBLE);
            ivLargeUnselect.setVisibility(View.VISIBLE);
            ivMediumSelect.setVisibility(View.INVISIBLE);
            ivMediumUnSelect.setVisibility(View.VISIBLE);
            ivExtraLargeSelect.setVisibility(View.VISIBLE);
            ivExtraLargeUnselect.setVisibility(View.INVISIBLE);
        }
    }


}
