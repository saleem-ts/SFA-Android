
package com.product.sfa;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.core.content.res.ResourcesCompat;

import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveryHeaderArrayList;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailNewDataModel;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryDetailTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutBadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.tejpratapsingh.pdfcreator.activity.PDFCreatorActivity;
import com.tejpratapsingh.pdfcreator.utils.PDFUtil;
import com.tejpratapsingh.pdfcreator.views.PDFBody;
import com.tejpratapsingh.pdfcreator.views.PDFFooterView;
import com.tejpratapsingh.pdfcreator.views.PDFHeaderView;
import com.tejpratapsingh.pdfcreator.views.PDFTableView;
import com.tejpratapsingh.pdfcreator.views.basic.PDFHorizontalView;
import com.tejpratapsingh.pdfcreator.views.basic.PDFImageView;
import com.tejpratapsingh.pdfcreator.views.basic.PDFLineSeparatorView;
import com.tejpratapsingh.pdfcreator.views.basic.PDFTextView;
import com.tejpratapsingh.pdfcreator.views.basic.PDFVerticalView;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import static java.lang.Double.*;
import static java.lang.String.format;

public class PdfCreatorActivity extends PDFCreatorActivity {

    private static String INVOICE = "invoice";
    private static String LOADIN = "loadin";
    private static String LOADOUTG = "loadoutg";
    private static String LOADOUTB = "loadoutb";
    private static String VANSTOCKG = "vanstockg";
    private static String VANSTOCKB = "vanstockb";
    private static String VANSTOCKO = "vanstocko";
    private static String LOADTRANFERG = "loadtransferg";
    private static String LOADTRANFERB = "loadtransferb";
    private static String AR = "ar";
    private static String AP = "ap";
    private static String ORDER_REQUEST = "orderRequest";
    private static String LEFT = "left";
    private static String CENTER = "center";
    private static String RIGHT = "right";
    private static double textSize = 3.5;

    private static String DELIVERY_NOTE = "deliveryNote";
    private static String DEL_DELIVERY_NOTE = "DelDelNote";
    private static String GOOD_RETURN = "goodReturn";
    private static String BAD_RETURN = "badReturn";
    private static String AR_OUTSTANDING = "aroOutstanding";
    private static String DELNOTE_LMD = "delNoteLmd";
    private static String DELNOTE = "delNote";


    String cusID, pKey, pageFlag;
    CustomerDataModel cusModel = new CustomerDataModel();

    //Order Request
    CollectionHeaderDataModel OrderRequestHeader;
    ArrayList<CollectionReqDetailsDataModel> orderRequestDetails;

    //AR
    ARCollectionHeaderDataModel arCollectionHeaderDataModel;
    ArrayList<ARCollectionDetailDataModel> arCollectionDetailDataModels;

    //AP
    ARCollectionHeaderDataModel advPaymentHeaderDataModel;
//    ArrayList<AdvPaymentHeaderDataModel> arCollectionDetailDataModels;

    //invoice
    SalesHeaderDataModel invHeaderDataModel;
    ArrayList<SalesDetailDataModel> invDetailDataModels;


    private ArrayList<DeliveryHeaderArrayList> item_list_delivered ;
    private ArrayList<DeliveryHeaderArrayList> deliveredList ;
    private ArrayList<DeliveryDetailNewDataModel> deliveredItemList ;
    //load in
    LoadHeaderDataModel loadHeaderDataModel;
    ArrayList<LoadInDetailsArrayList> loadDetailsDataModel;
    //load out Good
    LoadOutHeaderDataModel loadOutGoodHeaderDataModel;
    ArrayList<LoadOutDetailsDataModel> loadOutGoodDetailsDataModels;
    //load out bad
    LoadOutBadHeaderDataModel loadOutBadHeaderDataModel;
    ArrayList<LoadOutBadDetailsDataModel> loadOutBadDetailsDataModels;
    //vanStockG
    ArrayList<StockDataModel> vanStockGoodDataModel;
    //vanStockB
    ArrayList<BadStockDataModel> vanStockBadDataModel;
    private ArrayList<ArCollectionMasterModel> masterList;
    private ArrayList<ArCollectionArrayList> item_list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        ARCollectionTableMasterAdapter.init(this);
        getIntentValues();
        ProgressBar progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        progressBar.setTitle("");
        progressBar.setDescription("Generating PDF...");
        progressBar.show();
        new Thread(new Runnable() {
            @Override
            public void run() {
                dataFetching();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
//        Button btnShare = ((Button) findViewById(R.id.buttonSendEmail));
//        btnShare.setText(getResources().getString(R.string.share));
//        btnShare.setBackgroundColor(btnShare.getContext().getResources().getColor(R.color.grey_one));
                        createPDF(generateFileName(), new PDFUtil.PDFUtilListener() {
                            @Override
                            public void pdfGenerationSuccess(File savedPDFFile) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
//               String path = savedPDFFile.getAbsolutePath();
//               // if (URLUtil.isValidUrl(pdfUrl)) {
//                    try {
//                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(path));
//                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                        intent.setPackage("com.google.android.apps.docs");
//                        ().getApplicationContext().startActivity(intent);
//
//                    } catch (Exception e) {
//                        Toast.makeText(getApplicationContext(), "Invalid file format", Toast.LENGTH_SHORT).show();
//                    }
//               // }

                            }

                            @Override
                            public void pdfGenerationFailure(Exception exception) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }

                            }
                        });
                    }
                });
            }
        }).start();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("custid")) {
            cusID = getIntent().getStringExtra("custid");
            pKey = getIntent().getStringExtra("pkey");
            pageFlag = getIntent().getStringExtra("pageFlag");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    private boolean CheckDueDays(long credilitlimitdays,String date) {

        boolean exceeded = false;

        if (masterList.size() > 0) {
            String invdate = "";
            DateTimeModel model1 = new DateTimeModel();
            model1.setValue(date);
            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
            model1.setToFormat("dd MMM yyyy");
            invdate = invdate + DateTimeUtils.parseTwoDateFormats(model1);


            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.US);
            Date date1 = null;
            try {
                date1 = sdf.parse(invdate);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            Date date2 = Calendar.getInstance().getTime(); // Get the current date

            // Calculate the difference in days
            long diff = date2.getTime() - date1.getTime();
            long daysBetween = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
            if (credilitlimitdays < daysBetween) {
                exceeded = true;
            }
            String s = "";

            return exceeded;
        } else {
            return exceeded;
        }
    }
    private void dataFetching() {
        CustomerTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        cusModel = CustomerTableAdapter.getPDFRouteCustomers(cusID);
        if (pageFlag.equals(DELIVERY_NOTE)) {
//            NewDeliveryHeaderTableAdapter.init(this);
//            NewDeliveryDetailTableAdapter.init(this);
//            CustomerItemsTableAdapter.init(this);
//            deliveryHeader = new DeliveryHeaderDataModel();
//            deliveryHeader = NewDeliveryHeaderTableAdapter.getPDFSingleDeliveryHeaderData(pKey);
//            deliveryDetails = new ArrayList<>();
//            deliveryDetails.addAll(NewDeliveryDetailTableAdapter.getPDFDeliveryDetails(pKey));

        } else if (pageFlag.equals(GOOD_RETURN)) {
//            NewPreviousReturnHeaderTableAdapter.init(this);
//            NewPreviousReturnDetailTableAdapter.init(this);
//            CustomerItemsTableAdapter.init(this);
//            previousReturnHeaderDataModel = new PreviousReturnHeaderDataModel();
//            previousReturnDetailsDataModels = new ArrayList<>();
//            previousReturnHeaderDataModel = NewPreviousReturnHeaderTableAdapter.getPDFSinglePreviousReturnHeaderData(pKey);
//            previousReturnDetailsDataModels.addAll(NewPreviousReturnDetailTableAdapter.getPDFPreviousReturnDetails(pKey));

        } else if (pageFlag.equals(BAD_RETURN)) {
//            NewPreviousReturnHeaderTableAdapter.init(this);
//            NewPreviousReturnDetailTableAdapter.init(this);
//            CustomerItemsTableAdapter.init(this);
//            previousReturnHeaderDataModel = new PreviousReturnHeaderDataModel();
//            previousReturnDetailsDataModels = new ArrayList<>();
//            previousReturnHeaderDataModel = NewPreviousReturnHeaderTableAdapter.getPDFSinglePreviousReturnHeaderData(pKey);
//            previousReturnDetailsDataModels.addAll(NewPreviousReturnDetailTableAdapter.getPDFPreviousReturnDetails(pKey));

        } else if (pageFlag.equals(ORDER_REQUEST)) {
            NewCollectionHeaderTableAdapter.init(this);
            NewCollectionDetailTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            OrderRequestHeader = new CollectionHeaderDataModel();
            orderRequestDetails = new ArrayList<>();

            OrderRequestHeader = NewCollectionHeaderTableAdapter.getPDFSingleCollectionHeaderData(pKey);
            orderRequestDetails.addAll(NewCollectionDetailTableAdapter.getPDFNewCollectionDetails(pKey));

        }
        else if (pageFlag.equals(AR)) {
            ARCollectionHeaderTableAdapter.init(this);
            ARCollectionDetailTableAdapter.init(this);
            arCollectionHeaderDataModel = new ARCollectionHeaderDataModel();
            arCollectionDetailDataModels = new ArrayList<>();
            arCollectionHeaderDataModel = ARCollectionHeaderTableAdapter.getPDFSingleArCollectionHeaderData(pKey);
            arCollectionDetailDataModels.addAll(ARCollectionDetailTableAdapter.getPDFAllArCollectionDetailData(pKey));
        }
        else if (pageFlag.equals(AR_OUTSTANDING)) {
            masterList = new ArrayList<>();
            item_list = new ArrayList<>();
            masterList.clear();
            item_list.clear();
            masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNumber(masterList.get(i).getInvNumber());
                model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
                model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));
                model.setAllocatedAmount("0");
                model.setInvoiceDate(masterList.get(i).getDate());
                CustomerDataModel  cusData = CustomerTableAdapter.getSingleCustomerType(cusID);
                long creditlimitdays=  Long.parseLong(cusData.getRcs_CreditDays());
                if (CheckDueDays(creditlimitdays,masterList.get(i).getDate())) {
                    model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                }else {
                    model.setDueOverDueStatus(getResources().getString(R.string.Due));

                }

                item_list.add(model);

            }


            ARCollectionHeaderTableAdapter.init(this);
            ARCollectionDetailTableAdapter.init(this);
            arCollectionHeaderDataModel = new ARCollectionHeaderDataModel();
            arCollectionDetailDataModels = new ArrayList<>();
            arCollectionHeaderDataModel = ARCollectionHeaderTableAdapter.getPDFSingleArCollectionHeaderData(pKey);
            arCollectionDetailDataModels.addAll(ARCollectionDetailTableAdapter.getPDFAllArCollectionDetailData(pKey));
        } else if (pageFlag.equals(AP)) {
            AdvancePaymentHeaderTableAdapter.init(this);
            advPaymentHeaderDataModel = new ARCollectionHeaderDataModel();
            advPaymentHeaderDataModel = AdvancePaymentHeaderTableAdapter.getPDFSingleArCollectionHeaderData(pKey);
        }
        else if (pageFlag.equals(INVOICE)) {
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            invHeaderDataModel = new SalesHeaderDataModel();
            invDetailDataModels = new ArrayList<>();
            invHeaderDataModel = InvoiceHeaderTableAdapter.getPDFSingleSalesHeaderData(pKey);
            invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetails(pKey));
        } else if (pageFlag.equals(DEL_DELIVERY_NOTE)) {
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            invHeaderDataModel = new SalesHeaderDataModel();
            invDetailDataModels = new ArrayList<>();
            invHeaderDataModel = InvoiceHeaderTableAdapter.getPDFSingleSalesHeaderData(pKey);
            invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetails(pKey));
        }
        else if (pageFlag.equals(LOADIN)) {
            LoadHeaderTableAdapter.init(this);
            LoadDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            loadHeaderDataModel = new LoadHeaderDataModel();
            loadDetailsDataModel = new ArrayList<>();
            loadHeaderDataModel = LoadHeaderTableAdapter.getPDFSingleLoadInData(pKey);
            loadDetailsDataModel.addAll(LoadDetailsTableAdapter.getAllLoadDetails(pKey));

        }
        else if (pageFlag.equals(LOADOUTG)) {
            LoadOutHeaderTableAdapter.init(this);
            LoadOutDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            loadOutGoodDetailsDataModels = new ArrayList<>();
            loadOutGoodHeaderDataModel = new LoadOutHeaderDataModel();
            loadOutGoodHeaderDataModel = LoadOutHeaderTableAdapter.getPDFAllLoadOutHeaderData(pKey);
            loadOutGoodDetailsDataModels.addAll(LoadOutDetailsTableAdapter.getPDFAllLoadOutGdStkData(pKey));

        }
        else if (pageFlag.equals(LOADTRANFERG)) {
            LoadOutHeaderTableAdapter.init(this);
            LoadOutDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            loadOutGoodDetailsDataModels = new ArrayList<>();
            loadOutGoodHeaderDataModel = new LoadOutHeaderDataModel();
            loadOutGoodHeaderDataModel = LoadOutHeaderTableAdapter.getPDFAllLoadOutHeaderData(pKey);
            loadOutGoodDetailsDataModels.addAll(LoadOutDetailsTableAdapter.getPDFAllLoadOutGdStkData(pKey));

        }
        else if (pageFlag.equals(LOADOUTB)) {
            LoadOutBadHeaderTableAdapter.init(this);
            LoadOutBadDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            loadOutBadDetailsDataModels = new ArrayList<>();
            loadOutBadHeaderDataModel = new LoadOutBadHeaderDataModel();
            loadOutBadHeaderDataModel = LoadOutBadHeaderTableAdapter.getPDFAllLoadOutHeaderData(pKey);
            loadOutBadDetailsDataModels.addAll(LoadOutBadDetailsTableAdapter.getPDFAllLoadOutBdStkData(pKey));
        }
        else if (pageFlag.equals(VANSTOCKB)) {
            BadStockTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            vanStockBadDataModel = new ArrayList<>();
            vanStockBadDataModel.addAll(BadStockTableAdapter.getPDFAllItems());
        }
        else if (pageFlag.equals(VANSTOCKG)) {
            StockTableAdapter.init(this);
            vanStockGoodDataModel = new ArrayList<>();
            vanStockGoodDataModel.addAll(StockTableAdapter.getPDFAllItems());
        }
        else if (pageFlag.equals(VANSTOCKO)) {
            StockTableAdapter.init(this);
            vanStockGoodDataModel = new ArrayList<>();
            vanStockGoodDataModel.addAll(StockTableAdapter.getPDFAllItems());
        }
        else if (pageFlag.equals(LOADTRANFERB)) {
            LoadOutBadHeaderTableAdapter.init(this);
            LoadOutBadDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            loadOutBadDetailsDataModels = new ArrayList<>();
            loadOutBadHeaderDataModel = new LoadOutBadHeaderDataModel();
            loadOutBadHeaderDataModel = LoadOutBadHeaderTableAdapter.getPDFAllLoadOutHeaderData(pKey);
            loadOutBadDetailsDataModels.addAll(LoadOutBadDetailsTableAdapter.getPDFAllLoadOutBdStkData(pKey));
        }
        else if (pageFlag.equals(DELNOTE_LMD)) {
            NewDeliveryHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            item_list_delivered = new ArrayList<>();
            deliveredList = new ArrayList<>();
            deliveredItemList = new ArrayList<>();
            deliveredList.clear();
            deliveredItemList.clear();
            item_list_delivered = NewDeliveryHeaderTableAdapter.getAllDeliveryHeaderforPDF(cusID, pKey);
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
                model.setDelNoteInvoiceType(item_list_delivered.get(i).getDelNoteInvoiceType());
                model.setTotal_amount(item_list_delivered.get(i).getTotal_amount());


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
                model.setCusId(item_list_delivered.get(i).getCusId());
                model.setHeadId(item_list_delivered.get(i).getHeadId());
                deliveredItemList = NewDeliveryDetailTableAdapter.getNewDeliveryDetailsForPDF(item_list_delivered.get(i).getHeadId());

                deliveredList.add(model); //saving data into arraylist
            }
            // deliveredItemList = NewDeliveryDetailTableAdapter.getNewDeliveryDetailsForPDF(deliveredList.get(0).getHeadId());

        }

    }

    @Override
    protected PDFHeaderView getHeaderView(int forPage) {
        PDFHeaderView headerView = new PDFHeaderView(getApplicationContext());
        PDFHorizontalView horizontalView = new PDFHorizontalView(getApplicationContext());
        PDFImageView imageView = new PDFImageView(getApplicationContext());
        LinearLayout.LayoutParams imageLayoutParam = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 60, 1);
        imageView.setImageScale(ImageView.ScaleType.CENTER_INSIDE);
