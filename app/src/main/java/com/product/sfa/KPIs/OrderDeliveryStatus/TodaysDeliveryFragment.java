package com.product.sfa.KPIs.OrderDeliveryStatus;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.KPIs.coupon.CouponRedeem.KpiCouponRedeemActivity;
import com.product.sfa.KPIs.orderstatus.OrderStatusHeaderActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponHomeAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.annotation.Nullable;

import static com.product.sfa.utils.volley.Constants.GetSalesOrders;
import static com.product.sfa.utils.volley.Constants.GetSalesOrdersRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetSalesOrdersTag;
import static com.product.sfa.utils.volley.Constants.SelOrderTodaysDeliveryDetails;
import static com.product.sfa.utils.volley.Constants.SelOrderTodaysDeliveryDetailsKeys;
import static com.product.sfa.utils.volley.Constants.SelOrderTodaysDeliveryDetailsTag;

public class TodaysDeliveryFragment extends Fragment
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    View view;
    TextView  tvNoData,tvCount;
    Context mContext;
    ProgressBar progressBar;
    String type;
    private RecyclerView rvItems;
    private KpiOrderDeliveryFragmentAdapter orderDeliveryFragmentAdapter;
    private ArrayList<CollectionHeaderDataModel> itemList = new ArrayList<>();
    private ArrayList<CollectionHeaderDataModel> filteredOrdersList = new ArrayList<>();
    LanguageManager languageManager;
    private Spinner spRouteSpinner, spStatusSpinner,spOutletSpinner;
    SpinnerAdapter spRouteAdapter, spStatusAdapter,spOutletAdapter;
    private ArrayList<SpinnerDataModel> routeList;
    private ArrayList<SpinnerDataModel> statusList;
    private ArrayList<SpinnerDataModel> outletList;
    private LogFile logFile;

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
        }
        view = inflater.inflate(R.layout.fragment_todays_delivery, container, false);
        cast();
        initCustomerRecyclerView();
        setSpinnerOrderStatus();
        listeners();
        return view;
    }



    @Override
    public void onResume() {
        super.onResume();
        getItemData();
    }
    private void setSpinnerOrderStatus() {
        String[] sections = {getResources().getString(R.string.all_status_orders), getResources().getString(R.string.delivered), getResources().getString(R.string.not_Delivered),getResources().getString(R.string.Not_Processed)};
        statusList.clear();;
        for (int i = 0; i < 4; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            statusList.add(model);
        }
        spStatusAdapter = new SpinnerAdapter(mContext, statusList);
        spStatusSpinner.setAdapter(spStatusAdapter);
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(MyApplication.URLNEW + SelOrderTodaysDeliveryDetails)
                    .setTag(SelOrderTodaysDeliveryDetailsTag)
                    .setListener(this)
                    .setKeys(SelOrderTodaysDeliveryDetailsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(mContext.getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    @TargetApi(Build.VERSION_CODES.N)
    private void listeners() {
        spRouteSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedRouteId = routeList.get(position).getId();
                applyFilters();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        spOutletSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedOutletId = outletList.get(position).getName();
                applyFilters();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        spStatusSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedStatusId = statusList.get(position).getId();
                applyFilters();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

    }
    private void applyFilters() {
        Log.d(TAG, "applyFilters: route=" + selectedRouteId +
                " outlet=" + selectedOutletId +
                " status=" + selectedStatusId);

        if (itemList == null) {
            Log.d(TAG, "applyFilters: itemList is null -> nothing to filter");
            return;
        }

        filteredOrdersList.clear();

        for (CollectionHeaderDataModel order : itemList) {

            String orderRouteId = order.getAssignedRoute() == null ? "" : order.getAssignedRoute().trim();
            String orderOutletName = order.getCustomer_name() == null ? "" : order.getCustomer_name().trim();
            String orderStatusRaw = order.getStatus() == null ? "" : order.getStatus().trim();
            String orderStatus = normalizeForCompare(orderStatusRaw);
            // now this will be lowercase, e.g. "delivered", "not delivered"

            // ---- Route filter ----
            boolean matchesRoute = selectedRouteId.equals("0")    // "All"
                    || orderRouteId.equals(selectedRouteId);      // real routeId

            // ---- Outlet filter ----
            boolean matchesOutlet = selectedOutletId.equals("Select Outlet")  // "All"
                    || orderOutletName.equals(selectedOutletId);    // real cusId

            // ---- Status filter ----
            boolean matchesStatus = false;
            if (selectedStatusId.equals("0")) { // All
                matchesStatus = true;
            } else if (selectedStatusId.equals("1")) { // Delivered
                matchesStatus = orderStatus.equals("delivered");
            } else if (selectedStatusId.equals("2")) { // Not Delivered
                matchesStatus = orderStatus.equals("not delivered");
            } else if (selectedStatusId.equals("3")) { // Not Processed
                matchesStatus = orderStatus.equals("not processed");
            }

            if (matchesRoute && matchesOutlet && matchesStatus) {
                filteredOrdersList.add(order);
            }
        }

        Log.d(TAG, "applyFilters: all=" + itemList.size() + " filtered=" + filteredOrdersList.size());

        // update adapter
        orderDeliveryFragmentAdapter.updateList(filteredOrdersList);
        tvCount.setText(String.valueOf(filteredOrdersList.size()));

    }

    private String normalizeForCompare(String s) {
        if (s == null) return ""; return s.trim().toLowerCase().replace("_", " ").replace("-", " "); }



    private void cast() {

        tvNoData = view.findViewById(R.id.tv_nodata_Order_collection_kpi);
        languageManager = new LanguageManager(mContext);
        tvCount = view.findViewById(R.id.tv_total_count_Order);
        progressBar = new ProgressBar(mContext);
        spRouteSpinner = view.findViewById(R.id.sp_categories);
        spStatusSpinner = view.findViewById(R.id.sp_sub_categories);
        spOutletSpinner = view.findViewById(R.id.sp_outlets);

        statusList = new ArrayList<>();
        routeList = new ArrayList<>();
        outletList = new ArrayList<>();

    }

    private void initCustomerRecyclerView() {
        rvItems = view.findViewById(R.id.rv_Order_delivery_status_kpi);
        setCustomerLayoutManager();
        orderDeliveryFragmentAdapter = new KpiOrderDeliveryFragmentAdapter(mContext, filteredOrdersList);
        rvItems.setAdapter(orderDeliveryFragmentAdapter);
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
            case SelOrderTodaysDeliveryDetailsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    orderDeliveryFragmentAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    itemList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelOrderTodaysDeliveryDetailsJson,
                            Constants.JSON_ARRAY_RESULT);
                    Set<String> uniqueRouteNames = new LinkedHashSet<>();
                    Set<String> uniqueOutletNames = new LinkedHashSet<>();

                    for (int i = 0; i < res.length; i++) {
                        CollectionHeaderDataModel model = new CollectionHeaderDataModel();
                        model.setOrder_id(res[i][0]);
                        model.setOrderNumber(res[i][1]);
                        model.setCus_id(res[i][2]);
                        model.setCustomer_code(res[i][3]);
                        if(languageManager.getLang().equals("en"))
                            model.setCustomer_name(res[i][4]);
                        else
                            model.setCustomer_name(res[i][5]);

                        model.setCollection_date(res[i][6]);
                        model.setCollection_time(res[i][7]);
                        model.setExpectedDate(res[i][8]);
                        model.setStatus(res[i][9]);
                        model.setAssignedRoute(res[i][10]);

                        itemList.add(model);
                        if (res[i][10] != null && !res[i][10].trim().isEmpty()) {
                            uniqueRouteNames.add(res[i][10].trim());
                        }
                        if (languageManager.getLang().equals("en")) {
                            if (res[i][4] != null && !res[i][4].trim().isEmpty()) {
                                uniqueOutletNames.add(res[i][4].trim());
                            }
                        } else {
                            if (res[i][5] != null && !res[i][5].trim().isEmpty()) {
                                uniqueOutletNames.add(res[i][5].trim());
                            }
                        }

                    }
                    applyFilters();
//                    orderDeliveryFragmentAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(itemList.size()));


                    String[] sections1 = uniqueRouteNames.toArray(new String[0]);
                    String[] sections2 = uniqueOutletNames.toArray(new String[0]);
                    routeList.clear();
                    outletList.clear();

                    //route spinner
                    SpinnerDataModel routeModel = new SpinnerDataModel();
                    routeModel.setName(getResources().getString(R.string.delivery_routes));
                    routeModel.setId("0");
                    routeList.add(routeModel);

                    for (int i = 0; i < uniqueRouteNames.size(); i++) {
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(sections1[i]);
                        model.setId(sections1[i]);
//                        model.setId(String.valueOf(i+1));
                        routeList.add(model);
                    }
                    spRouteAdapter = new SpinnerAdapter(mContext, routeList);
                    spRouteSpinner.setAdapter(spRouteAdapter);

                    //outlet spinner
                    SpinnerDataModel outletModel = new SpinnerDataModel();
                    outletModel.setName(getResources().getString(R.string.select_outlet));
                    outletModel.setId("0");
                    outletList.add(outletModel);

                    for (int i = 0; i < uniqueOutletNames.size(); i++) {
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(sections2[i]);
                        model.setId(String.valueOf(i+1));
                        outletList.add(model);
                    }
                    spOutletAdapter = new SpinnerAdapter(mContext, outletList);
                    spOutletSpinner.setAdapter(spOutletAdapter);

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelOrderTodaysDeliveryDetailsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelOrderTodaysDeliveryDetailsTag);
        }
    }







}