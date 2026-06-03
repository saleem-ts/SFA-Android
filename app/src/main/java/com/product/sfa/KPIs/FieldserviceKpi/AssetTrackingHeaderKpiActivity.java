package com.product.sfa.KPIs.FieldserviceKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderPHP;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderTag;


public class AssetTrackingHeaderKpiActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {


    View ablView;
    RelativeLayout rl_back,ivMenu;
    TextView tvTitle, tvRange, tvRangeCount, tvNodata;
    RecyclerView rvAsset;

    ProgressBar progressBar;

    String udp_ID,cus_ID;

    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;

    private AssetTrackingHeaderKpiAdapter assetTrackingHeaderKpiAdapter;
    private ArrayList<AssetTrackingHeaderKpiModel> assetList = new ArrayList<>();

    String spinner;
    String[] AccessPoint = {"P123556324", "P456725884"};
    String[] Location = {"M1235145", "S1456758866"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_tracking_header_kpi);
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        setSpinnerCat();
        getItemData();
        listners();
    }

    private void cast() {
        ablView = findViewById(R.id.abl_asset_track);
        tvTitle = ablView.findViewById(R.id.tv_activity_title);
        rl_back = ablView.findViewById(R.id.rl_back);
        ivMenu = ablView.findViewById(R.id.rl_menu);

        tvRange = findViewById(R.id.tv_In_Range);
        tvRangeCount = findViewById(R.id.tv_In_Range_count);
        progressBar = new ProgressBar(this);
        tvNodata = findViewById(R.id.tv_no_data);

        spinnerCat = findViewById(R.id.sp_dispute_type);
        spinnerCatList = new ArrayList<>();
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.asset_tracking));
        ivMenu.setVisibility(View.INVISIBLE);

    }

    private void initItemsRecyclerView() {
        rvAsset = findViewById(R.id.rv_completed_request);
        setCustomerLayoutManager();
        assetTrackingHeaderKpiAdapter = new AssetTrackingHeaderKpiAdapter(this, assetList);
        rvAsset.setAdapter(assetTrackingHeaderKpiAdapter);
    }


    private void setCustomerLayoutManager() {
        rvAsset.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void listners() {
        rl_back.setOnClickListener(view -> {

            finish();

        });
//        ivMenu.setOnClickListener(v -> {
//            PopupMenu menuObject = new PopupMenu(this, v);
//
//            menuObject.inflate(R.menu.asset_detail);
//
//            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                @Override
//                public boolean onMenuItemClick(MenuItem item) {
//                    switch ((item.getItemId())) {
//                        case R.id.asset:
//
//                            Intent intent = new Intent(AssetTrackingHeaderKpiActivity.this, AddNewAssetKpiActivity.class);
////                            intent.putExtra("customerId", customerId );
////                            intent.putExtra("transaction_id", transaction_id );
////                            intent.putExtra("id", id );
////                            intent.putExtra("assetUniqueId", "" );
////                            intent.putExtra("page", "AddNew" );
//                            startActivity(intent);
//
//
//
//                            return true;
//                    }
//                    return true;
//                }
//            });
//            menuObject.show();
//        });
        spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                spinner = spinnerCatList.get(position).getName();
                if (spinner.equals("All Assets")) {
                    assetTrackingHeaderKpiAdapter.updateList(assetList);
                    tvRangeCount.setText(String.valueOf(assetList.size()));
                } else {
                    assetTrackingHeaderKpiAdapter.updateList(spiner(position));
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }


    private void setSpinnerCat() {
        String[] sections = {getResources().getString(R.string.All_assets), getResources().getString(R.string.visited), getResources().getString(R.string.tracked),getResources().getString(R.string.not_tracked)};
        spinnerCatList.clear();
        for (int i = 0; i < 4; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(AssetTrackingHeaderKpiActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }
    private ArrayList<AssetTrackingHeaderKpiModel> spiner(int position) {

        ArrayList<AssetTrackingHeaderKpiModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < assetList.size(); i++) {
                if (assetList.get(i).getType().equalsIgnoreCase("Visited")) {
                    spinnerList.add(assetList.get(i));
                }
            }
            tvRangeCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < assetList.size(); i++) {
                if (assetList.get(i).getType().equalsIgnoreCase("Tracked")) {
                    spinnerList.add(assetList.get(i));
                }
            }
            tvRangeCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else if (position == 3) {
            for (int i = 0; i < assetList.size(); i++) {
                if (assetList.get(i).getType().equalsIgnoreCase("Not Tracked")) {
                    spinnerList.add(assetList.get(i));
                }
            }
            tvRangeCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }else {
            return assetList;
        }

    }
    private void getItemData() {

//        for (int i = 0; i < AccessPoint.length; i++) {
//            AssetTrackingHeaderKpiModel model = new AssetTrackingHeaderKpiModel();
//
//            model.setAssetheader(AccessPoint[i]);
//            model.setAssetdesc(Location[i]);
//
//            assetList.add(model); //saving data into arraylist
//
//        }
//        assetTrackingHeaderKpiAdapter.notifyDataSetChanged(); //notify to the adapater

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + AssetTrackingHeaderPHP)
                    .setKeys(Constants.AssetTrackingHeaderKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId()})
                    .setTag(AssetTrackingHeaderTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }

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
            case AssetTrackingHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    assetList.clear();
                    tvRangeCount.setVisibility(View.VISIBLE);
                    assetTrackingHeaderKpiAdapter.notifyDataSetChanged();
                } else {

                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AssetTrackingHeaderJson, Constants.JSON_ARRAY_RESULT);

                    assetList.clear();

                    for (int i = 0; i < res.length; i++) {
                        AssetTrackingHeaderKpiModel model = new AssetTrackingHeaderKpiModel();
                        model.setAtm_ID(res[i][0]);
                        model.setAtm_Name(res[i][2]);
                        model.setCus_ID(res[i][3]);
                        model.setCus_Code(res[i][4]);
                        model.setCus_Name(res[i][5]);
                        model.setCus_NameArabic(res[i][6]);
                        model.setAst_ID(res[i][7]);
                        model.setAst_Code(res[i][8]);
                        model.setAst_Name(res[i][9]);
                        model.setType(res[i][10]);
                        model.setAtm_Code(res[i][1]);
                        model.setAah_img(res[i][13]);
                        model.setAah_Name(res[i][11]);
                        model.setAah_Remarks(res[i][12]);
                        model.setAah_rsn_ID(res[i][14]);
                        model.setPlanogram(res[i][15]);


//                        model.setAssetTrackingID(res[i][0]);
//                        model.setUdp_ID(res[i][1]);
//                        model.setCreatedDate(res[i][2]);
//                        model.setAtm_ID(res[i][3]);
//                        model.setAtm_Code(res[i][4]);
//                        model.setAtm_Name(res[i][05]);
//                        model.setUsr_ID(res[i][06]);
//                        model.setUsr_Code(res[i][7]);
//                        model.setUsr_Name(res[i][8]);
//                        model.setCus_ID(res[i][9]);
//                        model.setCus_Code(res[i][10]);
//                        model.setCus_Name(res[i][11]);
//                        model.setCus_NameArabic(res[i][12]);
//                        model.setRot_ID(res[i][13]);
//                        model.setRot_Code(res[i][14]);
//                        model.setRot_Name(res[i][15]);
//                        model.setRot_ArabicName(res[i][16]);
//                        model.setAst_ID(res[i][17]);
//                        model.setAst_Code(res[i][18]);
//                        model.setAst_Name(res[i][19]);
//                        model.setImage(res[i][20]);
//                        model.setTemp(res[i][21]);
//                        model.setRemarks(res[i][22]);
//                        model.setImages(res[i][23]);
//                        model.setSnr_Remarks(res[i][24]);
//                        model.setCas_asn_ID(res[i][25]);
//                        model.setStatus(res[i][26]);


                        assetList.add(model);
                    }
                    assetTrackingHeaderKpiAdapter.notifyDataSetChanged();
                    tvRangeCount.setText(String.valueOf(assetList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
//        }catch (Exception e){}


    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.AssetTrackingHeaderTag) {
            progressBar.dismiss();
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}