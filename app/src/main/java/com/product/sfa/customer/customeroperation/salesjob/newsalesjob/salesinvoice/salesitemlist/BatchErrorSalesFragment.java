package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist;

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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.BatchErrorAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.BatchErrorArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BatchErrorSalesFragment extends DialogFragment implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    ProgressBar progressBar;
    View view;
    Context context;
    RecyclerView rvItems;
    Button btConfirm;
    TextView tvBatchErrorText;
    BatchErrorSalesAdapter batchErrorAdapter;
    private ArrayList<BatchErrorArrayList> itemList = new ArrayList<>();
    String isPage,itemId,isIssue;
    LanguageManager languageManager;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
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
            view = inflater.inflate(R.layout.fragment_batch_error_sales, container, false);

            progressBar = new ProgressBar(context);
            rvItems = view.findViewById(R.id.rv_items);
            btConfirm = view.findViewById(R.id.btn_confirm);
            tvBatchErrorText = view.findViewById(R.id.tv_prd_name_grn_fragment);
            languageManager = new LanguageManager(context);
            if (languageManager.getLang().equals("en")) {
                if(isPage.equals("FOC")){
                    String originalString = getResources().getString(R.string.batch_error_foc);
                    String targetText = "total free good quantity";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }
                else if(isPage.equals("promo")){
                    String originalString = getResources().getString(R.string.batch_error_promo);
                    String targetText = "total assignment quantity";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }
                else if(isPage.equals("summary")){
                    String originalString = getResources().getString(R.string.batch_error_summary);
                    String targetText = "total invoice quantity";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }

                else {
                    String originalString = getResources().getString(R.string.batch_error);
                    String targetText = "total sales quantity";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }
            }
            else {
                if(isPage.equals("FOC")) {
                    String originalString = getResources().getString(R.string.batch_error_foc);
                    String targetText = "إجمالي كمية السلع المجانية";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }
               else if(isPage.equals("promo")) {
                    String originalString = getResources().getString(R.string.batch_error_promo);
                    String targetText = "إجمالي كمية التعيين";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }
                else if(isPage.equals("summary")){
                    String originalString = getResources().getString(R.string.batch_error_summary);
                    String targetText = "إجمالي كمية الفاتورة";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }
                else {
                    String originalString = getResources().getString(R.string.batch_error);
                    String targetText = "إجمالي كمية المبيعات";
                    SpannableString spannableString = new SpannableString(originalString);

                    int startIndex = originalString.indexOf(targetText);
                    int endIndex = startIndex + targetText.length();

                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);

                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                    tvBatchErrorText.setText(spannableString);
                }

            }


            initCustomerRecyclerView();
            getBatchDetailData();
            listners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
        }
        return view;
    }

    private void listners() {
        try {
            btConfirm.setOnClickListener(v -> {
                dismiss();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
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
                if (languageManager.getLang().equals("en")) {
                    model.setPrd_Name(RouteItemsTableAdapter.getItemName(result[i]));
                    model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(result[i]));
                }
                else {
                    model.setPrd_Name(RouteItemsTableAdapter.getItemNameArabic(result[i]));
                    model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(result[i]));
                }
                itemList.add(model);
            }
            batchErrorAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
        }
    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
        batchErrorAdapter = new BatchErrorSalesAdapter(context, itemList);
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