//        imageView.setImageResource(R.drawable.bench_head_1);
        imageView.setImageResource(R.drawable.pdf_header);
        imageLayoutParam.setMargins(0, 0, 0, 0);
        imageView.setLayout(imageLayoutParam);
        horizontalView.addView(imageView);
        headerView.addView(horizontalView);
        headerView.addView(createSeparator(Color.WHITE, 15));
        return headerView;
    }


    @Override
    protected PDFBody getBodyViews() {
        PDFBody pdfBody = new PDFBody();
        PDFHorizontalView horizontalViewMain = new PDFHorizontalView(getApplicationContext());
        PDFVerticalView verticalViewLayer1 = new PDFVerticalView(getApplicationContext());
        verticalViewLayer1.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 1));

        if (pageFlag.equals(INVOICE)) {
            verticalViewLayer1.addView(createHorizontalViewLayer1("Customer #", cusModel.getCus_Code()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Name", cusModel.getCus_Name()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Code", "3396968"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Name", "DUBAI, UAE"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("TRN No.", "134523455"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Address", cusModel.getCus_Address()));
        }else if (pageFlag.equals(DEL_DELIVERY_NOTE)) {
            verticalViewLayer1.addView(createHorizontalViewLayer1("Customer #", cusModel.getCus_Code()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Name", cusModel.getCus_Name()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Code", "3396968"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Name", "DUBAI, UAE"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("TRN No.", "134523455"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Address", cusModel.getCus_Address()));
        }
        else if (pageFlag.equals(LOADIN)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadIn No.", loadHeaderDataModel.getLih_TransID()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadIn Date", loadHeaderDataModel.getCreated_date_time()));
        } else if (pageFlag.equals(LOADOUTG)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadOut No.", loadOutGoodHeaderDataModel.getHeaderId()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadOut Date", loadOutGoodHeaderDataModel.getCreate_date_time()));
        }else if (pageFlag.equals(LOADTRANFERG)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadTransfer No.", loadOutGoodHeaderDataModel.getHeaderId()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadTransfer Date", loadOutGoodHeaderDataModel.getCreate_date_time()));
        }
        else if (pageFlag.equals(LOADOUTB)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadOut No.", loadOutBadHeaderDataModel.getHeaderId()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadOut Date", loadOutBadHeaderDataModel.getCreate_date_time()));
        } else if (pageFlag.equals(LOADTRANFERB)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadTransfer No.", loadOutBadHeaderDataModel.getHeaderId()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("LoadTransfer Date", loadOutBadHeaderDataModel.getCreate_date_time()));
        }
        else if (pageFlag.equals(VANSTOCKG)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
        } else if (pageFlag.equals(VANSTOCKO)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
        } else if (pageFlag.equals(VANSTOCKB)) {
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
        } else if (pageFlag.equals(AR)) {
            String amount = String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Customer #", cusModel.getCus_Code()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Name", cusModel.getCus_Name()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Code", "3396968"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Name", "DUBAI, UAE"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("TRN No.", "134523455"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Address", cusModel.getCus_Address()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Collection Amt.", amount));
            if (arCollectionHeaderDataModel.getPaymentMode().equals("C")) {
                verticalViewLayer1.addView(createHorizontalViewLayer1("Payment Mode", "Cash"));
            } else {
                verticalViewLayer1.addView(createHorizontalViewLayer1("Payment Mode", "Cheque"));
            }
            //  verticalViewLayer1.addView(createHorizontalViewSignature("Signature", deliveryHeader.getSignature()));
        }
        else if (pageFlag.equals(AR_OUTSTANDING)) {
            // String amount = String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Customer #", cusModel.getCus_Code()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Name", cusModel.getCus_Name()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Code", "3396968"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Name", "DUBAI, UAE"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("TRN No.", "134523455"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Address", cusModel.getCus_Address()));
//            verticalViewLayer1.addView(createHorizontalViewLayer1("Collection Amt.", amount));

            //  verticalViewLayer1.addView(createHorizontalViewSignature("Signature", deliveryHeader.getSignature()));
        }else if (pageFlag.equals(AP)) {
            String amount = String.format("%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(advPaymentHeaderDataModel.getTotalCollectedAmount()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Customer #", cusModel.getCus_Code()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Name", cusModel.getCus_Name()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Code", "3396968"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Name", "DUBAI, UAE"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("TRN No.", "134523455"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Address", cusModel.getCus_Address()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Collection Amt.", amount));
//            if (arCollectionHeaderDataModel.getPaymentMode().equals("C")) {
//                verticalViewLayer1.addView(createHorizontalViewLayer1("Payment Mode", "Cash"));
//            } else {
//                verticalViewLayer1.addView(createHorizontalViewLayer1("Payment Mode", "Cheque"));
//            }
            //  verticalViewLayer1.addView(createHorizontalViewSignature("Signature", deliveryHeader.getSignature()));
        }
        else if (pageFlag.equals(ORDER_REQUEST)) {
            verticalViewLayer1.addView(createHorizontalViewLayer1("Customer #", cusModel.getCus_Code()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Name", cusModel.getCus_Name()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Code", "3396968"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Name", "DUBAI, UAE"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("TRN No.", "134523455"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Address", cusModel.getCus_Address()));
        }
        else if (pageFlag.equals(DELNOTE_LMD)) {
            verticalViewLayer1.addView(createHorizontalViewLayer1("Customer #", cusModel.getCus_Code()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Name", cusModel.getCus_Name()));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Site Name", "DUBAI, UAE"));
            verticalViewLayer1.addView(createHorizontalViewLayer1("Address", cusModel.getCus_Address()));
            verticalViewLayer1.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
        }

        PDFVerticalView verticalViewLayer2 = new PDFVerticalView(getApplicationContext());
        verticalViewLayer2.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 0.1));

        PDFVerticalView verticalViewLayer3 = new PDFVerticalView(getApplicationContext());
        verticalViewLayer3.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 1));

        if (pageFlag.equals(INVOICE)) {
            verticalViewLayer3.addView(createHorizontalViewLayer2("Invoice No.", invHeaderDataModel.getSaleNumber()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Invoice Date", invHeaderDataModel.getCreatedDateTime()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Status", "Yes"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void User", LoginSharedPref.getUserName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Date", "09 Oct 2021 10:30 AM"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Mode", invHeaderDataModel.getMode()));
        }else if (pageFlag.equals(DEL_DELIVERY_NOTE)) {
            verticalViewLayer3.addView(createHorizontalViewLayer2("DeliveryNote No.", invHeaderDataModel.getSaleNumber()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("DeliveryNote Date", invHeaderDataModel.getCreatedDateTime()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Status", "Yes"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void User", LoginSharedPref.getUserName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Date", "09 Oct 2021 10:30 AM"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Mode", invHeaderDataModel.getMode()));
        }
        else if (pageFlag.equals(AR)) {
            verticalViewLayer3.addView(createHorizontalViewLayer2("Collection No.", arCollectionHeaderDataModel.getArCollectionID()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Collection Date", arCollectionHeaderDataModel.getCreatedDate()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Person", LoginSharedPref.getUserName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Status", "Yes"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void User", LoginSharedPref.getUserName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Date", "09 Oct 2021 10:30 AM"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Mode", arCollectionHeaderDataModel.getCreationMode()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Bank", arCollectionHeaderDataModel.getBankName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Cheque No.", arCollectionHeaderDataModel.getChequeNo()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Cheque Date", arCollectionHeaderDataModel.getChequeDate()));
        }
        else if (pageFlag.equals(AR_OUTSTANDING)) {
            verticalViewLayer3.addView(createHorizontalViewLayer2("Person", LoginSharedPref.getUserName()));
        }
        else if (pageFlag.equals(AP)) {
            verticalViewLayer3.addView(createHorizontalViewLayer2("Collection No.", advPaymentHeaderDataModel.getArCollectionID()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Collection Date", advPaymentHeaderDataModel.getCreatedDate()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Person", LoginSharedPref.getUserName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Status", "Yes"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void User", LoginSharedPref.getUserName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Date", "09 Oct 2021 10:30 AM"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Mode", advPaymentHeaderDataModel.getCreationMode()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Bank", advPaymentHeaderDataModel.getBankName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Cheque No.", advPaymentHeaderDataModel.getChequeNo()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Cheque Date", advPaymentHeaderDataModel.getChequeDate()));
        }
//        else if (pageFlag.equals(AP)) {
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Collection No.","182639474"));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Collection Date", "23-3-2023"));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Person", LoginSharedPref.getUserName()));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Status", "Yes"));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Void User", LoginSharedPref.getUserName()));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Date", "09 Oct 2021 10:30 AM"));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Mode", "Offline"));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Bank", "Bank"));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Cheque No.", "16323723"));
//            verticalViewLayer3.addView(createHorizontalViewLayer2("Cheque Date", "23-3-2023"));
//        }
        else if (pageFlag.equals(ORDER_REQUEST)) {
            verticalViewLayer3.addView(createHorizontalViewLayer2("Order Number", OrderRequestHeader.getClr_collection_number()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Order Date", OrderRequestHeader.getCreate_date_time()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Exp. Del. Date", "09 Oct 2021 10:30 AM"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Route", LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Status", "Yes"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void User", LoginSharedPref.getUserName()));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Date", "09 Oct 2021 10:30 AM"));
            verticalViewLayer3.addView(createHorizontalViewLayer2("Void Mode", OrderRequestHeader.getMode()));
        }
        else if (pageFlag.equals(DELNOTE_LMD)) {
            verticalViewLayer3.addView(createHorizontalViewLayer2("Order No.", deliveredList.get(0).getOrderNo()));
            if (deliveredList.get(0).getOrderType().equals("Pre-Invoiced")){
                verticalViewLayer3.addView(createHorizontalViewLayer2("Invoice No.", deliveredList.get(0).getInvoiceId()));
                verticalViewLayer3.addView(createHorizontalViewLayer2("Invoice Date", deliveredList.get(0).getDate()));}
            else{
                verticalViewLayer3.addView(createHorizontalViewLayer2("Dispatch Id", deliveredList.get(0).getInvoiceId()));
                verticalViewLayer3.addView(createHorizontalViewLayer2("Dispatch Date", deliveredList.get(0).getDate()));}

            verticalViewLayer3.addView(createHorizontalViewLayer2("Void User", LoginSharedPref.getUserName()));
        }

        horizontalViewMain.addView(verticalViewLayer1);
        horizontalViewMain.addView(verticalViewLayer2);
        horizontalViewMain.addView(verticalViewLayer3);
        pdfBody.addView(horizontalViewMain);


        //Table
        if (pageFlag.equals(INVOICE)) {
            ArrayList<SalesDetailDataModel> invSaleDetails = new ArrayList<>();

            //sale Table
            invSaleDetails.addAll(getInvFilterByType("SL"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("Sales"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));
                String[] textAlignmentFlagSaleH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagSaleR = {LEFT, LEFT, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercentSale = {5, 10, 25, 5, 9, 8, 8, 6, 8, 8, 8};
                String[] headerTitle = {"S#", "Item Code", "Item Name", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Disc.", "Sub Total", "VAT", "Total"};

                String[] childTitle = {"1",
                        RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getUpc(),
                        invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getPiecePrice())),
                        "0.00",
                        invSaleDetails.get(0).getLineTotal(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getVatPercent())),
                        format("%0"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(0).getLineTotal()) + Float.parseFloat(invSaleDetails.get(0).getVatPercent()))};

                PDFTableView tableViewSale = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagSaleH, 12, 1),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagSaleR, 12, 1));

                for (int i = 1; i < invSaleDetails.size(); i++) {
                    String[] title = {String.valueOf(i + 1),
                            RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getUpc(),
                            invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getPiecePrice())),
                            "0.00",
                            invSaleDetails.get(i).getLineTotal(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getVatPercent())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(i).getLineTotal()) + Float.parseFloat(invSaleDetails.get(i).getVatPercent()))};


                    tableViewSale.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagSaleR, 12, 1));
                }
                String[] titleFooter = {"", "", "", "", "", "", "Total", "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt() - invHeaderDataModel.getTotalSalesVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt())};
                tableViewSale.addRow(createTableFooterRow(titleFooter, textAlignmentFlagSaleR, 12, 1));
                tableViewSale.setColumnWidth(widthPercentSale);
                pdfBody.addView(tableViewSale);

            }


            //Good return Table
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("GR"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("Good Return"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));
                String[] textAlignmentFlagGRH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagGRR = {LEFT, LEFT, LEFT, CENTER, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercentGR = {5, 10, 15, 10, 7, 5, 7, 7, 7, 6, 7, 7, 7};
                String[] headerTitleGR = {"S#", "Item Code", "Item Name", "Inv. Details", "Rsn", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Disc.", "Sub Total", "VAT", "Total"};

                String[] childTitle = {"1",
                        RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getRet_Invoice_No(),
                        ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(0).getRsn_id()),
                        invSaleDetails.get(0).getUpc(),
                        invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getPiecePrice())),
                        "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getLineTotal())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getVatPercent())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(0).getLineTotal()) + Float.parseFloat(invSaleDetails.get(0).getVatPercent()))};

                PDFTableView tableViewGR = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleGR, textAlignmentFlagGRH, 25, 2),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagGRR, 25, 2));

                for (int i = 1; i < invSaleDetails.size(); i++) {

                    String[] title = {String.valueOf(i + 1),
                            RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getRet_Invoice_No(),
                            ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(i).getRsn_id()),
                            invSaleDetails.get(i).getUpc(),
                            invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getPiecePrice())),
                            "0.00",
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getLineTotal())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getVatPercent())),
                            format("%0"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(i).getLineTotal()) + Float.parseFloat(invSaleDetails.get(i).getVatPercent()))};


                    tableViewGR.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagGRR, 25, 2));
                }
                String[] titleFooter = {"", "", "", "", "", "", "", "", "Total", "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() - invHeaderDataModel.getTotalGoodReturnVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt()), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt())};
                tableViewGR.addRow(createTableFooterRow(titleFooter, textAlignmentFlagGRR, 12, 1));
                tableViewGR.setColumnWidth(widthPercentGR);
                pdfBody.addView(tableViewGR);

            }


            //Bad Return Table
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("BR"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("Bad Return"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));


                String[] textAlignmentFlagBRH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagBRR = {LEFT, LEFT, LEFT, CENTER, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercentBR = {5, 10, 15, 10, 7, 5, 7, 7, 7, 6, 7, 7, 7};
                String[] headerTitleBR = {"S#", "Item Code", "Item Name", "Inv. Details", "Rsn", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Disc.", "Sub Total", "VAT", "Total"};

                String[] childTitle = {"1", RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getRet_Invoice_No(),
                        ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(0).getRsn_id()),
                        invSaleDetails.get(0).getUpc(),
                        invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getPiecePrice())),
                        "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getLineTotal())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getVatPercent())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(0).getLineTotal()) + Float.parseFloat(invSaleDetails.get(0).getVatPercent()))};

                PDFTableView tableViewGR = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleBR, textAlignmentFlagBRH, 25, 2),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagBRR, 25, 2));

                for (int i = 1; i < invSaleDetails.size(); i++) {

                    String[] title = {String.valueOf(i + 1), RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getRet_Invoice_No(),
                            ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(i).getRsn_id()),
                            invSaleDetails.get(i).getUpc(),
                            invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getPiecePrice())),
                            "0.00",
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getLineTotal())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getVatPercent())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(i).getLineTotal()) + Float.parseFloat(invSaleDetails.get(i).getVatPercent()))};


                    tableViewGR.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagBRR, 25, 2));
                }
                String[] titleFooter = {"", "", "", "", "", "", "", "", "Total", "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() - invHeaderDataModel.getTotalGoodReturnVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt())};
                tableViewGR.addRow(createTableFooterRow(titleFooter, textAlignmentFlagBRR, 12, 1));
                tableViewGR.setColumnWidth(widthPercentBR);
                pdfBody.addView(tableViewGR);

            }


            //FOC Table
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("FC"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("FOC"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));


                String[] textAlignmentFlagFCH = {LEFT, LEFT, LEFT, CENTER, CENTER};
                String[] textAlignmentFlagFCR = {LEFT, LEFT, LEFT, CENTER, CENTER};
                int[] widthPercentFC = {5, 10, 65, 10, 10};
                String[] headerTitleFC = {"S#", "Item Code", "Item Name", "UPC", "Cs/Pc Qty"};

                String[] childTitle = {"1", RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getUpc(), invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty()};

                PDFTableView tableViewFC = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleFC, textAlignmentFlagFCH, 12, 1),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagFCR, 12, 1));

                for (int i = 1; i < invSaleDetails.size(); i++) {
                    String[] title = {String.valueOf(i + 1), RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getUpc(), invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty()};

                    tableViewFC.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagFCR, 12, 1));
                }

                tableViewFC.setColumnWidth(widthPercentFC);
                pdfBody.addView(tableViewFC);

            }


            //Summary Table
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Summary"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagPH = {LEFT, LEFT, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagPR = {LEFT, LEFT, RIGHT, RIGHT, RIGHT, RIGHT};
            int[] widthPercentP = {5, 57, 8, 10, 10, 10};
            String[] headerTitleP = {"S#", "Particulars", "Disc.", "Sub Total", "VAT", "Total"};
            String[] childTitle = {"1", "Sales", "0.00", format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt()),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesVatAmt()),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt() + invHeaderDataModel.getTotalSalesVatAmt())};
            PDFTableView tableViewP = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleP, textAlignmentFlagPH, 12, 1),
                    createTableChildFirstRow(childTitle, 3, textAlignmentFlagPR, 12, 1));
            for (int i = 1; i < 3; i++) {
                if (i == 1) {
                    String[] title1 = {String.valueOf(i + 1), "Good Return", "0.00",
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt()),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt()),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() + invHeaderDataModel.getTotalGoodReturnVatAmt())};
                    tableViewP.addRow(createTableChild(title1, 3, 1, textAlignmentFlagPR, 12, 1));
                } else if (i == 2) {
                    String[] title2 = {String.valueOf(i + 1), "Bad Return", "0.00",
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalBadReturnAmt()),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalBadReturnVatAmt()),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalBadReturnAmt() + invHeaderDataModel.getTotalBadReturnVatAmt())};
                    tableViewP.addRow(createTableChild(title2, 3, 2, textAlignmentFlagPR, 12, 1));
                }
            }
            String[] titleFooter = {"", "Grand Total", "0.00",
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() + invHeaderDataModel.getTotalSalesAmt() + invHeaderDataModel.getTotalBadReturnAmt()),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt() + invHeaderDataModel.getTotalBadReturnVatAmt() + invHeaderDataModel.getTotalSalesVatAmt()),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() + invHeaderDataModel.getTotalBadReturnAmt() + invHeaderDataModel.getTotalSalesAmt() + invHeaderDataModel.getTotalGoodReturnVatAmt() + invHeaderDataModel.getTotalBadReturnVatAmt() + invHeaderDataModel.getTotalSalesVatAmt())};
            String[] textAlignmentFlagPF = {LEFT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
            tableViewP.addRow(createTableFooterRow(titleFooter, textAlignmentFlagPF, 12, 1));
            tableViewP.setColumnWidth(widthPercentP);
            pdfBody.addView(tableViewP);

        }
        if (pageFlag.equals(DEL_DELIVERY_NOTE)) {
            ArrayList<SalesDetailDataModel> invSaleDetails = new ArrayList<>();

            //sale Table
            invSaleDetails.addAll(getInvFilterByType("SL"));
            invSaleDetails.addAll(getInvFilterByType("FG"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("Sales"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));
                String[] textAlignmentFlagSaleH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagSaleR = {LEFT, LEFT, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercentSale = {5, 10, 25, 5, 9, 8, 8, 6, 8, 8, 8};
                String[] headerTitle = {"S#", "Item Code", "Item Name", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Disc.", "Sub Total", "Total"};

                String[] childTitle = {"1",
                        RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getUpc(),
                        invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getPiecePrice())),
                        "0.00",
                        invSaleDetails.get(0).getLineTotal(),
                        format("%0"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(0).getLineTotal()) + Float.parseFloat(invSaleDetails.get(0).getVatPercent()))};

                PDFTableView tableViewSale = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagSaleH, 12, 1),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagSaleR, 12, 1));

                for (int i = 1; i < invSaleDetails.size(); i++) {
                    String[] title = {String.valueOf(i + 1),
                            RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getUpc(),
                            invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getPiecePrice())),
                            "0.00",
                            invSaleDetails.get(i).getLineTotal(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(i).getLineTotal()) + Float.parseFloat(invSaleDetails.get(i).getVatPercent()))};


                    tableViewSale.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagSaleR, 12, 1));
                }
                String[] titleFooter = {  "", "", "", "", "Total", "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt() ),"VAT",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt()+invHeaderDataModel.getTotalSalesVatAmt())};
                tableViewSale.addRow(createTableFooterRow(titleFooter, textAlignmentFlagSaleR, 12, 1));
                tableViewSale.setColumnWidth(widthPercentSale);
                pdfBody.addView(tableViewSale);

            }


            //Good return Table
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("GR"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("Good Return"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));
                String[] textAlignmentFlagGRH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagGRR = {LEFT, LEFT, LEFT, CENTER, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercentGR = {5, 10, 15, 10, 7, 5, 7, 7, 7, 6, 7, 7, 7};
                String[] headerTitleGR = {"S#", "Item Code", "Item Name", "Inv. Details", "Rsn", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Disc.", "Sub Total", "VAT", "Total"};

                String[] childTitle = {"1",
                        RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getRet_Invoice_No(),
                        ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(0).getRsn_id()),
                        invSaleDetails.get(0).getUpc(),
                        invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getPiecePrice())),
                        "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getLineTotal())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getVatPercent())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(0).getLineTotal()) + Float.parseFloat(invSaleDetails.get(0).getVatPercent()))};

                PDFTableView tableViewGR = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleGR, textAlignmentFlagGRH, 25, 2),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagGRR, 25, 2));

                for (int i = 1; i < invSaleDetails.size(); i++) {

                    String[] title = {String.valueOf(i + 1),
                            RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getRet_Invoice_No(),
                            ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(i).getRsn_id()),
                            invSaleDetails.get(i).getUpc(),
                            invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getPiecePrice())),
                            "0.00",
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getLineTotal())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getVatPercent())),
                            format("%0"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(i).getLineTotal()) + Float.parseFloat(invSaleDetails.get(i).getVatPercent()))};


                    tableViewGR.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagGRR, 25, 2));
                }
                String[] titleFooter = {"", "", "", "", "", "", "", "", "Total", "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() - invHeaderDataModel.getTotalGoodReturnVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt()), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt())};
                tableViewGR.addRow(createTableFooterRow(titleFooter, textAlignmentFlagGRR, 12, 1));
                tableViewGR.setColumnWidth(widthPercentGR);
                pdfBody.addView(tableViewGR);

            }


            //Bad Return Table
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("BR"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("Bad Return"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));


                String[] textAlignmentFlagBRH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagBRR = {LEFT, LEFT, LEFT, CENTER, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercentBR = {5, 10, 15, 10, 7, 5, 7, 7, 7, 6, 7, 7, 7};
                String[] headerTitleBR = {"S#", "Item Code", "Item Name", "Inv. Details", "Rsn", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Disc.", "Sub Total", "VAT", "Total"};

                String[] childTitle = {"1", RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getRet_Invoice_No(),
                        ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(0).getRsn_id()),
                        invSaleDetails.get(0).getUpc(),
                        invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getPiecePrice())),
                        "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getLineTotal())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(0).getVatPercent())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(0).getLineTotal()) + Float.parseFloat(invSaleDetails.get(0).getVatPercent()))};

                PDFTableView tableViewGR = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleBR, textAlignmentFlagBRH, 25, 2),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagBRR, 25, 2));

                for (int i = 1; i < invSaleDetails.size(); i++) {

                    String[] title = {String.valueOf(i + 1), RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getRet_Invoice_No(),
                            ReasonTableAdapter.getSingleReasonName(invSaleDetails.get(i).getRsn_id()),
                            invSaleDetails.get(i).getUpc(),
                            invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getPiecePrice())),
                            "0.00",
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getLineTotal())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(i).getVatPercent())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(invSaleDetails.get(i).getLineTotal()) + Float.parseFloat(invSaleDetails.get(i).getVatPercent()))};


                    tableViewGR.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagBRR, 25, 2));
                }
                String[] titleFooter = {"", "", "", "", "", "", "", "", "Total", "0.00",
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() - invHeaderDataModel.getTotalGoodReturnVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt())};
                tableViewGR.addRow(createTableFooterRow(titleFooter, textAlignmentFlagBRR, 12, 1));
                tableViewGR.setColumnWidth(widthPercentBR);
                pdfBody.addView(tableViewGR);

            }


            //FOC Table
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("FC"));
            if (invSaleDetails.size() > 0) {
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("FOC"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));


                String[] textAlignmentFlagFCH = {LEFT, LEFT, LEFT, CENTER, CENTER};
                String[] textAlignmentFlagFCR = {LEFT, LEFT, LEFT, CENTER, CENTER};
                int[] widthPercentFC = {5, 10, 65, 10, 10};
                String[] headerTitleFC = {"S#", "Item Code", "Item Name", "UPC", "Cs/Pc Qty"};

                String[] childTitle = {"1", RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(0).getCld_itm_id()),
                        invSaleDetails.get(0).getUpc(), invSaleDetails.get(0).getCaseQty() + "/" + invSaleDetails.get(0).getPieceQty()};

                PDFTableView tableViewFC = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleFC, textAlignmentFlagFCH, 12, 1),
                        createTableChildFirstRow(childTitle, invSaleDetails.size(), textAlignmentFlagFCR, 12, 1));

                for (int i = 1; i < invSaleDetails.size(); i++) {
                    String[] title = {String.valueOf(i + 1), RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(invSaleDetails.get(i).getCld_itm_id()),
                            invSaleDetails.get(i).getUpc(), invSaleDetails.get(i).getCaseQty() + "/" + invSaleDetails.get(i).getPieceQty()};

                    tableViewFC.addRow(createTableChild(title, invSaleDetails.size(), i, textAlignmentFlagFCR, 12, 1));
                }

                tableViewFC.setColumnWidth(widthPercentFC);
                pdfBody.addView(tableViewFC);

            }


