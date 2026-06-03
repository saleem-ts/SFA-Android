package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetServiceJobHeaderAHKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobHeaderAHPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobHeaderAHTag;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHTag;

public class AllServiceJobActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View intentView;
    RelativeLayout rlBack,rlServiceJobSpinner,rlServiceJob;
    TextView tvTitle,tvAllServiceNames,tvServiceJob,tvServicejobCount,tvnodata;
    RecyclerView rvServiceJob;
    Spinner spServiceJob;
    ProgressBar progressBar;
    String  fromPage,custID;

    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;
    LanguageManager languageManager;

    String[] ServiceJobHeader={"A029004","A029004"};
    String[] AssetHeaderDescr={"As1001-Samsung 20 ltr 2 door Cooler ","As1001-Samsung 20 ltr 2 door Cooler "};
    String[] AssetReference={"A029004-JW Marriot Marquis Hotel","A029004-JW Marriot Marquis Hotel"};
    String[] Status={"open","Resolved"};
    private ArrayList<AllServiceJobDataModel> credList = new ArrayList<>() ;
    private AllServiceJobAdapter allServiceJobAdapter;

    String spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_all_service_job_design1);
            cast();
            getIntentValue();
            setSpinnerCat();
            initItemRecyclerView();
            Listener();        // attach spinner listener
            getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void setSpinnerCat() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.open), getResources().getString(R.string.Resolved),getResources().getString(R.string.Action_Taken )};
        spinnerCatList.clear();
        for (int i = 0; i < 4; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(AllServiceJobActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }
    private ArrayList<AllServiceJobDataModel> spiner(int position) {

        ArrayList<AllServiceJobDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("OP")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvServicejobCount.setText(String.valueOf(spinnerList.size()));

            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("RS")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvServicejobCount.setText(String.valueOf(spinnerList.size()));

            return spinnerList;
        }
        else if (position == 3) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("AT")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvServicejobCount.setText(String.valueOf(spinnerList.size()));

            return spinnerList;
        }
        else {
            return credList;
        }

    }

    private void getIntentValue() {
        if (getIntent().hasExtra("fromPage")) {
            fromPage = getIntent().getStringExtra("fromPage");
            custID = getIntent().getStringExtra("customer_id");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }



    private void Listener() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            tvTitle.setText(R.string.AH_Service_Job);

            spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
            {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinner = spinnerCatList.get(position).getName();
                    if (spinner.equals("All")) {
                        allServiceJobAdapter.updateList(credList);
                    } else {
                        allServiceJobAdapter.updateList(spiner(position));
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }




    private void initItemRecyclerView() {
        rvServiceJob=findViewById(R.id.rv_add_asset_home);
        setCustomerLayoutManager();
        allServiceJobAdapter = new AllServiceJobAdapter( this, credList);
        rvServiceJob.setAdapter(allServiceJobAdapter);
    }

    private void setCustomerLayoutManager() {
        rvServiceJob.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }

    private void getItemData() {
        try{
            String customerId;
            if(fromPage.equals("ahHome"))
            {
                customerId="";

            }
            else
            {
                customerId=custID;
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetServiceJobHeaderAHPHP)
                        .setTag(GetServiceJobHeaderAHTag)
                        .setListener(this)
                        .setKeys(GetServiceJobHeaderAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerId})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            }
            else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
    //        for(int i=0;i< ServiceJobHeader.length;i++)
    //        {
    //            AllServiceJobDataModel model = new AllServiceJobDataModel();
    //            model.setServiceJobHeader(ServiceJobHeader[i]);
    //            model.setAssetHeaderDescr(AssetHeaderDescr[i]);
    //            model.setAssetReference(AssetReference[i]);
    //            model.setStatus(Status[i]);
    //
    //            credList.add(model); //saving data into arraylist
    //        }
    //        allServiceJobAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        intentView=findViewById(R.id.abl_title);
        tvTitle =intentView.findViewById(R.id.tv_activity_title);
        rlBack=intentView.findViewById(R.id.rl_back);
        rlServiceJobSpinner=findViewById(R.id.rl_asset_spinner);
        rlServiceJob=findViewById(R.id.rl_assets);
        tvServiceJob=findViewById(R.id.tv_assets);
        tvnodata=findViewById(R.id.tv_nodata);
        spServiceJob=findViewById(R.id.sp_categories);
        tvServicejobCount=findViewById(R.id.tv_asset_count);
        progressBar=new ProgressBar(this);
        spinnerCat=findViewById(R.id.sp_categories);
        spinnerCatList = new ArrayList<>();
        languageManager = new LanguageManager(this);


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
            case GetServiceJobHeaderAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvnodata.setVisibility(View.VISIBLE);
                    allServiceJobAdapter.notifyDataSetChanged();

                } else {

                    tvnodata.setVisibility(View.GONE);
                    credList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobHeaderAHJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        AllServiceJobDataModel model = new AllServiceJobDataModel();
                        model.setServiceJobID(res[i][0]);
                        model.setSjh_Number(res[i][1]);
                        model.setServiceReqID(res[i][2]);
                        model.setSnr_Code(res[i][3]);
                        model.setAst_ID(res[i][4]);
                        model.setAst_Code(res[i][5]);
                        if (languageManager.getLang().equals("en")) {
                            model.setAst_Name(res[i][6]);
                            model.setAtm_Name(res[i][9]);
                            model.setCusName(res[i][12]);
                            model.setComplaintTitle(res[i][14]);
                            model.setComplaintType(res[i][15]);

                        }
                        else{
                            model.setAst_Name(res[i][19]);
                            model.setAtm_Name(res[i][20]);
                            model.setCusName(res[i][21]);
                            model.setComplaintTitle(res[i][22]);
                            model.setComplaintType(res[i][23]);

                        }
                        model.setAtm_ID(res[i][7]);
                        model.setAtm_Code(res[i][8]);
                        model.setCreatedDate(res[i][10]);
                        model.setStatus(res[i][11]);
                        model.setCusCode(res[i][13]);
                        model.setComplaintTypeID(res[i][16]);
                        model.setReqComments(res[i][17]);
                        model.setReqImages(res[i][18]);
                        credList.add(model);
                    }
                    allServiceJobAdapter.notifyDataSetChanged();
                    tvServicejobCount.setText(String.valueOf(credList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetServiceJobHeaderAHTag) {
//            progressBar.dismiss();
//            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetServiceJobHeaderAHTag);
//        }
            progressBar.dismiss();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetServiceJobHeaderAHTag);
        }
        // Display error message
        Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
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

