package com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.AllServiceJobActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.AllServiceJobDataModel;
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

import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHTag;

public class ServiceRequestActivity extends AppCompatActivity  implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View intentView;
    RelativeLayout rlBack,rlServiceReqSpinner,rlServiceReq;
    TextView tvTitle,tvAllService,tvServiceReq,tvServicereqCount,tvnodata;
    RecyclerView rvServicerequest;
    ProgressBar progressBar;
    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;

    String[] date={"16 aug 2021","16 aug 2021","16 aug 2021","16 aug 2021"};
    String[] time={"17:20","14:20","17:20","17:20"};
    String[] servicereqheader={"Samsung 20 Ltr 2 Door Cooler","Samsung 20 Ltr 2 Door Cooler","Samsung 20 Ltr 2 Door Cooler","Samsung 20 Ltr 2 Door Cooler"};
    String[] item={"As1001-Samsung 20 ltr 2 door Cooler ","As1001-Samsung 20 ltr 2 door Cooler ","As1001-Samsung 20 ltr 2 door Cooler ","As1001-Samsung 20 ltr 2 door Cooler "};
    String[] status={"created","Responded","Assigned","Action Taken"};
    String[] reference={"A029004-JW Marriot Marquis Hotel","A029004-JW Marriot Marquis Hotel","A029004-JW Marriot Marquis Hotel","A029004-JW Marriot Marquis Hotel"};
    private ArrayList<ServiceRequestDataModel> credList = new ArrayList<>() ;
    private ServiceRequestAdapter serviceRequestAdapter;
    String spinner;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_service_request_actvity);
            cast();
            initItemRecyclerView();
            getItemData();
            setSpinnerCat();

            Listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerCat()
    {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.open), getResources().getString(R.string.Resolved), getResources().getString(R.string.Assigned),getResources().getString(R.string.Action_Taken )};
        spinnerCatList.clear();
        for (int i = 0; i < 5; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(ServiceRequestActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }
    private ArrayList<ServiceRequestDataModel> spinner(int position) {

        ArrayList<ServiceRequestDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("OP")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvServicereqCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("RS")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvServicereqCount.setText(String.valueOf(spinnerList.size()));

            return spinnerList;
        }
        else if (position == 3) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("AS")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvServicereqCount.setText(String.valueOf(spinnerList.size()));

            return spinnerList;
        }
        else if (position == 4) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("AT")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvServicereqCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else {
            return credList;
        }

    }

    private void Listener() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            tvTitle.setText(R.string.AH_Service_Request);
            spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
            {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinner = spinnerCatList.get(position).getName();
                    if (spinner.equals("All")) {
                        serviceRequestAdapter.updateList(credList);
                    } else {
                        serviceRequestAdapter.updateList(spinner(position));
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initItemRecyclerView() {
        rvServicerequest=findViewById(R.id.rv_add_service_request_home);
        setCustomerLayoutManager();
        serviceRequestAdapter = new ServiceRequestAdapter( this, credList);
        rvServicerequest.setAdapter(serviceRequestAdapter);
    }

    private void setCustomerLayoutManager() {
        rvServicerequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetServiceRequestHeaderAHPHP)
                        .setTag(GetServiceRequestHeaderAHTag)
                        .setListener(this)
                        .setKeys(GetServiceRequestHeaderAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            }
            else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }

    //        for(int i=0;i< servicereqheader.length;i++)
    //        {
    //            ServiceRequestDataModel model = new ServiceRequestDataModel();
    //            model.setDate(date[i]);
    //            model.setTime(time[i]);
    //            model.setServicereqheader(servicereqheader[i]);
    //            model.setItem(item[i]);
    //            model.setStatus(status[i]);
    //            model.setReference(reference[i]);
    //            credList.add(model); //saving data into arraylist
    //        }
    //        serviceRequestAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        progressBar=new ProgressBar(this);
        intentView=findViewById(R.id.abl_title);
        tvTitle =intentView.findViewById(R.id.tv_activity_title);
        rlBack=intentView.findViewById(R.id.rl_back);
        rlServiceReq=findViewById(R.id.rl_service_request);
        tvServiceReq=findViewById(R.id.tv_service_request);
        tvnodata=findViewById(R.id.tv_nodata);
        tvServicereqCount=findViewById(R.id.tv_service_number_request_count);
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
            case GetServiceRequestHeaderAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvnodata.setVisibility(View.VISIBLE);
                    serviceRequestAdapter.notifyDataSetChanged();

                } else {

                    tvnodata.setVisibility(View.GONE);
                    credList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestHeaderAHJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        ServiceRequestDataModel model = new ServiceRequestDataModel();
                        model.setServiceReqID(res[i][0]);
                        model.setSnr_Code(res[i][1]);
                        model.setAst_ID(res[i][2]);
                        model.setAst_Code(res[i][3]);
                        if (languageManager.getLang().equals("en")) {
                            model.setAst_Name(res[i][4]);
                        }else{
                            model.setAst_Name(res[i][10]);

                        }
                        model.setAtm_ID(res[i][5]);
                        model.setAtm_Code(res[i][6]);
                        if (languageManager.getLang().equals("en")) {
                            model.setAtm_Name(res[i][7]);
                        }else{
                            model.setAtm_Name(res[i][11]);

                        }
                        model.setCreatedDate(res[i][8]);
                        model.setStatus(res[i][9]);



                        credList.add(model);
                    }
                    serviceRequestAdapter.notifyDataSetChanged();
                    tvServicereqCount.setText(String.valueOf(credList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetServiceRequestHeaderAHTag) {
            progressBar.dismiss();
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetServiceRequestHeaderAHTag);
        }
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