//            //Summary Table
//            pdfBody.addView(createSeparator(Color.WHITE, 15));
//            pdfBody.addView(createTableTitle("Summary"));
//            pdfBody.addView(createSeparator(Color.WHITE, 8));
//            String[] textAlignmentFlagPH = {LEFT, LEFT, CENTER, CENTER, CENTER, CENTER};
//            String[] textAlignmentFlagPR = {LEFT, LEFT, RIGHT, RIGHT, RIGHT, RIGHT};
//            int[] widthPercentP = {5, 57, 8, 10, 10, 10};
//            String[] headerTitleP = {"S#", "Particulars", "Disc.", "Sub Total", "VAT", "Total"};
//            String[] childTitle = {"1", "Sales", "0.00", format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt()),
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesVatAmt()),
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalSalesAmt() + invHeaderDataModel.getTotalSalesVatAmt())};
//            PDFTableView tableViewP = new PDFTableView(getApplicationContext(), createTableHeader(headerTitleP, textAlignmentFlagPH, 12, 1),
//                    createTableChildFirstRow(childTitle, 3, textAlignmentFlagPR, 12, 1));
//            for (int i = 1; i < 3; i++) {
//                if (i == 1) {
//                    String[] title1 = {String.valueOf(i + 1), "Good Return", "0.00",
//                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt()),
//                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt()),
//                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() + invHeaderDataModel.getTotalGoodReturnVatAmt())};
//                    tableViewP.addRow(createTableChild(title1, 3, 1, textAlignmentFlagPR, 12, 1));
//                } else if (i == 2) {
//                    String[] title2 = {String.valueOf(i + 1), "Bad Return", "0.00",
//                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalBadReturnAmt()),
//                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalBadReturnVatAmt()),
//                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalBadReturnAmt() + invHeaderDataModel.getTotalBadReturnVatAmt())};
//                    tableViewP.addRow(createTableChild(title2, 3, 2, textAlignmentFlagPR, 12, 1));
//                }
//            }
//            String[] titleFooter = {"", "Grand Total", "0.00",
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() + invHeaderDataModel.getTotalSalesAmt() + invHeaderDataModel.getTotalBadReturnAmt()),
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnVatAmt() + invHeaderDataModel.getTotalBadReturnVatAmt() + invHeaderDataModel.getTotalSalesVatAmt()),
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalGoodReturnAmt() + invHeaderDataModel.getTotalBadReturnAmt() + invHeaderDataModel.getTotalSalesAmt() + invHeaderDataModel.getTotalGoodReturnVatAmt() + invHeaderDataModel.getTotalBadReturnVatAmt() + invHeaderDataModel.getTotalSalesVatAmt())};
//            String[] textAlignmentFlagPF = {LEFT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
//            tableViewP.addRow(createTableFooterRow(titleFooter, textAlignmentFlagPF, 12, 1));
//            tableViewP.setColumnWidth(widthPercentP);
//            pdfBody.addView(tableViewP);

        }
        else if (pageFlag.equals(LOADOUTG)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Load Out - Good Stock"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
            int[] widthPercent = {5, 10, 30, 11, 11, 11, 11, 11};
            String[] headerTitle = {"S#", "Item Code", "Item Name", "Curr Stock", "End stock", "Offload", "Adj. Qty", "Balance"};
            String[] childTitle = {"1", loadOutGoodDetailsDataModels.get(0).getItemCode(), loadOutGoodDetailsDataModels.get(0).getItemName(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getCurr_stk_case_uom()) + " : " +  loadOutGoodDetailsDataModels.get(0).getCurr_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getCurr_stk_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(0).getCurr_stk_piece_qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getEnd_Stk_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(0).getEnd_Stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getEnd_Stk_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(0).getEnd_Stk_piece_qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getOffload_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(0).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getOffload_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(0).getOffload_piece_qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getAdj_case_uom()) + " : " +loadOutGoodDetailsDataModels.get(0).getAdj_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getAdj_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(0).getAdj_piece_qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getBal_stk_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(0).getBal_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getBal_stk_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(0).getBal_stk_piece_qty()};
            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                    createTableChildFirstRow(childTitle, loadOutGoodDetailsDataModels.size(), textAlignmentFlagR, 12, 1));

            for (int i = 1; i < loadOutGoodDetailsDataModels.size(); i++) {
                String[] title = {String.valueOf(i + 1), loadOutGoodDetailsDataModels.get(i).getItemCode(), loadOutGoodDetailsDataModels.get(i).getItemName(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getCurr_stk_case_uom()) + " : " +  loadOutGoodDetailsDataModels.get(i).getCurr_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getCurr_stk_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(i).getCurr_stk_piece_qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getEnd_Stk_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(i).getEnd_Stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getEnd_Stk_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(i).getEnd_Stk_piece_qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getOffload_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(i).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getOffload_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(i).getOffload_piece_qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getAdj_case_uom()) + " : " +loadOutGoodDetailsDataModels.get(i).getAdj_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getAdj_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(i).getAdj_piece_qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getBal_stk_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(i).getBal_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getBal_stk_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(i).getBal_stk_piece_qty()};
                tableView.addRow(createTableChild(title, loadOutGoodDetailsDataModels.size(), i, textAlignmentFlagR, 12, 1));
            }
            tableView.setColumnWidth(widthPercent);
            pdfBody.addView(tableView);

        }
        else if (pageFlag.equals(LOADTRANFERG)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Load Transfer - Good Stock"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER};
            int[] widthPercent = {5, 10, 74, 11};
            String[] headerTitle = {"S#", "Item Code", "Item Name",  "Offload"};
            String[] childTitle = {"1", loadOutGoodDetailsDataModels.get(0).getItemCode(), loadOutGoodDetailsDataModels.get(0).getItemName(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getOffload_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(0).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(0).getOffload_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(0).getOffload_piece_qty()};
            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                    createTableChildFirstRow(childTitle, loadOutGoodDetailsDataModels.size(), textAlignmentFlagR, 12, 1));

            for (int i = 1; i < loadOutGoodDetailsDataModels.size(); i++) {
                String[] title = {String.valueOf(i + 1), loadOutGoodDetailsDataModels.get(i).getItemCode(), loadOutGoodDetailsDataModels.get(i).getItemName(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getOffload_case_uom()) + " : " + loadOutGoodDetailsDataModels.get(i).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutGoodDetailsDataModels.get(i).getOffload_piece_uom()) + " : " +loadOutGoodDetailsDataModels.get(i).getOffload_piece_qty()};
                tableView.addRow(createTableChild(title, loadOutGoodDetailsDataModels.size(), i, textAlignmentFlagR, 12, 1));
            }
            tableView.setColumnWidth(widthPercent);
            pdfBody.addView(tableView);

        }
        else if (pageFlag.equals(LOADOUTB)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Load Out - Bad Stock"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER};
            int[] widthPercent = {5, 11, 40,  11, 11, 11, 11};
            String[] headerTitle = {"S#", "Item Code", "Item Name", "Curr Stock", "Offload", "Adj. Qty", "Balance"};
            String[] childTitle = {"1", loadOutBadDetailsDataModels.get(0).getItem_code(),loadOutBadDetailsDataModels.get(0).getItemName(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getCurr_stk_case_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getCurr_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getCurr_stk_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getCurr_stk_piece_qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getOffload_case_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getOffload_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getOffload_piece_qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getAdj_case_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getAdj_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getAdj_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getAdj_piece_qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getBal_stk_case_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getBal_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getBal_stk_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getBal_stk_piece_qty()};
            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                    createTableChildFirstRow(childTitle, loadOutBadDetailsDataModels.size(), textAlignmentFlagR, 12, 1));
            for (int i = 1; i < loadOutBadDetailsDataModels.size(); i++) {
                String[] title = {String.valueOf(i + 1), loadOutBadDetailsDataModels.get(i).getItem_code(),loadOutBadDetailsDataModels.get(i).getItemName(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getCurr_stk_case_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getCurr_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getCurr_stk_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getCurr_stk_piece_qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getOffload_case_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getOffload_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getOffload_piece_qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getAdj_case_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getAdj_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getAdj_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getAdj_piece_qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getBal_stk_case_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getBal_stk_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getBal_stk_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getBal_stk_piece_qty()};

                tableView.addRow(createTableChild(title, loadOutBadDetailsDataModels.size(), i, textAlignmentFlagR, 12, 1));
            }
            tableView.setColumnWidth(widthPercent);
            pdfBody.addView(tableView);

        }
        else if (pageFlag.equals(LOADTRANFERB)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Load Transfer - Bad Stock"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, LEFT,CENTER};
            int[] widthPercent = {5, 11, 73,  11};
            String[] headerTitle = {"S#", "Item Code", "Item Name",  "Offload"};
            String[] childTitle = {"1", loadOutBadDetailsDataModels.get(0).getItem_code(),loadOutBadDetailsDataModels.get(0).getItemName(),
                    ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getOffload_case_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(0).getOffload_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(0).getOffload_piece_qty()};
            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                    createTableChildFirstRow(childTitle, loadOutBadDetailsDataModels.size(), textAlignmentFlagR, 12, 1));
            for (int i = 1; i < loadOutBadDetailsDataModels.size(); i++) {
                String[] title = {String.valueOf(i + 1), loadOutBadDetailsDataModels.get(i).getItem_code(),loadOutBadDetailsDataModels.get(i).getItemName(),
                        ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getOffload_case_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getOffload_case_qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadOutBadDetailsDataModels.get(i).getOffload_piece_uom()) + " : " + loadOutBadDetailsDataModels.get(i).getOffload_piece_qty()};

                tableView.addRow(createTableChild(title, loadOutBadDetailsDataModels.size(), i, textAlignmentFlagR, 12, 1));
            }
            tableView.setColumnWidth(widthPercent);
            pdfBody.addView(tableView);

        }
        else if (pageFlag.equals(VANSTOCKG) || pageFlag.equals(VANSTOCKO)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            if (pageFlag.equals(VANSTOCKO)) {
                pdfBody.addView(createTableTitle("Van Stock - Opening Stock"));
            } else {
                pdfBody.addView(createTableTitle("Van Stock - Good Stock"));
            }
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
            int[] widthPercent = {5, 10, 23, 8, 9, 9, 9, 9, 9, 9};
            ArrayList<ItemsHigherLowerUOMDataModel> Loadinhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Loadinloweruomlist = new ArrayList<>();
            int Loadinhigheruom=1;
            int Loadinloweruom=1;
            ArrayList<ItemsHigherLowerUOMDataModel> Grhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Grloweruomlist = new ArrayList<>();
            int Grhigheruom=1;
            int Grloweruom=1;
            ArrayList<ItemsHigherLowerUOMDataModel> Slhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Slloweruomlist = new ArrayList<>();
            int Slhigheruom=1;
            int Slloweruom=1;
            ArrayList<ItemsHigherLowerUOMDataModel> Offloadhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Offloadloweruomlist = new ArrayList<>();
            int Offloadhigheruom=1;
            int Offloadloweruom=1;
            ArrayList<ItemsHigherLowerUOMDataModel> freehigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> freeloweruomlist = new ArrayList<>();
            int freehigheruom=1;
            int freeloweruom=1;
            String[] headerTitle = {"S#", "Item Code", "Item Name", "UPC", "LI Qty", "GR Qty", "Sale Qty","Free Qty", "Offload", "Van Stk"};




            String itemcode=RouteItemsTableAdapter.getSingleItemCode(vanStockGoodDataModel.get(0).getItem_id());
            String itemname=RouteItemsTableAdapter.getSingleItemDesc(vanStockGoodDataModel.get(0).getItem_id());
            String uom= RouteItemsSelUOMTableAdapter.getHigherUom(vanStockGoodDataModel.get(0).getItem_id());
            String weighing= RouteItemsTableAdapter.getWeighingItem(vanStockGoodDataModel.get(0).getItem_id());


            if(weighing.equals("N")){
                int TotLoadinQty=Integer.parseInt(vanStockGoodDataModel.get(0).getLoadinqty());
                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH = getQtyDistribution(uomList,String.valueOf(TotLoadinQty));
                int Loadinhigheruomqty=Integer.parseInt(returnArrayH[1]);
                String LoadinHigherUOMname=returnArrayH[3];
                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int Loadinhloweruomqty=Integer.parseInt(returnArrayL[1]);
                String LoadinLowerUOMname=returnArrayL[3];
                if(LoadinHigherUOMname.equals("0"))
                {
                    LoadinHigherUOMname="  ";
                }
                if(LoadinLowerUOMname.equals("0"))
                {
                    LoadinLowerUOMname="  ";
                }


                int TotGrQty=Integer.parseInt(vanStockGoodDataModel.get(0).getGrqty());
                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH1 = getQtyDistribution(uomList1,String.valueOf(TotGrQty));
                int Grhigheruomqty=Integer.parseInt(returnArrayH1[1]);
                String GrHigherUOMname=returnArrayH1[3];

                String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                int Grhloweruomqty=Integer.parseInt(returnArrayL1[1]);
                String GrLowerUOMname=returnArrayL1[3];
                if(GrHigherUOMname.equals("0"))
                {
                    GrHigherUOMname="  ";
                }
                if(GrLowerUOMname.equals("0"))
                {
                    GrLowerUOMname="  ";
                }

                int TotOffloadQty=Integer.parseInt(vanStockGoodDataModel.get(0).getOffloadqty());
                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH3 = getQtyDistribution(uomList3,String.valueOf(TotOffloadQty));
                int Offloadhigheruomqty=Integer.parseInt(returnArrayH3[1]);
                String OffloadHigherUOMname=returnArrayH3[3];
                String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                int Offloadhloweruomqty=Integer.parseInt(returnArrayL3[1]);
                String OffloadLowerUOMname=returnArrayL3[3];
                if(OffloadHigherUOMname.equals("0"))
                {
                    OffloadHigherUOMname="  ";
                }
                if(OffloadLowerUOMname.equals("0"))
                {
                    OffloadLowerUOMname="  ";
                }





                int TotSlQty=Integer.parseInt(vanStockGoodDataModel.get(0).getSlqty());
                ArrayList<SpinnerDataModelUOM> uomList2 = new ArrayList<>();
                uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH2 = getQtyDistribution(uomList2,String.valueOf(TotSlQty));
                int Slhigheruomqty=Integer.parseInt(returnArrayH2[1]);
                String SlHigherUOMname=returnArrayH2[3];
                String[] returnArrayL2 = getLQtyDistribution(uomList2, returnArrayH2[2]);
                int Slhloweruomqty=Integer.parseInt(returnArrayL2[1]);
                String SlLowerUOMname=returnArrayL2[3];
                if(SlHigherUOMname.equals("0"))
                {
                    SlHigherUOMname="  ";
                }
                if(SlLowerUOMname.equals("0"))
                {
                    SlLowerUOMname="  ";
                }



                int TotfreeQty=Integer.parseInt(vanStockGoodDataModel.get(0).getFreeqty());
                ArrayList<SpinnerDataModelUOM> uomList5 = new ArrayList<>();
                uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH5 = getQtyDistribution(uomList5,String.valueOf(TotfreeQty));
                int freehigheruomqty=Integer.parseInt(returnArrayH5[1]);
                String freeHigherUOMname=returnArrayH5[3];
                String[] returnArrayL5 = getLQtyDistribution(uomList5, returnArrayH5[2]);
                int freehloweruomqty=Integer.parseInt(returnArrayL5[1]);
                String freeLowerUOMname=returnArrayL5[3];
                if(freeHigherUOMname.equals("0"))
                {
                    freeHigherUOMname="  ";
                }
                if(freeLowerUOMname.equals("0"))
                {
                    freeLowerUOMname="  ";
                }


                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));

                String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockGoodDataModel.get(0).getQuantity());
                int VanSthigheruomqty=Integer.parseInt(returnArrayH4[1]);
                String VanStkHigherUOMname=returnArrayH4[3];

                String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                int VanSthloweruomqty=Integer.parseInt(returnArrayL4[1]);
                String VanStLowerUOMname=returnArrayL4[3];
                if(VanStkHigherUOMname.equals("0"))
                {
                    VanStkHigherUOMname="  ";
                }
                if(VanStLowerUOMname.equals("0"))
                {
                    VanStLowerUOMname="  ";
                }


