package com.product.sfa.lmd.customer.customeroperation.delivery;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryHeaderTableAdapter;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DeliveryHeaderListingActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {

    RecyclerView rvPreInvoiced, rvDispatched, rvDelievered;
    TextView tvActivityTitle,tvPreInvoicedOrderCount,tvDispatchedOrderCount,tvDeliveredOrderCount;
    View ablView;
    RelativeLayout rl_back;
    EditText etSearch;
    ImageView ivClear;
    LanguageManager languageManager;
    ProgressBar progressBar;
    String customer_id,transaction_id;
    private LogFile logFile;

    private PreInvoicedOrdersAdapter preInvoicedOrdersAdapter;
    private DispatchedOrdersAdapter dispatchedOrdersAdapter;
    private DeliveredOrdersAdapter deliveredOrdersAdapter;

    private ArrayList<DeliveryHeaderArrayList> preinvoicedList = new ArrayList<>();
    private ArrayList<DeliveryHeaderArrayList> dispatchedList = new ArrayList<>();
    private ArrayList<DeliveryHeaderArrayList> deliveredList = new ArrayList<>();
    private ArrayList<DeliveryHeaderDataModel> item_list = new ArrayList<>();
    private ArrayList<DeliveryHeaderDataModel> item_list_preOrder = new ArrayList<>();
    private ArrayList<DeliveryHeaderArrayList> item_list_delivered = new ArrayList<>();


    String[] OrderNum = {"LPO1234563"};
    String[] InvNo = {"INV1234563"};
    String[] DispId = {"DIS1234563"};
    String[] OrderType = {"Dispatched"};
    String[] OrderTypeLabel = {"Inv.Id"};
    String[] date = {"21 Feb 2021"};
    String[] time = {"10.23"};
    String[] status = {"FD"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
        setContentView(R.layout.activity_delivery_header_listing);
        DeliveryHeaderTableAdapter.init(this);
        NewDeliveryHeaderTableAdapter.init(this);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecylerView();

        listners();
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
        try{
        super.onResume();
        getDeliveredData();
        getPreInvoicedData();
        getDispatchedData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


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
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
    }


    private void getDeliveredData() {
        try{
        deliveredList.clear();
        item_list_delivered = NewDeliveryHeaderTableAdapter.getAllDeliveryHeaderDataNew(customer_id, transaction_id);

        for(int i=0;i< item_list_delivered.size();i++)
        {
            DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(item_list_delivered.get(i).getDate());
            //  model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
            model2.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            model.setDate(date);
            model.setOrderNo(item_list_delivered.get(i).getOrderNo());
            model.setDispatch_id(item_list_delivered.get(i).getDspId());


            if(item_list_delivered.get(i).getInvoiceStatus().equals("pre_invoice")){
                model.setOrderType("Pre-Invoiced");
                model.setInvoiceId("Inv ID : "+item_list_delivered.get(i).getInvoiceId());
            }
            else {
                model.setOrderType("Dispatched");
                model.setInvoiceId("Disp ID : "+item_list_delivered.get(i).getDlnId());
            }

          //  model.setTime(time[i]);
            model.setStatus(item_list_delivered.get(i).getStatus());
            deliveredList.add(model); //saving data into arraylist
        }
        deliveredOrdersAdapter.notifyDataSetChanged();
        tvDeliveredOrderCount.setText(String.valueOf(deliveredList.size()));

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getDispatchedData() {
//        for(int i=0;i< OrderNum.length;i++)
//        {
//            DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
//            model.setDate(date[i]);
//            model.setOrderNo(OrderNum[i]);
//            model.setDispId(DispId[i]);
//            dispatchedList.add(model); //saving data into arraylist
//        }
//        dispatchedOrdersAdapter.notifyDataSetChanged();
        dispatchedList.clear();
        // dispatchedList.addAll(DeliveryHeaderTableAdapter.getAllDispatchedData(customerid));
        //cusData = CustomerTableAdapter.getSingleCustomerType(customerid);

            item_list = DeliveryHeaderTableAdapter.getAllDispatchedData(customer_id);
            String approvalStatus="";
        for(int i=0;i<item_list.size();i++)
        {
            DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
            model.setDate(item_list.get(i).getDate());
            model.setOrderNo(item_list.get(i).getOrder_id());
            model.setDispatch_id(item_list.get(i).getDsp_dispatch_id());
            model.setDspId(item_list.get(i).getDsp_id());
            model.setTime(item_list.get(i).getTime());
            model.setDspOrdId(item_list.get(i).getDsp_ord_id());
            model.setSalId(item_list.get(i).getSalesId());
            model.setNd_status(item_list.get(i).getNd_status());
            model.setDelivery_status(item_list.get(i).getDeliveryStatus());
            model.setPaymentType(item_list.get(i).getPaymentType());
            model.setInvoiceStatus("post_invoice");
//            approvalStatus=PartialDeliveryApprovalHeaderTableAdapter.getApprovalStatus(item_list.get(i).getDsp_id());
//            if(!approvalStatus.equals("")){
//                model.setApprovalStatus(approvalStatus);
//            }
            dispatchedList.add(model); //saving data into arraylist
        }
        tvDispatchedOrderCount.setText(String.valueOf(dispatchedList.size()));

        dispatchedOrdersAdapter.notifyDataSetChanged(); //notify to the adapater
        //tvDispatch.setText("Dispatched (" + dispatchedList.size()+")");

    }
    private void getPreInvoicedData() {
//        for(int i=0;i< OrderNum.length;i++)
//        {
//            DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
//            model.setDate(date[i]);
//            model.setOrderNo(OrderNum[i]);
//            model.setInvNo(InvNo[i]);
//            preinvoicedList.add(model); //saving data into arraylist
//        }
//        preInvoicedOrdersAdapter.notifyDataSetChanged();
        preinvoicedList.clear();
        // dispatchedList.addAll(DeliveryHeaderTableAdapter.getAllDispatchedData(customerid));
        //cusData = CustomerTableAdapter.getSingleCustomerType(customerid);

        item_list_preOrder = DeliveryHeaderTableAdapter.getAllDispatchedDataForPreOrder(customer_id);
        for(int i=0;i<item_list_preOrder.size();i++)
        {
            DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
            model.setDate(item_list_preOrder.get(i).getDate());
            model.setOrderNo(item_list_preOrder.get(i).getOrder_id());
            model.setDispatch_id(item_list_preOrder.get(i).getDsp_dispatch_id());
            model.setDspId(item_list_preOrder.get(i).getDsp_id());
            model.setTime(item_list_preOrder.get(i).getTime());
            model.setInvNo(item_list_preOrder.get(i).getInvoiceNo());
            model.setDspOrdId(item_list_preOrder.get(i).getDsp_ord_id());
            model.setSalId(item_list_preOrder.get(i).getSalesId());
            model.setInvoiceStatus("pre_invoice");
            preinvoicedList.add(model); //saving data into arraylist
        }

        preInvoicedOrdersAdapter.notifyDataSetChanged(); //notify to the adapater
        tvPreInvoicedOrderCount.setText(String.valueOf(preinvoicedList.size()));

    }

    private void cast() {
        try{
        ablView = findViewById(R.id.abl_customer_selection);
        rl_back = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvPreInvoicedOrderCount=findViewById(R.id.tv_preinvoiced_order_count);
        tvDispatchedOrderCount=findViewById(R.id.tv_dispatched_orders_count);
        tvDeliveredOrderCount=findViewById(R.id.tv_delivered_orders_count);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);

        progressBar = new ProgressBar(this);
        logFile = new LogFile(this);
        languageManager=new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.delivery));
//        tvDeliveredOrderCount.setText(deliveredList.size());
//        tvDispatchedOrderCount.setText(dispatchedList.size());
//        tvPreInvoicedOrderCount.setText(preinvoicedList.size());

    }

    private void initItemsRecylerView() {
        try{
        rvPreInvoiced = findViewById(R.id.rv_preinvoiced_orders);
        rvPreInvoiced.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        preInvoicedOrdersAdapter = new PreInvoicedOrdersAdapter(this, preinvoicedList,customer_id,transaction_id);
        rvPreInvoiced.setAdapter(preInvoicedOrdersAdapter);

        rvDispatched = findViewById(R.id.rv_dispatched_orders);
        rvDispatched.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        dispatchedOrdersAdapter = new DispatchedOrdersAdapter(this, dispatchedList,customer_id,transaction_id);
        rvDispatched.setAdapter(dispatchedOrdersAdapter);

        rvDelievered = findViewById(R.id.rv_delivered_orders);
        rvDelievered.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        deliveredOrdersAdapter = new DeliveredOrdersAdapter(this, deliveredList);
        rvDelievered.setAdapter(deliveredOrdersAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listners() {
        try{
        rl_back.setOnClickListener(view -> {
            finish();
        });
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
                    preInvoicedOrdersAdapter.updateList(filter(editable.toString().trim(),preinvoicedList));
                    dispatchedOrdersAdapter.updateList(filter(editable.toString().trim(),dispatchedList));
                    deliveredOrdersAdapter.updateList(filter(editable.toString().trim(),deliveredList));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    preInvoicedOrdersAdapter.updateList(preinvoicedList);
                    dispatchedOrdersAdapter.updateList(dispatchedList);
                    deliveredOrdersAdapter.updateList(deliveredList);
                }



            }


        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
            tvPreInvoicedOrderCount.setText(String.valueOf(preinvoicedList.size()));
            tvDispatchedOrderCount.setText(String.valueOf(dispatchedList.size()));
            tvDeliveredOrderCount.setText(String.valueOf(deliveredList.size()));

        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    public ArrayList<DeliveryHeaderArrayList> filter(String searchKey,ArrayList<DeliveryHeaderArrayList> originalList) {
        ArrayList<DeliveryHeaderArrayList> list = new ArrayList<>();
        for (int i = 0; i < originalList.size(); i++) {
            DeliveryHeaderArrayList model = originalList.get(i);
            if (model.getOrderNo().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        if (originalList.equals(preinvoicedList)){
            tvPreInvoicedOrderCount.setText(String.valueOf(list.size()));
        }
        else if(originalList.equals(dispatchedList)){
            tvDispatchedOrderCount.setText(String.valueOf(list.size()));
        }
        else{
            tvDeliveredOrderCount.setText(String.valueOf(list.size()));
        }

        return list;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}