package com.product.sfa.customer.customeroperation.inventory.selectitem;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class AddItemFragment extends DialogFragment {

    RelativeLayout rl_add_item_dialog_parent;
    TextView tvItemName, tvItemCode, tvCategory, tvSubcategory;
    RecyclerView rvAddItemDetail;
    Button btnCancel, btnSubmit;
    ImageView ivAddNewItemDetail;
    LinearLayout linAddNewLayout;
    ArrayList<AddItemArrayList> list;
    ArrayList<String> uomIDForItem;
    View view;
    String itemName, itemCategory, itemCode, itemSubCategory;
    AddItemAdapter adapter;
    Context mContext;
    String[] BatchCode = {"122456"};
    String[] caseQty = {"1"};
    String[] pieceQty = {"1"};
    String[] date = {"19/09/21"};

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
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }


    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        try {
            view = inflater.inflate(R.layout.fragment_add_item, container, false);
            Bundle bundle = getArguments();


            itemName = bundle.getString("itemName");
            itemCategory = bundle.getString("itemCategory");
            itemSubCategory = bundle.getString("itemSubCategory");
            itemCode = bundle.getString("itemCode");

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
                .isCancelable(true)
                .show();
    }

    private void initView(View view) {
        try {
            cast(view);
            tvItemName.setText(itemName);
            tvSubcategory.setText(itemSubCategory);
            tvCategory.setText(itemCategory);
            tvItemCode.setText(itemCode);
            initRecyclerView();
            getItemData();
            listener();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void getItemData() {
        try {
            for (int i = 0; i < BatchCode.length; i++) {
                AddItemArrayList model = new AddItemArrayList();
                model.setBatchCode(BatchCode[i]);
                model.setDate(date[i]);
                model.setCaseQty(caseQty[i]);
                model.setPieceQty(pieceQty[i]);
                model.setItemNo("0");

                list.add(model);

            }
            adapter.notifyDataSetChanged();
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

            rl_add_item_dialog_parent = view.findViewById(R.id.rl_add_item_dialog_parent);
            tvItemCode = view.findViewById(R.id.tv_item_code_value);
            tvCategory = view.findViewById(R.id.tv_item_category);
            tvSubcategory = view.findViewById(R.id.tv_item_sub_category);
            tvItemName = view.findViewById(R.id.tv_item_name);

            btnSubmit = view.findViewById(R.id.btn_add_item_submit);
            btnCancel = view.findViewById(R.id.btn_add_item_cancel);
            ivAddNewItemDetail = view.findViewById(R.id.iv_add_new_item_detail);
            linAddNewLayout = view.findViewById(R.id.ll_add_new_detail_layout);
            list = new ArrayList<>();
            uomIDForItem = new ArrayList<>();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void listener() {
        try {

            btnCancel.setOnClickListener(v -> {
                dismiss();
            });

            btnSubmit.setOnClickListener(v -> {
                dismiss();
            });

            linAddNewLayout.setOnClickListener(v -> {
                for (int i = 0; i < 1; i++) {
                    AddItemArrayList data = new AddItemArrayList();
                    data.setCaseQty("");
                    data.setPieceQty("");
                    data.setDate("");
                    data.setBatchCode("");
                    data.setItemNo("1");
                    list.add(data);
                }
                adapter.notifyDataSetChanged();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }



    private void initRecyclerView() {
        try {

            rvAddItemDetail = view.findViewById(R.id.rv_item_detail);
            setCustomerLayoutManager();
            adapter = new AddItemAdapter(getContext(), list);
            rvAddItemDetail.setAdapter(adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void setCustomerLayoutManager() {
        rvAddItemDetail.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

}