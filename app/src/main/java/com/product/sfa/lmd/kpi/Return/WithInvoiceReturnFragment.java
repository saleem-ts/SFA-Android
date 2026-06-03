package com.product.sfa.lmd.kpi.Return;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.OrderDeliveryStatus.KpiOrderDeliveryFragmentAdapter;
import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnReqHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetReturnReqHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnReqHeaderTag;
import static com.product.sfa.utils.volley.Constants.SelOrderTodaysDeliveryDetails;
import static com.product.sfa.utils.volley.Constants.SelOrderTodaysDeliveryDetailsKeys;
import static com.product.sfa.utils.volley.Constants.SelOrderTodaysDeliveryDetailsTag;

public class WithInvoiceReturnFragment extends Fragment
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    View view;
    TextView  tvNoData,tvCount;
    Context mContext;
    ProgressBar progressBar;
    String type,customer_id,frompage;
    private RecyclerView rvItems;
    private ArrayList<ReturnDataModel> filteredOrdersList = new ArrayList<>();
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private KPIReturnFragmentAdapter return_adapter;

    LanguageManager languageManager;
    private Spinner  spStatusSpinner,spOutletSpinner;
    SpinnerAdapter  spStatusAdapter,spOutletAdapter;
    private ArrayList<SpinnerDataModel> routeList;
    private ArrayList<SpinnerDataModel> statusList;
    private ArrayList<SpinnerDataModel> outletList;

    RadioButton rbAllStatus,rbDue,rbOverDue;
    RadioGroup rgStatusFilter;

    private String selectedRouteId = "0";   // 0 means "All"
    private String selectedOutletId = "Select Outlet";
    private String selectedStatusId = "0";

    private static final String STATUS_ALL = "0";
    private static final String STATUS_DELIVERED = "1";
    private static final String STATUS_NOT_DELIVERED = "2";
    private static final String STATUS_NOT_PROCESSED = "3";

    private static final String TAG = "OrderFilter";

    String[] assetname = {"Jw Marious Marquit Hotel","Jw Marious Marquit Hotel ","Jw Marious Marquit Hotel"};
    String[] assetcode = {"Jw-15000","Jw-15000 ","Jw-15000"};
    String[] cuscode = {"cus-15000","cus-15000 ","cus-15000"};
    String[] aahname = {"name12","name12-15000 ","name1215000"};

    private final int BARCODE_SCAN_REQUEST_CODE = 101;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        RouteDetailsTableAdapter.init(context);

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null) {
            type = getArguments().getString("type", "");
            frompage = getArguments().getString("frompage", "");
            customer_id = getArguments().getString("customer_id", "");
        }
        view = inflater.inflate(R.layout.fragment_withinvoice_return_kpi, container, false);
        cast();
        getItemData();

        initCustomerRecyclerView();
//        setSpinnerStatus();
        listeners();
        return view;
    }



    @Override
    public void onResume() {
        super.onResume();
        getItemData();
    }
