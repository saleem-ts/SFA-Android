package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BatchErrorDeliveryFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners{

    ProgressBar progressBar;
    View view;
    Context context;
    RecyclerView rvItems;
    Button btConfirm;
    TextView tvBatchErrorText;
    BatchErrorAdapter batchErrorAdapter;
    private ArrayList<BatchErrorArrayList> itemList = new ArrayList<>();
    BatchErrorListener listener;
    String isPage,itemId,isIssue;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
        this.listener = (BatchErrorListener) context;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }

    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        try {
            RouteItemsTableAdapter.init(context);
            Bundle bundle = getArguments();
            isPage = bundle.getString("isPage", isPage);
            itemId = bundle.getString("itemId", itemId);
            isIssue = bundle.getString("isIssue", isIssue);
            view = inflater.inflate(R.layout.fragment_batch_error_delivery, container, false);

            progressBar = new ProgressBar(context);
            rvItems = view.findViewById(R.id.rv_items);
            btConfirm = view.findViewById(R.id.btn_confirm);
            tvBatchErrorText = view.findViewById(R.id.tv_prd_name_grn_fragment);

            if(isIssue.equals("finalQtyIssue")) {
                String originalString = "Below listed items doesnot have batches or picked batch qty not matching with item final quantity total. kindly inform back office team.";
                String targetText = "final quantity total";
                SpannableString spannableString = new SpannableString(originalString);

                int startIndex = originalString.indexOf(targetText);
                int endIndex = startIndex + targetText.length();

                ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                tvBatchErrorText.setText(spannableString);
            }
            else {
                tvBatchErrorText.setText("Below listed items doesnot have batches or picked batch qty not matching with item total. kindly inform back office team.");
            }

            initCustomerRecyclerView();
            getBatchDetailData();
            listners();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
        return view;
    }

    private void listners() {
        try {
            btConfirm.setOnClickListener(v -> {
                listener.batchConfirm();
                dismiss();
            });
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    private void getBatchDetailData() {
        try {
            String inputString = itemId;
            String[] result = inputString.split(",");
            for (String item : result) {
                // Each item contains a substring
                Log.d("SplitExample", item);
            }
            itemList.clear();
            for (int i = 0; i < result.length; i++) {
                BatchErrorArrayList model = new BatchErrorArrayList();
                model.setPrd_Name(RouteItemsTableAdapter.getSingleItemName(result[i]));
                model.setPrd_Desc(RouteItemsTableAdapter.getSingleItemDesc(result[i]));
                itemList.add(model);
            }
            batchErrorAdapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void initCustomerRecyclerView() {
        setCustomerLayoutManager();
        batchErrorAdapter = new BatchErrorAdapter(context, itemList);
        rvItems.setAdapter(batchErrorAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
}