//            String[] childTitle = {"1", vanStockGoodDataModel.get(0).getItemCode(), vanStockGoodDataModel.get(0).getItemName(), vanStockGoodDataModel.get(0).getUpc(),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getLoadinqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getLoadinqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getGrqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getGrqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getSlqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getSlqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getOffloadqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getOffloadqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getEnstk()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getEnstk()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getAdjqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getAdjqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getQuantity()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getQuantity()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc())
//            };
                String[] childTitle = {"1", itemcode, itemname, uom,
                        String.valueOf(Loadinhigheruomqty)+" "+String.valueOf(LoadinHigherUOMname)+ " / "+String.valueOf(Loadinhloweruomqty)+" "+String.valueOf(Loadinloweruom),
                        String.valueOf(Grhigheruomqty)+" "+String.valueOf(GrHigherUOMname)+ " / "+String.valueOf(Grhloweruomqty)+" "+String.valueOf(GrLowerUOMname),
                        String.valueOf(Slhigheruomqty)+" "+String.valueOf(SlHigherUOMname)+ " / "+String.valueOf(Slhloweruomqty)+" "+String.valueOf(SlLowerUOMname),
                        String.valueOf(freehigheruomqty)+" "+String.valueOf(freeHigherUOMname)+ " / "+String.valueOf(freehloweruomqty)+" "+String.valueOf(freeLowerUOMname),
                        String.valueOf(Offloadhigheruomqty)+" "+String.valueOf(OffloadHigherUOMname)+ " / "+String.valueOf(Offloadhloweruomqty)+" "+String.valueOf(OffloadLowerUOMname),
                        String.valueOf(VanSthigheruomqty)+" "+String.valueOf(VanStkHigherUOMname)+ " / "+String.valueOf(VanSthloweruomqty)+" "+String.valueOf(VanStLowerUOMname),

                };
                PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                        createTableChildFirstRow(childTitle, vanStockGoodDataModel.size(), textAlignmentFlagR, 12, 1));

                for (int i = 1; i < vanStockGoodDataModel.size(); i++) {
                    itemcode=RouteItemsTableAdapter.getSingleItemCode(vanStockGoodDataModel.get(i).getItem_id());
                    itemname=RouteItemsTableAdapter.getSingleItemDesc(vanStockGoodDataModel.get(i).getItem_id());
                    uom= RouteItemsSelUOMTableAdapter.getHigherUom(vanStockGoodDataModel.get(i).getItem_id());
                    weighing= RouteItemsTableAdapter.getWeighingItem(vanStockGoodDataModel.get(i).getItem_id());
                    if(weighing.equals("N")) {
                        uomList.clear();
                        TotLoadinQty = Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty());
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        returnArrayH = getQtyDistribution(uomList, String.valueOf(TotLoadinQty));
                        Loadinhigheruomqty = Integer.parseInt(returnArrayH[1]);
                        LoadinHigherUOMname = returnArrayH[3];
                        returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                        Loadinhloweruomqty = Integer.parseInt(returnArrayL[1]);
                        LoadinLowerUOMname = returnArrayL[3];
                        if (LoadinHigherUOMname.equals("0")) {
                            LoadinHigherUOMname = "  ";
                        }
                        if (LoadinLowerUOMname.equals("0")) {
                            LoadinLowerUOMname = "  ";
                        }

                        uomList1.clear();
                        TotGrQty = Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty());
                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        returnArrayH1 = getQtyDistribution(uomList1, String.valueOf(TotGrQty));
                        Grhigheruomqty = Integer.parseInt(returnArrayH1[1]);
                        GrHigherUOMname = returnArrayH1[3];

                        returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                        Grhloweruomqty = Integer.parseInt(returnArrayL1[1]);
                        GrLowerUOMname = returnArrayL1[3];
                        if (GrHigherUOMname.equals("0")) {
                            GrHigherUOMname = "  ";
                        }
                        if (GrLowerUOMname.equals("0")) {
                            GrLowerUOMname = "  ";
                        }
                        uomList3.clear();
                        TotOffloadQty = Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty());
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        returnArrayH3 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
                        Offloadhigheruomqty = Integer.parseInt(returnArrayH3[1]);
                        OffloadHigherUOMname = returnArrayH3[3];
                        returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                        Offloadhloweruomqty = Integer.parseInt(returnArrayL3[1]);
                        OffloadLowerUOMname = returnArrayL3[3];
                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }
                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }

                        uomList2.clear();
                        TotSlQty = Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty());
                        uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        returnArrayH2 = getQtyDistribution(uomList2, String.valueOf(TotSlQty));
                        Slhigheruomqty = Integer.parseInt(returnArrayH2[1]);
                        SlHigherUOMname = returnArrayH2[3];
                        returnArrayL2 = getLQtyDistribution(uomList2, returnArrayH2[2]);
                        Slhloweruomqty = Integer.parseInt(returnArrayL2[1]);
                        SlLowerUOMname = returnArrayL2[3];
                        if (SlHigherUOMname.equals("0")) {
                            SlHigherUOMname = "  ";
                        }
                        if (SlLowerUOMname.equals("0")) {
                            SlLowerUOMname = "  ";
                        }

                        uomList5.clear();
                        TotfreeQty = Integer.parseInt(vanStockGoodDataModel.get(i).getFreeqty());
                        uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                        returnArrayH5 = getQtyDistribution(uomList5, String.valueOf(TotfreeQty));
                        freehigheruomqty = Integer.parseInt(returnArrayH5[1]);
                        freeHigherUOMname = returnArrayH5[3];
                        returnArrayL5 = getLQtyDistribution(uomList5, returnArrayH5[2]);
                        freehloweruomqty = Integer.parseInt(returnArrayL5[1]);
                        freeLowerUOMname = returnArrayL5[3];
                        if (freeHigherUOMname.equals("0")) {
                            freeHigherUOMname = "  ";
                        }
                        if (freeLowerUOMname.equals("0")) {
                            freeLowerUOMname = "  ";
                        }

                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        returnArrayH4 = getQtyDistribution(uomList4, vanStockGoodDataModel.get(i).getQuantity());
                        VanSthigheruomqty = Integer.parseInt(returnArrayH4[1]);
                        VanStkHigherUOMname = returnArrayH4[3];

                        returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                        VanSthloweruomqty = Integer.parseInt(returnArrayL4[1]);
                        VanStLowerUOMname = returnArrayL4[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";
                        }
//                String[] title = {String.valueOf(i + 1), vanStockGoodDataModel.get(i).getItemCode(), vanStockGoodDataModel.get(i).getItemName(), vanStockGoodDataModel.get(i).getUpc(),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc())

                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(Loadinhigheruomqty) + " " + String.valueOf(LoadinHigherUOMname) + " / " + String.valueOf(Loadinhloweruomqty) + " " + String.valueOf(LoadinLowerUOMname),
                                String.valueOf(Grhigheruomqty) + " " + String.valueOf(GrHigherUOMname) + " / " + String.valueOf(Grhloweruomqty) + " " + String.valueOf(GrLowerUOMname),
                                String.valueOf(Slhigheruomqty) + " " + String.valueOf(SlHigherUOMname) + " / " + String.valueOf(Slhloweruomqty) + " " + String.valueOf(SlLowerUOMname),
                                String.valueOf(freehigheruomqty) + " " + String.valueOf(freeHigherUOMname) + " / " + String.valueOf(freehloweruomqty) + " " + String.valueOf(freeLowerUOMname),
                                String.valueOf(Offloadhigheruomqty) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(Offloadhloweruomqty) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqty) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqty) + " " + String.valueOf(VanStLowerUOMname),

                        };
                        tableView.addRow(createTableChild(title, vanStockGoodDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    }else {
                        uomList.clear();
                        double TotLoadinQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getLoadinqty());
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayHD = getQtyDistributionDB(uomList, String.valueOf(TotLoadinQtyDb));
                        double LoadinhigheruomqtyDb = Double.parseDouble(returnArrayHD[1]);
                        LoadinHigherUOMname = returnArrayHD[3];
                        String[] returnArrayLD = getLQtyDistribution(uomList, returnArrayHD[2]);
                        double LoadinhloweruomqtyDb = Double.parseDouble(returnArrayLD[1]);
                        LoadinLowerUOMname = returnArrayLD[3];
                        if (LoadinHigherUOMname.equals("0")) {
                            LoadinHigherUOMname = "  ";
                        }
                        if (LoadinLowerUOMname.equals("0")) {
                            LoadinLowerUOMname = "  ";
                        }

                        uomList1.clear();
                        double TotGrQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getGrqty());
                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH1D = getQtyDistributionDB(uomList1, String.valueOf(TotGrQtyDb));
                        double GrhigheruomqtyDb = Double.parseDouble(returnArrayH1D[1]);
                        GrHigherUOMname = returnArrayH1D[3];

                        String[] returnArrayL1D = getLQtyDistributionDB(uomList1, returnArrayH1D[2]);
                        double GrhloweruomqtyDb = Double.parseDouble(returnArrayL1D[1]);
                        GrLowerUOMname = returnArrayL1D[3];
                        if (GrHigherUOMname.equals("0")) {
                            GrHigherUOMname = "  ";
                        }
                        if (GrLowerUOMname.equals("0")) {
                            GrLowerUOMname = "  ";
                        }

                        uomList3.clear();
                        double TotOffloadQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getOffloadqty());
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH3D = getQtyDistributionDB(uomList3, String.valueOf(TotOffloadQtyDb));
                        double OffloadhigheruomqtyDb = Double.parseDouble(returnArrayH3D[1]);
                        OffloadHigherUOMname = returnArrayH3D[3];
                        String[] returnArrayL3D = getLQtyDistributionDB(uomList3, returnArrayH3D[2]);
                        double OffloadhloweruomqtyDb = Double.parseDouble(returnArrayL3D[1]);
                        OffloadLowerUOMname = returnArrayL3D[3];
                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }
                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }

                        uomList2.clear();
                        double TotSlQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getSlqty());
                        uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH2D = getQtyDistributionDB(uomList2, String.valueOf(TotSlQtyDb));
                        double SlhigheruomqtyDb = Double.parseDouble(returnArrayH2D[1]);
                        SlHigherUOMname = returnArrayH2D[3];
                        String[] returnArrayL2D = getLQtyDistributionDB(uomList2, returnArrayH2D[2]);
                        double SlhloweruomqtyDb = Double.parseDouble(returnArrayL2D[1]);
                        SlLowerUOMname = returnArrayL2D[3];
                        if (SlHigherUOMname.equals("0")) {
                            SlHigherUOMname = "  ";
                        }
                        if (SlLowerUOMname.equals("0")) {
                            SlLowerUOMname = "  ";
                        }

                        uomList5.clear();
                        double TotfreeQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getFreeqty());
                        uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                        String[] returnArrayH5D = getQtyDistributionDB(uomList5, String.valueOf(TotfreeQtyDb));
                        double freehigheruomqtyDb = Double.parseDouble(returnArrayH5D[1]);
                        freeHigherUOMname = returnArrayH5[3];
                        String[] returnArrayL5D = getLQtyDistributionDB(uomList5, returnArrayH5D[2]);
                        double freehloweruomqtyDb = Double.parseDouble(returnArrayL5D[1]);
                        freeLowerUOMname = returnArrayL5D[3];
                        if (freeHigherUOMname.equals("0")) {
                            freeHigherUOMname = "  ";
                        }
                        if (freeLowerUOMname.equals("0")) {
                            freeLowerUOMname = "  ";
                        }

                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH4D = getQtyDistributionDB(uomList4, vanStockGoodDataModel.get(i).getQuantity());
                        double VanSthigheruomqtyDb = Double.parseDouble(returnArrayH4D[1]);
                        VanStkHigherUOMname = returnArrayH4D[3];

                        String[] returnArrayL4D = getLQtyDistributionDB(uomList4, returnArrayH4D[2]);
                        double VanSthloweruomqtyDb = Double.parseDouble(returnArrayL4D[1]);
                        VanStLowerUOMname = returnArrayL4D[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";
                        }
