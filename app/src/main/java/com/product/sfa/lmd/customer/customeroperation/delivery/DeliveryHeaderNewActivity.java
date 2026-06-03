package com.product.sfa.lmd.customer.customeroperation.delivery;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.InvoiceHeaderLMDDeliveryTableAdapter;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DeliveryMenuListener;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.InvoiceDetialLmdDeliveryTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryDetailTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DeliveryHeaderNewActivity extends AppCompatActivity implements ApprovalRejectedListener, DeliveryMenuListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    DeliveryBatchHeaderPager viewPager;
    TabLayout tabLayout;
    String customer_id, transaction_id,dspId="";
    TextView tvActivityTitle;
    TabItem tabItem1, tabItem2,tabItem3;
    RelativeLayout rlTitle,rlDelivery, rl_back;
    View albView;
    ProgressBar progressBar;
    ProgressBar progressBarDocument;
    ImageView ivBack,ivMenu;
    DeliveryPageAdapter pageAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        InvoiceHeaderLMDDeliveryTableAdapter.init(this);
        DeliveryHeaderTableAdapter.init(this);
        NewDeliveryHeaderTableAdapter.init(this);
        NewDeliveryDetailTableAdapter.init(this);

        setContentView(R.layout.activity_delivery_header_new);
        cast();
        getIntentValues();
        listeners();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    protected void onResume() {
        super.onResume();
        //int k=tabLayout.getTabCount();
        try {


            if (LoginSharedPref.getDeliveryTab().equals("0")) {
                viewPager.setCurrentItem(0);
            } else {
                viewPager.setCurrentItem(Integer.parseInt(LoginSharedPref.getDeliveryTab().toString()));
            }
        }
        catch (Exception ex)
        {
            viewPager.setCurrentItem(0);
        }
        pageAdapter = new DeliveryPageAdapter(getSupportFragmentManager(), tabLayout.getTabCount(),customer_id,transaction_id);
        viewPager.setSwipeEnabled(false);
        viewPager.setAdapter(pageAdapter);
        tvActivityTitle.setText(getResources().getString(R.string.delivery));
        rlDelivery.setVisibility(View.GONE);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
                LoginSharedPref.setDeliveryTab(String.valueOf(tab.getPosition()));
                if (tab.getPosition() == 0 || tab.getPosition() == 1 || tab.getPosition() == 2)
                    pageAdapter.notifyDataSetChanged();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }

        });



        tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
                LoginSharedPref.setDeliveryTab("0");
                if (tab.getPosition() == 0 || tab.getPosition() == 1 || tab.getPosition() == 2)
                    pageAdapter.notifyDataSetChanged();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }

        });

        try {


            if (LoginSharedPref.getDeliveryTab().equals("0")) {
                viewPager.setCurrentItem(0);
            } else {
                viewPager.setCurrentItem(Integer.parseInt(LoginSharedPref.getDeliveryTab().toString()));
            }
        }
        catch (Exception ex)
        {
            viewPager.setCurrentItem(0);
        }

        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
    }


    private void listeners() {


        rl_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void cast() {
        try{
        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        tabItem1 = (TabItem) findViewById(R.id.tab1);
        tabItem2 = (TabItem) findViewById(R.id.tab2);
        tabItem3 = (TabItem) findViewById(R.id.tab3);
        viewPager = (DeliveryBatchHeaderPager) findViewById(R.id.vpager);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlTitle = findViewById(R.id.rl_title);
        rl_back = findViewById(R.id.rl_back);
        albView = findViewById(R.id.abl_customer_selection);
        rlDelivery = albView.findViewById(R.id.rl_on_call_layout);
        ivMenu = albView.findViewById(R.id.iv_menu);
        progressBar= new ProgressBar(this);
        progressBarDocument= new ProgressBar(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private String VoidJson(String dlnid) {
        //delNoteList.addAll(NewDeliveryHeaderTableAdapter.getAllDeliveryHeaderDataNew(customer_id,transaction_id));
       // dln_ID= dlnid;//delNoteList.get(pos).getDlnID();
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        //for (int i = 0; i < data.size(); i++) {
        obj = new JSONObject();
        try {

            obj.put("dlnID", dlnid);// delNoteList.get(pos).getDlnID());
            obj.put("VoidMode","offline");
            obj.put("VoidUser",  LoginSharedPref.getUsrId());
            obj.put("VoidDate", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY));
            obj.put("VoidTime", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_24));
            obj.put("VoidPlatform","android");
            obj.put("VoidStatus","Y");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);
        //}
        return String.valueOf(jsonArray);
    }

    @Override
    public void deleteDelivery(int pos, String DspId) {
        try {
        dspId = DspId;
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", pos);
        }
        catch (Exception ex)
        {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "delete", null);
        }


    }

    @Override
    public void voidMenu(int Pos, String apNo) {

    }

    @Override
    public void invoicegenerateTD(int pos, String dln_id1) {
//        dlnIdForDocument = dln_id1;
//        Intent intent = new Intent(this, StyrofoamDeliveryActivity.class);
//        intent.putExtra("customer_id", customer_id);
//        intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("DlnID", dln_id1);
//        intent.putExtra("Type", "ODI");
//        startActivityForResult(intent, 1);
//        CheckNetworkStatus status = new CheckNetworkStatus(this);
//        if (status.isConnected() != null) {
//            uploadODIData(dln_id1);
//        }
//        else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok),"", "");        }
    }

    @Override
    public void alertmsg() {

    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("delete")) {
//            NewDeliveryHeaderTableAdapter.updateVoidFlag(dspId, "1");
//            InvoiceHeaderLMDDeliveryTableAdapter.updateVoidFlag(dspId, "Y");
            NewDeliveryHeaderTableAdapter.deleteDeliveryVoid(dspId);
            NewDeliveryDetailTableAdapter.deleteDeliveryVoid(dspId);
            InvoiceHeaderLMDDeliveryTableAdapter.deleteDeliveryVoid(dspId);
            String delStatus = DeliveryHeaderTableAdapter.getDeliveryStatus(dspId);
            if(delStatus.equals("PD")){
                DeliveryHeaderTableAdapter.updateIsUpdate(dspId, "N","ND","Y");
            }
            else {
                DeliveryHeaderTableAdapter.updateIsUpdate(dspId, "N","NP","N");
            }
            try {


                if (LoginSharedPref.getDeliveryTab().equals("0")) {
                    viewPager.setCurrentItem(0);
                } else {
                    String s=LoginSharedPref.getDeliveryTab().toString();
                    viewPager.setCurrentItem(Integer.parseInt(LoginSharedPref.getDeliveryTab().toString()));
                    //viewPager.setCurrentItem(2);
                }
            }
            catch (Exception ex)
            {
                viewPager.setCurrentItem(0);
            }
            pageAdapter = new DeliveryPageAdapter(getSupportFragmentManager(), tabLayout.getTabCount(),customer_id,transaction_id);
            viewPager.setSwipeEnabled(false);
            viewPager.setAdapter(pageAdapter);
            tvActivityTitle.setText(getResources().getString(R.string.delivery));
            tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                @Override
                public void onTabSelected(TabLayout.Tab tab) {
                    viewPager.setCurrentItem(tab.getPosition());
                    LoginSharedPref.setDeliveryTab(String.valueOf(tab.getPosition()));
                    if (tab.getPosition() == 0 || tab.getPosition() == 1 || tab.getPosition() == 2)
                        pageAdapter.notifyDataSetChanged();
                }

                @Override
                public void onTabUnselected(TabLayout.Tab tab) {

                }

                @Override
                public void onTabReselected(TabLayout.Tab tab) {

                }

            });


            tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                @Override
                public void onTabSelected(TabLayout.Tab tab) {
                    viewPager.setCurrentItem(tab.getPosition());
                    LoginSharedPref.setDeliveryTab(String.valueOf(tab.getPosition()));
                    if (tab.getPosition() == 0 || tab.getPosition() == 1 || tab.getPosition() == 2)
                        pageAdapter.notifyDataSetChanged();
                }

                @Override
                public void onTabUnselected(TabLayout.Tab tab) {

                }

                @Override
                public void onTabReselected(TabLayout.Tab tab) {

                }

            });

            try {


                if (LoginSharedPref.getDeliveryTab().equals("0")) {
                    viewPager.setCurrentItem(0);
                } else {
                    viewPager.setCurrentItem(Integer.parseInt(LoginSharedPref.getDeliveryTab().toString()));
                }
            }
            catch (Exception ex)
            {
                viewPager.setCurrentItem(0);
            }

            viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));


            Toast.makeText(this,"This transaction  deleted successfully", Toast.LENGTH_SHORT).show();


            //showAlertDialog("", "Invoice voided successfully...", getString(R.string.ok), "", "invsuccess");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Rejected")) {
        }


    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals("insODITag")) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", errorMessage.toString(), getString(R.string.ok), "", "");
        }
        if (String.valueOf(tag).equals("GetInvoicePrintTag")) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", errorMessage.toString(), getString(R.string.ok), "", "");
        }
        if (String.valueOf(tag).equals("insMDITag")) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", errorMessage.toString(), getString(R.string.ok), "", "");
        }
        if (String.valueOf(tag).equals("insARINSTag")) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", errorMessage.toString(), getString(R.string.ok), "", "");
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }



    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void RejectApproval(int pos, String dlnid1, String transaction_id1, String cusId1, String dspid1, String custype1, String deptid1, String ispickuporders1, String delnumber1, String delnumberloadin1, String type1) {

    }
}