package com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ReturnScheduleActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnNewActivity;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import java.util.ArrayList;

public class GoodReturnHomeDynamicActivity extends AppCompact implements DynamicListener, CustomAlertDialogOld.OnAlertButtonClickListeners{

    TextView tvActivityTitle;
    RelativeLayout rl_title, rlBack;
    View albView;
    String GRSettings , customer_id, transaction_id, payment_type, PageName;

    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicMerchandiserAdapter dynamicHomeAdaptor;
    private ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();
    private boolean returnOptionsEnabled = true;

    CustomerDataModel cusData;

    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL,
                false) {

        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicHomeAdaptor = new DynamicMerchandiserAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);
    }


    @Override
    public void onBackPressed() {
        try {
            dynamicArrayLists.get(0).setEnable(true);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(true);
            dynamicArrayLists.get(1).setVisible(true);
            dynamicArrayLists.get(2).setEnable(true);
            dynamicArrayLists.get(2).setVisible(true);

            Intent intent = new Intent(GoodReturnHomeDynamicActivity.this, NewSalesJobDynamicActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("isPage", "BR");
            intent.putExtra("pKey", "");
            intent.putExtra("salID", "");
            intent.putExtra("headIdRecent", "");
            startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    private void setInitData() {
        try {
            dynamicArrayLists.clear();
            String[] name = {getResources().getString(R.string.Open_Return), getResources().getString(R.string.Restricted_Return), getResources().getString(R.string.Scheduled_Return)};
            String[] id = {"1", "2", "3"};
            String[] desc = {getResources().getString(R.string.Open_Return_desc), getResources().getString(R.string.Restricted_Return_desc), getResources().getString(R.string.Scheduled_Return_desc)};
            int[] img = {R.drawable.gr1, R.drawable.grr, R.drawable.gsr};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayList list = new DynamicArrayList();
                list.setDone(false);
                list.setMand(false);
                list.setEnable(false);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setDesc(desc[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                dynamicArrayLists.add(list);
            }
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String value = (cusData.getGRSettings());

            String[] mand = value.split("\\s*-\\s*");


            if (value.contains("OP")) {
                dynamicArrayLists.get(0).setEnable(true);
                dynamicArrayLists.get(0).setVisible(true);
            } else {
                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(false);
            }
            if (value.contains("RE")) {
                dynamicArrayLists.get(1).setEnable(true);
                dynamicArrayLists.get(1).setVisible(true);
            } else {
                dynamicArrayLists.get(1).setEnable(false);
                dynamicArrayLists.get(1).setVisible(false);
            }

            if (value.contains("SC")) {
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);
            } else {
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(2).setVisible(false);
            }
            dynamicHomeAdaptor.updateList(filterByVisibility());

            GRSettings = SalesTransactionDetailTableAdapter.getSingleRetType(customer_id, "GR");
            if (GRSettings != null) {
                if (GRSettings.contains("OP")) {
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(2).setVisible(false);
                } else if (GRSettings.contains("RE")) {
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(2).setVisible(false);
                } else if (GRSettings.contains("SC")) {
                    dynamicArrayLists.get(2).setEnable(true);
                    dynamicArrayLists.get(2).setVisible(true);
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);
                }
            } else {
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);
                dynamicArrayLists.get(0).setEnable(true);
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(1).setEnable(true);
                dynamicArrayLists.get(1).setVisible(true);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private ArrayList<DynamicArrayList> filterByVisibility() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CustomerTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            setContentView(R.layout.activity_good_return_home_dynamic);
            getIntentValues();
            cast();
            setDynamicRv();
            listners();
            initValuesToViews();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        try {
            setInitData();
            GRSettings = SalesTransactionDetailTableAdapter.getSingleRetType(customer_id, "GR");
            if (GRSettings != null) {
                if (GRSettings.contains("OP")) {
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(2).setVisible(false);
                } else if (GRSettings.contains("RE")) {
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(2).setVisible(false);
                } else if (GRSettings.contains("SC")) {
                    dynamicArrayLists.get(2).setEnable(true);
                    dynamicArrayLists.get(2).setVisible(true);
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);
                }
            } else {
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);
                dynamicArrayLists.get(0).setEnable(true);
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(1).setEnable(true);
                dynamicArrayLists.get(1).setVisible(true);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    @Override
    public void OnClick(String id) {
        try {
            switch (id) {
                case "1": {
                    if (returnOptionsEnabled) {

                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(2).setEnable(false);
                        dynamicArrayLists.get(2).setVisible(false);

                        Intent intent = new Intent(GoodReturnHomeDynamicActivity.this, ReturnNewActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("PageName", "GR");
                        intent.putExtra("retType", "OP");
                        startActivity(intent);
                        finish();
                    }
                }
                break;
                case "2": {
                    if (returnOptionsEnabled) {
                        // Disable other return options
//                    cvOpenRtn.setEnabled(false);
//                    cvShcedules.setEnabled(false);
                        dynamicArrayLists.get(0).setEnable(false);
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(2).setEnable(false);
                        dynamicArrayLists.get(2).setVisible(false);

                        Intent intent = new Intent(GoodReturnHomeDynamicActivity.this, ReturnActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("PageName", "GR");
                        intent.putExtra("cusData", GRSettings);
                        intent.putExtra("retType", "RE");
                        startActivity(intent);
                        finish();
                    }
                }
                break;
                case "3": {
                    if (returnOptionsEnabled) {
                        // Disable other return options

                        dynamicArrayLists.get(0).setEnable(false);
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(1).setVisible(false);
                        Intent intent = new Intent(GoodReturnHomeDynamicActivity.this, ReturnScheduleActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("PageName", "GR");
                        intent.putExtra("retType", "SC");
                        startActivity(intent);
                        finish();
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            PageName = getIntent().getStringExtra("PageName");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_intent));
        }

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.good_return));

    }
    private void listners() {
        try {
            rlBack.setOnClickListener(view -> {

                dynamicArrayLists.get(0).setEnable(true);
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(1).setEnable(true);
                dynamicArrayLists.get(1).setVisible(true);
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);


                Intent intent = new Intent(GoodReturnHomeDynamicActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "BR");
                intent.putExtra("pKey", "");
                intent.putExtra("salID", "");
                intent.putExtra("headIdRecent", "");
                startActivity(intent);
                finish();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            rl_title = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlBack = albView.findViewById(R.id.rl_back);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(this)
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
}