//                String[] title = {String.valueOf(i + 1), vanStockGoodDataModel.get(i).getItemCode(), vanStockGoodDataModel.get(i).getItemName(), vanStockGoodDataModel.get(i).getUpc(),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc())

                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(LoadinhigheruomqtyDb) + " " + String.valueOf(LoadinHigherUOMname) + " / " + String.valueOf(LoadinhloweruomqtyDb) + " " + String.valueOf(LoadinLowerUOMname),
                                String.valueOf(GrhigheruomqtyDb) + " " + String.valueOf(GrHigherUOMname) + " / " + String.valueOf(GrhloweruomqtyDb) + " " + String.valueOf(GrLowerUOMname),
                                String.valueOf(SlhigheruomqtyDb) + " " + String.valueOf(SlHigherUOMname) + " / " + String.valueOf(SlhloweruomqtyDb) + " " + String.valueOf(SlLowerUOMname),
                                String.valueOf(freehigheruomqtyDb) + " " + String.valueOf(freeHigherUOMname) + " / " + String.valueOf(freehloweruomqtyDb) + " " + String.valueOf(freeLowerUOMname),
                                String.valueOf(OffloadhigheruomqtyDb) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(OffloadhloweruomqtyDb) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqtyDb) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqtyDb) + " " + String.valueOf(VanStLowerUOMname),

                        };
                        tableView.addRow(createTableChild(title, vanStockGoodDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    }
                }
                tableView.setColumnWidth(widthPercent);
                pdfBody.addView(tableView);
            }else {
                double TotLoadinQtyDb=Double.parseDouble(vanStockGoodDataModel.get(0).getLoadinqty());
                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH1D = getQtyDistributionDB(uomList,String.valueOf(TotLoadinQtyDb));
                double LoadinhigheruomqtyDb=Double.parseDouble(returnArrayH1D[1]);
                String LoadinHigherUOMname=returnArrayH1D[3];
                String[] returnArrayL1D = getLQtyDistributionDB(uomList, returnArrayH1D[2]);
                double LoadinhloweruomqtyDb=Double.parseDouble(returnArrayL1D[1]);
                String LoadinLowerUOMname=returnArrayL1D[3];
                if(LoadinHigherUOMname.equals("0"))
                {
                    LoadinHigherUOMname="  ";
                }
                if(LoadinLowerUOMname.equals("0"))
                {
                    LoadinLowerUOMname="  ";
                }


                double TotGrQtyDb=Double.parseDouble(vanStockGoodDataModel.get(0).getGrqty());
                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH12D = getQtyDistributionDB(uomList1,String.valueOf(TotGrQtyDb));
                double GrhigheruomqtyDb=Double.parseDouble(returnArrayH12D[1]);
                String GrHigherUOMname=returnArrayH12D[3];

                String[] returnArrayL12D = getLQtyDistributionDB(uomList1, returnArrayH12D[2]);
                double GrhloweruomqtyDb=Double.parseDouble(returnArrayL12D[1]);
                String GrLowerUOMname=returnArrayL12D[3];
                if(GrHigherUOMname.equals("0"))
                {
                    GrHigherUOMname="  ";
                }
                if(GrLowerUOMname.equals("0"))
                {
                    GrLowerUOMname="  ";
                }

                double TotOffloadQtyDb=Double.parseDouble(vanStockGoodDataModel.get(0).getOffloadqty());
                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH34D = getQtyDistributionDB(uomList3,String.valueOf(TotOffloadQtyDb));
                double OffloadhigheruomqtyDb=Double.parseDouble(returnArrayH34D[1]);
                String OffloadHigherUOMname=returnArrayH34D[3];
                String[] returnArrayL34D = getLQtyDistributionDB(uomList3, returnArrayH34D[2]);
                double OffloadhloweruomqtyDb=Double.parseDouble(returnArrayL34D[1]);
                String OffloadLowerUOMname=returnArrayL34D[3];
                if(OffloadHigherUOMname.equals("0"))
                {
                    OffloadHigherUOMname="  ";
                }
                if(OffloadLowerUOMname.equals("0"))
                {
                    OffloadLowerUOMname="  ";
                }





                double TotSlQtyDb=Double.parseDouble(vanStockGoodDataModel.get(0).getSlqty());
                ArrayList<SpinnerDataModelUOM> uomList2 = new ArrayList<>();
                uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH25D = getQtyDistributionDB(uomList2,String.valueOf(TotSlQtyDb));
                double SlhigheruomqtyDb=Double.parseDouble(returnArrayH25D[1]);
                String SlHigherUOMname=returnArrayH25D[3];
                String[] returnArrayL25D = getLQtyDistributionDB(uomList2, returnArrayH25D[2]);
                double SlhloweruomqtyDb=Double.parseDouble(returnArrayL25D[1]);
                String SlLowerUOMname=returnArrayL25D[3];
                if(SlHigherUOMname.equals("0"))
                {
                    SlHigherUOMname="  ";
                }
                if(SlLowerUOMname.equals("0"))
                {
                    SlLowerUOMname="  ";
                }

                double TotfreeQtyDb=Double.parseDouble(vanStockGoodDataModel.get(0).getFreeqty());
                ArrayList<SpinnerDataModelUOM> uomList5 = new ArrayList<>();
                uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                String[] returnArrayH56D = getQtyDistributionDB(uomList5,String.valueOf(TotfreeQtyDb));
                double freehigheruomqtyDb=Double.parseDouble(returnArrayH56D[1]);
                String freeHigherUOMname=returnArrayH56D[3];
                String[] returnArrayL56D = getLQtyDistributionDB(uomList5, returnArrayH56D[2]);
                double freehloweruomqtyDb=Double.parseDouble(returnArrayL56D[1]);
                String freeLowerUOMname=returnArrayL56D[3];
                if(freeHigherUOMname.equals("0"))
                {
                    freeHigherUOMname="  ";
                }
                if(freeLowerUOMname.equals("0"))
                {
                    freeLowerUOMname="  ";
                }


                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));

                String[] returnArrayH45D = getQtyDistributionDB(uomList4, vanStockGoodDataModel.get(0).getQuantity());
                double VanSthigheruomqtyDb=Double.parseDouble(returnArrayH45D[1]);
                String VanStkHigherUOMname=returnArrayH45D[3];

                String[] returnArrayL45D = getLQtyDistributionDB(uomList4, returnArrayH45D[2]);
                double VanSthloweruomqtyDb=Double.parseDouble(returnArrayL45D[1]);
                String VanStLowerUOMname=returnArrayL45D[3];
                if(VanStkHigherUOMname.equals("0"))
                {
                    VanStkHigherUOMname="  ";
                }
                if(VanStLowerUOMname.equals("0"))
                {
                    VanStLowerUOMname="  ";
                }


//            String[] childTitle = {"1", vanStockGoodDataModel.get(0).getItemCode(), vanStockGoodDataModel.get(0).getItemName(), vanStockGoodDataModel.get(0).getUpc(),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getLoadinqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getLoadinqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getGrqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getGrqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getSlqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getSlqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getOffloadqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getOffloadqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getEnstk()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getEnstk()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getAdjqty()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getAdjqty()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()),
//                    Integer.parseInt(vanStockGoodDataModel.get(0).getQuantity()) / Integer.parseInt(vanStockGoodDataModel.get(0).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(0).getQuantity()) % Integer.parseInt(vanStockGoodDataModel.get(0).getUpc())
//            };
                String[] childTitle = {"1", itemcode, itemname, uom,
                        String.valueOf(LoadinhigheruomqtyDb)+" "+String.valueOf(LoadinHigherUOMname)+ " / "+String.valueOf(LoadinhloweruomqtyDb)+" "+String.valueOf(Loadinloweruom),
                        String.valueOf(GrhigheruomqtyDb)+" "+String.valueOf(GrHigherUOMname)+ " / "+String.valueOf(GrhloweruomqtyDb)+" "+String.valueOf(GrLowerUOMname),
                        String.valueOf(SlhigheruomqtyDb)+" "+String.valueOf(SlHigherUOMname)+ " / "+String.valueOf(SlhloweruomqtyDb)+" "+String.valueOf(SlLowerUOMname),
                        String.valueOf(freehigheruomqtyDb)+" "+String.valueOf(freeHigherUOMname)+ " / "+String.valueOf(freehloweruomqtyDb)+" "+String.valueOf(freeLowerUOMname),
                        String.valueOf(OffloadhigheruomqtyDb)+" "+String.valueOf(OffloadHigherUOMname)+ " / "+String.valueOf(OffloadhloweruomqtyDb)+" "+String.valueOf(OffloadLowerUOMname),
                        String.valueOf(VanSthigheruomqtyDb)+" "+String.valueOf(VanStkHigherUOMname)+ " / "+String.valueOf(VanSthloweruomqtyDb)+" "+String.valueOf(VanStLowerUOMname),

                };
                PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                        createTableChildFirstRow(childTitle, vanStockGoodDataModel.size(), textAlignmentFlagR, 12, 1));

                for (int i = 1; i < vanStockGoodDataModel.size(); i++) {
                    itemcode=RouteItemsTableAdapter.getSingleItemCode(vanStockGoodDataModel.get(i).getItem_id());
                    itemname=RouteItemsTableAdapter.getSingleItemDesc(vanStockGoodDataModel.get(i).getItem_id());
                    uom= RouteItemsSelUOMTableAdapter.getHigherUom(vanStockGoodDataModel.get(i).getItem_id());
                    weighing= RouteItemsTableAdapter.getWeighingItem(vanStockGoodDataModel.get(i).getItem_id());
                    if(weighing.equals("N")) {
                        uomList.clear();
                        int TotLoadinQty = Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty());
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(TotLoadinQty));
                        int Loadinhigheruomqty = Integer.parseInt(returnArrayH[1]);
                        LoadinHigherUOMname = returnArrayH[3];
                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                        int Loadinhloweruomqty = Integer.parseInt(returnArrayL[1]);
                        LoadinLowerUOMname = returnArrayL[3];
                        if (LoadinHigherUOMname.equals("0")) {
                            LoadinHigherUOMname = "  ";
                        }
                        if (LoadinLowerUOMname.equals("0")) {
                            LoadinLowerUOMname = "  ";
                        }

                        uomList1.clear();
                        int TotGrQty = Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty());
                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH1 = getQtyDistribution(uomList1, String.valueOf(TotGrQty));
                        int Grhigheruomqty = Integer.parseInt(returnArrayH1[1]);
                        GrHigherUOMname = returnArrayH1[3];

                        String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                        int Grhloweruomqty = Integer.parseInt(returnArrayL1[1]);
                        GrLowerUOMname = returnArrayL1[3];
                        if (GrHigherUOMname.equals("0")) {
                            GrHigherUOMname = "  ";
                        }
                        if (GrLowerUOMname.equals("0")) {
                            GrLowerUOMname = "  ";
                        }

                        uomList3.clear();
                        int TotOffloadQty = Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty());
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH3 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
                        int Offloadhigheruomqty = Integer.parseInt(returnArrayH3[1]);
                        OffloadHigherUOMname = returnArrayH3[3];
                        String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                        int Offloadhloweruomqty = Integer.parseInt(returnArrayL3[1]);
                        OffloadLowerUOMname = returnArrayL3[3];
                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }
                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }


                        uomList2.clear();
                        int TotSlQty = Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty());
                        uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH2 = getQtyDistribution(uomList2, String.valueOf(TotSlQty));
                        int Slhigheruomqty = Integer.parseInt(returnArrayH2[1]);
                        SlHigherUOMname = returnArrayH2[3];
                        String[] returnArrayL2 = getLQtyDistribution(uomList2, returnArrayH2[2]);
                        int Slhloweruomqty = Integer.parseInt(returnArrayL2[1]);
                        SlLowerUOMname = returnArrayL2[3];
                        if (SlHigherUOMname.equals("0")) {
                            SlHigherUOMname = "  ";
                        }
                        if (SlLowerUOMname.equals("0")) {
                            SlLowerUOMname = "  ";
                        }

                        uomList5.clear();
                        int TotfreeQty = Integer.parseInt(vanStockGoodDataModel.get(i).getFreeqty());
                        uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                        String[] returnArrayH5 = getQtyDistribution(uomList5, String.valueOf(TotfreeQty));
                        int freehigheruomqty = Integer.parseInt(returnArrayH5[1]);
                        freeHigherUOMname = returnArrayH5[3];
                        String[] returnArrayL5 = getLQtyDistribution(uomList5, returnArrayH5[2]);
                        int freehloweruomqty = Integer.parseInt(returnArrayL5[1]);
                        freeLowerUOMname = returnArrayL5[3];
                        if (freeHigherUOMname.equals("0")) {
                            freeHigherUOMname = "  ";
                        }
                        if (freeLowerUOMname.equals("0")) {
                            freeLowerUOMname = "  ";
                        }


                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockGoodDataModel.get(i).getQuantity());
                        int VanSthigheruomqty = Integer.parseInt(returnArrayH4[1]);
                        VanStkHigherUOMname = returnArrayH4[3];

                        String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                        int VanSthloweruomqty = Integer.parseInt(returnArrayL4[1]);
                        VanStLowerUOMname = returnArrayL4[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";
                        }
//                String[] title = {String.valueOf(i + 1), vanStockGoodDataModel.get(i).getItemCode(), vanStockGoodDataModel.get(i).getItemName(), vanStockGoodDataModel.get(i).getUpc(),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc())

                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(Loadinhigheruomqty) + " " + String.valueOf(LoadinHigherUOMname) + " / " + String.valueOf(Loadinhloweruomqty) + " " + String.valueOf(LoadinLowerUOMname),
                                String.valueOf(Grhigheruomqty) + " " + String.valueOf(GrHigherUOMname) + " / " + String.valueOf(Grhloweruomqty) + " " + String.valueOf(GrLowerUOMname),
                                String.valueOf(Slhigheruomqty) + " " + String.valueOf(SlHigherUOMname) + " / " + String.valueOf(Slhloweruomqty) + " " + String.valueOf(SlLowerUOMname),
                                String.valueOf(freehigheruomqty) + " " + String.valueOf(freeHigherUOMname) + " / " + String.valueOf(freehloweruomqty) + " " + String.valueOf(freeLowerUOMname),
                                String.valueOf(Offloadhigheruomqty) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(Offloadhloweruomqty) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqty) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqty) + " " + String.valueOf(VanStLowerUOMname),

                        };
                        tableView.addRow(createTableChild(title, vanStockGoodDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    }else {
                        uomList.clear();
                        TotLoadinQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getLoadinqty());
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayHD = getQtyDistributionDB(uomList, String.valueOf(TotLoadinQtyDb));
                        LoadinhigheruomqtyDb = Double.parseDouble(returnArrayHD[1]);
                        LoadinHigherUOMname = returnArrayHD[3];
                        String[] returnArrayLD = getLQtyDistributionDB(uomList, returnArrayHD[2]);
                        LoadinhloweruomqtyDb = Double.parseDouble(returnArrayLD[1]);
                        LoadinLowerUOMname = returnArrayLD[3];
                        if (LoadinHigherUOMname.equals("0")) {
                            LoadinHigherUOMname = "  ";
                        }
                        if (LoadinLowerUOMname.equals("0")) {
                            LoadinLowerUOMname = "  ";
                        }

                        uomList1.clear();
                        TotGrQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getGrqty());
                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        returnArrayH1D = getQtyDistributionDB(uomList1, String.valueOf(TotGrQtyDb));
                        GrhigheruomqtyDb = Double.parseDouble(returnArrayH1D[1]);
                        GrHigherUOMname = returnArrayH1D[3];

                        returnArrayL1D = getLQtyDistributionDB(uomList1, returnArrayH1D[2]);
                        GrhloweruomqtyDb = Double.parseDouble(returnArrayL1D[1]);
                        GrLowerUOMname = returnArrayL1D[3];
                        if (GrHigherUOMname.equals("0")) {
                            GrHigherUOMname = "  ";
                        }
                        if (GrLowerUOMname.equals("0")) {
                            GrLowerUOMname = "  ";
                        }

                        uomList3.clear();
                        TotOffloadQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getOffloadqty());
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH3D = getQtyDistributionDB(uomList3, String.valueOf(TotOffloadQtyDb));
                        OffloadhigheruomqtyDb = Double.parseDouble(returnArrayH3D[1]);
                        OffloadHigherUOMname = returnArrayH3D[3];
                        String[] returnArrayL3D = getLQtyDistributionDB(uomList3, returnArrayH3D[2]);
                        OffloadhloweruomqtyDb = Double.parseDouble(returnArrayL3D[1]);
                        OffloadLowerUOMname = returnArrayL3D[3];
                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }
                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }

                        uomList2.clear();
                        TotSlQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getSlqty());
                        uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH2D = getQtyDistributionDB(uomList2, String.valueOf(TotSlQtyDb));
                        SlhigheruomqtyDb = Double.parseDouble(returnArrayH2D[1]);
                        SlHigherUOMname = returnArrayH2D[3];
                        String[] returnArrayL2D = getLQtyDistributionDB(uomList2, returnArrayH2D[2]);
                        SlhloweruomqtyDb = Double.parseDouble(returnArrayL2D[1]);
                        SlLowerUOMname = returnArrayL2D[3];
                        if (SlHigherUOMname.equals("0")) {
                            SlHigherUOMname = "  ";
                        }
                        if (SlLowerUOMname.equals("0")) {
                            SlLowerUOMname = "  ";
                        }

                        uomList5.clear();
                        TotfreeQtyDb = Double.parseDouble(vanStockGoodDataModel.get(i).getFreeqty());
                        uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(0).getItem_id()));
                        String[] returnArrayH5D = getQtyDistributionDB(uomList5, String.valueOf(TotfreeQtyDb));
                        freehigheruomqtyDb = Double.parseDouble(returnArrayH5D[1]);
                        freeHigherUOMname = returnArrayH5D[3];
                        String[] returnArrayL5D = getLQtyDistributionDB(uomList5, returnArrayH5D[2]);
                        freehloweruomqtyDb = Double.parseDouble(returnArrayL5D[1]);
                        freeLowerUOMname = returnArrayL5D[3];
                        if (freeHigherUOMname.equals("0")) {
                            freeHigherUOMname = "  ";
                        }
                        if (freeLowerUOMname.equals("0")) {
                            freeLowerUOMname = "  ";
                        }

                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(i).getItem_id()));
                        String[] returnArrayH4D = getQtyDistributionDB(uomList4, vanStockGoodDataModel.get(i).getQuantity());
                        VanSthigheruomqtyDb = Double.parseDouble(returnArrayH4D[1]);
                        VanStkHigherUOMname = returnArrayH4D[3];

                        String[] returnArrayL4D = getLQtyDistributionDB(uomList4, returnArrayH4D[2]);
                        VanSthloweruomqtyDb = Double.parseDouble(returnArrayL4D[1]);
                        VanStLowerUOMname = returnArrayL4D[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";
                        }
