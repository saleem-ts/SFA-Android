package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetMultipleInvoiceItemKeys;
import static com.product.sfa.utils.volley.Constants.GetMultipleInvoiceItemPHP;
import static com.product.sfa.utils.volley.Constants.GetMultipleInvoiceItemTag;

public class ItemListMulFragment extends DialogFragmentChild implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View view;
    private RecyclerView rvSelectItem;
    EditText etSearch;
    ImageView ivSearch, ivClear,ivRemove;
    String customer_id, oty_id,isPage,invId, type;
    Context mContext;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private LogFile logFile;
    private ArrayList<ItemListDataModel> item_list = new ArrayList<>();
    private ItemListFragmentMulAdapter select_item_adapter;
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String mParam1;
    private String mParam2;
    public ItemListMulFragment() {
        // Required empty public constructor
    }

    public static ItemListMulFragment newInstance(String param1, String param2){
        ItemListMulFragment fragment = new ItemListMulFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1,param1);
        args.putString(ARG_PARAM2,param2);
        fragment.setArguments(args);
        return fragment;
    }
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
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
        view = inflater.inflate(R.layout.fragment_item_list, container, false);
        try {
            if (logFile == null)
                logFile = new LogFile(mContext);
            invId = getArguments().getString("sel_inv_id");
            customer_id = getArguments().getString("customer_id");

            etSearch = view.findViewById(R.id.et_search_select_item_fragment);
            ivClear = view.findViewById(R.id.iv_clear_select_item_fragment);
            rvSelectItem = view.findViewById(R.id.rv_select_item_fragment);
            ivRemove = view.findViewById(R.id.iv_remove_select_item_fragment);
            progressBar = new ProgressBar(mContext);

            initCustomerRecyclerView();
            getItems();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

        return view;

    }
    private void getItems() {

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(MyApplication.URLNEW + GetMultipleInvoiceItemPHP)
                    .setTag(GetMultipleInvoiceItemTag)
                    .setListener(this)
                    .setKeys(GetMultipleInvoiceItemKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }
    private void initCustomerRecyclerView() {
        try {
            setCustomerLayoutManager();
            select_item_adapter = new ItemListFragmentMulAdapter(mContext, item_list, this, isPage, customer_id);
            rvSelectItem.setAdapter(select_item_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setCustomerLayoutManager() {
        rvSelectItem.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void listeners() {
        try {
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        select_item_adapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        select_item_adapter.updateList(item_list);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            ivRemove.setOnClickListener(v -> {
                Intent intent = new Intent("ItemDismiss");
                intent.setPackage(mContext.getPackageName());
                mContext.sendBroadcast(intent);
                dismiss();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<ItemListDataModel> filter(String searchKey) {
        ArrayList<ItemListDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ItemListDataModel model = item_list.get(i);
            if (model.getPrdName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetMultipleInvoiceItemTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.items_not_available), "", getResources().getString(R.string.ok), getResources().getString(R.string.Discard), GetMultipleInvoiceItemTag);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    dismiss();
                }
                else {
                    try {
                        item_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetMultipleInvoiceItemJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ItemListDataModel model = new ItemListDataModel();
                            model.setPrdId(res[i][0]);
                            model.setPrdCode(res[i][1]);
                            if(languageManager.getLang().equals("en"))
                            model.setPrdName(res[i][2]);
                            else
                                model.setPrdName(res[i][4]);
                            model.setSpec(res[i][3]);
                            item_list.add(model);
                        }
                        select_item_adapter.notifyDataSetChanged();

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetMultipleInvoiceItemPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag ==GetMultipleInvoiceItemTag ) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetMultipleInvoiceItemPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMultipleInvoiceItemTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}
