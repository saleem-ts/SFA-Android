package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;
import static com.product.sfa.utils.volley.Constants.returnItemsPHP;
import static com.product.sfa.utils.volley.Constants.returnItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.returnItemsTag;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import javax.annotation.Nullable;


public class SelectItemFragment extends DialogFragmentChild implements  CustomAlertDialogOld.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {


        View view;
    private ArrayList<ReturnItemsDataModel> item_list = new ArrayList<>();
    private SelectItemAdapter select_item_adapter;
    private RecyclerView rvSelectItem;
    EditText etSearch;
    ImageView ivSearch, ivClear,ivRemove;
    String customer_id, oty_id,isPage, type;
    Context mContext;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private LogFile logFile;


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

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            ReturnItemsTableAdapter.init(mContext);
            CustomerItemsTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_select_item, container, false);
            oty_id = getArguments().getString("oty_id");
            customer_id = getArguments().getString("customer_id");
            isPage = getArguments().getString("isPage");
            type = getArguments().getString("type");
            etSearch = view.findViewById(R.id.et_search_select_item_fragment);
            ivClear = view.findViewById(R.id.iv_clear_select_item_fragment);
            rvSelectItem = view.findViewById(R.id.rv_select_item_fragment);
            ivRemove = view.findViewById(R.id.iv_remove_select_item_fragment);
            progressBar = new ProgressBar(mContext);
            listeners();
            initCustomerRecyclerView();
            getControlledData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
        return view;
    }

    private void getreturnData() {
        try {
            item_list.clear();
            String id = "0";
            ArrayList<ReturnItemsDataModel> list = ReturnItemsTableAdapter.getAllReturnItems(customer_id);
            for (int i = 0; i < list.size(); i++) {
                for (int j = 0; j < item_list.size(); j++) {
                    if (item_list.get(j).getDld_itm_ID().equals(list.get(i).getDld_itm_ID())) {
                        id = list.get(i).getDld_itm_ID();
                    }
                }
                if (id.equals("0")) {
                    ReturnItemsDataModel model = new ReturnItemsDataModel();
                    model.setDld_itm_ID(list.get(i).getDld_itm_ID());
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_Name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getDld_itm_ID()));
                    } else if (languageManager.getLang().equals("ar")) {
                        model.setItm_Name(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getDld_itm_ID()));
                    }
                    model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getDld_itm_ID()));
                    item_list.add(model);
                } else {
                    id = "0";
                }

            }
            select_item_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getControlledData() {

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + returnItemsPHP)
                    .setListener(this)
                    .setKeys(returnItemsRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(), customer_id,
                            this.getString(R.string.datakey)
                    })
                    .setTag(returnItemsTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }
        else {
            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void getcustomerdata() {
        try {
            item_list.clear();
            String id = "0";
            ArrayList<RouteItemDataModel> list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForReturn(customer_id);
            for (int i = 0; i < list.size(); i++) {
//            for (int j = 0; j<item_list.size();j++){
//                if(item_list.get(j).getDld_itm_ID().equals(list.get(i).getPrd_id())){
//                    id = list.get(i).getPrd_id();
//                }
//            }
//            if(id.equals("0")){
                ReturnItemsDataModel model = new ReturnItemsDataModel();
                model.setDld_itm_ID(list.get(i).getPrd_id());
                if (languageManager.getLang().equals("en")) {
                    model.setItm_Name(list.get(i).getItm_name());
                } else if (languageManager.getLang().equals("ar")) {
                    model.setItm_Name(list.get(i).getPrd_nameArabic());
                }
                model.setItemCode(list.get(i).getPrd_code());
                item_list.add(model);
//            }else{
//                id = "0";
//            }

            }
            select_item_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initCustomerRecyclerView() {
        try {
            setCustomerLayoutManager();
            select_item_adapter = new SelectItemAdapter(mContext, item_list, this, isPage);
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


    public ArrayList<ReturnItemsDataModel> filter(String searchKey) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < item_list.size(); i++) {
                ReturnItemsDataModel model = item_list.get(i);
                if (model.getItm_Name().toLowerCase().contains(searchKey) || model.getItemCode().contains(searchKey)) {
                    list.add(model);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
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
        try {
            switch (String.valueOf(tag)) {
                case returnItemsTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
//                    tvNodata.setVisibility(View.VISIBLE);

                        select_item_adapter.notifyDataSetChanged();

                    } else {

//                    tvNodata.setVisibility(View.GONE);
                        item_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.returnItemsJson,
                                Constants.JSON_ARRAY_RESULT);
//                    for (int i = 0; i < res.length; i++) {
//                        ReturnItemsDataModel model = new ReturnItemsDataModel();
//                        model.setDld_itm_ID(res[i][2]);
//                        model.setSal_Number(res[i][0]);
//                        model.setSal_ID(res[i][1]);
//                        model.setDld_FInalCaseQty(res[i][3]);
//                        model.setDld_FInalPieceQty(res[i][4]);
//                        model.setCus_ID(res[i][5]);
//                        model.setInv_ID(res[i][6]);
//                        model.setTotal_qty(res[i][7]);
//                        model.sethUom(res[i][8]);
//                        model.setlUom(res[i][9]);
//                        model.sethUomPrice(res[i][10]);
//                        model.setlUomPrice(res[i][11]);
//                        item_list.add(model);
//                        ReturnItemsTableAdapter.insertData(res);

                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            ReturnItemsTableAdapter.insertData(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.returnItemsPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
//                    }
//                    select_item_adapter.notifyDataSetChanged();


//                    count.setText(String.valueOf(del_list.size()));
                        progressBar.dismiss();
                        getreturnData();
                    }
                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == returnItemsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.returnItemsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), PostReturnRequestApprovalTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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