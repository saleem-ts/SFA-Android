package com.product.sfa.customer.customeroperation.customerprofile.securityDeposit;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponHomeAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class AvailableCouponFragment extends Fragment
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    RelativeLayout relAddNew;
    View view;
    TextView tvTransferOutCount, tvNoData;
    Context mContext;
    ProgressBar progressBar;
    SwipeRefreshLayout transOutSwipeRefresh;
    String transferID = "",customerId;
    String transferStatus = "";
    private RecyclerView rvItems;
    private CustomerCouponHomeAdapter transferOutHeaderAdapter;
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();
    ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();
    LanguageManager languageManager;

    private LogFile logFile;
    LinearLayout liDivider;
    String[] assetname = {"Jw Marious Marquit Hotel","Jw Marious Marquit Hotel ","Jw Marious Marquit Hotel"};
    String[] assetcode = {"Jw-15000","Jw-15000 ","Jw-15000"};
    String[] cuscode = {"cus-15000","cus-15000 ","cus-15000"};
    String[] aahname = {"name12","name12-15000 ","name1215000"};

    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    private final int BARCODE_SCAN_REQUEST_CODE = 101;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;


    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null) {
            customerId = getArguments().getString("customerId", "");
        }
        try {
            view = inflater.inflate(R.layout.fragmentready_available_coupon, container, false);
            RouteDetailsTableAdapter.init(mContext);
            BookCustomerDetailsTableAdapter.init(mContext);
            cast();
            initCustomerRecyclerView();
            listeners();
            CouponInhandDetailData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

        return view;
    }



    @Override
    public void onResume() {
        super.onResume();

    }

    @TargetApi(Build.VERSION_CODES.N)
    private void listeners() {




//        transOutSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
//            @Override
//            public void onRefresh() {
////                transOutSwipeRefresh.setEnabled(false);
//                requireActivity().getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//
//                if (!(transferStatus.equals("RM"))) {
//                    AssetReadyTodeliver();
//                } else {
//                    if (transOutSwipeRefresh.isRefreshing()) {
//                        transOutSwipeRefresh.setRefreshing(false);
//                        //transOutSwipeRefresh.setEnabled(true);
//                        requireActivity(). getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                    }
//                }
//            }
//        });
    }
    private void CouponInhandDetailData() {
        try {
            coupon_listtable.clear();
            coupon_list.clear();
            coupon_listtable.addAll(BookCustomerDetailsTableAdapter.getAllVanstockforcustomerActive(customerId));
            for (int i = 0; i < coupon_listtable.size(); i++) {
                CouponCollectionDataModel model = new CouponCollectionDataModel();
                model.setQty(coupon_listtable.get(i).getCount());
                model.setCus_ID(customerId);
                model.setCount(coupon_listtable.get(i).getLeaf_count());
                model.setCpb_Cpm_ID(coupon_listtable.get(i).getCpm_ID());
                if (languageManager.getLang().equals("en")) {

                    model.setCpm_Name(coupon_listtable.get(i).getCpm_Name());
                } else {
                    model.setCpm_Name(coupon_listtable.get(i).getCpm_ArName());

                }
                model.setCpb_ID(coupon_listtable.get(i).getCpb_ID());
                model.setCpm_Image(coupon_listtable.get(i).getCpm_Image());
                coupon_list.add(model);
            }
            transferOutHeaderAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }



    }

    private void cast() {
        try {
//        tvTransferOutCount = view.findViewById(R.id.tv_size);
//        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
//        liDivider = view.findViewById(R.id.lin_divider_add);
            tvNoData = view.findViewById(R.id.tv_nodata_vanstock_gs);
            languageManager = new LanguageManager(mContext);

            progressBar = new ProgressBar(mContext);

            new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_tran_out_layout));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvItems = view.findViewById(R.id.rv_activecoupon_dynamic);
            setCustomerLayoutManager();
            transferOutHeaderAdapter = new CustomerCouponHomeAdapter(mContext, coupon_list, customerId);
            rvItems.setAdapter(transferOutHeaderAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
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

    }






    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }







}