//    private void setSpinnerStatus() {
//        String[] sections = {getResources().getString(R.string.All_status), getResources().getString(R.string.pending), getResources().getString(R.string.completed)};
//        statusList.clear();
//        for (int i = 0; i < 3; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            model.setName(sections[i]);
//            model.setId(String.valueOf(i));
//            statusList.add(model);
//        }
//        spStatusAdapter = new SpinnerAdapter(mContext, statusList);
//        spStatusSpinner.setAdapter(spStatusAdapter);
//    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetReturnReqHeaderPHP)
                    .setTag(GetReturnReqHeaderTag)
                    .setListener(this)
                    .setKeys(GetReturnReqHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),""})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @TargetApi(Build.VERSION_CODES.N)
    private void listeners() {

        spOutletSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedOutletId = outletList.get(position).getName();
                applyFilters();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        rgStatusFilter.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                applyFilters();
            }
        });

    }
    private void applyFilters() {
        if (return_List == null || return_List.isEmpty()) {
            return;
        }

        String selectedOutlet = selectedOutletId; // From spinner
        int selectedStatusId = rgStatusFilter.getCheckedRadioButtonId();

        String selectedStatus = "";
        if (selectedStatusId == R.id.rbAll) {
            selectedStatus = "All";
        } else if (selectedStatusId == R.id.rbDue) {
            selectedStatus = "P";
        } else if (selectedStatusId == R.id.rbOverDue) {
            selectedStatus = "C";
        }

        // Create a filtered list
        ArrayList<ReturnDataModel> filteredList = new ArrayList<>();

        for (ReturnDataModel item : return_List) {

            boolean matchesOutlet = true;
            boolean matchesStatus = true;

            // --- Prepare code - name format ---
            String codeNameFormat = "";
            if (item.getCus_Code() != null && item.getCus_Name() != null) {
                codeNameFormat = item.getCus_Code().trim() + " - " + item.getCus_Name().trim();
            }

            // Filter by outlet (skip "Select outlet")
            if (selectedOutlet != null && !selectedOutlet.equals(getResources().getString(R.string.select_outlet))) {
                matchesOutlet = codeNameFormat.equalsIgnoreCase(selectedOutlet);
            }

            // Filter by status
            if (selectedStatus.equals("P")) {
                matchesStatus = item.getStatus().equalsIgnoreCase("P"); // Pending
            } else if (selectedStatus.equals("C")) {
                matchesStatus = item.getStatus().equalsIgnoreCase("C"); // Completed
            } // else "All" → no status filtering

            if (matchesOutlet && matchesStatus) {
                filteredList.add(item);
            }
        }

        // Update adapter with filtered data
        return_adapter.updateList(filteredList); // use your adapter's update method
        return_adapter.notifyDataSetChanged();
        tvCount.setText(String.valueOf(filteredList.size()));

        // Optional: show or hide "No Data" message
        if (filteredList.isEmpty()) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }




    private void cast() {

        tvNoData = view.findViewById(R.id.tv_nodata_Order_collection_kpi);
        languageManager = new LanguageManager(mContext);
        tvCount = view.findViewById(R.id.tv_total_count_Order);
        progressBar = new ProgressBar(mContext);
//        spStatusSpinner = view.findViewById(R.id.sp_sub_categories);
        spOutletSpinner = view.findViewById(R.id.sp_outlets);

//        statusList = new ArrayList<>();
        outletList = new ArrayList<>();
        rgStatusFilter = view.findViewById(R.id.rgStatusFilter);
        rbAllStatus = view.findViewById(R.id.rbAll);
        rbDue = view.findViewById(R.id.rbDue);
        rbOverDue = view.findViewById(R.id.rbOverDue);

    }

    private void initCustomerRecyclerView() {
        rvItems = view.findViewById(R.id.rv_withinvoice_return_kpi);
        setCustomerLayoutManager();
        return_adapter = new KPIReturnFragmentAdapter(mContext, filteredOrdersList);
        rvItems.setAdapter(return_adapter);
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetReturnReqHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);
                        return_List.clear();
                        Set<String> uniqueOutletNames = new LinkedHashSet<>();

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetReturnReqHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ReturnDataModel model = new ReturnDataModel();

                            model.setInvoiceNumber(res[i][0]);
                            model.setRrh_RequestNumber(res[i][1]);
                            model.setDate(res[i][2]);
                            model.setCus_ID(res[i][3]);
                            model.setRrh_ID(res[i][4]);
                            model.setInv_InvoiceID(res[i][5]);
                            model.setType(res[i][6]);
                            model.setSalID(res[i][7]);
                            model.setCus_Code(res[i][8]);
                            if(languageManager.getLang().equals("en"))
                                model.setCus_Name(res[i][9]);
                            else
                                model.setCus_Name(res[i][11]);
                            model.setStatus(res[i][10]);
                            if(!(res[i][5].equals("0")||res[i][5].equals("0"))) {
                                return_List.add(model);
                                if (res[i][9] != null && !res[i][9].trim().isEmpty() && res[i][8] != null) {
                                    if(languageManager.getLang().equals("en"))
                                        uniqueOutletNames.add(res[i][8].trim() + " - " + res[i][9].trim());
                                    else
                                        uniqueOutletNames.add(res[i][8].trim() + " - " + res[i][11].trim());
                                }
                            }
                        }
                        return_adapter.notifyDataSetChanged();
                        applyFilters();

                        String[] sections2 = uniqueOutletNames.toArray(new String[0]);
                        outletList.clear();
                        //outlet spinner
                        // Default first item
                        SpinnerDataModel firstItem = new SpinnerDataModel();
                        firstItem.setName(getResources().getString(R.string.select_outlet));
                        firstItem.setId("0");

// Check if customer_id is valid and exists in return_List
                        if (customer_id != null && !customer_id.trim().isEmpty()) {
                            boolean customerFound = false;
                            for (ReturnDataModel model : return_List) {
                                if (customer_id.equals(model.getCus_ID())) {
                                    firstItem.setName(model.getCus_Code() + " - " + model.getCus_Name());
                                    firstItem.setId(model.getCus_ID());
                                    customerFound = true;
                                    break;
                                }
                            }
                            // If customer_id not found, keep firstItem as "Select Outlet"
                        }

                        outletList.add(firstItem);

// Add the rest of the unique outlets
                        for (int i = 0; i < sections2.length; i++) {
                            SpinnerDataModel model = new SpinnerDataModel();
                            model.setName(sections2[i]);
                            model.setId(String.valueOf(i + 1));
                            outletList.add(model);
                        }

// Set adapter
                        spOutletAdapter = new SpinnerAdapter(mContext, outletList);
                        spOutletSpinner.setAdapter(spOutletAdapter);

// Set selection to first item
                        spOutletSpinner.setSelection(0);
                        selectedOutletId = firstItem.getId();

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }                    }
                    catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");

                    }
                }
            }
            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetReturnReqHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
    }







}