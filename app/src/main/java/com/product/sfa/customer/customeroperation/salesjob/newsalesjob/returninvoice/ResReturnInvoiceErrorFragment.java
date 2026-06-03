package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnApprovalListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.BatchErrorArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class ResReturnInvoiceErrorFragment extends DialogFragment implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    ProgressBar progressBar;
    View view;
    Context context;
    RecyclerView rvItems;
    Button btConfirm;
    TextView tvBatchErrorText;
    ResReturnErrorAdapter batchErrorAdapter;
    private ArrayList<BatchErrorArrayList> itemList = new ArrayList<>();
    String isPage,itemId,isIssue,itemInvoice;
    LanguageManager languageManager;
    ResReturnApprovalListener listener;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
        listener = (ResReturnApprovalListener) context;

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
            itemInvoice = bundle.getString("itemInvoice", itemInvoice);
            isIssue = bundle.getString("isIssue", isIssue);
            view = inflater.inflate(R.layout.fragment_res_return_invoice_error, container, false);

            progressBar = new ProgressBar(context);
            rvItems = view.findViewById(R.id.rv_items);
            btConfirm = view.findViewById(R.id.btn_confirm);
            tvBatchErrorText = view.findViewById(R.id.tv_prd_name_grn_fragment);
            languageManager = new LanguageManager(context);
//                    String originalString = getResources().getString(R.string.The_qty_taken_along_the_following_invoice);
//                    String targetText = "Return";
//                    SpannableString spannableString = new SpannableString(originalString);
//
//                    int startIndex = originalString.indexOf(targetText);
//                    int endIndex = startIndex + targetText.length();
//
//                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.RED);
//
//                    spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//
//                    tvBatchErrorText.setText(spannableString);
//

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
                listener.resReturnError();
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
            String[] pairs = itemInvoice.split(",");

            itemList.clear();

            for (String pair : pairs) {

                String[] data = pair.split("\\|");

                String itemId = data[0];
                String invoiceNo = data[1];

                BatchErrorArrayList model = new BatchErrorArrayList();

                if (languageManager.getLang().equals("en")) {
                    model.setPrd_Name(RouteItemsTableAdapter.getItemName(itemId));
                    model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(itemId));
                } else {
                    model.setPrd_Name(RouteItemsTableAdapter.getItemNameArabic(itemId));
                    model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(itemId));
                }

                model.setInvoiceNumber(invoiceNo); // ✅ correct invoice per item

                itemList.add(model);
            }

            batchErrorAdapter.notifyDataSetChanged();

        } catch (Exception e) {
            e.printStackTrace();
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
        batchErrorAdapter = new ResReturnErrorAdapter(context, itemList);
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