package com.product.sfa.customer.customeroperation.customerprofile;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;


public class CustomerListUomFragment extends DialogFragmentChild {

    TextView tvItemName, tvItemCode;
    RecyclerView rvDetail;
    Button btnConfirm;
    ArrayList<OutOfStockDBModel> list;
    CustomerListUomAdapter adapter;
    Context mContext;
    String prd_ID, prd_Name, prd_NameArabic, prd_Code,customer_id;
    View view;
    LanguageManager languageManager;
    String[] uom = {"CS", "PC", "DZ", "OT"};

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }


    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        try {
            view = inflater.inflate(R.layout.fragment_customer_list_uom, container, false);
            RouteItemsSelUOMTableAdapter.init(mContext);
            getIntentData();
            initView(view);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;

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
                .isCancelable(false)
                .show();
    }

    private void initView(View view) {
        try {
            cast(view);
            initRecyclerView();
            getUOMData();
            listener();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void getIntentData() {

        Bundle bundle = getArguments();
        prd_ID = bundle.getString("prd_ID", prd_ID);
        prd_Name = bundle.getString("prd_Name", prd_Name);
        prd_NameArabic = bundle.getString("prd_NameArabic", prd_NameArabic);
        prd_Code = bundle.getString("prd_Code", prd_Code);
        customer_id= bundle.getString("customer_id", customer_id);
       // prd_ID = getArguments().getString("prd_ID");
//        prd_Name = getArguments().getString("prd_Name");
//        prd_NameArabic = getArguments().getString("prd_NameArabic");
//        prd_Code = getArguments().getString("prd_Code");

    }

    private void cast(View view) {
        try {

            tvItemCode = view.findViewById(R.id.tv_item_code);
            tvItemName = view.findViewById(R.id.tv_item_name);
            btnConfirm = view.findViewById(R.id.btn_confirm);
            list = new ArrayList<>();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void listener() {

        btnConfirm.setOnClickListener(v -> {
            dismiss();
        });
    }

    private void initRecyclerView() {
        try {

            rvDetail = view.findViewById(R.id.rv_detail);
            rvDetail.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
            adapter = new CustomerListUomAdapter(getContext(), list);
            rvDetail.setAdapter(adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }


    }

    private void getUOMData() {
        try {

            tvItemCode.setText(prd_Code);
            if (languageManager.getLang().equals("en")) {
                tvItemName.setText(prd_Name);
                btnConfirm.setText(R.string.ok);
            } else {
                tvItemName.setText(prd_NameArabic);
                btnConfirm.setText(R.string.ok);
            }

            ArrayList<SpinnerDataModelUOM> uomList =
                    RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPEForNormal
                            (prd_ID);
            for (int i = 0; i < uomList.size(); i++) {
                OutOfStockDBModel model = new OutOfStockDBModel();
                model.setUom_name(uomList.get(i).getUomName());
                model.setCpr_Price(uomList.get(i).getPrice());
                list.add(model); //saving data into arraylist

            }
            adapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }


}