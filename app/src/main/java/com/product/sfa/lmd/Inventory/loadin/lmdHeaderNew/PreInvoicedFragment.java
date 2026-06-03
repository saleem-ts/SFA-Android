package com.product.sfa.lmd.Inventory.loadin.lmdHeaderNew;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CustomerMasterAllTag;
import static com.product.sfa.utils.volley.Constants.CustomerMasterPHP;
import static com.product.sfa.utils.volley.Constants.CustomerMasterRequestKeys;
import static com.product.sfa.utils.volley.Constants.CustomerMasterTag;
import static com.product.sfa.utils.volley.Constants.LoadInAllPreDeliveryInvoiceListPHP;
import static com.product.sfa.utils.volley.Constants.LoadInAllPreDeliveryInvoiceListTag;
import static com.product.sfa.utils.volley.Constants.LoadInPostDeliveryInvoiceListPHP;
import static com.product.sfa.utils.volley.Constants.LoadInPreDeliveryInvoiceListPHP;
import static com.product.sfa.utils.volley.Constants.LoadInPreDeliveryInvoiceListTag;
import static com.product.sfa.utils.volley.Constants.SelectRouteItemUOMAllTag;
import static com.product.sfa.utils.volley.Constants.SelectRouteItemUOMTag;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DeliveryMenuListener;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.PreOrderAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.ItemDataList;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveredOrdersAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveryHeaderArrayList;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerSequenceDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class PreInvoicedFragment extends Fragment implements  CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    private RecyclerView  rvPreOrders;
    View view;
    public ProgressBar progressBar;
    String customerid,transactionId,empID;
    Context mContext;
    private ArrayList<LoadInHomeArrayList> pre_order_list = new ArrayList<>();
    int preInvoiceCount=0,dispatchedCount=0;
    private PreInvoicedFragmentAdapter preOrderAdapter;
    TextView tvNoData;
    private LogFile logFile;
    LanguageManager languageManager;
    private ArrayList<LoadInHomeArrayList> item_list = new ArrayList<>();

    SwipeRefreshLayout loadInSwipeRefresh;
    RelativeLayout rlDownload;
    public ProgressBar progressBarDownload;







    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle savedInstanceState) {

        customerid = getArguments().getString("customer_id");
        transactionId = getArguments().getString("transactionId");
        empID = getArguments().getString("empID");
        NewDeliveryHeaderTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_new_pre_invoiced_loadin, container, false);
        cast();
        initCustomerRecyclerView();

        listeners();

        return view;
    }

    private void cast() {
        rlDownload=view.findViewById(R.id.rl_download_order);
        tvNoData=view.findViewById(R.id.tv_nodata);
        rvPreOrders=view.findViewById(R.id.rv_items);
        loadInSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);

        progressBarDownload = new ProgressBar(mContext);
        progressBar = new ProgressBar(mContext);
        logFile = new LogFile(mContext);
        languageManager=new LanguageManager(mContext);
    }

    @Override
    public void onResume() {
        super.onResume();
        callForPreOrderListPhp();
        callForLoadInCustomerListPhp();
    }


    @Override
    public void onAttach(Context mContext) {

        super.onAttach(mContext);
        this.mContext = mContext;
    }
    private void callForPreOrderListPhp() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }

                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + LoadInPreDeliveryInvoiceListPHP)
                        .setTag(Constants.LoadInPreDeliveryInvoiceListTag)
                        .setListener(this)
                        .setKeys(Constants.LoadInPreDeliveryInvoiceListRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void callPreDeliveryDownload() {

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBarDownload.isShowing()) {
                progressBarDownload.setCancelable(false);
                progressBarDownload.setTitle(getResources().getString(R.string.Please_wait));
                progressBarDownload.setDescription(getResources().getString(R.string.downloading_pre_invoice_orders));
                progressBarDownload.show();

            }

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + LoadInAllPreDeliveryInvoiceListPHP)
                    .setTag(LoadInAllPreDeliveryInvoiceListTag)
                    .setListener(this)
                    .setKeys(Constants.LoadInAllPreDeliveryInvoiceListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag);
        }
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    private void listeners() {

        loadInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                callForPreOrderListPhp();
                loadInSwipeRefresh.setRefreshing(false);
            }
        });
        rlDownload.setOnClickListener(view -> {
            callPreDeliveryDownload();
        });
    }
    private void initCustomerRecyclerView() {

        rvPreOrders = view.findViewById(R.id.rv_items);
        rvPreOrders.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
        preOrderAdapter = new PreInvoicedFragmentAdapter(mContext, pre_order_list);
        rvPreOrders.setAdapter(preOrderAdapter);
    }

    public void filter(String text) {

        if(preOrderAdapter == null) return;

        ArrayList<LoadInHomeArrayList> filteredList = new ArrayList<>();

        for(LoadInHomeArrayList model : pre_order_list){
            if(model.getOrdId().toLowerCase().contains(text.toLowerCase())){
                filteredList.add(model);
            }
        }

        preOrderAdapter.updateList(filteredList);
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void clearPreOrderData() {
        pre_order_list.clear();
        preOrderAdapter.notifyDataSetChanged();
    }
    public void  processDispatchData(String response) {
        try {
            // Extract data from the response
            String invoiceData[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInAllPreDeliveryInvoiceListJson, Constants.JSON_ARRAY_RESULT);

            for (String[] invoice : invoiceData) {
                String dispatchID = invoice[7]; // Assuming dispatchID is at index 7

                // Process only if dispatchID is not in LoadHeaderTableAdapter
                if (LoadHeaderTableAdapter.IsLoadExistsPreOrder(dispatchID)<=0) {
                    // Insert into LoadHeaderTableAdapter and DeliveryHeaderTableAdapter
                    LoadHeaderDataModel model2 = new LoadHeaderDataModel();
                    model2.setLih_TransID(invoice[0]);
                    model2.setDate(invoice[14]);
                    model2.setTime(invoice[18]);
                    model2.setStatus("LD");
                    model2.setLih_ID(invoice[7]);
                    model2.setDsp_ord_id(invoice[21]);
                    model2.setSignature(null);
                    model2.setComment("");
                    int lih_head_ID = LoadHeaderTableAdapter.IsLoadAlreadyAdded(invoice[0]);

                    DeliveryHeaderDataModel delModel = new DeliveryHeaderDataModel();
                    delModel.setDsp_dispatch_id(invoice[0]);
                    delModel.setOrder_id(invoice[8]);
                    delModel.setDate(invoice[14]);
                    delModel.setTime(invoice[18]);
                    delModel.setCus_name(invoice[6]);
                    delModel.setCus_id(invoice[4]);
                    delModel.setDsp_id(invoice[7]);
                    delModel.setPaymentType(invoice[19]);
                    delModel.setDsp_ord_id(invoice[21]);
                    delModel.setSalesId(invoice[9]);
                    delModel.setOrder_id(invoice[0]);
                    delModel.setDeliveryNumberLoadIn(invoice[11]);
                    delModel.setInvoiceId(invoice[11]);
                    delModel.setInvoiceNo(invoice[12]);
                    int pkey1 = DeliveryHeaderTableAdapter.insertAllDeliveryHeader(delModel);


                    String[][] dispatchData = CustomVolleyRequest.returnResponse("{\"DispatchDetail\":" + invoice[20] + "}", Constants.LoadInAllPreDeliveryDispatchListJson,
                            Constants.JSON_ARRAY_DISPATCH_DETAIL);
                    // Insert corresponding dispatch details
                    for (String[] dispatch : dispatchData) {

                        if (lih_head_ID == 0) {
                            int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model2);
                            if (pkey > 0) {
                                ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                                LoadDetailsDataModel list = new LoadDetailsDataModel();
                                list.setLoad_header_id(String.valueOf(pkey));
                                list.setLoad_id(dispatch[17]);
                                list.setItem_id(dispatch[0]);

                                list.setLoadin_hi_uom(dispatch[3]);
                                list.setLoadin_hi_qty(dispatch[4]);
                                list.setLoadin_lo_uom(dispatch[5]);
                                list.setLoadin_lo_qty(dispatch[6]);

                                list.setAdj_hi_uom(dispatch[7]);
                                list.setAdj_hi_qty(dispatch[8]);
                                list.setAdj_lo_uom(dispatch[9]);
                                list.setAdj_lo_qty(dispatch[10]);

                                list.setSys_hi_uom(dispatch[11]);
                                list.setSys_hi_qty(dispatch[12]);
                                list.setSys_lo_uom(dispatch[13]);
                                list.setSys_lo_qty(dispatch[14]);

                                list.setFresh_hi_uom(dispatch[3]);
                                list.setFresh_lo_uom(dispatch[5]);
                                list.setFresh_hi_qty(dispatch[4]);
                                list.setFresh_lo_qty(dispatch[6]);
                                list.setHigherPrice(dispatch[29]);
                                list.setLowerPrice(dispatch[30]);
                                list.setCatId(dispatch[20]);
                                list.setSubCatId(dispatch[21]);
                                list.setSpec(dispatch[19]);
                                list.setDsdId(dispatch[16]);
                                list.setEnableOrderHold(dispatch[22]);
                                list.setEnableReturnHold(dispatch[23]);
                                list.setEnableDeliveryHold(dispatch[24]);
                                list.setPrd_Name(dispatch[2]);
                                list.setPrd_NameArabic(dispatch[18]);
                                list.setPrd_Code(dispatch[1]);
                                list.setVatPercent(dispatch[25]);
                                list.setBaseUom(dispatch[27]);
                                list.setDiscPercent(dispatch[31]);
                                list.setTransType(dispatch[32]);
                                list.setWeighingItem(dispatch[33]);

                                int sortOrderInteger = (int) (Double.parseDouble(dispatch[25]));
                                list.setSortOrder(sortOrderInteger);
                                RouteItemsTableAdapter.insertRouteItemsFromLoad(list);
                                SelectItemUomPhpCallAll(dispatch[0], invoice[4]);
                                if (dispatch[33].equals("Y")){
                                    double Hloadinqty = Double.parseDouble(dispatch[4]);
                                    double Lloadinqty = Double.parseDouble(dispatch[6]);
                                    double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[3]));
                                    double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[5]));
                                    double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));}
                                else{
                                    {
                                        int Hloadinqty = Integer.parseInt(dispatch[4]);
                                        int Lloadinqty = Integer.parseInt(dispatch[6]);
                                        int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[3]));
                                        int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[5]));
                                        int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                        list.setLoadin_total_qty(String.valueOf(totLoadinQty));}
                                }
                                Dmodel.add(list);




                                LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);

                            }
                        }

                        if (pkey1>0){
                            DeliveryDetailsDataModel list1 = new DeliveryDetailsDataModel();
                            ArrayList<DeliveryDetailsDataModel> Dmodel1 = new ArrayList<>();
                            if (Double.parseDouble(dispatch[12]) > 0 || Double.parseDouble(dispatch[14]) > 0) {
                                list1.setDsp_ID(invoice[7]);
                                list1.setItem_id(dispatch[0]);
                                list1.setFinal_qty(dispatch[12]);
                                list1.setFinal_qty_Piece(dispatch[14]);
                                list1.setFinalHuom(dispatch[11]);
                                list1.setFinalLuom(dispatch[13]);
                                list1.setSpec(dispatch[19]);
                                list1.setVat_percentage(dispatch[25]);
                                list1.setHigherPrice(dispatch[29]);
                                list1.setLowerPrice(dispatch[30]);
                                list1.setTrans_type(dispatch[32]);
                                list1.setDiscPercent(dispatch[31]);
                                Dmodel1.add(list1);
                            }
                            DeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel1);
                        }
                        String batchData[][] = CustomVolleyRequest.returnResponse("{\"DispatchBatch\":" + dispatch[28] + "}", Constants.LoadInAllPreDeliveryDispatchBatchListJson, Constants.JSON_ARRAY_DISPATCH_BATCH);
                        ArrayList<BatchArrayList> batchArray1 = new ArrayList<>();
                        for (String[] batch : batchData) {

                            BatchArrayList model1 = new BatchArrayList();
                            // model1.setDspSerialId(resNew[j][9]);
                            model1.setDspSerialId(batch[0]);
                            model1.setDspDetailId(batch[2]);
                            model1.setItemId(dispatch[0]);
                            model1.setBatch_Code(batch[3]);
                            model1.setBatch_Date(batch[4]);
                            model1.setBatch_Uom(batch[5]);
                            model1.setSysQty(batch[6]);
                            model1.setAdjQty(batch[7]);
                            model1.setLiQty(batch[8]);
                            model1.setLih_id(dispatch[17]);
                            model1.setSpec(dispatch[19]);
                            model1.setTransType(dispatch[32]);
                            //  model1.setSpec("Y");
                            //model1.setLineNumber(re[23]);
                            batchArray1.add(model1);

                        }
                        if (dispatch[19].equals("Y") || dispatch[19].equals("S")) {
                            LoadInBatchTableAdapter.insertAllBatchData(batchArray1);
                            // DeliverySerialTableAdapter.insertAllSerialData(batchArray1);
                        }

                    }
                    String itmID1 = "";
