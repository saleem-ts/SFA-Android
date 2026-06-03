package com.product.sfa.actionhistory.collection;

import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.SelectOrderPDFPHP;
import static com.product.sfa.utils.volley.Constants.SelectOrderPDFTag;
import static com.product.sfa.utils.volley.Constants.voidDraftReqKeys;
import static com.product.sfa.utils.volley.Constants.voidDraftReqTag;
import static com.product.sfa.utils.volley.Constants.voidOrderReqKeys;
import static com.product.sfa.utils.volley.Constants.voidOrderReqTag;

public class CollectionHomeHistoryActivity extends AppCompact implements CollectionListenerAH, VoidListener,
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    ArrayList<CollectionHeaderDataModel> CollectionHeaderArrayList = new ArrayList<>();
    private CollectionHomeHistoryAdapter collection_adapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,rlBack;
    View albView;
    ProgressBar progressBar;
    LanguageManager languageManager;
    String CustomerID="";
    String VoidID="",key1="",pass1="";
    String cus_id,salno="",transaction_id, fromPage;
    private static CollectionHomeHistoryActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    int indexValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            CustomerVisitStatusTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_collection_home_history);
            intentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listeners();

            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void intentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            cus_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(this).registerReceiver(LBMAction,
                new IntentFilter("voidORBM"));
    }
    @Override
    protected void onDestroy() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(LBMAction);
        super.onDestroy();
    }

    @Override
    public void delete(int pos) {

        ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
        if (onGoingTransaction_list.size() > 0) {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getResources().getString(R.string.alert))
                    .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setTag("")
                    .setListener(this)
                    .isCancelable(false)
                    .show();
        }else {
            indexValue = pos;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                this.registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                this.registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"));
            }