//                String[] title = {String.valueOf(i + 1), vanStockGoodDataModel.get(i).getItemCode(), vanStockGoodDataModel.get(i).getItemName(), vanStockGoodDataModel.get(i).getUpc(),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getLoadinqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getGrqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getSlqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getOffloadqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getEnstk()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getAdjqty()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()),
//                        Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) / Integer.parseInt(vanStockGoodDataModel.get(i).getUpc()) + "/" + Integer.parseInt(vanStockGoodDataModel.get(i).getQuantity()) % Integer.parseInt(vanStockGoodDataModel.get(i).getUpc())

                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(LoadinhigheruomqtyDb) + " " + String.valueOf(LoadinHigherUOMname) + " / " + String.valueOf(LoadinhloweruomqtyDb) + " " + String.valueOf(LoadinLowerUOMname),
                                String.valueOf(GrhigheruomqtyDb) + " " + String.valueOf(GrHigherUOMname) + " / " + String.valueOf(GrhloweruomqtyDb) + " " + String.valueOf(GrLowerUOMname),
                                String.valueOf(SlhigheruomqtyDb) + " " + String.valueOf(SlHigherUOMname) + " / " + String.valueOf(SlhloweruomqtyDb) + " " + String.valueOf(SlLowerUOMname),
                                String.valueOf(freehigheruomqtyDb) + " " + String.valueOf(freeHigherUOMname) + " / " + String.valueOf(freehloweruomqtyDb) + " " + String.valueOf(freeLowerUOMname),
                                String.valueOf(OffloadhigheruomqtyDb) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(OffloadhloweruomqtyDb) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqtyDb) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqtyDb) + " " + String.valueOf(VanStLowerUOMname),

                        };
                        tableView.addRow(createTableChild(title, vanStockGoodDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    }
                }
                tableView.setColumnWidth(widthPercent);
                pdfBody.addView(tableView);
            }

        }
        else if (pageFlag.equals(VANSTOCKB)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Van Stock - Bad Stock"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER};
            int[] widthPercent = {5, 10, 47, 8, 10, 10, 10};
            ArrayList<ItemsHigherLowerUOMDataModel> Brhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Brloweruomlist = new ArrayList<>();
            int Brhigheruom=1;
            int Brloweruom=1;
            ArrayList<ItemsHigherLowerUOMDataModel> Offloadhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Offloadloweruomlist = new ArrayList<>();
            int Offloadhigheruom=1;
            int Offloadloweruom=1;


            String[] headerTitle = {"S#", "Item Code", "Item Name", "UPC", "BR Qty", "Offload", "Van Stk"};

            String itemcode=RouteItemsTableAdapter.getSingleItemCode(vanStockBadDataModel.get(0).getItem_id());
            String itemname=RouteItemsTableAdapter.getSingleItemDesc(vanStockBadDataModel.get(0).getItem_id());
            String uom=RouteItemsSelUOMTableAdapter.getHigherUom(vanStockBadDataModel.get(0).getItem_id());
            String weighing=RouteItemsTableAdapter.getWeighingItem(vanStockBadDataModel.get(0).getItem_id());
            int TotBrQty=Integer.parseInt(vanStockBadDataModel.get(0).getBrqty());
            double BrhigheruomqtyDb= 0, BrhloweruomqtyDb = 0;
            int Brhigheruomqty= 0, Brhloweruomqty = 0;

            if(weighing.equals("N")) {
                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(0).getItem_id()));
                String[] returnArrayH1 = getQtyDistribution(uomList1, String.valueOf(TotBrQty));
                Brhigheruomqty = Integer.parseInt(returnArrayH1[1]);
                String BrHigherUOMname = returnArrayH1[3];

                String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                Brhloweruomqty = Integer.parseInt(returnArrayL1[1]);
                String BrLowerUOMname = returnArrayL1[3];


                if (BrHigherUOMname.equals("0")) {
                    BrHigherUOMname = "  ";
                }
                if (BrLowerUOMname.equals("0")) {
                    BrLowerUOMname = "  ";
                }


                int TotOffloadQty = Integer.parseInt(vanStockBadDataModel.get(0).getOffloadqty());

                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(0).getItem_id()));
                String[] returnArrayH3 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
                int Offloadhigheruomqty = Integer.parseInt(returnArrayH3[1]);
                String OffloadHigherUOMname = returnArrayH3[3];

                String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                int Offloadhloweruomqty = Integer.parseInt(returnArrayL3[1]);
                String OffloadLowerUOMname = returnArrayL3[3];


                if (OffloadHigherUOMname.equals("0")) {
                    OffloadHigherUOMname = "  ";
                }

                if (OffloadLowerUOMname.equals("0")) {
                    OffloadLowerUOMname = "  ";
                }

                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(0).getItem_id()));
                String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockBadDataModel.get(0).getQuantity());
                int VanSthigheruomqty = Integer.parseInt(returnArrayH4[1]);
                String VanStkHigherUOMname = returnArrayH4[3];
                String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                int VanSthloweruomqty = Integer.parseInt(returnArrayL4[1]);
                String VanStLowerUOMname = returnArrayL4[3];
                if (VanStkHigherUOMname.equals("0")) {
                    VanStkHigherUOMname = "  ";
                }
                if (VanStLowerUOMname.equals("0")) {
                    VanStLowerUOMname = "  ";

                }


                String[] childTitle = {"1", itemcode, itemname, uom,
                        String.valueOf(Brhigheruomqty) + " " + String.valueOf(BrHigherUOMname) + " / " + String.valueOf(Brhloweruomqty) + " " + String.valueOf(BrLowerUOMname),
                        String.valueOf(Offloadhigheruomqty) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(Offloadhloweruomqty) + " " + String.valueOf(OffloadLowerUOMname),
                        String.valueOf(VanSthigheruomqty) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqty) + " " + String.valueOf(VanStLowerUOMname)

                };
                PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                        createTableChildFirstRow(childTitle, vanStockBadDataModel.size(), textAlignmentFlagR, 12, 1));

                for (int i = 1; i < vanStockBadDataModel.size(); i++) {
                    itemcode = RouteItemsTableAdapter.getSingleItemCode(vanStockBadDataModel.get(i).getItem_id());
                    itemname = RouteItemsTableAdapter.getSingleItemDesc(vanStockBadDataModel.get(i).getItem_id());
                    uom = RouteItemsSelUOMTableAdapter.getHigherUom(vanStockBadDataModel.get(i).getItem_id());
                    weighing = RouteItemsTableAdapter.getWeighingItem(vanStockBadDataModel.get(i).getItem_id());
                    if (weighing.equals("N")) {
                        TotBrQty = Integer.parseInt(vanStockBadDataModel.get(i).getBrqty());

                        uomList1.clear();
                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        returnArrayH1 = getQtyDistribution(uomList1, String.valueOf(TotBrQty));
                        Brhigheruomqty = Integer.parseInt(returnArrayH1[1]);
                        BrHigherUOMname = returnArrayH1[3];

                        returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                        Brhloweruomqty = Integer.parseInt(returnArrayL1[1]);
                        BrLowerUOMname = returnArrayL1[3];


                        if (BrHigherUOMname.equals("0")) {
                            BrHigherUOMname = "  ";
                        }
                        if (BrLowerUOMname.equals("0")) {
                            BrLowerUOMname = "  ";
                        }


                        TotOffloadQty = Integer.parseInt(vanStockBadDataModel.get(i).getOffloadqty());

                        uomList3.clear();
                        uomList3 = new ArrayList<>();
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        returnArrayH3 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
                        Offloadhigheruomqty = Integer.parseInt(returnArrayH3[1]);
                        OffloadHigherUOMname = returnArrayH3[3];

                        returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                        Offloadhloweruomqty = Integer.parseInt(returnArrayL3[1]);
                        OffloadLowerUOMname = returnArrayL3[3];

                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }

                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }

                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        returnArrayH4 = getQtyDistribution(uomList4, vanStockBadDataModel.get(i).getQuantity());
                        VanSthigheruomqty = Integer.parseInt(returnArrayH4[1]);
                        VanStkHigherUOMname = returnArrayH4[3];
                        returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                        VanSthloweruomqty = Integer.parseInt(returnArrayL4[1]);
                        VanStLowerUOMname = returnArrayL4[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";

                        }


                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(Brhigheruomqty) + " " + String.valueOf(BrHigherUOMname) + " / " + String.valueOf(Brhloweruomqty) + " " + String.valueOf(BrLowerUOMname),
                                String.valueOf(Offloadhigheruomqty) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(Offloadhloweruomqty) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqty) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqty) + " " + String.valueOf(VanStLowerUOMname)

                        };
                        tableView.addRow(createTableChild(title, vanStockBadDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    } else {
                        uomList1.clear();
                        double TotBrQtyW = Double.parseDouble(vanStockBadDataModel.get(i).getBrqty());

                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        String[] returnArrayH2 = getQtyDistributionDB(uomList1, String.valueOf(TotBrQtyW));
                        BrhigheruomqtyDb = Double.parseDouble(returnArrayH2[1]);
                        BrHigherUOMname = returnArrayH2[3];

                        String[] returnArrayL2 = getLQtyDistributionDB(uomList1, returnArrayH2[2]);
                        BrhloweruomqtyDb = Double.parseDouble(returnArrayL2[1]);
                        BrLowerUOMname = returnArrayL2[3];


                        if (BrHigherUOMname.equals("0")) {
                            BrHigherUOMname = "  ";
                        }
                        if (BrLowerUOMname.equals("0")) {
                            BrLowerUOMname = "  ";
                        }


                        double TotOffloadQtyDb = Double.parseDouble(vanStockBadDataModel.get(i).getOffloadqty());
                        double OffloadhigheruomqtyDb = 0.0, OffloadhloweruomqtyDb = 0.0;
                        double VanSthigheruomqtyDb = 0.0, VanSthloweruomqtyDb = 0.0;

                        uomList3.clear();
                        uomList3 = new ArrayList<>();
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        String[] returnArrayH = getQtyDistributionDB(uomList3, String.valueOf(TotOffloadQtyDb));
                        OffloadhigheruomqtyDb = Double.parseDouble(returnArrayH[1]);
                        OffloadHigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistributionDB(uomList3, returnArrayH[2]);
                        OffloadhloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                        OffloadLowerUOMname = returnArrayL[3];

                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }

                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }

                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        String[] returnArrayHv = getQtyDistributionDB(uomList4, vanStockBadDataModel.get(i).getQuantity());
                        VanSthigheruomqtyDb = Double.parseDouble(returnArrayHv[1]);
                        VanStkHigherUOMname = returnArrayHv[3];
                        String[] returnArrayLv = getLQtyDistributionDB(uomList4, returnArrayHv[2]);
                        VanSthloweruomqtyDb = Double.parseDouble(returnArrayLv[1]);
                        VanStLowerUOMname = returnArrayLv[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";

                        }


                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(BrhigheruomqtyDb) + " " + String.valueOf(BrHigherUOMname) + " / " + String.valueOf(BrhloweruomqtyDb) + " " + String.valueOf(BrLowerUOMname),
                                String.valueOf(OffloadhigheruomqtyDb) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(OffloadhloweruomqtyDb) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqtyDb) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqtyDb) + " " + String.valueOf(VanStLowerUOMname)

                        };
                        tableView.addRow(createTableChild(title, vanStockBadDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    }
                }
                tableView.setColumnWidth(widthPercent);
                pdfBody.addView(tableView);
            }else {
                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(0).getItem_id()));
                String[] returnArrayH1 = getQtyDistributionDB(uomList1, String.valueOf(TotBrQty));
                BrhigheruomqtyDb = Double.parseDouble(returnArrayH1[1]);
                String BrHigherUOMname = returnArrayH1[3];

                String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                BrhloweruomqtyDb = Double.parseDouble(returnArrayL1[1]);
                String BrLowerUOMname = returnArrayL1[3];


                if (BrHigherUOMname.equals("0")) {
                    BrHigherUOMname = "  ";
                }
                if (BrLowerUOMname.equals("0")) {
                    BrLowerUOMname = "  ";
                }


                double TotOffloadQtyDb = Double.parseDouble(vanStockBadDataModel.get(0).getOffloadqty());

                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(0).getItem_id()));
                String[] returnArrayH3 = getQtyDistributionDB(uomList3, String.valueOf(TotOffloadQtyDb));
                double OffloadhigheruomqtyDb = Double.parseDouble(returnArrayH3[1]);
                String OffloadHigherUOMname = returnArrayH3[3];

                String[] returnArrayL3 = getLQtyDistributionDB(uomList3, returnArrayH3[2]);
                double OffloadhloweruomqtyDb = Double.parseDouble(returnArrayL3[1]);
                String OffloadLowerUOMname = returnArrayL3[3];


                if (OffloadHigherUOMname.equals("0")) {
                    OffloadHigherUOMname = "  ";
                }

                if (OffloadLowerUOMname.equals("0")) {
                    OffloadLowerUOMname = "  ";
                }

                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(0).getItem_id()));
                String[] returnArrayH4 = getQtyDistributionDB(uomList4, vanStockBadDataModel.get(0).getQuantity());
                double VanSthigheruomqtyDb = Double.parseDouble(returnArrayH4[1]);
                String VanStkHigherUOMname = returnArrayH4[3];
                String[] returnArrayL4 = getLQtyDistributionDB(uomList4, returnArrayH4[2]);
                double VanSthloweruomqtyDb = Double.parseDouble(returnArrayL4[1]);
                String VanStLowerUOMname = returnArrayL4[3];
                if (VanStkHigherUOMname.equals("0")) {
                    VanStkHigherUOMname = "  ";
                }
                if (VanStLowerUOMname.equals("0")) {
                    VanStLowerUOMname = "  ";

                }


                String[] childTitle = {"1", itemcode, itemname, uom,
                        String.valueOf(BrhigheruomqtyDb) + " " + String.valueOf(BrHigherUOMname) + " / " + String.valueOf(BrhloweruomqtyDb) + " " + String.valueOf(BrLowerUOMname),
                        String.valueOf(OffloadhigheruomqtyDb) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(OffloadhloweruomqtyDb) + " " + String.valueOf(OffloadLowerUOMname),
                        String.valueOf(VanSthigheruomqtyDb) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqtyDb) + " " + String.valueOf(VanStLowerUOMname)

                };
                PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                        createTableChildFirstRow(childTitle, vanStockBadDataModel.size(), textAlignmentFlagR, 12, 1));

                for (int i = 1; i < vanStockBadDataModel.size(); i++) {
                    itemcode = RouteItemsTableAdapter.getSingleItemCode(vanStockBadDataModel.get(i).getItem_id());
                    itemname = RouteItemsTableAdapter.getSingleItemDesc(vanStockBadDataModel.get(i).getItem_id());
                    uom = RouteItemsSelUOMTableAdapter.getHigherUom(vanStockBadDataModel.get(0).getItem_id());
                    weighing = RouteItemsTableAdapter.getWeighingItem(vanStockBadDataModel.get(0).getItem_id());
                    if (weighing.equals("N")) {
                        TotBrQty = Integer.parseInt(vanStockBadDataModel.get(i).getBrqty());

                        uomList1.clear();
                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        String[] returnArrayH10 = getQtyDistribution(uomList1, String.valueOf(TotBrQty));
                        Brhigheruomqty = Integer.parseInt(returnArrayH10[1]);
                        BrHigherUOMname = returnArrayH10[3];

                        String[] returnArrayL10 = getLQtyDistribution(uomList1, returnArrayH10[2]);
                        Brhloweruomqty = Integer.parseInt(returnArrayL10[1]);
                        BrLowerUOMname = returnArrayL10[3];


                        if (BrHigherUOMname.equals("0")) {
                            BrHigherUOMname = "  ";
                        }
                        if (BrLowerUOMname.equals("0")) {
                            BrLowerUOMname = "  ";
                        }


                        int TotOffloadQty = Integer.parseInt(vanStockBadDataModel.get(i).getOffloadqty());

                        uomList3.clear();
                        uomList3 = new ArrayList<>();
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        String[] returnArrayH13 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
                        int Offloadhigheruomqty = Integer.parseInt(returnArrayH13[1]);
                        OffloadHigherUOMname = returnArrayH13[3];

                        String[] returnArrayL13 = getLQtyDistribution(uomList3, returnArrayH13[2]);
                        int Offloadhloweruomqty = Integer.parseInt(returnArrayL13[1]);
                        OffloadLowerUOMname = returnArrayL13[3];

                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }

                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }

                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        String[] returnArrayH14 = getQtyDistribution(uomList4, vanStockBadDataModel.get(i).getQuantity());
                        int VanSthigheruomqty = Integer.parseInt(returnArrayH14[1]);
                        VanStkHigherUOMname = returnArrayH14[3];
                        String[] returnArrayL14 = getLQtyDistribution(uomList4, returnArrayH14[2]);
                        int VanSthloweruomqty = Integer.parseInt(returnArrayL14[1]);
                        VanStLowerUOMname = returnArrayL14[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";

                        }


                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(Brhigheruomqty) + " " + String.valueOf(BrHigherUOMname) + " / " + String.valueOf(Brhloweruomqty) + " " + String.valueOf(BrLowerUOMname),
                                String.valueOf(Offloadhigheruomqty) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(Offloadhloweruomqty) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqty) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqty) + " " + String.valueOf(VanStLowerUOMname)

                        };
                        tableView.addRow(createTableChild(title, vanStockBadDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    } else {
                        double TotBrQtyW = Double.parseDouble(vanStockBadDataModel.get(i).getBrqty());
                        uomList1.clear();
                        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        returnArrayH1 = getQtyDistributionDB(uomList1, String.valueOf(TotBrQtyW));
                        BrhigheruomqtyDb = Double.parseDouble(returnArrayH1[1]);
                        BrHigherUOMname = returnArrayH1[3];

                        returnArrayL1 = getLQtyDistributionDB(uomList1, returnArrayH1[2]);
                        BrhloweruomqtyDb = Double.parseDouble(returnArrayL1[1]);
                        BrLowerUOMname = returnArrayL1[3];


                        if (BrHigherUOMname.equals("0")) {
                            BrHigherUOMname = "  ";
                        }
                        if (BrLowerUOMname.equals("0")) {
                            BrLowerUOMname = "  ";
                        }


                        uomList3.clear();
                        uomList3 = new ArrayList<>();
                        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        returnArrayH3 = getQtyDistributionDB(uomList3, String.valueOf(TotOffloadQtyDb));
                        OffloadhigheruomqtyDb = Double.parseDouble(returnArrayH3[1]);
                        OffloadHigherUOMname = returnArrayH3[3];

                        returnArrayL3 = getLQtyDistributionDB(uomList3, returnArrayH3[2]);
                        OffloadhloweruomqtyDb = Double.parseDouble(returnArrayL3[1]);
                        OffloadLowerUOMname = returnArrayL3[3];

                        if (OffloadHigherUOMname.equals("0")) {
                            OffloadHigherUOMname = "  ";
                        }

                        if (OffloadLowerUOMname.equals("0")) {
                            OffloadLowerUOMname = "  ";
                        }

                        uomList4.clear();
                        uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(i).getItem_id()));
                        returnArrayH4 = getQtyDistributionDB(uomList4, vanStockBadDataModel.get(i).getQuantity());
                        VanSthigheruomqtyDb = Double.parseDouble(returnArrayH4[1]);
                        VanStkHigherUOMname = returnArrayH4[3];
                        returnArrayL4 = getLQtyDistributionDB(uomList4, returnArrayH4[2]);
                        VanSthloweruomqtyDb = Double.parseDouble(returnArrayL4[1]);
                        VanStLowerUOMname = returnArrayL4[3];
                        if (VanStkHigherUOMname.equals("0")) {
                            VanStkHigherUOMname = "  ";
                        }
                        if (VanStLowerUOMname.equals("0")) {
                            VanStLowerUOMname = "  ";

                        }


                        String[] title = {String.valueOf(i + 1), itemcode, itemname, uom,
                                String.valueOf(BrhigheruomqtyDb) + " " + String.valueOf(BrHigherUOMname) + " / " + String.valueOf(BrhloweruomqtyDb) + " " + String.valueOf(BrLowerUOMname),
                                String.valueOf(OffloadhigheruomqtyDb) + " " + String.valueOf(OffloadHigherUOMname) + " / " + String.valueOf(OffloadhloweruomqtyDb) + " " + String.valueOf(OffloadLowerUOMname),
                                String.valueOf(VanSthigheruomqtyDb) + " " + String.valueOf(VanStkHigherUOMname) + " / " + String.valueOf(VanSthloweruomqtyDb) + " " + String.valueOf(VanStLowerUOMname)

                        };
                        tableView.addRow(createTableChild(title, vanStockBadDataModel.size(), i, textAlignmentFlagR, 12, 1));
                    }
                }
                tableView.setColumnWidth(widthPercent);
                pdfBody.addView(tableView);
            }

        }
        else if (pageFlag.equals(AR)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Accounts Receivable"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, CENTER, RIGHT, RIGHT, RIGHT, RIGHT};
            int[] widthPercent = {5, 32, 12, 15, 12, 12, 12};
            String[] headerTitle = {"S#", "Invoice Number", "Invoice Date", "Invoice Amount", "Prev. Balance", "Alloc. Amount", "Curr. Balance"};
            String[] childTitle = {"1", arCollectionDetailDataModels.get(0).getInvNumber(), arCollectionDetailDataModels.get(0).getInvDate(), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(0).getInvAmt())),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(0).getInvAmt()) + parseDouble(arCollectionDetailDataModels.get(0).getAllocatedAmt())),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(0).getAllocatedAmt())),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(0).getInvAmt()) - parseDouble(arCollectionDetailDataModels.get(0).getAllocatedAmt()))};

            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                    createTableChildFirstRow(childTitle, arCollectionDetailDataModels.size(), textAlignmentFlagR, 12, 1));

            for (int i = 1; i < arCollectionDetailDataModels.size(); i++) {
                String[] title = {String.valueOf(i + 1), arCollectionDetailDataModels.get(i).getInvNumber(),
                        arCollectionDetailDataModels.get(i).getInvDate(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(i).getInvAmt())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(i).getInvAmt()) + parseDouble(arCollectionDetailDataModels.get(i).getAllocatedAmt())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(i).getAllocatedAmt())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(arCollectionDetailDataModels.get(i).getInvAmt()) - parseDouble(arCollectionDetailDataModels.get(i).getAllocatedAmt()))};
                tableView.addRow(createTableChild(title, arCollectionDetailDataModels.size(), i, textAlignmentFlagR, 12, 1));
            }
            String[] titleFooter = {"", "", "", "", "Total", totalAllocatedAmount(), currentBalance()};
            tableView.addRow(createTableFooterRow(titleFooter, textAlignmentFlagR, 12, 1));
            tableView.setColumnWidth(widthPercent);
            pdfBody.addView(tableView);

        }
        else if (pageFlag.equals(AR_OUTSTANDING)) {
            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Accounts Receivable"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, CENTER, RIGHT, RIGHT, RIGHT, RIGHT};
            int[] widthPercent = {5, 32, 12, 15, 12, 12, 12};
            String[] headerTitle = {"S#", "Invoice Number", "Invoice Date", "Invoice Amount", "Bal. Amount"};
            String[] childTitle = {"1", item_list.get(0).getInvoiceNumber(),
                    item_list.get(0).getInvoiceDate(),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(item_list.get(0).getInvoiceAmount())),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble((item_list.get(0).getBalanceAmount())))
            };

            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                    createTableChildFirstRow(childTitle, arCollectionDetailDataModels.size(), textAlignmentFlagR, 12, 1));

            for (int i = 1; i < item_list.size(); i++) {
                String[] title = {String.valueOf(i + 1), item_list.get(i).getInvoiceNumber(),
                        item_list.get(i).getInvoiceDate(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(item_list.get(i).getInvoiceAmount())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(item_list.get(i).getBalanceAmount()))
                };
                tableView.addRow(createTableChild(title, item_list.size(), i, textAlignmentFlagR, 12, 1));
            }

            tableView.setColumnWidth(widthPercent);
            pdfBody.addView(tableView);

        }
