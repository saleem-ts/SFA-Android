package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromotionActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromotionPopulateActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnSelectBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ItemListDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailAdapter;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail.ScheduleReturnRequestWOInvoiceAdapter;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetRestrictedReturnInvoiceDetailPhp;
import static com.product.sfa.utils.volley.Constants.GetRestrictedReturnInvoiceDetailTag;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDataPHP;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDataTag;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignInvoicePHP;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignInvoiceRequestKeys;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignInvoiceTag;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemPHP;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemRequestKeys;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemTag;

public class RestrictedReturnInvoiceItemListingActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack ,CollectionDetailsListener{
    View albView;
    ImageView ivBack,ivMenu;
    RelativeLayout rlBack,rlClear;
    RecyclerView rvReturnReqList;
    TextView tvActivityTitle,tvNoData,tvSubTot,tvVat,tvTotAmt,tvInvoiceNo;
    private RestrictedReturnInvceItemListingAdapter itemListingAdapter;
    private ArrayList<InvoiceListingDataModel> item_list = new ArrayList<>();
    private ArrayList<InvoiceListingDataModel> item_filter_list = new ArrayList<>();
    private ArrayList<ReturnArrayList> returnItemList = new ArrayList<>();
    String returntypenew;
    byte[] array = null;