//            registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"));
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                DataSynchronizing dataSynchronizing = new DataSynchronizing(CollectionHomeHistoryActivity.this, "OrderRequestAH", CollectionHomeHistoryActivity.activity);
                dataSynchronizing.callAllOfflineData();


            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }

    }
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("OrderRequestAH")) {
                unregisterReceiver(broadcast_reciever);
                cus_id=CollectionHeaderArrayList.get(indexValue).getCus_id();
               // int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(CollectionHeaderArrayList.get(indexValue).getCreate_date()),
                       // String.valueOf(CollectionHeaderArrayList.get(indexValue).getCus_id()));
//                if (count == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(indexValue));
//                }
//                else
//                {
//                    showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                            getResources().getString(R.string.ok), "", "", "");
//                }


            }
        }
    };
    @Override
    public void viewPdf(int pos) {
        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
            viewPdf(CollectionHeaderArrayList.get(pos).getClr_collection_number());
//        Intent intent = new Intent(CollectionHomeHistoryActivity.this, PdfCreatorActivity.class);
//        intent.putExtra("pkey", String.valueOf(CollectionHeaderArrayList.get(pos).getpKey()));
//        intent.putExtra("custid", CollectionHeaderArrayList.get(pos).getCus_id());
//        intent.putExtra("pageFlag", "orderRequest");
//        startActivity(intent);
        }
        else{
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
            if (printerlist.size() == 1) {
//                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(APHeaderArrayList.get(Pos).getpKey()));
//                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        Print print = new Print(col.this,  String.valueOf(APHeaderArrayList.get(Pos).getpKey()),  APHeaderArrayList.get(Pos).getCusID(), AdvPaymentHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                        print.printData();
//                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(AdvPaymentHomeHistoryActivity.this, path, macAdd, "ar", String.valueOf(APHeaderArrayList.get(Pos).getpKey()), APHeaderArrayList.get(Pos).getCusID(), dupl_status);
//                        printer.print();
//                    }
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                        getResources().getString(R.string.ok), "", "",null);

            }

        }
    }

    @Override
    public void edit(int pos, int pkey, String requestNo) {

    }

    private void viewPdf(String orderNo){
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelectOrderPDFPHP)
                        .setTag(SelectOrderPDFTag)
                        .setListener(this)
                        .setKeys(Constants.SelectInvoicePDFKeys)
                        .setValues(new String[]{orderNo})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void getcustomerdata() {
        try{

          //  ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
          //  customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());


           // for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
                ArrayList<CollectionHeaderDataModel> collectionArrayList = new ArrayList<>();
            if (fromPage.equals("ahHome")) {
                collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataForAhHomeNew());
                //  collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderData(customerVisitStatusActivityList.get(i).getTransactionID()));
                for (int j = 0; j < collectionArrayList.size(); j++) {
                    CollectionHeaderDataModel collectionArray = new CollectionHeaderDataModel();
                    if (languageManager.getLang().equals("en")) {
                        collectionArray.setCustomer_name(CustomerTableAdapter.getSingleCustomerName(collectionArrayList.get(j).getCus_id()));
                    } else {
                        collectionArray.setCustomer_name(CustomerTableAdapter.getSingleCustomerNameArabic(collectionArrayList.get(j).getCus_id()));
                    }
                    collectionArray.setCustomer_code(CustomerTableAdapter.getSingleCustomerCode(collectionArrayList.get(j).getCus_id()));
                    collectionArray.setCollection_date(collectionArrayList.get(j).getCollection_date());
                    collectionArray.setCollection_time(collectionArrayList.get(j).getCollection_time());
                    collectionArray.setpKey(collectionArrayList.get(j).getpKey());
                    collectionArray.setCus_id(collectionArrayList.get(j).getCus_id());
                    collectionArray.setOty_id(collectionArrayList.get(j).getOty_id());
                    collectionArray.setClr_id(collectionArrayList.get(j).getClr_id());
                    collectionArray.setClr_collection_number(collectionArrayList.get(j).getClr_collection_number());
                    collectionArray.setTransaction_id(collectionArrayList.get(j).getTransaction_id());
                    collectionArray.setOrd_coll_remarks(collectionArrayList.get(j).getOrd_coll_remarks());
                    collectionArray.setOrd_room_no(collectionArrayList.get(j).getOrd_room_no());
                    collectionArray.setVat(collectionArrayList.get(j).getVat());
                    collectionArray.setSubTotal(collectionArrayList.get(j).getSubTotal());
                    collectionArray.setCreate_date(collectionArrayList.get(j).getCreate_date());
                    collectionArray.setTotalAmount(collectionArrayList.get(j).getTotalAmount());
                    collectionArray.setPayment_type(collectionArrayList.get(j).getPayment_type());
                    collectionArray.setVoidFlag(collectionArrayList.get(j).getVoidFlag());
                    collectionArray.setUpdate_status(collectionArrayList.get(j).getUpdate_status());
                    collectionArray.setType(collectionArrayList.get(j).getType());
                    CollectionHeaderArrayList.add(collectionArray);
                }
            }
            else{
                collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataNew(transaction_id));
                //  collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderData(customerVisitStatusActivityList.get(i).getTransactionID()));
                for (int j = 0; j < collectionArrayList.size(); j++) {
                    CollectionHeaderDataModel collectionArray = new CollectionHeaderDataModel();
                    if (languageManager.getLang().equals("en")) {
                        collectionArray.setCustomer_name(CustomerTableAdapter.getSingleCustomerName(collectionArrayList.get(j).getCus_id()));
                    } else {
                        collectionArray.setCustomer_name(CustomerTableAdapter.getSingleCustomerNameArabic(collectionArrayList.get(j).getCus_id()));
                    }
                    collectionArray.setCustomer_code(CustomerTableAdapter.getSingleCustomerCode(collectionArrayList.get(j).getCus_id()));
                    collectionArray.setCollection_date(collectionArrayList.get(j).getCollection_date());
                    collectionArray.setCollection_time(collectionArrayList.get(j).getCollection_time());
                    collectionArray.setpKey(collectionArrayList.get(j).getpKey());
                    collectionArray.setCus_id(collectionArrayList.get(j).getCus_id());
                    collectionArray.setOty_id(collectionArrayList.get(j).getOty_id());
                    collectionArray.setClr_id(collectionArrayList.get(j).getClr_id());
                    collectionArray.setClr_collection_number(collectionArrayList.get(j).getClr_collection_number());
                    collectionArray.setTransaction_id(collectionArrayList.get(j).getTransaction_id());
                    collectionArray.setOrd_coll_remarks(collectionArrayList.get(j).getOrd_coll_remarks());
                    collectionArray.setOrd_room_no(collectionArrayList.get(j).getOrd_room_no());
                    collectionArray.setVat(collectionArrayList.get(j).getVat());
                    collectionArray.setSubTotal(collectionArrayList.get(j).getSubTotal());
                    collectionArray.setCreate_date(collectionArrayList.get(j).getCreate_date());
                    collectionArray.setTotalAmount(collectionArrayList.get(j).getTotalAmount());
                    collectionArray.setPayment_type(collectionArrayList.get(j).getPayment_type());
                    collectionArray.setVoidFlag(collectionArrayList.get(j).getVoidFlag());
                    collectionArray.setUpdate_status(collectionArrayList.get(j).getUpdate_status());
                    collectionArray.setType(collectionArrayList.get(j).getType());
                    CollectionHeaderArrayList.add(collectionArray);
                }
            }
          //  }
            collection_adapter.notifyDataSetChanged();
            if (CollectionHeaderArrayList.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_collection_home_history);
        etSearch = findViewById(R.id.tv_search_collection_home_history);
        ivClear = findViewById(R.id.iv_clear_collection_home_history);
        tvNoData = findViewById(R.id.tv_nodata_collection_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        new DismissKeyboard(this, findViewById(R.id.rl_collection_home_history));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        languageManager = new LanguageManager(this);
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.AH_Order_Request));
    }


    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_collection_home_history);
        setCustomerLayoutManager();
        collection_adapter = new CollectionHomeHistoryAdapter(this, CollectionHeaderArrayList);
        rvCustomer.setAdapter(collection_adapter);
    }


    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        CollectionHeaderArrayList.clear();
        collection_adapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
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
                        collection_adapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        collection_adapter.updateList(CollectionHeaderArrayList);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public ArrayList<CollectionHeaderDataModel> filter(String searchKey) {
        ArrayList<CollectionHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < CollectionHeaderArrayList.size(); i++) {
            CollectionHeaderDataModel model = CollectionHeaderArrayList.get(i);
            if (model.getCustomer_name().toLowerCase().contains(searchKey) || model.getCustomer_code().toLowerCase().contains(searchKey) || model.getTransaction_id().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(CollectionHeaderArrayList.get(indexValue).getCus_id());
                     VoidID=(String) supplementaryValues;
                    if(cusData.getCus_enforce_void().equals("Y")) {
                        if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                            sendahvoidApprovalPhp(Integer.parseInt((String) supplementaryValues));
                        }else {
                            VoidDialogFragment voidDialog = new VoidDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", CollectionHeaderArrayList.get(indexValue).getCus_id());
                            bundle.putString("feature_name", "Void");
                            bundle.putString("index", (String) supplementaryValues);
                            voidDialog.setArguments(bundle);
                            voidDialog.show(getSupportFragmentManager(), "Void");
                            return;
                        }

                    }
                    else {
                        if(CollectionHeaderArrayList.get(indexValue).getType().equals("O")) {
                            callVoidPhp(Integer.parseInt((String) supplementaryValues));
                        }
                        else
                        {
                            callDraftVoidPhp(Integer.parseInt((String) supplementaryValues));
                        }
                    }
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
        }
    }

    private void sendahvoidApprovalPhp(int indx) {

        try{
            salno = CollectionHeaderArrayList.get(indx).getClr_collection_number();
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsAHVoidPHP)
                        .setTag(InsAHVoidTag)
                        .setKeys(InsAHVoidDataKeys)
                        .setValues(new String[]{CollectionHeaderArrayList.get(indx).getClr_collection_number(),StartEndDayProcessSharedPref.getUdpId(),"OR",LoginSharedPref.getUsrId(),cus_id,LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(indx)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsAHVoidTag,"");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void callVoidPhp(int pos) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidOrderReqPHP)
                    .setKeys(voidOrderReqKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            CollectionHeaderArrayList.get(pos).getClr_collection_number(),"","",
                            getString(R.string.datakey)
                    })
                    .setTag(voidOrderReqTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    public void callDraftVoidPhp(int pos) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.voidDraftReqPHP)
                    .setKeys(voidDraftReqKeys)
                    .setValues(new String[]{
                            CollectionHeaderArrayList.get(pos).getClr_collection_number()
                    })
                    .setTag(voidDraftReqTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case voidOrderReqTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidOrderReqJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (Integer.parseInt(res[0][0]) > 0) {
                        NewCollectionHeaderTableAdapter.updatevoidflagAH(CollectionHeaderArrayList.get(sup).getpKey(),key1,pass1);
                        if(CollectionHeaderArrayList.get(sup).getPayment_type().equals("CR"))
                        {
                            CusOrderAmtTableAdapter.updateOrderAmount(CollectionHeaderArrayList.get(sup).getCus_id(), -Double.parseDouble(CollectionHeaderArrayList.get(sup).getTotalAmount()));
                        }
                        CollectionHeaderArrayList.get(sup).setVoidFlag("1");
                        collection_adapter.notifyItemChanged(sup);
                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "", "");
                    }
                }
            }
            break;
            case Constants.InsAHVoidTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsAHVoidTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsAHVoidJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            //int sup = (int) supplementary;
                            //invoiceListAdapter.notifyItemChanged(sup);