//                try {
                    ArrayList<ItemDataList> itmmdl = new ArrayList<>();
                    ;
                    itmmdl = RouteItemsTableAdapter.getAllRouteItemsforloadinnew();
                    for (int k = 0; k < itmmdl.size(); k++) {
                        if (!itmID1.equals("")) {
                            itmID1 = itmID1 + "," + itmmdl.get(k).getPrd_ID();
                        } else {
                            itmID1 = itmmdl.get(k).getPrd_ID();
                        }
                    }
                    SelectItemUomPhpCall(itmID1,"0");
                }

            }

            System.out.println("Data processing completed successfully!");
            if (progressBarDownload != null && progressBarDownload.isShowing()) {
                progressBarDownload.dismiss();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void SelectItemUomPhpCallAll(String itemID,String index) {
        try {
            progressBar.setDescription(getResources().getString(R.string.downloadinggg));
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + Constants.SelectRouteItemUOMPHP)
                        .setTag(SelectRouteItemUOMAllTag)
                        .setKeys(Constants.SelectRouteItemUOMRequestKeys)
                        .setValues(new String[]{itemID})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(new String[]{String.valueOf(index)})
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void SelectItemUomPhpCall(String itemID,String index) {
        try {
            progressBar.setDescription(getResources().getString(R.string.downloadinggg));
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if ( !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + Constants.SelectRouteItemUOMPHP)
                        .setTag(SelectRouteItemUOMTag)
                        .setKeys(Constants.SelectRouteItemUOMRequestKeys)
                        .setValues(new String[]{itemID})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(new String[]{String.valueOf(index)})
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void callForLoadInCustomerListPhp() {
        try{
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + LoadInPostDeliveryInvoiceListPHP)
                    .setTag(Constants.LoadInPostDeliveryInvoiceListTag)
                    .setListener(this)
                    .setKeys(Constants.LoadInPostDeliveryInvoiceListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    public void downloadCustomer(int index) {
        try{
            if(!progressBar.isShowing()){
                progressBar.show();
            }
            progressBar.setDescription(getResources().getString(R.string.downloadinggg));
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + CustomerMasterPHP)
                    .setListener(this)
                    .setKeys(CustomerMasterRequestKeys)
                    .setValues(new String[]{
                            createCustIDJson(pre_order_list.get(index).getCusId()),LoginSharedPref.getUsrId()
                    })
                    .setTag(CustomerMasterTag)
                    .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                    .setLogfile(true)
                    .setSupplementary(new String[]{String.valueOf(index)})
                    .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    public void downloadCustomerAll(int index) {
        try{
            progressBar.setDescription(getResources().getString(R.string.downloadinggg));
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + CustomerMasterPHP)
                    .setListener(this)
                    .setKeys(CustomerMasterRequestKeys)
                    .setValues(new String[]{
                            createCustIDJson(String.valueOf(index)),LoginSharedPref.getUsrId()
                    })
                    .setTag(CustomerMasterAllTag)
                    .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                    .setLogfile(true)
                    .setSupplementary(new String[]{String.valueOf(index)})
                    .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private String createCustIDJson(String cusid) {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        //for (int i = 0; i < data.size(); i++) {
        obj = new JSONObject();
        try {

            obj.put("CusID", cusid);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);
        //}
        return String.valueOf(jsonArray);
    }
    public void customersequenceinsertion() {
        try{

            ArrayList<CustomerDataModel> list = CustomerTableAdapter.getAllRouteCustomersforseq();
            if (list.size() != 0) {
                ArrayList<CustomerSequenceDataModel> seqmodel = new ArrayList<>();
                int j=0;
                for (int i = 0; i < list.size(); i++) {
                    CustomerSequenceDataModel model = new CustomerSequenceDataModel();
                    model.setCusID(list.get(i).getCus_ID());
                    if(list.get(i).getIsScheduled().equals("Y")) {
                        model.setSeqno(j + 1);
                        j=j+1;
                    }
                    else
                    {
                        model.setSeqno(0);
                    }
                    seqmodel.add(model);

                }
                long k= CustomerSequenceTableAdapter.insertCustomerSequence(seqmodel);
            }
            progressBar.dismiss();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }




    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.LoadInPostDeliveryInvoiceListTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {

                }
                else {
                    handleResponseLoadInList(response);

                }
            }
            break;

            case LoadInPreDeliveryInvoiceListTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    clearPreOrderData();
                    tvNoData.setVisibility(View.VISIBLE);

                    preOrderAdapter.notifyDataSetChanged();

                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInPreDeliveryInvoiceListTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                } else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInPreDeliveryInvoiceListJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            clearPreOrderData();

                            for (int i = 0; i < res.length; i++) {
                                LoadInHomeArrayList model = new LoadInHomeArrayList();
                                model.setDate(res[i][14]);
                                model.setStatus(res[i][15]);
                                model.setLoadStatusManualUpdateFlag("N");
                                model.setDspId(res[i][7]);
                                model.setEmp_ID(empID);
                                model.setCusId(res[i][4]);
                                model.setCusCode(res[i][5]);
                                model.setInvoiceId(res[i][11]);
                                model.setInvoiceNo(res[i][12]);
                                model.setOrdId(res[i][0]);
                                model.setTime(res[i][18]);
                                model.setPaymentType(res[i][19]);
                                model.setDsp_ord_id(res[i][20]);
                                model.setSal_id(res[i][9]);
                                model.setDsp_dispatchId(res[i][8]);
                                model.setDeliveryNumberLoadIn(res[i][8]);
                                model.setIndex(String.valueOf(i));
                                int flag = LoadHeaderTableAdapter.IsLoadExistsPreOrder((res[i][7]));
                                if (flag > 0) {
                                    model.setLoadStatusManualUpdateFlag("Y");
                                } else {
                                    model.setLoadStatusManualUpdateFlag("N");
                                }
                                if (languageManager.getLang().equals("en"))
                                    model.setCusName(res[i][6]);
                                else
                                    model.setCusName(res[i][17]);

                                pre_order_list.add(model);
                            }
                            preInvoiceCount = pre_order_list.size();
                            ((LoadInHeaderNewActivity)getActivity()).updateTabCounts(preInvoiceCount, dispatchedCount);
                            preOrderAdapter.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.LoadInPreDeliveryInvoiceListTag);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("load in php called : " + LoadInPreDeliveryInvoiceListTag);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case LoadInAllPreDeliveryInvoiceListTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBarDownload != null && progressBarDownload.isShowing()) {
                        progressBarDownload.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInAllPreDeliveryInvoiceListTag);
                        logFile.generateKeyValueLog("Response", response);

                    }


                } else {
                    processDispatchData(response);
                }


            }
            break;
            case SelectRouteItemUOMTag: {
                String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(SelectRouteItemUOMTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    progressBar.dismiss();
                    downloadCustomer(Integer.parseInt(sup[0]));
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsSelUOMTableAdapter.insertDataFromLoadin(String.valueOf(resultArray));
                        downloadCustomer(Integer.parseInt(sup[0]));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    progressBar.dismiss();
                }
                // downloadCustomerOrderType();
            }
            break;
            case SelectRouteItemUOMAllTag: {
                String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(SelectRouteItemUOMAllTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    progressBar.dismiss();
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsSelUOMTableAdapter.insertDataFromLoadin(String.valueOf(resultArray));
                        downloadCustomerAll(Integer.parseInt(sup[0]));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    progressBar.dismiss();
                }
                // downloadCustomerOrderType();
            }
            break;
            case CustomerMasterTag: {
                String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));

                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Route customer php" + Constants.CustomerMasterPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                    customersequenceinsertion();
                }
            }
            break;
            case CustomerMasterAllTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));

                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Route customer php" + Constants.CustomerMasterPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.LoadInPreDeliveryInvoiceListTag: {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInPreDeliveryInvoiceListTag);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInPreDeliveryInvoiceListTag);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.LoadInAllPreDeliveryInvoiceListTag: {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInAllPreDeliveryInvoiceListTag);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInAllPreDeliveryInvoiceListTag);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
            }
            break;

        }


    }
    private void clearData() {
        item_list.clear();
    }
    private void handleResponseLoadInList(String response) {
        try {
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInPostDeliveryInvoiceListJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                for (int i = 0; i < res.length; i++) {
                    LoadInHomeArrayList model = new LoadInHomeArrayList();
                    model.setOrdId(res[i][0]);
                    model.setCusId(res[i][4]);
                    model.setDate(res[i][9]);
                    model.setStatus(res[i][10]);
                    model.setLoadStatusManualUpdateFlag("N");
                    model.setDspId(res[i][7]);
                    model.setEmp_ID(empID);
                    model.setCusCode(res[i][5]);
                    model.setDispatchNo(res[i][8]);
                    if(languageManager.getLang().equals("en"))
                        model.setCusName(res[i][6]);
                    else
                        model.setCusName(res[i][12]);
                    model.setTime(res[i][13]);
                    model.setPaymentType(res[i][14]);
                    model.setDsp_ord_id(res[i][15]);
                    item_list.add(model);
                }
                dispatchedCount = item_list.size();
                ((LoadInHeaderNewActivity)getActivity()).updateTabCounts(preInvoiceCount, dispatchedCount);
//                dispatchedOrdersAdapter.notifyDataSetChanged();
            } else {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
                    logFile.generateKeyValueLog("Response", response);

                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

}