//        else if (pageFlag.equals(AP)) {
//            pdfBody.addView(createSeparator(Color.WHITE, 15));
//            pdfBody.addView(createTableTitle("Accounts Receivable"));
//            pdfBody.addView(createSeparator(Color.WHITE, 8));
//            String[] textAlignmentFlagH = {LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER};
//            String[] textAlignmentFlagR = {LEFT, LEFT, CENTER, RIGHT, RIGHT, RIGHT, RIGHT};
//            int[] widthPercent = {5, 32, 12, 15, 12, 12, 12};
//            String[] headerTitle = {"S#", "Invoice Number", "Invoice Date", "Invoice Amount", "Prev. Balance", "Alloc. Amount", "Curr. Balance"};
//            String[] childTitle = {"1","1234567", "14-03-2023",
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0")),
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0")),
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0")),
//                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0"))};
//
//            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
//                    createTableChildFirstRow(childTitle,5, textAlignmentFlagR, 12, 1));
//
//            for (int i = 1; i < 5; i++) {
//                String[] title = {String.valueOf(i + 1),"1234567",
//                        "14-03-2023",
//                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0")),
//                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0")),
//                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0")),
//                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble("00.0"))};
//                tableView.addRow(createTableChild(title, 5, i, textAlignmentFlagR, 12, 1));
//            }
//            String[] titleFooter = {"", "", "", "", "Total","0.00", "0.00"};
//            tableView.addRow(createTableFooterRow(titleFooter, textAlignmentFlagR, 12, 1));
//            tableView.setColumnWidth(widthPercent);
//            pdfBody.addView(tableView);
//
//        }

        else if (pageFlag.equals(ORDER_REQUEST)) {

            ArrayList<CollectionReqDetailsDataModel> orderRequestDetailsNew = new ArrayList<>();

            //sale Table
            orderRequestDetailsNew.addAll(getOrderFilterByType("OR"));
            if (orderRequestDetailsNew.size() > 0) {
                double disc = 0.0;
                double linetot = 0.0;
                double vat = 0.0;
                double tot = 0.0;
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("Order Request"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));
                String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercent = {5, 10, 25, 5, 9, 8, 8, 6, 8, 8, 8};
                String[] headerTitle = {"S#", "Item Code", "Item Name", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Sub Total", "Disc.", "VAT", "Total"};
                String[] childTitle = {"1", RouteItemsTableAdapter.getSingleItemCode(orderRequestDetailsNew.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(orderRequestDetailsNew.get(0).getCld_itm_id()), orderRequestDetailsNew.get(0).getUpc(),
                        orderRequestDetailsNew.get(0).getCaseQty() + "/" + orderRequestDetailsNew.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(0).getPiecePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(0).getLineTotal())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", orderRequestDetailsNew.get(0).getDiscount()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                                orderRequestDetailsNew.get(0).getDiscount()) *
                                Double.parseDouble(orderRequestDetailsNew.get(0).getVatPercent()) / 100),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (((Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                                orderRequestDetailsNew.get(0).getDiscount()) *
                                Double.parseDouble(orderRequestDetailsNew.get(0).getVatPercent()) / 100)) + (Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                                orderRequestDetailsNew.get(0).getDiscount()))};

                Double disctemp1=Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                        orderRequestDetailsNew.get(0).getDiscount()) );
                disc = disc +disctemp1;


                Double linetottemp1=Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                        Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal())) );
                linetot = linetot + linetottemp1;


                Double vatamttemp1=Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                        ((linetottemp1 -
                                disctemp1) *
                                Double.parseDouble(orderRequestDetailsNew.get(0).getVatPercent()) / 100)) );
                vat = vat +vatamttemp1;

                tot = tot +Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                        linetottemp1+vatamttemp1));


                PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                        createTableChildFirstRow(childTitle, orderRequestDetailsNew.size(), textAlignmentFlagR, 12, 1));


                for (int i = 1; i < orderRequestDetailsNew.size(); i++) {

                    //disc = disc + orderRequestDetailsNew.get(i).getDiscount();

                    Double disctemp=Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            orderRequestDetailsNew.get(i).getDiscount()) );
                    disc = disc +disctemp;

                    //linetot = linetot + parseDouble(orderRequestDetailsNew.get(i).getLineTotal());
                    Double linetottemp=Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal())) );
                    linetot = linetot +linetottemp;

                    //vat = vat + ((Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                    //        orderRequestDetailsNew.get(i).getDiscount()) *
                    //        Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100);
                    Double vatamttemp=Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            ((linetottemp -
                                    disctemp) *
                                    Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100)) );
                    vat = vat +vatamttemp;

                    //tot = tot + (((Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                    //        orderRequestDetailsNew.get(i).getDiscount()) *
                    //        Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100)) + (Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                    //        orderRequestDetailsNew.get(i).getDiscount());
                    tot = tot +Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            linetottemp+vatamttemp));
                    String[] title = {String.valueOf(i + 1), RouteItemsTableAdapter.getSingleItemCode(orderRequestDetailsNew.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(orderRequestDetailsNew.get(i).getCld_itm_id()), orderRequestDetailsNew.get(i).getUpc(),
                            orderRequestDetailsNew.get(i).getCaseQty() + "/" + orderRequestDetailsNew.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(i).getPiecePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(i).getLineTotal())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", orderRequestDetailsNew.get(i).getDiscount()),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                                    orderRequestDetailsNew.get(i).getDiscount()) *
                                    Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (((Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                                    orderRequestDetailsNew.get(i).getDiscount()) *
                                    Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100)) + (Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                                    orderRequestDetailsNew.get(i).getDiscount()))};

                    tableView.addRow(createTableChild(title, orderRequestDetailsNew.size(), i, textAlignmentFlagR, 12, 1));
                }

                String[] titleFooter = {"", "", "", "", "", "", "Total", format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetot), format("%.2f", disc), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", tot)};
                tableView.addRow(createTableFooterRow(titleFooter, textAlignmentFlagR, 12, 1));
                tableView.setColumnWidth(widthPercent);
                pdfBody.addView(tableView);
            }

            orderRequestDetailsNew.clear();
            orderRequestDetailsNew.addAll(getOrderFilterByType("FG"));
            if (orderRequestDetailsNew.size() > 0) {
                double disc = 0.0;
                double linetot = 0.0;
                double vat = 0.0;
                double tot = 0.0;
                pdfBody.addView(createSeparator(Color.WHITE, 15));
                pdfBody.addView(createTableTitle("FOC"));
                pdfBody.addView(createSeparator(Color.WHITE, 8));
                String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
                String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
                int[] widthPercent = {5, 10, 25, 5, 9, 8, 8, 6, 8, 8, 8};
                String[] headerTitle = {"S#", "Item Code", "Item Name", "UPC", "Cs/Pc Qty", "Cs Price", "Pc Price", "Sub Total", "Disc.", "VAT", "Total"};
                String[] childTitle = {"1", RouteItemsTableAdapter.getSingleItemCode(orderRequestDetailsNew.get(0).getCld_itm_id()),
                        RouteItemsTableAdapter.getSingleItemName(orderRequestDetailsNew.get(0).getCld_itm_id()), orderRequestDetailsNew.get(0).getUpc(),
                        orderRequestDetailsNew.get(0).getCaseQty() + "/" + orderRequestDetailsNew.get(0).getPieceQty(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(0).getCasePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(0).getPiecePrice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(0).getLineTotal())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", orderRequestDetailsNew.get(0).getDiscount()),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                                orderRequestDetailsNew.get(0).getDiscount()) *
                                Double.parseDouble(orderRequestDetailsNew.get(0).getVatPercent()) / 100),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (((Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                                orderRequestDetailsNew.get(0).getDiscount()) *
                                Double.parseDouble(orderRequestDetailsNew.get(0).getVatPercent()) / 100)) + (Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                                orderRequestDetailsNew.get(0).getDiscount()))};

                disc = disc + orderRequestDetailsNew.get(0).getDiscount();
                linetot = linetot + parseDouble(orderRequestDetailsNew.get(0).getLineTotal());
                vat = vat + ((Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                        orderRequestDetailsNew.get(0).getDiscount()) *
                        Double.parseDouble(orderRequestDetailsNew.get(0).getVatPercent()) / 100);
                tot = tot + (((Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                        orderRequestDetailsNew.get(0).getDiscount()) *
                        Double.parseDouble(orderRequestDetailsNew.get(0).getVatPercent()) / 100)) + (Double.parseDouble(orderRequestDetailsNew.get(0).getLineTotal()) -
                        orderRequestDetailsNew.get(0).getDiscount());

                PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                        createTableChildFirstRow(childTitle, orderRequestDetailsNew.size(), textAlignmentFlagR, 12, 1));


                for (int i = 1; i < orderRequestDetailsNew.size(); i++) {

                    disc = disc + orderRequestDetailsNew.get(i).getDiscount();
                    linetot = linetot + parseDouble(orderRequestDetailsNew.get(i).getLineTotal());
                    vat = vat + ((Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                            orderRequestDetailsNew.get(i).getDiscount()) *
                            Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100);
                    tot = tot + (((Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                            orderRequestDetailsNew.get(i).getDiscount()) *
                            Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100)) + (Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                            orderRequestDetailsNew.get(i).getDiscount());
                    String[] title = {String.valueOf(i + 1), RouteItemsTableAdapter.getSingleItemCode(orderRequestDetailsNew.get(i).getCld_itm_id()),
                            RouteItemsTableAdapter.getSingleItemName(orderRequestDetailsNew.get(i).getCld_itm_id()), orderRequestDetailsNew.get(i).getUpc(),
                            orderRequestDetailsNew.get(i).getCaseQty() + "/" + orderRequestDetailsNew.get(i).getPieceQty(),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(i).getCasePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(i).getPiecePrice())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(orderRequestDetailsNew.get(i).getLineTotal())),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", orderRequestDetailsNew.get(i).getDiscount()),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                                    orderRequestDetailsNew.get(i).getDiscount()) *
                                    Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100),
                            format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (((Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                                    orderRequestDetailsNew.get(i).getDiscount()) *
                                    Double.parseDouble(orderRequestDetailsNew.get(i).getVatPercent()) / 100)) + (Double.parseDouble(orderRequestDetailsNew.get(i).getLineTotal()) -
                                    orderRequestDetailsNew.get(i).getDiscount()))};

                    tableView.addRow(createTableChild(title, orderRequestDetailsNew.size(), i, textAlignmentFlagR, 12, 1));
                }

                String[] titleFooter = {"", "", "", "", "", "", "Total", format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetot), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", disc), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat), format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", tot)};
                tableView.addRow(createTableFooterRow(titleFooter, textAlignmentFlagR, 12, 1));
                tableView.setColumnWidth(widthPercent);
                pdfBody.addView(tableView);
            }

            // int[] widthPercentFooter = {70, 6, 8, 8, 8};

            // pdfBody.addView(createTableFooterRow(titleFooter,widthPercent,textAlignmentFlagR));
        }
        else if (pageFlag.equals(LOADIN)) {

            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Load In"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagR = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER};
            int[] widthPercent = {5, 10, 30, 11, 11, 11, 11, 11};
            String[] headerTitle = {"S#", "Item Code", "Item Name", "Open Qty", "Fresh Qty", "Fin Qty", "Adj Qty", "Li Qty"};
            String[] childTitle = {"1",loadDetailsDataModel.get(0).getPrd_Code(),loadDetailsDataModel.get(0).getPrd_Name(),
                    ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_H_UOM()) + " : " +  loadDetailsDataModel.get(0).getLod_EndStock_H_Qty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLod_EndStock_L_Qty(),
                    ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFresh_HigherQty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_L_UOM()) + " : " +loadDetailsDataModel.get(0).getFresh_LowerQty(),
                    ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getFinal_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFinal_L_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_L_Qty(),
                    ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getAdj_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjHigherQty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getAdj_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjLowerQty(),
                    ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getLI_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getLI_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_L_Qty()};

            PDFTableView tableView = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagH, 12, 1),
                    createTableChildFirstRow(childTitle, loadDetailsDataModel.size(), textAlignmentFlagR, 12, 1));

            for (int i = 1; i < loadDetailsDataModel.size(); i++) {
                String[] title = {String.valueOf(i + 1),loadDetailsDataModel.get(i).getPrd_Code(),loadDetailsDataModel.get(i).getPrd_Name(),
                        ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(i).getEndStock_H_UOM()) + " : " +  loadDetailsDataModel.get(i).getLod_EndStock_H_Qty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(i).getEndStock_L_UOM()) + " : " + loadDetailsDataModel.get(i).getLod_EndStock_L_Qty(),
                        ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(i).getFresh_H_UOM()) + " : " + loadDetailsDataModel.get(i).getFresh_HigherQty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(i).getFresh_L_UOM()) + " : " +loadDetailsDataModel.get(i).getFresh_LowerQty(),
                        ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(i).getFinal_H_UOM()) + " : " + loadDetailsDataModel.get(i).getFinal_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(i).getFinal_L_UOM()) + " : " + loadDetailsDataModel.get(i).getFinal_L_Qty(),
                        ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(i).getAdj_H_UOM()) + " : " + loadDetailsDataModel.get(i).getLid_AdjHigherQty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(i).getAdj_L_UOM()) + " : " + loadDetailsDataModel.get(i).getLid_AdjLowerQty(),
                        ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(i).getLI_H_UOM()) + " : " + loadDetailsDataModel.get(i).getLI_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(i).getLI_L_UOM()) + " : " + loadDetailsDataModel.get(i).getLI_L_Qty()};


                tableView.addRow(createTableChild(title, loadDetailsDataModel.size(), i, textAlignmentFlagR, 12, 1));
            }
            tableView.setColumnWidth(widthPercent);
            pdfBody.addView(tableView);

        }
        else if (pageFlag.equals(DELNOTE_LMD)) {

            pdfBody.addView(createSeparator(Color.WHITE, 15));
            pdfBody.addView(createTableTitle("Sales"));
            pdfBody.addView(createSeparator(Color.WHITE, 8));
            String[] textAlignmentFlagSaleH = {LEFT, LEFT, LEFT, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER, CENTER};
            String[] textAlignmentFlagSaleR = {LEFT, LEFT, LEFT, CENTER, CENTER, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT, RIGHT};
            int[] widthPercentSale = {5, 10, 25, 8, 9, 8, 8, 6, 8, 8, 8};
            String[] headerTitle = {"S#", "Item Code", "Item Name","Cs/Pc Qty", "Cs Price", "Pc Price", "Disc.", "Sub Total", "VAT", "Total"};

            String[] childTitle = {"1",
                    (deliveredItemList.get(0).getItemCode()),
                    (deliveredItemList.get(0).getItm_name()),
                    deliveredItemList.get(0).getFinal_qty() + "/" + deliveredItemList.get(0).getFinal_qty_Piece(),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(deliveredItemList.get(0).getCaseprice())),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(deliveredItemList.get(0).getPieceprice())),
                    "0.00",
                    deliveredItemList.get(0).getLineTotal(),
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(deliveredItemList.get(0).getVatPercent())),
                    format("%0"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(deliveredItemList.get(0).getLineTotal()) + Float.parseFloat(deliveredItemList.get(0).getVatPercent()))};

            PDFTableView tableViewSale = new PDFTableView(getApplicationContext(), createTableHeader(headerTitle, textAlignmentFlagSaleH, 12, 1),
                    createTableChildFirstRow(childTitle, deliveredItemList.size(), textAlignmentFlagSaleR, 12, 1));

            for (int i = 1; i < deliveredItemList.size(); i++) {
                String[] title = {String.valueOf(i + 1),
                        (deliveredItemList.get(i).getItemCode()),
                        (deliveredItemList.get(i).getItm_name()),
                        deliveredItemList.get(i).getFinal_qty() + "/" + deliveredItemList.get(i).getFinal_qty_Piece(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(deliveredItemList.get(i).getCaseprice())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(deliveredItemList.get(i).getPieceprice())),
                        "0.00",
                        deliveredItemList.get(i).getLineTotal(),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(deliveredItemList.get(i).getVatPercent())),
                        format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Float.parseFloat(deliveredItemList.get(i).getLineTotal()) + Float.parseFloat(deliveredItemList.get(i).getVatPercent()))};


                tableViewSale.addRow(createTableChild(title, deliveredItemList.size(), i, textAlignmentFlagSaleR, 12, 1));
            }

            String[] titleFooter = {"", "", "", "", "", "", "",
                    "",
                    "Total",
                    format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(deliveredList.get(0).getTotal_amount()))};
            tableViewSale.addRow(createTableFooterRow(titleFooter, textAlignmentFlagSaleR, 12, 1));


            tableViewSale.setColumnWidth(widthPercentSale);
            pdfBody.addView(tableViewSale);


            return pdfBody;
        }


        return pdfBody;
    }

    @Override
    protected PDFFooterView getFooterView(int forPage) {
        PDFFooterView footerView = new PDFFooterView(getApplicationContext());
        footerView.addView(createSeparator(Color.WHITE, 20));
        PDFTextView ptvFooterText = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.SMALL).setText("This is system generated document hence requires no signature");
        ptvFooterText.getView().setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        ptvFooterText.setLayout(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT, 0));
        ptvFooterText.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, 3);
        ptvFooterText.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibri));
        footerView.addView(ptvFooterText);
        footerView.addView(createSeparator(Color.WHITE, 5));

        PDFHorizontalView pdfHorizontalView = new PDFHorizontalView(getApplicationContext());

        PDFTextView pdfTextViewPage1 = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
        PDFTextView pdfTextViewPage2 = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
        PDFTextView pdfTextViewPage3 = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
        pdfTextViewPage1.setText("E & OE");
        pdfTextViewPage2.setText((forPage + 1) + " | Page");
        pdfTextViewPage2.getView().setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

        pdfTextViewPage1.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        pdfTextViewPage1.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibri));
        pdfTextViewPage2.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        pdfTextViewPage2.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibri));
        pdfHorizontalView.addView(pdfTextViewPage1);
        pdfHorizontalView.addView(pdfTextViewPage2);
        pdfHorizontalView.addView(pdfTextViewPage3);
        footerView.addView(pdfHorizontalView);
        return footerView;
    }

    @Override
    protected void onNextClicked(File savedPDFFile) {
        sharePdf(savedPDFFile);
    }

    //pdf Fn
    public void sharePdf(File file) {

        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());
        if (file == null || !file.exists()) {
            Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intentShare = new Intent(Intent.ACTION_SEND);
        intentShare.setType("application/pdf");
        Uri apkURI = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".fileprovider", file);
        intentShare.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        intentShare.putExtra(Intent.EXTRA_STREAM, apkURI);
        startActivity(Intent.createChooser(intentShare, "Share the file..."));

        finish();



    }

    private String generateFileName() {
        String fileName = "";
        if (pageFlag.equals(DELIVERY_NOTE)) {
            fileName = "DeliveryNote";
        } else if (pageFlag.equals(ORDER_REQUEST)) {
            fileName = "OrderRequest";
        } else if (pageFlag.equals(GOOD_RETURN)) {
            fileName = "GoodReturn";
        } else if (pageFlag.equals(BAD_RETURN)) {
            fileName = "BadReturn";
        } else if (pageFlag.equals(AR)) {
            fileName = "AccountsReceivable";
        } else if (pageFlag.equals(AR_OUTSTANDING)) {
            fileName = "OutStandingInvoices";
        }else if (pageFlag.equals(AP)) {
            fileName = "AdvancePayment";
        }
        else if (pageFlag.equals(INVOICE)) {
            fileName = "Invoice";
        }
        else if (pageFlag.equals(LOADOUTG)) {
            fileName = "LoadOut-GoodStock";
        }
        else if (pageFlag.equals(LOADTRANFERG)) {
            fileName = "LoadTransfer-GoodStock";
        }
        else if (pageFlag.equals(LOADOUTB)) {
            fileName = "LoadOut-BadStock";
        }
        else if (pageFlag.equals(LOADTRANFERB)) {
            fileName = "LoadTransfer-BadStock";
        }
        else if (pageFlag.equals(LOADIN)) {
            fileName = "LoadIn";
        } else if (pageFlag.equals(VANSTOCKG)) {
            fileName = "VanStock-GoodStock";
        } else if (pageFlag.equals(VANSTOCKB)) {
            fileName = "VanStock-BadStock";
        }

        return fileName;
    }

    private PDFLineSeparatorView createSeparator(int color, int height) {
        PDFLineSeparatorView lineSeparatorView = new PDFLineSeparatorView(getApplicationContext()).setBackgroundColor(color);
        lineSeparatorView.setLayout(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, height, 0));
        return lineSeparatorView;
    }

    private PDFTableView.PDFTableRowView createTableHeader(String[] headerTitle, String[] textAlignmentFlag, int height, int maxLine) {
        PDFTableView.PDFTableRowView tableHeaderRow = new PDFTableView.PDFTableRowView(getApplicationContext());
        for (int i = 0; i < headerTitle.length; i++) {
            tableHeaderRow.addToRow(createHeaderColumn(headerTitle[i], i, textAlignmentFlag[i], height, maxLine));
        }
        return tableHeaderRow;
    }

    private PDFTableView.PDFTableRowView createTableChildFirstRow(String[] Title, int totalRows, String[] textAlignmentFlag, int height, int maxLine) {
        PDFTableView.PDFTableRowView tableRow = new PDFTableView.PDFTableRowView(getApplicationContext());
        for (int i = 0; i < Title.length; i++) {
            tableRow.addToRow(createChildFirstRowColumn(Title[i], i, totalRows, textAlignmentFlag[i], height, maxLine));
        }
        return tableRow;
    }

    private PDFTableView.PDFTableRowView createTableChild(String[] Title, int totalRows, int index1, String[] textAlignmentFlag, int height, int maxLine) {
        PDFTableView.PDFTableRowView tableRow = new PDFTableView.PDFTableRowView(getApplicationContext());
        for (int i = 0; i < Title.length; i++) {
            tableRow.addToRow(createChildColumn(Title[i], index1, i, totalRows - 1, textAlignmentFlag[i], height, maxLine));
        }
        return tableRow;
    }

    private PDFTableView.PDFTableRowView createTableFooterRow(String[] Title, String[] textAlignmentFlag, int height, int maxLine) {
        PDFTableView.PDFTableRowView tableRow = new PDFTableView.PDFTableRowView(getApplicationContext());
        for (int i = 0; i < Title.length; i++) {
            tableRow.addToRow(createChildFooterColumn(Title[i], i, textAlignmentFlag[i], height, maxLine));
        }
        return tableRow;
    }

    private PDFTextView createHeaderColumn(String title, int pos, String alignmentFlag, int height, int maxLine) {
        PDFTextView pdfTextView = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P);
        pdfTextView.getView().setHeight(height);
        pdfTextView.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        pdfTextView.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        pdfTextView.getView().setMaxLines(maxLine);
        pdfTextView.getView().setEllipsize(TextUtils.TruncateAt.END);
        if (!TextUtils.isEmpty(title)) {
            pdfTextView.setText(title);
        }

        if (pos == 0) {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_left_top_right_grey));
        } else {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_top_right_grey));
        }

        if (alignmentFlag.equals(LEFT)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_START);
        } else if (alignmentFlag.equals(CENTER)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        } else {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_END);
        }


        pdfTextView.setPadding(5, 0, 5, 0);

        return pdfTextView;
    }

    private PDFTextView createChildColumn(String title, int index1, int index2, int totalRow, String alignmentFlag, int height, int maxLine) {
        PDFTextView pdfTextView = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P);
        pdfTextView.getView().setHeight(height);
        pdfTextView.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        pdfTextView.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibri));
        pdfTextView.getView().setMaxLines(maxLine);
        pdfTextView.getView().setEllipsize(TextUtils.TruncateAt.END);
        if (!TextUtils.isEmpty(title)) {
            pdfTextView.setText(title);
        }

        if (index1 != totalRow && index2 == 0) {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_left_top_right));
        } else if (index1 == totalRow && index2 == 0) {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_left_top_right_bottom));
        } else if (index1 == totalRow && index2 != 0) {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_top_right_bottom));
        } else {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_top_right));
        }

        if (alignmentFlag.equals(LEFT)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_START);
        } else if (alignmentFlag.equals(CENTER)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        } else {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_END);
        }

        pdfTextView.setPadding(5, 0, 5, 0);
        return pdfTextView;
    }

    private PDFTextView createChildFirstRowColumn(String title, int index1, int totalRow, String alignmentFlag, int height, int maxLine) {
        PDFTextView pdfTextView = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P);
        pdfTextView.getView().setHeight(height);
        pdfTextView.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        pdfTextView.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibri));
        pdfTextView.getView().setMaxLines(maxLine);
        pdfTextView.getView().setEllipsize(TextUtils.TruncateAt.END);
        if (!TextUtils.isEmpty(title)) {
            pdfTextView.setText(title);
        }
        if (totalRow == 1) {
            if (index1 == 0) {
                pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_left_right_bottom));
            } else {
                pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_right_bottom));
            }

        } else {
            if (index1 == 0) {
                pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_left_right));
            } else {
                pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_right));
            }
        }
        if (alignmentFlag.equals(LEFT)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_START);
        } else if (alignmentFlag.equals(CENTER)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        } else {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_END);
        }
        pdfTextView.setPadding(5, 0, 5, 0);
        return pdfTextView;
    }

    private PDFTextView createChildFooterColumn(String title, int index1, String alignmentFlag, int height, int maxLine) {
        PDFTextView pdfTextView = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P);
        pdfTextView.getView().setHeight(height);
        pdfTextView.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        pdfTextView.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        pdfTextView.getView().setMaxLines(maxLine);
        pdfTextView.getView().setEllipsize(TextUtils.TruncateAt.END);
        pdfTextView.setText(title);

        if (index1 == 0 && title.equals("")) {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_left_bottom_grey));
        } else if (index1 != 0 && title.equals("")) {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_bottom_grey));
        } else {
            pdfTextView.getView().setBackground(getResources().getDrawable(R.drawable.border_bottom_right_grey));
        }
        if (alignmentFlag.equals(LEFT)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_START);
        } else if (alignmentFlag.equals(CENTER)) {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        } else {
            pdfTextView.getView().setTextAlignment(View.TEXT_ALIGNMENT_TEXT_END);
        }
        pdfTextView.setPadding(5, 0, 5, 0);
        return pdfTextView;
    }

    private PDFHorizontalView createHorizontalViewLayer1(String label, String value) {
        PDFHorizontalView horizontalView = new PDFHorizontalView(getApplicationContext());
        PDFTextView ptvLabel = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setText(label);
        ptvLabel.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 0.5));
        ptvLabel.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        ptvLabel.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        horizontalView.addView(ptvLabel);
        PDFTextView ptvDot = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setText(":");
        ptvDot.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 0.1));
        ptvDot.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        ptvDot.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        horizontalView.addView(ptvDot);
        PDFTextView ptvValue = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P);
        if (!TextUtils.isEmpty(value)) {
            ptvValue.setText(value);
        }
        ptvValue.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 1.4));
        ptvValue.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) textSize);
        ptvValue.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibri));
        horizontalView.addView(ptvValue);
        return horizontalView;
    }

    private PDFHorizontalView createHorizontalViewSignature(String label, byte[] img) {
        PDFHorizontalView horizontalView = new PDFHorizontalView(getApplicationContext());
        PDFTextView ptvLabel = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setText(label);
        ptvLabel.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 0.4));
        ptvLabel.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) 3);
        ptvLabel.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        horizontalView.addView(ptvLabel);

        PDFTextView ptvDot = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setText(":");
        ptvDot.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 0.1));
        ptvDot.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) 3);
        ptvDot.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        horizontalView.addView(ptvDot);


        PDFImageView imageView = new PDFImageView(getApplicationContext());
        LinearLayout.LayoutParams imageLayoutParam = new LinearLayout.LayoutParams(0, 30, (float) 1.4);
        imageView.setImageScale(ImageView.ScaleType.CENTER_INSIDE);
        ByteArrayInputStream imageStream = new ByteArrayInputStream(img);
        Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
        imageView.setImageBitmap(bitmapImage);
        imageLayoutParam.setMargins(0, 0, 0, 0);
        imageView.setLayout(imageLayoutParam);
        horizontalView.addView(imageView);
        return horizontalView;
    }

    private PDFHorizontalView createHorizontalViewLayer2(String label, String value) {
        PDFHorizontalView horizontalView = new PDFHorizontalView(getApplicationContext());
        PDFTextView ptvLabel = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setText(label);
        ptvLabel.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 0.5));
        ptvLabel.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) 3);
        ptvLabel.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        horizontalView.addView(ptvLabel);
        PDFTextView ptvDot = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P).setText(":");
        ptvDot.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 0.1));
        ptvDot.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) 3);
        ptvDot.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));
        horizontalView.addView(ptvDot);
        PDFTextView ptvValue = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.P);
        if (!TextUtils.isEmpty(value)) {
            ptvValue.setText(value);
        }
        ptvValue.setLayout(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, (float) 1.4));
        ptvValue.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, (float) 3);
        ptvValue.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibri));
        horizontalView.addView(ptvValue);
        return horizontalView;
    }

    private PDFTextView createTableTitle(String title) {
        PDFTextView ptvMainLabel = new PDFTextView(getApplicationContext(), PDFTextView.PDF_TEXT_SIZE.H3);
        ptvMainLabel.setText(title);
        ptvMainLabel.getView().setTextSize(TypedValue.COMPLEX_UNIT_SP, 4);
        ptvMainLabel.setTextTypeface(ResourcesCompat.getFont(getApplicationContext(), R.font.calibrib));

        return ptvMainLabel;

    }

    //    private String calculation(String cQty, String pQty, String cPrice, String pPrice, String vat) {
