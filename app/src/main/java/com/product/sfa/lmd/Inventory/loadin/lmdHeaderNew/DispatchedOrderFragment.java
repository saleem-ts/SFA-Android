package com.product.sfa.lmd.Inventory.loadin.lmdHeaderNew;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.LoadInPostDeliveryInvoiceListPHP;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DeliveryMenuListener;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.lmd.Inventory.loadin.LoadInHeaderAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveredOrdersAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveryHeaderArrayList;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class DispatchedOrderFragment extends Fragment implements  CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    View view;
    public ProgressBar progressBar;
    String customerid,transactionId;
    Context mContext;
    private ArrayList<LoadInHomeArrayList> item_list = new ArrayList<>();
    int dispatchedCount;
    private DispatchedOrderFragmentAdapter dispatchedOrdersAdapter;
    private RecyclerView rvReadyToLoadin;
    public ProgressBar progressBarDownload;
    private String empID;
    SwipeRefreshLayout loadInSwipeRefresh;

    TextView tvNoData;
    private LogFile logFile;
    LanguageManager languageManager;
    RelativeLayout rlDownload;

    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle savedInstanceState) {

        customerid = getArguments().getString("customer_id");
        transactionId = getArguments().getString("transactionId");
        NewDeliveryHeaderTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_new_pre_invoiced_loadin, container, false);
        cast();
        initCustomerRecyclerView();
        listeners();
        return view;
    }

    private void cast() {
        tvNoData=view.findViewById(R.id.tv_nodata);
        rlDownload=view.findViewById(R.id.rl_download_order);
        rvReadyToLoadin=view.findViewById(R.id.rv_items);
        loadInSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);

        progressBarDownload = new ProgressBar(mContext);
        progressBar = new ProgressBar(mContext);
        logFile = new LogFile(mContext);
        languageManager=new LanguageManager(mContext);
    }

    @Override
    public void onResume() {
        super.onResume();
        callForLoadInCustomerListPhp();
        rlDownload.setVisibility(View.GONE);

    }



    @Override
    public void onAttach(Context mContext) {

        super.onAttach(mContext);
        this.mContext = mContext;
    }
    private void callForLoadInCustomerListPhp() {
        try{
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + LoadInPostDeliveryInvoiceListPHP)
                    .setTag(Constants.LoadInPostDeliveryInvoiceListTag)
                    .setListener(this)
                    .setKeys(Constants.LoadInPostDeliveryInvoiceListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
 }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }



    private void listeners() {
        loadInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                callForLoadInCustomerListPhp();
                loadInSwipeRefresh.setRefreshing(false);
            }
        });

    }
    private void initCustomerRecyclerView() {
        try{
            setCustomerLayoutManager();
            dispatchedOrdersAdapter = new DispatchedOrderFragmentAdapter(mContext, item_list);
            rvReadyToLoadin.setAdapter(dispatchedOrdersAdapter);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }


    private void setCustomerLayoutManager() {
        rvReadyToLoadin.setLayoutManager(
                new LinearLayoutManager(
                        mContext,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );



    }

    public void filter(String text) {

        if(dispatchedOrdersAdapter == null) return;

        ArrayList<LoadInHomeArrayList> filteredList = new ArrayList<>();

        for(LoadInHomeArrayList model : item_list){
            if(model.getOrdId().toLowerCase().contains(text.toLowerCase())){
                filteredList.add(model);
            }
        }

        dispatchedOrdersAdapter.updateList(filteredList);
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void clearData() {
        item_list.clear();
        dispatchedOrdersAdapter.notifyDataSetChanged();
    }
    private void handleResponseLoadInList(String response) {
        try {
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInPostDeliveryInvoiceListJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                for (int i = 0; i < res.length; i++) {
                    LoadInHomeArrayList model = new LoadInHomeArrayList();
                    model.setOrdId(res[i][0]);
                    model.setCusId(res[i][4]);
                    model.setDate(res[i][9]);
                    model.setStatus(res[i][10]);
                    model.setLoadStatusManualUpdateFlag("N");
                    model.setDspId(res[i][7]);
                    model.setEmp_ID(empID);
                    model.setCusCode(res[i][5]);
                    model.setDispatchNo(res[i][8]);
                    if(languageManager.getLang().equals("en"))
                        model.setCusName(res[i][6]);
                    else
                        model.setCusName(res[i][12]);
                    model.setTime(res[i][13]);
                    model.setPaymentType(res[i][14]);
                    model.setDsp_ord_id(res[i][15]);
                    item_list.add(model);
                }
                dispatchedCount = item_list.size();
                ((LoadInHeaderNewActivity)getActivity()).updateTabCounts(-1, dispatchedCount);
                dispatchedOrdersAdapter.notifyDataSetChanged();
            } else {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
                    logFile.generateKeyValueLog("Response", response);

                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {

            case Constants.LoadInPostDeliveryInvoiceListTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    clearData();
                    tvNoData.setVisibility(View.VISIBLE);
                    dispatchedOrdersAdapter.notifyDataSetChanged();

                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                } else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    handleResponseLoadInList(response);
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.LoadInPostDeliveryInvoiceListTag: {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInPostDeliveryInvoiceListTag);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
}