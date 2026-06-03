package com.product.sfa.merchandising.ItemPricing;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;

import org.checkerframework.checker.nullness.qual.NonNull;


public class ItemPricingFragmentAdapter extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners{
    Context mContext;
    View view;

     TextView tvItemName, tvItemCode , tvBrandName, tvSellingPriceH , tvSellingPriceM, tvSellingPriceL;

     EditText etRetailPriceH , etRetailPriceM, etRetailPriceL;

     ImageView ivAddNew;

     Button btnSubmit, btnCancel;

     Spinner spUomH, spUomM, spUomL;

    SpinnerAdapterUOM spUomHAdapter;
    SpinnerAdapterUOM spUomMAdapter;
    SpinnerAdapterUOM spUomLAdapter;


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";


    private String mParam1;
    private String mParam2;

    public ItemPricingFragmentAdapter() {
        // Required empty public constructor
    }


    public void onDismiss(@NonNull DialogInterface dialog) {

        FragmentManager fragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        if (fragmentManager.getBackStackEntryCount() > 0)
            fragmentManager.popBackStack();
        fragmentTransaction.commit();
        super.onDismiss(dialog);
    }
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;

    }
    public static ItemPricingFragmentAdapter newInstance(String param1, String param2) {
        ItemPricingFragmentAdapter fragment = new ItemPricingFragmentAdapter();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Cast();
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.adapter_item_pricing_fragment, container, false);
    }

    private void Cast() {
        try {

            tvItemCode = view.findViewById(R.id.tv_item_code_value_Item_Pricing_Fragment);
            tvItemName = view.findViewById(R.id.tv_item_name_Item_Pricing_Fragment);
            tvBrandName = view.findViewById(R.id.tv_Brand_name_value_item_pricing_fragment);
            spUomH = view.findViewById(R.id.sp_uom_higher_pack_one_Item_pricing_fragment);
            tvSellingPriceH = view.findViewById(R.id.tv_higher_uom_selling_price_pack_one_Item_pricing_fragment);
            etRetailPriceH = view.findViewById(R.id.et_Higher_Retail_price_pack_one_item_pricing);
            ivAddNew = view.findViewById(R.id.iv_add_new_Item_pricing_fragment);
            btnSubmit = view.findViewById(R.id.btn_add_item_submit_item_pricing_fragment);
            btnCancel = view.findViewById(R.id.btn_add_item_cancel_item_pricing_fragment);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}