//        float total = ((Float.parseFloat(cQty) * Float.parseFloat(cPrice)) +
//                (Float.parseFloat(pQty) * Float.parseFloat(pPrice)) + Float.parseFloat(vat));
//        return String.valueOf(total);
//    }
//
//    private String calSubtotal() {
//        float Subtotal = 0;
//        for (int i = 0; i < deliveryDetails.size(); i++) {
//            Subtotal = Subtotal +
//                    ((Float.parseFloat(deliveryDetails.get(i).getAdj_qty()) *
//                            Float.parseFloat(deliveryDetails.get(i).getCaseprice())) +
//                            (Float.parseFloat(deliveryDetails.get(i).getAdj_qty_Piece()) *
//                                    Float.parseFloat(deliveryDetails.get(i).getPieceprice())));
//        }
//
//        return String.valueOf(Subtotal);
//    }
//
//    private String calVat() {
//        float vat = 0;
//        for (int i = 0; i < deliveryDetails.size(); i++) {
//            vat = vat + Float.parseFloat(deliveryDetails.get(i).getVatAmount());
//
//        }
//
//        return String.valueOf(vat);
//    }
//
//    private String calTotal() {
//        float total = 0;
//        for (int i = 0; i < deliveryDetails.size(); i++) {
//            total = total +
//                    ((Float.parseFloat(deliveryDetails.get(i).getAdj_qty()) *
//                            Float.parseFloat(deliveryDetails.get(i).getCaseprice())) +
//                            (Float.parseFloat(deliveryDetails.get(i).getAdj_qty_Piece()) *
//                                    Float.parseFloat(deliveryDetails.get(i).getPieceprice())) +
//                            Float.parseFloat(deliveryDetails.get(i).getVatAmount()));
//        }
//
//        return String.valueOf(total);
//    }


    //additionalFn
// extnal fn
    private ArrayList<SalesDetailDataModel> getInvFilterByType(String type) {
        ArrayList<SalesDetailDataModel> filteredData = new ArrayList<>();
        for (int i = 0; i < invDetailDataModels.size(); i++) {
            if (invDetailDataModels.get(i).getTransactionType().equals(type)) {
                filteredData.add(invDetailDataModels.get(i));
            }
        }
        return filteredData;
    }


    private ArrayList<CollectionReqDetailsDataModel> getOrderFilterByType(String type) {
        ArrayList<CollectionReqDetailsDataModel> filteredData = new ArrayList<>();
        for (int i = 0; i < orderRequestDetails.size(); i++) {
            if (orderRequestDetails.get(i).getType().equals(type)) {
                filteredData.add(orderRequestDetails.get(i));
            }
        }
        return filteredData;
    }

    private String totalAllocatedAmount() {
        Double total = 0.00;
        for(int i = 0;i<arCollectionDetailDataModels.size();i++){
            total = total + Double.parseDouble(arCollectionDetailDataModels.get(i).getAllocatedAmt());
        }

        return format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total);
    }

    private String currentBalance() {
        Double total = 0.00;
        for(int i = 0;i<arCollectionDetailDataModels.size();i++){
            total = total + (parseDouble(arCollectionDetailDataModels.get(i).getInvAmt()) - parseDouble(arCollectionDetailDataModels.get(i).getAllocatedAmt()));
        }

        return format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total);
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }



}