//                            AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
                            AHvoidApprovalFragmentNew newDialogFragment = new AHvoidApprovalFragmentNew();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("cusId",cus_id);
                            bundle1.putString("TrnNumber",salno);
                            bundle1.putString("index",String.valueOf(sup));
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction =this.getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");

                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }

            }
            break;

            case voidDraftReqTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidDraftReqJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (Integer.parseInt(res[0][0]) > 0) {
                        //NewCollectionHeaderTableAdapter.updatevoidflagAH(CollectionHeaderArrayList.get(sup).getpKey(),key1,pass1);
                        NewCollectionHeaderTableAdapter.updatedraftvoidflagAH(String.valueOf(CollectionHeaderArrayList.get(sup).getClr_collection_number()),"","");

                        if(CollectionHeaderArrayList.get(sup).getPayment_type().equals("CR"))
                        {
                            CusOrderAmtTableAdapter.updateQuotationAmount(CollectionHeaderArrayList.get(sup).getCus_id(), -Double.parseDouble(CollectionHeaderArrayList.get(sup).getTotalAmount()));
                        }
                        CollectionHeaderArrayList.get(sup).setVoidFlag("1");
                        collection_adapter.notifyItemChanged(sup);
                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "", "");
                    }
                }
            }
            break;

            case SelectOrderPDFTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                } else {
                    String res = response;
                    try {
                        JSONObject jsonObject = new JSONObject(res);
                        // Extract values from the JSON
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        JSONObject resultObject = resultArray.getJSONObject(0); // Assuming there's only one PDF URL
                        String pdfUrl = resultObject.getString("PDFurl");

                        if (URLUtil.isValidUrl(pdfUrl)) {
                            try {
                                Intent intent = new Intent(Intent.ACTION_VIEW);
                                intent.setDataAndType(Uri.parse(pdfUrl), "application/pdf");
                                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                startActivity(intent);
                            } catch (ActivityNotFoundException e) {
                                Toast.makeText(this, getResources().getString(R.string.No_PDF_viewer_found), Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(this, getResources().getString(R.string.Invalid_URL_format), Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case voidOrderReqTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            case voidDraftReqTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            case SelectOrderPDFTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }


        }
    }

    private BroadcastReceiver LBMAction = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            int pos = Integer.parseInt(intent.getStringExtra("pos"));
            CollectionHeaderArrayList.get(pos).setVoidFlag("1");
            collection_adapter.notifyItemChanged(pos);
        }
    };

    @Override
    public void callVoidPhpNew(int pos,String key,String pass) {
        try{
            key1=key;
            pass1=pass;
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidOrderReqPHP)
                    .setKeys(voidOrderReqKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            CollectionHeaderArrayList.get(Integer.parseInt(VoidID)).getClr_collection_number(),key1,pass1,
                            getString(R.string.datakey)
                    })
                    .setTag(voidOrderReqTag)
                    .setListener(this)
                    .setSupplementary(Integer.parseInt(VoidID))
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void callback(String salno, String index) {
        int sup=Integer.parseInt(index);
        NewCollectionHeaderTableAdapter.updatevoidflagAH(CollectionHeaderArrayList.get(sup).getpKey(),key1,pass1);
        if(CollectionHeaderArrayList.get(sup).getPayment_type().equals("CR"))
        {
            CusOrderAmtTableAdapter.updateOrderAmount(CollectionHeaderArrayList.get(sup).getCus_id(), -Double.parseDouble(CollectionHeaderArrayList.get(sup).getTotalAmount()));
        }
        CollectionHeaderArrayList.get(sup).setVoidFlag("1");
        collection_adapter.notifyItemChanged(sup);

    }
}