    double subTotal1 = 0.00;
    double vatPercent1 = 0.00;
    double total1 = 0.00;
    String[] ItemCode = {"40047977","40047977","40047977","40047977"};
    String[] ItemName = {"Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack"};
    String[] HQty = {"4","3","2","8"};
    String[] LQty = {"4","3","2","8"};
    Spinner transactionSpinner;
    SpinnerAdapter transactionAdapter;
    ArrayList<SpinnerDataModel> transactionList;
    String spinner;
    Button btn_proceed;
    EditText etSearch;
    LanguageManager languageManager;
    ProgressBar progressBar;
    String invoiceNumber, transaction_id, cusID, RequestID, subtotal, vat1, total, invId, inv_no,TransID, RetReqSeq, flag = "N", Qty = "N",returntype,pagename;
    private ArrayList<SpinnerDataModel>  reasonList;
    private Spinner reasonSpinner;
    SpinnerAdapter reasonAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restricted_return_invoice_item_listing);
        try {
            ReturnRequestSingleInvoiceBatchTableAdapter.init(this);
            RRTempInvoiceBatchTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);

            getIntentValues();
            cast();
            listener();
            initValuesToViews();
            setSpinnerReasonCode();
            initRecyclerView();
            getItemData();
            getControlledDataFg();
            setSpinnerForAllTransaction();
            footerPriceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setSpinnerReasonCode() {
        try {
            reasonList.clear();
            ArrayList<SpinnerDataModel> list = ReasonTableAdapter.getAllReasonNew(languageManager.getLang(), pagename);
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(getResources().getString(R.string.select_return_reason));
            model.setId("0");
            reasonList.add(model);
            for (int i = 0; i < list.size(); i++) {
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(list.get(i).getName());
                model1.setId(list.get(i).getId());
                reasonList.add(model1);
            }

            reasonAdapter = new SpinnerAdapter(RestrictedReturnInvoiceItemListingActivity.this, reasonList);
            transactionSpinner.setAdapter(reasonAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("invoiceNumber")) {
            invoiceNumber = getIntent().getStringExtra("invoiceNumber");
            subtotal = getIntent().getStringExtra("subtotal");
            vat1 = getIntent().getStringExtra("vat");
            total = getIntent().getStringExtra("total");
            invId = getIntent().getStringExtra("invId");
            inv_no = getIntent().getStringExtra("inv_no");
            cusID = getIntent().getStringExtra("cusID");
            pagename = getIntent().getStringExtra("pagename");
            returntype = getIntent().getStringExtra("returntype");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void setSpinnerForAllTransaction() {
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetRestrictedReturnInvoiceDetailPhp)
                    .setTag(GetRestrictedReturnInvoiceDetailTag)
                    .setListener(this)
                    .setKeys(Constants.GetRestrictedReturnInvoiceDetailKeys)
                    .setValues(new String[]{invId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void getControlledDataFg() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SalesPromoAssignInvoicePHP)
                    .setListener(this)
                    .setKeys(SalesPromoAssignInvoiceRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(), cusID,invId})
                    .setTag(SalesPromoAssignInvoiceTag)

                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void initRecyclerView() {
        try {
            setCustomerLayoutManager();
            itemListingAdapter = new RestrictedReturnInvceItemListingAdapter(this, item_list, cusID, invId, invoiceNumber, pagename, returntype);
            rvReturnReqList.setAdapter(itemListingAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setCustomerLayoutManager() {
        rvReturnReqList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(R.string.RR_From_Invoice);
            tvInvoiceNo.setText(invoiceNumber);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                ReturnRequestSingleInvoiceBatchTableAdapter.deleteBatchTable();
                finish();
            });
            transactionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            btn_proceed.setOnClickListener(view -> {
                try {
                    if (isDataChangeInAddNew()) {
                        if (reasonList.get(transactionSpinner.getSelectedItemPosition()).getId().equals("0")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                        } else {
                            item_filter_list.clear();
                            for (InvoiceListingDataModel item : item_list) {
                                if (!item.getDel_lqty().equals("0") || !item.getDel_hqty().equals("0")) {
                                    item_filter_list.add(item);
                                }
                            }
                            savedata();

                        }

                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "", null);
                    }
                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
                }


            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void savedata() {
        try {
            returnItemList.clear();
            boolean hasBatchItem = false;
            for (InvoiceListingDataModel item : item_filter_list) {
                ReturnArrayList returnItem = new ReturnArrayList();
                returnItem.setItemId(item.getPrd_ID());
                returnItem.setItemName(item.getPrd_Name());
                returnItem.setSal_id(invId);
                returnItem.setInvoiceNo(invoiceNumber);
                returnItem.setDln_delivery_no(invoiceNumber);
                returnItem.setRsn_id(reasonList.get(transactionSpinner.getSelectedItemPosition()).getId());
                returnItem.setReason(reasonList.get(transactionSpinner.getSelectedItemPosition()).getName());
                returnItem.setCaseQty(item.getDel_hqty());
                returnItem.setPieceQty(item.getDel_lqty());
                returnItem.setCasePrice(item.getHigherPrice());
                returnItem.setPiecePrice(item.getLowerPrice());
                returnItem.setH_uom_id(item.getDel_huomid());
                returnItem.setL_uom_id(item.getDel_luomid());
                if (item.getDel_huomid().equals("")) {
                    returnItem.setH_uom_id("0");
                }
                if (item.getDel_luomid().equals("")) {
                    returnItem.setL_uom_id("0");
                }
                returnItem.setH_uom_name(item.getDel_huom());
                returnItem.setL_uom_name(item.getDel_luom());
                String Huomupc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(item.prd_ID, item.getHUOM_ID());
                String Luomupc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(item.prd_ID, item.getLUOM_ID());
                returnItem.setH_uom_upc(Huomupc);
                returnItem.setL_uom_upc(Luomupc);
                returnItem.setItem_img(item.getItem_img());
                returnItem.setPrm_trn_id(item.getSpa_prm_ID());
                returnItem.setWeighing_item(item.getPrd_WeighingItem());
//            returnItem.setPrn_trn_id(item.getSpa_prm_ID());
                returnItem.setPrn_trn_id(invId + "0" + item.getSpa_prm_ID());
                returnItem.setSpa_prm_id(item.getSpa_prm_ID());
                String enabled = CustomerTableAdapter.getVatEnabled(cusID);
                returnItem.setIsVatEnabled(enabled);
                returnItem.setVatPercentage(item.getVAT());
                returnItem.setVatPercentage(item.getVatPerc());
                String modetype = "";
                modetype = ReturnItemsTableAdapter.getModeType(invId, item.getPrd_ID());
                if (modetype.equals("online")) {
                    item.setMode("online");
                } else {
                    item.setMode("offline");
                }
                returnItem.setMode(item.getMode());
                returnItem.setEcaseqty(item.getHQty());
                returnItem.setEcaseInvqty(item.getHQty());
                returnItem.setEpieceqty(item.getLQty());
                returnItem.setEpieceInvqty(item.getLQty());
                returnItem.setElgHUom(item.getHUOM_ID());
                returnItem.setElgLUom(item.getLUOM_ID());
                if (item.getLUOM_ID().equals("")) {
                    returnItem.setElgLUom("0");
                }
                if (item.getHUOM_ID().equals("")) {
                    returnItem.setElgLUom("0");
                }
                returnItem.setAmount(item.getLQty());
                returnItem.setSpec(item.getPrd_IsBatchItem());
                if (item.getInd_TransType().equals("SL")) {
                    returnItem.setTransactionType(pagename);
                    returnItem.setTransTypenew(pagename);
                } else {
                    String PageNameNew = "", Transtype = " ";
                    if (pagename.equals("GR")) {
                        PageNameNew = "BBFGR";
                        Transtype = "BBF";
                    } else {
                        PageNameNew = "BBFBR";
                        Transtype = "BBF";
                    }
                    returnItem.setTransactionType(Transtype);
                    returnItem.setTransTypenew(PageNameNew);
                }

                double piecedisc = 0.0;
                try {
                    piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(invoiceNumber, item.getPrd_ID()));
                } catch (Exception e) {
                    piecedisc = 0.0;
                }
//            int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invoiceNumber,item.getPrd_ID() ));
//            int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invoiceNumber,item.getPrd_ID()));
                double tot = (Double.parseDouble(Huomupc) * Double.parseDouble(item.getDel_hqty())) +
                        (Double.parseDouble(Luomupc) * Double.parseDouble(item.getDel_lqty()));

                Double Disc = tot * piecedisc;

// Set discount safely
                item.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));

                Log.d("DiscountValue", "Discount: " + item.getDiscount());
                Log.d("DiscountValue", "Discount: " + item.getDiscount());
                Double subTotal = (Double.parseDouble(String.valueOf(item.getDel_hqty())) * Double.parseDouble(item.getHigherPrice()) +
                        Double.parseDouble(String.valueOf(item.getDel_lqty())) * Double.parseDouble(item.getLowerPrice()))
                        - Disc;
                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                item.setTotal(SubTot);
                returnItem.setAmount(item.getTotal());
                if (item.prd_WeighingItem.equals("Y")) {
                    double totalReqQty = (Double.parseDouble(item.getDel_hqty())) + Double.parseDouble(item.getDel_lqty());
                    returnItem.setTotalQty(String.valueOf(totalReqQty));
                } else {
                    int totalReqQty = (Integer.parseInt(item.getDel_hqty())) + Integer.parseInt(item.getDel_lqty());
//            int totalReqQty = (Integer.parseInt(item.getDel_hqty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item.prd_ID, item.getDel_huomid())) +
//                    Integer.parseInt(item.getDel_lqty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item.prd_ID, item.getDel_huomid()));

                    returnItem.setTotalQty(String.valueOf(totalReqQty));
                }
                returnItem.setConfirmFlagN("N");
                returnItem.setConfirmFlag("N");
                returnItem.setDisc("0");
                returnItemList.add(returnItem); // ADD THE ITEM TO THE LIST
                if (item.getPrd_IsBatchItem().equals("S")) {
                    RRTempInvoiceBatchTableAdapter.UpdateflagStatus(item.getPrd_ID(), "Y", invoiceNumber, item.getInd_TransType());
                }
                if (item.getPrd_IsBatchItem().equals("Y")) {
//                RRTempInvoiceBatchTableAdapter.updateflag(item.getPrd_ID(),invoiceNumber,item.getInd_TransType());
                    TempRestrictedReturnBatchTableAdapter.updateBatchFlag("Y", item.getPrd_ID(), invoiceNumber, "Y");
                    hasBatchItem = true;
//            ArrayList<BatchArrayListInvoice> temp;pdate
//            temp = RRTempInvoiceBatchTableAdapter.getAllBatchDataN(item.getPrd_ID(), invoiceNumber, "Y", cusID,item.getInd_TransType());
//            for (int i = 0; i < temp.size(); i++) {
//                BatchArrayListInvoice data = new BatchArrayListInvoice();
//                data.setBatch_Code(temp.get(i).getBatch_Code());
//                data.setBatch_Date(temp.get(i).getBatch_Date());
//                data.setBatchQty(temp.get(i).getBatchQty());
//                data.setBatch_Uom(temp.get(i).getBatch_Uom());
//                data.setItemId(item.getPrd_ID());
//                data.setCusID(cusID);
//                data.setRequestNumber(invoiceNumber);
//                data.setSalesNumber(invoiceNumber);
//                data.setRetType("RE");
//                data.setPageRetType(pagename);
//                data.setDelQty(temp.get(i).getDelQty());
//
////                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(temp.get(i).getBatch_Uom()));
//                data.setInvoiceNumber(temp.get(i).getInvoiceNumber());
//                data.setSlbSalId(temp.get(i).getSlbSalId());
//                data.setSalId(temp.get(i).getSalId());
//                data.setInvoiceNumber(temp.get(i).getInvoiceNumber());
//                data.setSpec("Y");
//                data.setChecked("N");
//                data.setPrmId(item.getSpa_prm_ID());
//                data.setWeighingItem(item.getPrd_WeighingItem());
//                data.setReqId("");
//                temp.add(data);
//
//                if (!temp.get(i).getBatchQty().equals("0")) {
//                    int itemexist = TempRestrictedReturnBatchTableAdapter.isItemExistsBatch(item.getPrd_ID(), invoiceNumber, temp.get(i).getBatch_Code(), "RE","N");
//                    if (itemexist == 0) {
//                        TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(data);
//                    }
//                    else {
//                        if ((item.getPrd_WeighingItem().equals("Y"))) {
//
//                            double batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQtyDb(item.getPrd_ID(), invoiceNumber, temp.get(i).getBatch_Code());
//                            double totalQty = batchQty + Double.parseDouble(temp.get(i).getBatchQty());
//                            TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(item.getPrd_ID(), String.valueOf(totalQty), invoiceNumber, temp.get(i).getBatch_Code());
//                        } else {
//
//                            int batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQty(item.getPrd_ID(), invoiceNumber, temp.get(i).getBatch_Code());
//                            int totalQty = batchQty + Integer.parseInt(temp.get(i).getBatchQty());
//                            TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(item.getPrd_ID(), String.valueOf(totalQty), invoiceNumber, temp.get(i).getBatch_Code());
//                        }
//                    }}
//
//                    }}


                }
            }
            if (hasBatchItem) {
                saveToTempRestrictedBatchTable();
            }

            String itemFlag = "";
            for (int k = 0; k < returnItemList.size(); k++) {
                int itmIdS = TempRestrictedReturnTableAdapter.IsItemExits(returnItemList.get(k).getItemId(), invoiceNumber, returnItemList.get(k).getTransTypenew(), "S");

                if (itmIdS == 0) {
                    int itmId = TempRestrictedReturnTableAdapter.IsItemExits(returnItemList.get(k).getItemId(), invoiceNumber, returnItemList.get(k).getTransTypenew(), "M");
                    if (itmId == 0) {
                        TempRestrictedReturnTableAdapter.insertReturnDetail(returnItemList.get(k), pagename, "M");
                    } else {
//                TempRestrictedReturnTableAdapter.deleteByItemId(item_filter_list.get(k).prd_ID,pagename,invoiceNumber);
//                TempRestrictedReturnTableAdapter.insertReturnDetail(returnItemList.get(k), pagename);
                        if (returnItemList.get(k).getWeighing_item().equals("N")) {
                            int hqty = TempRestrictedReturnTableAdapter.getcaseqty(returnItemList.get(k).getItemId(), invoiceNumber, returnItemList.get(k).getTransTypenew(), "M");

                            int value = Integer.parseInt(returnItemList.get(k).getCaseQty());
                            int newhqty = value + hqty;
                            String hqtynew = String.valueOf(newhqty);
                            returnItemList.get(k).setCaseQty(hqtynew);

                            int lqty = TempRestrictedReturnTableAdapter.getLqty(returnItemList.get(k).getItemId(), invoiceNumber, returnItemList.get(k).getTransTypenew(), "M");
                            int valuenew = Integer.parseInt(returnItemList.get(k).getPieceQty());
                            int newlqty = valuenew + lqty;
                            String lqtynew = String.valueOf(newlqty);
                            returnItemList.get(k).setPieceQty(lqtynew);
                        } else {
                            double hqty = TempRestrictedReturnTableAdapter.getcaseqtydb(returnItemList.get(k).getItemId(), invoiceNumber, returnItemList.get(k).getTransTypenew(), "M");

                            double value = Double.parseDouble(returnItemList.get(k).getCaseQty());
                            double newhqty = value + hqty;
                            String hqtynew = String.valueOf(newhqty);
                            returnItemList.get(k).setCaseQty(hqtynew);

                            double lqty = TempRestrictedReturnTableAdapter.getLqtydb(returnItemList.get(k).getItemId(), invoiceNumber, returnItemList.get(k).getTransTypenew(), "M");
                            double valuenew = Double.parseDouble(returnItemList.get(k).getPieceQty());
                            double newlqty = valuenew + lqty;
                            String lqtynew = String.valueOf(newlqty);
                            returnItemList.get(k).setPieceQty(lqtynew);
                        }

                        TempRestrictedReturnTableAdapter.updateNewQty(returnItemList.get(k).getItemId(), returnItemList.get(k).getCaseQty(), returnItemList.get(k).getPieceQty(), returnItemList.get(k).getTotalQty(), invoiceNumber, returnItemList.get(k).getTransTypenew(), "M");
                    }
                    itemFlag = "Y";
                } else {
                    itemFlag = "N";
                    break;
                }

            }
            if (itemFlag.equals("Y")) {
                Intent intent = new Intent("invoice_level_data");
                intent.setPackage(getPackageName());
                this.sendBroadcast(intent);

                int exist = SalesPromoAssignItemsTableAdapter.exitsSalIDPopulate(invId);
                double totalPopulate = 0;
                for (InvoiceListingDataModel item : item_filter_list) {
                    double EcsQty = 0;

                    if (item.getDel_hqty().toString().trim().equals("")) {
                        EcsQty = 0;
                    } else {
                        EcsQty = Double.parseDouble(item.getDel_hqty().toString().trim());
                    }

                    double EpcQty = 0;
                    if (item.getDel_lqty().toString().trim().equals("")) {
                        EpcQty = 0;
                    } else {
                        EpcQty = Double.parseDouble(item.getDel_lqty().toString().trim());
                    }
                    double EcsQtyoldupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item.getPrd_ID(), item.getHUOM_ID()));
                    double EpcQtyoldupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item.getPrd_ID(), item.getLUOM_ID()));

                    double EQty = (EcsQty * EcsQtyoldupc) + (EpcQty * EpcQtyoldupc);

                    double qty = 0;
                    double offlineqty = 0;
                    double newEQty = 0;
                    double qualqty = 0;
                    try {

                        qty = SalesPromoAssignItemsTableAdapter.GetDataNewDbPopulate(invId, cusID);
                        offlineqty = InvoiceHeaderTableAdapter.GetDataNewDbPopulate(invId, cusID);
                        qty = qty - offlineqty;
                        qualqty = SalesPromoAssignItemsTableAdapter.GetQualQtyDbPopulate(invId, cusID);
                        if (qualqty > 0) {
                            Double tmpqty = qty / qualqty;
                            Double d1 = EQty * tmpqty;
                            newEQty = d1.intValue();
                            totalPopulate += newEQty;
                        } else {
                            newEQty = 0;
                            totalPopulate += newEQty;
                        }
                    } catch (Exception ex) {

                    }
                }
                if (exist != 0 && totalPopulate > 0) {
                    Intent intent1 = new Intent(this, ReturnPromotionPopulateActivity.class);
                    intent1.putExtra("customer_id", cusID);
                    intent1.putExtra("transaction_id", transaction_id);
                    intent1.putExtra("sal_id", invId);
                    intent1.putExtra("newEQty", String.valueOf(totalPopulate));
                    intent1.putExtra("prm_id", "");
                    //intent.putExtra("item_id", item_id);
                    //intent.putExtra("weighingItem", weighingItem);
                    intent1.putExtra("inv_no", inv_no);
                    intent1.putExtra("rsnid", reasonList.get(transactionSpinner.getSelectedItemPosition()).getId());
                    intent1.putExtra("rsn", reasonList.get(transactionSpinner.getSelectedItemPosition()).getName());
                    //   if (PageName.equals("GR")) {
                    intent1.putExtra("PageName", "GR");
//                        } else {
//                            intent.putExtra("PageName", "BR");
//                        }
                    startActivity(intent1);
                    finish();
                }
                finish();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert", "");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < item_list.size(); i++) {
            if (!(item_list.get(i).getDel_lqty().equals("0")) || !(item_list.get(i).getDel_hqty().equals("0"))) {
                return true;
            }
        }
        return false;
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

    private void cast() {
        try {
            albView = findViewById(R.id.abl_schedule_return_request_w_invoice);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            tvInvoiceNo = findViewById(R.id.tv_invoive_number);
            tvSubTot = findViewById(R.id.tv_sub_total_amount);
            tvVat = findViewById(R.id.tv_vat_amount);
            tvTotAmt = findViewById(R.id.tv_total_amount);
            rvReturnReqList = findViewById(R.id.rv_return_requests);
            etSearch = findViewById(R.id.et_search);
            rlClear = findViewById(R.id.rel_clear_search_item_list);
            transactionSpinner = findViewById(R.id.sp_additem_brand);
            btn_proceed = findViewById(R.id.btn_proceed);
            progressBar = new ProgressBar(this);
            transactionList = new ArrayList<>();
            reasonList = new ArrayList<>();

//        if (logFile == null)
//            logFile = new LogFile(this);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Define TAG for logging
        final String TAG = "LoadTransferActivity";
        try {

            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    String Huom, Huomid, HuomVal, Luom, Luomid, LuomVal, huomupc, luomupc, reasonId, ItemId;
                    String Index, pos;
                    Huomid = data.getStringExtra("Huom");
                    Huom = data.getStringExtra("DelHUomName");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luomid = data.getStringExtra("Luom");
                    Luom = data.getStringExtra("DelLUomName");
                    LuomVal = data.getStringExtra("LuomVal");
                    ItemId = data.getStringExtra("PrdId");
                    huomupc = data.getStringExtra("reqHuomUPC");
                    luomupc = data.getStringExtra("reqLuomUpc");
                    Index = data.getStringExtra("index");
                    pos = data.getStringExtra("pos");


                    int indexValue = Integer.parseInt(Index);
                    confirmData(Huom, Huomid, HuomVal, Luom, Luomid, LuomVal, indexValue, ItemId, huomupc, luomupc);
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
    private void confirmData(String huom, String huomid, String HUOMVAL, String luom,String luomid,String LUOMVAL, int index,String ItemId, String huomupc,String luomupc) {
       try {
           item_list.get(index).setDel_huom(huom);
           item_list.get(index).setDel_huomid(huomid);
           item_list.get(index).setDel_hqty(HUOMVAL);
           item_list.get(index).setDel_luom(luom);
           item_list.get(index).setDel_luomid(luomid);
           item_list.get(index).setDel_lqty(LUOMVAL);
           if (huomupc.equals("")) {
               huomupc = "0";
           }
           item_list.get(index).setHuomupc(huomupc);
           if (luomupc.equals("")) {
               luomupc = "0";
           }
           item_list.get(index).setLuomupc(luomupc);

           String pos = String.valueOf(index);
           itemListingAdapter.notifyDataSetChanged();
           footerPriceCalculation();
       }
       catch (Exception ex) {
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
       try {
           switch (String.valueOf(tag)) {
               case GetRestrictedReturnInvoiceDetailTag: {
                   if (response.contains(Constants.JSON_NO_DATA)) {
                       if (progressBar.isShowing() && !isFinishing()) {
                           progressBar.dismiss();
                       }

                   } else {
                       try {
                           item_list.clear();
                           String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetRestrictedReturnInvoiceDetailJson,
                                   Constants.JSON_ARRAY_RESULT);
//                        ReturnRequestSingleInvoiceBatchTableAdapter.deleteTempTable();
                           for (int i = 0; i < res.length; i++) {
                               InvoiceListingDataModel model = new InvoiceListingDataModel();
                               model.setPrd_ID(res[i][0]);
                               String transtype = res[i][21];
                               String weighning = res[i][24];

                               if (transtype.equals("FG")) {
                                   if (pagename.equals("GR")) {
                                       returntypenew = "BBFGR";
                                   } else {
                                       returntypenew = "BBFBR";
                                   }
                               } else {
                                   returntypenew = pagename;
                               }
                               if (weighning.equals("Y")) {
                                   double OldHQty = 0, OldLQty = 0;
                                   OldHQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetHUomQty(invoiceNumber, res[i][0]));
                                   OldLQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetLUomQty(invoiceNumber, res[i][0]));

                                   double hqty = TempRestrictedReturnTableAdapter.getcaseqtydb(res[i][0], invoiceNumber, returntypenew, "M");
                                   if (hqty > 0 || OldHQty > 0) {
                                       double value = Double.parseDouble(res[i][3]);
                                       double newhqty = value - (OldHQty + hqty);
                                       model.setHQty(String.valueOf(newhqty));
                                   } else {
                                       model.setHQty(res[i][3]);
                                   }
                                   double lqty = TempRestrictedReturnTableAdapter.getLqtydb(res[i][0], invoiceNumber, returntypenew, "M");
                                   if (lqty > 0 || OldLQty > 0) {
                                       double value = Integer.parseInt(res[i][6]);
                                       double newlqty = value - (OldLQty + lqty);
                                       model.setLQty(String.valueOf(newlqty));
                                   } else {
                                       model.setLQty(res[i][6]);
                                   }
                               } else {


                                   int OldHQty = 0, OldLQty = 0;
                                   OldHQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetHUomQty(invoiceNumber, res[i][0]));
                                   OldLQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetLUomQty(invoiceNumber, res[i][0]));

                                   int hqty = TempRestrictedReturnTableAdapter.getcaseqty(res[i][0], invoiceNumber, returntypenew, "M");
                                   if (hqty > 0 || OldHQty > 0) {
                                       int value = Integer.parseInt(res[i][3]);
                                       int newhqty = value - (OldHQty + hqty);
                                       model.setHQty(String.valueOf(newhqty));
                                   } else {
                                       model.setHQty(res[i][3]);
                                   }
                                   int lqty = TempRestrictedReturnTableAdapter.getLqty(res[i][0], invoiceNumber, returntypenew, "M");
                                   if (lqty > 0 || OldLQty > 0) {
                                       int value = Integer.parseInt(res[i][6]);
                                       int newlqty = value - (OldLQty + lqty);
                                       model.setLQty(String.valueOf(newlqty));
                                   } else {
                                       model.setLQty(res[i][6]);
                                   }
                               }
                               model.setHUOM(res[i][1]);
                               model.setHUOM_ID(res[i][2]);
                               model.setDel_huom(res[i][1]);
                               model.setDel_huomid(res[i][2]);
                               model.setDel_hqty("0");
                               model.setLUOM(res[i][4]);
                               model.setLUOM_ID(res[i][5]);
                               model.setDel_luom(res[i][4]);
                               model.setDel_luomid(res[i][5]);
                               model.setDel_lqty("0");
                               if (languageManager.getLang().equals("en")) {
                                   model.setPrd_Name(res[i][7]);
                               } else if (languageManager.getLang().equals("ar")) {
                                   model.setPrd_Name(res[i][13]);
                               }
                               model.setPrd_code(res[i][8]);
                               model.setHigherPrice(res[i][16]);
                               model.setLowerPrice(res[i][17]);
                               model.setVAT(res[i][18]);
                               model.setPrd_IsBatchItem(res[i][19]);
                               model.setInd_TransType(res[i][21]);
                               model.setPrd_Image(res[i][15]);
                               model.setSpa_prm_ID(res[i][23]);
                               model.setPrd_WeighingItem(res[i][24]);
                               model.setIndex(String.valueOf(i));
//                            model.setre("0");
                               item_list.add(model);
                           }
                           ArrayList<BatchArrayListInvoice> batchArray = new ArrayList<>();
                           for (String[] re : res) {
                               String batchJson = "{\"BatchSerial\":" + re[20] + "}";
                               if (re[19].equals("Y") || re[19].equals("S")) {
                                   String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetRestrictedReturnInvoiceDetailBatchJson,
                                           Constants.JSON_PRD_SCHEDULE_RTN_DETAIL);

                                   for (int j = 0; j < resNew.length; j++) {
                                       BatchArrayListInvoice model1 = new BatchArrayListInvoice();
                                       model1.setBatch_Code(resNew[j][0]);
                                       model1.setBatch_Date(resNew[j][1]);
                                       if (resNew[j][3].equals("") || resNew[j][3].equals("null")) {
                                           model1.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(resNew[j][7]));
                                       } else {
                                           model1.setBatch_Uom(resNew[j][3]);
                                       }
                                       model1.setDelQty(resNew[j][4]);
                                       model1.setItemId(resNew[j][7]);
                                       model1.setSalId(resNew[j][9]);
                                       model1.setSlbSalId(resNew[j][11]);
                                       model1.setSpec(re[19]);
                                       model1.setType(re[21]);
                                       model1.setPrn_trn_id(re[23]);
                                       model1.setInvoiceNumber(invoiceNumber);
                                       model1.setChecked("N");
                                       model1.setRetType("RE");
                                       model1.setCusID(cusID);
                                       batchArray.add(model1);
                                   }
                               }
                           }
                           Log.e("DEBUG", "Total batches collected: " + batchArray.size());

                           // Loop through the array and insert each batch individually
                           for (BatchArrayListInvoice model : batchArray) {
                               Log.e("DEBUG", "Inserting Batch: " + model.getBatch_Code());

                               RRTempInvoiceBatchTableAdapter.insertRestrictedReturnAllBatchDatas(model);
                           }


                           itemListingAdapter.notifyDataSetChanged();
                           progressBar.dismiss();
                       } catch (Exception e) {
                           e.printStackTrace();

                       }
                   }
               }
               break;
               case SalesPromoAssignInvoiceTag: {
                   if (response.contains(Constants.JSON_NO_DATA)) {
                       if (progressBar.isShowing() && !isFinishing()) {
                           progressBar.dismiss();
                       }
                   } else {
                       //ReturnItemsTableAdapter.deleteReturnItemsData();
                       try {
                           JSONObject jsonObject = new JSONObject(response);
                           JSONArray resultArray = jsonObject.getJSONArray("result");
                           SalesPromoAssignItemsTableAdapter.insertData(String.valueOf(resultArray));
                       } catch (JSONException e) {
                           e.printStackTrace();
//                        if (logFile != null) {
//                            logFile.generateHeadLineLog(Constants.SalesPromoAssignItemPHP);
//                            logFile.generateKeyValueLog("response", response);
//                            logFile.generateKeyValueLog("exception", e.toString());
//                        }

                       }
                       if (progressBar.isShowing() && !isFinishing()) {
                           progressBar.dismiss();
                       }
                   }
                   String subcatid = "";
//                if(subCatList.size()>0)
//                {
//                    subcatid=subCatList.get(subCatSpinner.getSelectedItemPosition()).getId();
//                }
//                getreturnData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subcatid, etSearchInvoice.getText().toString());
                   if (progressBar.isShowing() && !isFinishing()) {
                       progressBar.dismiss();
                   }

               }
               break;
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void PlusPressed(int pos) {
        try {
//            itemListingAdapter.notifyItemChanged(pos);
            footerPriceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void saveToTempRestrictedBatchTable() {
        try {
            for (InvoiceListingDataModel item : item_filter_list) {

                ArrayList<BatchArrayListInvoice> temp = RRTempInvoiceBatchTableAdapter.getAllBatchDataN(
                        item.getPrd_ID(),
                        invoiceNumber,
                        "Y",
                        cusID,
                        item.getInd_TransType()
                );

                for (int i = 0; i < temp.size(); i++) {
                    BatchArrayListInvoice data = new BatchArrayListInvoice();
                    data.setBatch_Code(temp.get(i).getBatch_Code());
                    data.setBatch_Date(temp.get(i).getBatch_Date());
                    data.setBatchQty(temp.get(i).getBatchQty());
                    data.setBatch_Uom(temp.get(i).getBatch_Uom());
                    data.setItemId(item.getPrd_ID());
                    data.setCusID(cusID);
                    data.setRequestNumber(invoiceNumber);
                    data.setSalesNumber(invoiceNumber);
                    data.setRetType("RE");
                    data.setPageRetType(pagename);
                    data.setDelQty(temp.get(i).getDelQty());
                    data.setInvoiceNumber(temp.get(i).getInvoiceNumber());
                    data.setSlbSalId(temp.get(i).getSlbSalId());
                    data.setSalId(temp.get(i).getSalId());
                    data.setSpec("Y");
                    data.setChecked("N");
                    data.setPrmId(item.getSpa_prm_ID());
                    data.setWeighingItem(item.getPrd_WeighingItem());
                    data.setReqId("");

                    // ✅ Check existing quantity logic
                    if (!temp.get(i).getBatchQty().equals("0")) {
                        int itemexist = TempRestrictedReturnBatchTableAdapter.isItemExistsBatch(
                                item.getPrd_ID(),
                                invoiceNumber,
                                temp.get(i).getBatch_Code(),
                                "RE",
                                "N"
                        );

                        if (itemexist == 0) {
                            TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(data);
                        } else {
                            if (item.getPrd_WeighingItem().equals("Y")) {
                                double batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQtyDb(
                                        item.getPrd_ID(), invoiceNumber, temp.get(i).getBatch_Code());
                                double totalQty = batchQty + Double.parseDouble(temp.get(i).getBatchQty());
                                TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(
                                        item.getPrd_ID(), String.valueOf(totalQty), invoiceNumber, temp.get(i).getBatch_Code());
                            } else {
                                int batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQty(
                                        item.getPrd_ID(), invoiceNumber, temp.get(i).getBatch_Code());
                                int totalQty = batchQty + Integer.parseInt(temp.get(i).getBatchQty());
                                TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(
                                        item.getPrd_ID(), String.valueOf(totalQty), invoiceNumber, temp.get(i).getBatch_Code());
                            }
                        }
                        RRTempInvoiceBatchTableAdapter.updateflag(item.getPrd_ID(), invoiceNumber, item.getInd_TransType());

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

//    private void footerPriceCalculation(int pos) {
//        double lineTotal = 0.00;
//        double subTotal = 0.00;
//        double vatPercent = 0.00;
//        try {
//
//
//            lineTotal = (Double.parseDouble(item_list.get(pos).getDel_hqty()) * Double.parseDouble(item_list.get(pos).getHigherPrice())) +
//                    (Double.parseDouble(item_list.get(pos).getDel_lqty()) * Double.parseDouble(item_list.get(pos).getLowerPrice()));
//        } catch (Exception ex) {
//
//        }
//        //double lineTotal = 0.00;
//
//        subTotal = subTotal + lineTotal;
////        String enabled = CustomerTableAdapter.getVatEnabled(cusID);
////        if (enabled.equals("Y") && !item_list.get(pos).getVatPerc().equals("0.00")) {
//            double vat = 0.00;
//            try {
//
//
//                vat = (Double.parseDouble(item_list.get(pos).getDel_hqty()) * Double.parseDouble(item_list.get(pos).getVAT())) +
//                        (Double.parseDouble(item_list.get(pos).getDel_lqty()) * Double.parseDouble(item_list.get(pos).getVAT()));
//            } catch (Exception ex) {
//
//            }
//
//
//            vatPercent = vatPercent + vat;
//
////            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
////        }
//        String subtotals;
//        subtotals = (String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//        tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
//        tvTotAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
//        tvSubTot.setText(subtotals);
//        //
//
//        subTotal1 = subTotal;
//        vatPercent1 = vatPercent;
//        total1 = subTotal + vatPercent;
//    }
private void footerPriceCalculation() {  // 👉 No need to pass 'pos' now
        try {
            double lineTotal = 0.00;
            double subTotal = 0.00;
            double vatPercent = 0.00;

            try {
                for (int i = 0; i < item_list.size(); i++) {
                    double itemLineTotal = 0.00;

                    try {
                        double delHQty = Double.parseDouble(item_list.get(i).getDel_hqty().isEmpty() ? "0" : item_list.get(i).getDel_hqty());
                        double higherPrice = Double.parseDouble(item_list.get(i).getHigherPrice().isEmpty() ? "0" : item_list.get(i).getHigherPrice());

                        double delLQty = Double.parseDouble(item_list.get(i).getDel_lqty().isEmpty() ? "0" : item_list.get(i).getDel_lqty());
                        double lowerPrice = Double.parseDouble(item_list.get(i).getLowerPrice().isEmpty() ? "0" : item_list.get(i).getLowerPrice());

                        itemLineTotal = (delHQty * higherPrice) + (delLQty * lowerPrice);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    subTotal += itemLineTotal;

                    double vat = 0.00;
                    try {
                        double delHQty = Double.parseDouble(item_list.get(i).getDel_hqty().isEmpty() ? "0" : item_list.get(i).getDel_hqty());
                        double delLQty = Double.parseDouble(item_list.get(i).getDel_lqty().isEmpty() ? "0" : item_list.get(i).getDel_lqty());
                        double vatValue = Double.parseDouble(item_list.get(i).getVAT().isEmpty() ? "0" : item_list.get(i).getVAT());

                        vat = (delHQty + delLQty) * vatValue;  // Assuming VAT is per piece
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    vatPercent += vat;
                }
            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
            }

            String subtotals = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ";

            tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvTotAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            tvSubTot.setText(subtotals);

            subTotal1 = subTotal;
            vatPercent1 = vatPercent;
            total1 = subTotal + vatPercent;
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
}
    @Override
    public void SaveData(String Comment, String isPage, String date, String pKey) {

    }
}