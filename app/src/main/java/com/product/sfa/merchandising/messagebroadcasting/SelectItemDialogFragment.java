package com.product.sfa.merchandising.messagebroadcasting;


import androidx.fragment.app.DialogFragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class SelectItemDialogFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{

    View view;
    Context mContext;
    Button btnCancel, btnSelect;
    RecyclerView rvSelectItem;
    EditText etSearch;
    ImageView ivClear;
    ArrayList<SpinnerDataModel> item_list = new ArrayList<>();
    private SelectItemAdapter select_item_Adapter;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable("item_list", item_list);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle bundle = getArguments();
        if (bundle != null) {
            item_list = (ArrayList<SpinnerDataModel>) getArguments().getSerializable("item_list");
        }
    }

    @Override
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

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_select_item, container, false);
        try {
            btnCancel = view.findViewById(R.id.btn_alert_cancel);
            btnSelect = view.findViewById(R.id.btn_select);
            rvSelectItem = view.findViewById(R.id.rv_select_item);
            etSearch = view.findViewById(R.id.et_search_item);
            ivClear = view.findViewById(R.id.iv_clear_item);
            initCustomerRecyclerView();
            action();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
        return view;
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

    private void initCustomerRecyclerView() {
        try {
            rvSelectItem = view.findViewById(R.id.rv_select_item);
            rvSelectItem.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
            select_item_Adapter = new SelectItemAdapter(getContext(), item_list);
            rvSelectItem.setAdapter(select_item_Adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void action() {
        try {
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void afterTextChanged(Editable editable) {

                    //     select_item_Adapter.updateList(filter(editable.toString().toLowerCase()));
                    if (editable.length() == 0) {
                        ivClear.setVisibility(View.GONE);
                    } else {
                        ivClear.setVisibility(View.VISIBLE);
                    }


                }
            });
            ivClear.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    etSearch.setText("");
                    ivClear.setVisibility(View.GONE);
                }
            });
            btnCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }
            });
            btnSelect.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent("anEvent");
//                item_list_callBack.clear();
//                for(int i = 0; i < item_list.size();i++){
//                    OutOfStockDBModel model = item_list.get(i);
//                    if(model.getIsSelected().equals("Y")){
//                        item_list_callBack.add(model);
//                    }
//                }
                    intent.putExtra("item_list", item_list);
                    LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
                    dismiss();
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

//    public ArrayList<OutOfStockDBModel> filter(String searchKey) {
//        ArrayList<OutOfStockDBModel> list = new ArrayList<>();
//        for (int i = 0; i < item_list.size(); i++) {
//       //     OutOfStockDBModel model = item_list.get(i);
//        //    if (model.getPrd_Name().toLowerCase().contains(searchKey)) {
//       //         list.add(model);
//        //    }
//        }
//        return list;
//    }
}