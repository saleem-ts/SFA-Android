package com.product.sfa.customer.customeroperation.collection;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

public class ItemPriceFragment extends DialogFragmentChild {


    View view;
    TextView tvHigherUom,tvLowerUom,tvHigherPrice,tvHigherSellingPrice,tvLowerPrice,tvLowerSellingPrice;
    EditText etHigherNewPrice,etLowerNewPrice;
    Button btnConfirm;
    Context mContext;
    ImageView ivClose;
    String hUom,lUom,itemId,higherSellingPrice,lowerSellingPrice,hLimit,lLimit;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.CENTER | Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        try {
            RouteItemsSelUOMTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_item_price, container, false);
            Bundle bundle = getArguments();
            if (bundle != null) {
                hUom = bundle.getString("hUom");
                lUom = bundle.getString("lUom");
                itemId = bundle.getString("itemId");
                higherSellingPrice = bundle.getString("higherPrice");
                lowerSellingPrice = bundle.getString("lowerPrice");
            }
            cast(view);
            getData();
            initView();
            listeners();
            canculatePrice();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;
    }

    private void canculatePrice() {
        try {
            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);
            Double higherPercent = Double.parseDouble(higherSellingPrice) / Double.parseDouble(hLimit);
            Double lowerPercent = Double.parseDouble(lowerSellingPrice) / Double.parseDouble(lLimit);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    private void getData() {

    }


    private void initView() {
        try {
            tvHigherUom.setText(RouteItemsSelUOMTableAdapter.getUomHigher(itemId, hUom));
            tvLowerUom.setText(RouteItemsSelUOMTableAdapter.getUomHigher(itemId, lUom));
            tvHigherPrice.setText(RouteItemsSelUOMTableAdapter.getUomPrice(itemId, hUom));
            tvLowerPrice.setText(RouteItemsSelUOMTableAdapter.getUomPrice(itemId, lUom));
            tvHigherSellingPrice.setText(higherSellingPrice);
            tvLowerSellingPrice.setText(lowerSellingPrice);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void cast(View view) {
        try {
            tvHigherUom = view.findViewById(R.id.tv_higher_uom_name);
            tvLowerUom = view.findViewById(R.id.tv_lower_uom_name);
            tvHigherPrice = view.findViewById(R.id.tv_higher_normal_price_value);
            tvLowerPrice = view.findViewById(R.id.tv_lower_normal_price_value);
            tvHigherSellingPrice = view.findViewById(R.id.tv_higher_selling_price_value);
            tvLowerSellingPrice = view.findViewById(R.id.tv_lower_selling_price_value);
            etHigherNewPrice = view.findViewById(R.id.et_new_higher_price);
            etLowerNewPrice = view.findViewById(R.id.et_new_lower_price);
            btnConfirm = view.findViewById(R.id.btn_confirm);
            ivClose = view.findViewById(R.id.iv_close);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    private void listeners() {
        ivClose.setOnClickListener(v -> {
            dismiss();
        });
    }
}