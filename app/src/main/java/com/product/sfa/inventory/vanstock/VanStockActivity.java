package com.product.sfa.inventory.vanstock;

import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.location.Location;
import android.os.Bundle;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.OnSuccessListener;
import com.product.sfa.PageAdapter;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.inventory.EmployeeCodeFragment;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInConfirmFragment;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockDetailFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockDetailFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.revertrequests.RevertRequestApprovalFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.print.Rp4Printer;

import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqHeaderDataPHP;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqHeaderDataTag;
import static com.product.sfa.utils.volley.Constants.GetSelVanstockBatchPhp;
import static com.product.sfa.utils.volley.Constants.GetSelVanstockBatchTag;
import static com.product.sfa.utils.volley.Constants.InsLoadInTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockApprovalRequestTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockApprovalRequestlPhp;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.OpeningStockDetailTag;
import static com.product.sfa.utils.volley.Constants.RevertRequestApprovalTag;
import static com.product.sfa.utils.volley.Constants.SelVanStockNwPHP;
import static com.product.sfa.utils.volley.Constants.SelVanStockNwTag;

public class VanStockActivity extends AppCompact implements VanGoodStockListener, CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, Rp4Printer.Rp4PrinterCallBack, Print.PrintCallBack,VanstockListenerNew,ConvertToOpeningStockListener{

    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    ViewPager viewPager;
    ImageView ivBack, ivMenu;
    TextView tvActivityTitle;
    private LogFile logFile;
    PageAdapter pageAdapter;
    RelativeLayout rlTitle, rlPdf, rlBack;
    CardView cvPdf;
    String loh_Id,status;
    String geoCodeNew="";
    private FusedLocationProviderClient fusedLocationClient;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private ArrayList<LoadInHomeArrayList> customer_list = new ArrayList<>();
    private static VanStockActivity activity;
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    ProgressBar progressBar;
    private static final int REQUEST_CODE =121;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String pKeyGR = "0";
    String pKeyBR = "0";
//    String[] itemName = {"Storke Toffifee 400g Storke Toffifee 400g Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g"};
//    String[] itemNameCode = {"B34567","B39999567","B34567"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        LoadHeaderTableAdapter.init(this);
        LoadDetailsTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        FilterTableAdapter.init(this);
        StockTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        BadStockTableAdapter.init(this);
        BadStockBatchTableAdapter.init(this);
        LoadInBatchTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoadOutBadHeaderTableAdapter.init(this);

        setContentView(R.layout.activity_van_stock);
        getIntentValues();
        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        tabItem1 = (TabItem) findViewById(R.id.tab1);
        tabItem2 = (TabItem) findViewById(R.id.tab2);
        viewPager = (ViewPager) findViewById(R.id.vpager);
        ivBack = findViewById(R.id.iv_back);
        rlBack = findViewById(R.id.rl_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlTitle = findViewById(R.id.rl_title);
        ivMenu = findViewById(R.id.iv_menu);
//        rlPdf = findViewById(R.id.rl_pdf);
//        cvPdf = findViewById(R.id.cv_pdf);

        pageAdapter = new PageAdapter(getSupportFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(pageAdapter);

        tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());

                if (tab.getPosition() == 0 || tab.getPosition() == 1)
                    pageAdapter.notifyDataSetChanged();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }

        });

        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        //listen for scroll or page change
        listeners();
        if (logFile == null)
            logFile = new LogFile(this);
        progressBar = new ProgressBar(this);
        initValuesToViews();

        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();

        if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 ) {

        }else {

            if ("Y".equals(status) && !StartEndDayProcessSharedPref.getIsStockdata().equals("Y")) {
                CovertoOpeningStockFragment creditDialog = new CovertoOpeningStockFragment();
                Bundle bundle = new Bundle();
                bundle.putString("status", status);
                bundle.putString("loh_Id", loh_Id);
                creditDialog.setArguments(bundle);
                creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                return;
            }
        }

        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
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
        if (getIntent().hasExtra("loh_Id")) {
            status = getIntent().getStringExtra("Status");
            loh_Id = getIntent().getStringExtra("loh_Id");

        } else {
            loh_Id="0";
            //   throw new RuntimeException("No customerID has been send via intent");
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
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("VanStockGs");
        FilterTableAdapter.clearAllFiltersForPage("VanStockBs");
        finish();
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }

    private void callForOpeningStockUpdation(String lohId) {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.OpeningStockDetailPHP)
                .setTag(Constants.OpeningStockDetailTag)
                .setListener(this)
                .setKeys(Constants.OpeningStockDetailKeys)
                .setValues(new String[]{lohId, LoginSharedPref.getUsrId()})
                .setSupplementary(null)
                .setLogfile(true)
                .start();

    }

    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
            finish();
        });

//        rlTitle.setOnClickListener(view -> {
//           VanBadStockDetailFragment menuDialog = new VanBadStockDetailFragment();
//            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
//
//        });

//        rlPdf.setOnClickListener(v -> {
//            cvPdf.setVisibility(View.VISIBLE);
//        });
//        cvPdf.setOnClickListener(v -> {
//            if (tabLayout.getSelectedTabPosition() == 0){
//                Intent intent = new Intent("good");
//                intent.putExtra("key", "This is an event");
//                LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
//            }
//            else {
//                Intent intent = new Intent("bad");
//                intent.putExtra("key", "This is an event");
//                LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
//            }
//
//        });
        ivMenu.setOnClickListener(v -> {
//            PopupMenu menuObject = new PopupMenu(this, v);
//
//            if(LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
//                menuObject.inflate(R.menu.pdf_menu);
//                MenuItem getVanStockItem = menuObject.getMenu().findItem(R.id.getvanstock);
//                if (getVanStockItem != null) {
//                    getVanStockItem.setVisible(true);
//                }
//            }else{
//                menuObject.inflate(R.menu.print_menu);
//                // Hide the document_upload menu item
//                MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.document_upload);
//                documentUploadItem.setVisible(false);  // Hide the menu item
//                MenuItem getVanStockItem = menuObject.getMenu().findItem(R.id.getvanstock);
//                if (getVanStockItem != null) {
//                    getVanStockItem.setVisible(true);
//                }
//            }
//            if ("N".equals(status)) {
//                Menu menu = menuObject.getMenu();
//                MenuItem downloadItem = menu.findItem(R.id.Download_Opening);
//                if (downloadItem != null) {
//                    downloadItem.setVisible(false);
//                }
//            }

            PopupMenu menuObject = new PopupMenu(this, v);

            if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
                menuObject.inflate(R.menu.pdf_menu);
            } else {
                menuObject.inflate(R.menu.print_menu);

                // Safe null check to prevent crash
                MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.document_upload);
                if (documentUploadItem != null) {
                    documentUploadItem.setVisible(false);
                }
            }

            pKeyGR = LoadOutHeaderTableAdapter.getStatus();
            pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();

            if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 || StartEndDayProcessSharedPref.getIsStockdata().equals("Y")) {
                Menu menu = menuObject.getMenu();
                MenuItem downloadItem = menu.findItem(R.id.Download_Opening);
                downloadItem.setVisible(false);
            }else {
                if ("N".equals(status) ) {
                    Menu menu = menuObject.getMenu();
                    MenuItem downloadItem = menu.findItem(R.id.Download_Opening);
                    if (downloadItem != null) {
                        downloadItem.setVisible(false);
                    }
                }
            }

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.pdf:
                            if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
                                if (tabLayout.getSelectedTabPosition() == 0) {
                                    Intent intent = new Intent("good");
                                    intent.putExtra("key", "This is an event");
                                    LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
                                } else {
                                    Intent intent = new Intent("bad");
                                    intent.putExtra("key", "This is an event");
                                    LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
                                }
                            } else {
                                printerlist.clear();
                                printerlist.addAll(PrinterTableAdapter.getPrinterDetailsBoth("'RP','DP'"));
                                if (printerlist.size() >= 1) {
                                    progressBar.setCancelable(false);
                                    progressBar.setTitle("");
                                    progressBar.setDescription(getResources().getString(R.string.printing_vanstcok));
                                    progressBar.show();
                                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                        Print print = new Print(VanStockActivity.this, "", "", VanStockActivity.activity, "duplicate", printerlist.get(0).getMacID(), "VanStockReport");
                                        print.printData();
                                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                                        String macAdd = printerlist.get(0).getMacID();
                                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                                        Rp4Printer printer = new Rp4Printer(VanStockActivity.this, path, macAdd, "van", "", "", "");
                                        printer.print();
                                    }
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_DP_Added),
                                            getResources().getString(R.string.ok), "", "", null);
                                }
                                return true;
                            }
                            return true;
                        case R.id.getvanstock:
                            showAlertDialog(getResources().getString(R.string.alert),
                                    getResources().getString(R.string.do_you_want_proceed_withvanstckrequest),
                                    getResources().getString(R.string.yes),
                                    getResources().getString(R.string.no),
                                    "vanstock" ,""
                            );
                            return true;
                        case R.id.Download_Opening:
                            callForOpeningStockUpdation(loh_Id);
                            return true;
                        default:
                            return false;

                    }


                }
            });
            menuObject.show();
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.van_stock));
        ivMenu.setVisibility(View.VISIBLE);
    }


    @Override
    public void Popup(VanGoodStockArrayList model) {
        try{
        VanGoodStockDetailFragment dialog = new VanGoodStockDetailFragment();
        Bundle bundle = new Bundle();
        //bundle.putSerializable("model", model);
        bundle.putString("ItemCode", model.getItemCode());
        bundle.putString("ItemID", model.getItem_id());
        bundle.putString("ItemName", model.getItemName());
        bundle.putString("GrQty", model.getTotalGrQty());
        bundle.putString("OffloadQty", model.getTotalOffloadQty());
        bundle.putString("SlQty", model.getTotalSlQty());
        bundle.putString("VanStockQty", model.getTotalpcs());
        bundle.putString("VanStkHuom", model.getHuomname());
        bundle.putString("VanStkLuom", model.getLuomname());
        bundle.putString("VanStkHuomQty", model.getHuomQty());
        bundle.putString("VanStkLuomQty", model.getLuomQty());
        bundle.putString("LoadinQty", model.getTotalLoadinQty());
        bundle.putString("Tr_In_Qty", model.getTr_in_qty());
        bundle.putString("Tr_Out_Qty", model.getTr_out_qty());
        bundle.putString("InvExcess", model.getInvExcess());
        bundle.putString("InvShort", model.getInvShort());
        bundle.putString("weighingItem", model.getWeighingItem());
        dialog.setArguments(bundle);
        dialog.show(getSupportFragmentManager(), "AddItemDetail");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void PopupBadStk(VanBadStockArrayList model) {
        try{
        VanBadStockDetailFragment dialog = new VanBadStockDetailFragment();
        Bundle bundle = new Bundle();
        //bundle.putSerializable("model", model);
        bundle.putString("ItemCode", model.getItemCode());
        bundle.putString("ItemID", model.getItem_id());
        bundle.putString("ItemName", model.getItemName());

//        bundle.putString("OffloadQty", model.getTotalOffloadQty());
//        bundle.putString("SlQty", model.getTotalSlQty());
        bundle.putString("VanStockQty", model.getTotalpcs());
        bundle.putString("VanStkHuom", model.getHuomname());
        bundle.putString("VanStkLuom", model.getLuomname());
        bundle.putString("VanStkHuomQty", model.getHuomQty());
        bundle.putString("VanStkLuomQty", model.getLuomQty());
        bundle.putString("OffloadQty", model.getTotalAdjQty());
        bundle.putString("weighingItem", model.getWeighingItem());
        //  bundle.putString("weighingItem", model.get());
        dialog.setArguments(bundle);
        dialog.show(getSupportFragmentManager(), "AddItemDetail");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    public void createPdf() {


        createFolderForPrinting();

        StockTableAdapter.init(this);
        ArrayList<StockDataModel> vanStockGoodDataModel = new ArrayList<>();
        vanStockGoodDataModel.addAll(StockTableAdapter.getPDFAllItems());


        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo mypageInfo = new PdfDocument.PageInfo.Builder(162, 77 + 57 + (5 * vanStockGoodDataModel.size()) + 10, 1).create();
        PdfDocument.Page myPage = pdfDocument.startPage(mypageInfo);
        Canvas canvas = myPage.getCanvas();

        //Header
        Paint headerTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headerTitle.setTextSize(2f);
        headerTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("KUWAIT DAIRY COMPANY", 5, 10, headerTitle);
        canvas.drawText("Salebyia block 1 building 68-69,P.O.BOX 3240,Safat 13033 Kuwait", 5, 12.5f, headerTitle);
        canvas.drawText("Tel:(+965)22257212", 5, 15, headerTitle);
        canvas.drawText("Fax:(+965)24676612", 5, 17.5f, headerTitle);

//        Paint bitmapPaint = new Paint(Paint.FILTER_BITMAP_FLAG);
//        Bitmap bmp = BitmapFactory.decodeResource(getResources(), R.drawable.vpn300);
//        Bitmap scaledbmp = Bitmap.createScaledBitmap(bmp, 20, 10, false);
//        canvas.drawBitmap(scaledbmp, 68.5f, 0, bitmapPaint);

        headerTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("شركة الألبان الكويتية", 157, 10, headerTitle);
        canvas.drawText("صليبية منع 1 بناء 68-69 صندوق بريد 3240 الصفاة 13033 الكويت", 157, 12.5f, headerTitle);
        canvas.drawText("هاتف:(+965)22257212", 157, 15, headerTitle);
        canvas.drawText("فاكس:(+965)24676612", 157, 17.5f, headerTitle);

        //Invoice generated details 1
        Paint generatedTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedTitle.setTextAlign(Paint.Align.LEFT);
        generatedTitle.setTextSize(2.5f);
        canvas.drawText("INVOICE #", 5, 25, generatedTitle);
        canvas.drawText(": INV_C000P01_000019", 28, 25, generatedTitle);
        canvas.drawText("INVOICE DATE", 5, 28, generatedTitle);
        canvas.drawText(": 23-01-2023 23:07", 28, 28, generatedTitle);
        canvas.drawText("CUSTOMER #", 5, 31, generatedTitle);
        canvas.drawText(": 110000693", 28, 31, generatedTitle);
        canvas.drawText("CUSTOMER NAME", 5, 34, generatedTitle);
        canvas.drawText(": Grandada Central Market", 28, 34, generatedTitle);
        canvas.drawText("ADDRESS", 5, 37, generatedTitle);
        canvas.drawText(": F39P+832, null, Vandanappally", 28, 37, generatedTitle);
        canvas.drawText("CUS CATG", 5, 40, generatedTitle);
        canvas.drawText(": ", 28, 40, generatedTitle);
        canvas.drawText("SM # & NAME", 5, 43, generatedTitle);
        canvas.drawText(": 9691 - Hossam Ramadan Mahmoud", 28, 43, generatedTitle);
        canvas.drawText("ROUTE # & NAME", 5, 46, generatedTitle);
        canvas.drawText(": C00P01 - C00P ROUTE -01 shaamia", 28, 46, generatedTitle);


        generatedTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("فاتورة", 157, 25, generatedTitle);
        canvas.drawText("INV_C000P01_000019 :", 134, 25, generatedTitle);
        canvas.drawText("تاريخ الفاتورة", 157, 28, generatedTitle);
        canvas.drawText("23-01-2023 23:07 :", 134, 28, generatedTitle);
        canvas.drawText("عميل", 157, 31, generatedTitle);
        canvas.drawText("110000693 :", 134, 31, generatedTitle);
        canvas.drawText("اسم الزبون", 157, 34, generatedTitle);
        canvas.drawText(": سوق جراندادا المركزي", 134, 34, generatedTitle);
        canvas.drawText("تبوك", 157, 37, generatedTitle);
        canvas.drawText("F39P+832, null, Vandanappally :", 134, 37, generatedTitle);
        canvas.drawText("فئة العملاء", 157, 40, generatedTitle);
        canvas.drawText(" :", 134, 40, generatedTitle);
        canvas.drawText("SM  & الاسم", 157, 43, generatedTitle);
        canvas.drawText(": 9691 - حسام رمضان محمود", 134, 43, generatedTitle);
        canvas.drawText("رقم الطريق & الاسم", 157, 46, generatedTitle);
        canvas.drawText("C00P01 - C00P ROUTE -01 shaamia :", 134, 46, generatedTitle);


        //heading 1
        Paint headingTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headingTitle.setTextAlign(Paint.Align.CENTER);
        headingTitle.setTextSize(2.5f);
        canvas.drawText("START TIME : 12:01 END TIME : 12:15", 81, 56, headingTitle);
        canvas.drawText("SALES  مبيعات", 81, 63, headingTitle);

        //Line 1
        Paint columnNameUnderLine = new Paint();
        columnNameUnderLine.setStrokeWidth(0.5f);
        canvas.drawLine(5, 70, 128, 70, columnNameUnderLine);

        //Table column name
        Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        columnNameTitle.setTextSize(2f);
        columnNameTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("رمز الصنف", 5, 73, columnNameTitle);
        canvas.drawText("ITEM CODE", 5, 75, columnNameTitle);
        canvas.drawText("وصف اللغة الإنجليزية", 17, 73, columnNameTitle);
        canvas.drawText("ENG DESC", 17, 75, columnNameTitle);
        columnNameTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("الوصف العربي", 60, 73, columnNameTitle);
        canvas.drawText("ARA DESC", 60, 75, columnNameTitle);
        canvas.drawText("صافي نقل الحمولة", 83, 73, columnNameTitle);
        canvas.drawText("NET LOAD TRANSFER", 83, 75, columnNameTitle);
        canvas.drawText("صافي المبيعات", 97, 73, columnNameTitle);
        canvas.drawText("NET SALES", 97, 75, columnNameTitle);
        columnNameTitle.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("الكمية المجانية", 105, 73, columnNameTitle);
        canvas.drawText("FREE QTY", 105, 75, columnNameTitle);
        canvas.drawText("صافي ريت", 117, 73, columnNameTitle);
        canvas.drawText("NET RET", 117, 75, columnNameTitle);
        canvas.drawText("متوفرة", 128, 73, columnNameTitle);
        canvas.drawText("AVAILABLE", 128, 75, columnNameTitle);


        //Line 2
        columnNameUnderLine.setStrokeWidth(0.5f);
        canvas.drawLine(5, 77, 128, 77, columnNameUnderLine);

        //Table Coloum Value
        Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        columnValueTitle.setTextSize(2f);
        float YAxis = 77f;
        for (int i = 0; i < vanStockGoodDataModel.size(); i++) {
            float y = YAxis + 5;
            columnValueTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getItemCode(), 4), 5, y, columnValueTitle);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getItemName(), 20), 17, y, columnValueTitle);
            columnValueTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getArabicItemName(), 20), 60, y, columnValueTitle);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getEnstk(), 3), 83, y, columnValueTitle);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getCsSaleQty(), 4), 97, y, columnValueTitle);
            columnValueTitle.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getCsBalance(), 4), 105, y, columnValueTitle);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getGrqty(), 5), 117, y, columnValueTitle);
            canvas.drawText(setStringLength(vanStockGoodDataModel.get(i).getPcBalance(), 5), 128, y, columnValueTitle);
            YAxis = YAxis + 5;
        }


        //Line 3
        Paint columnValueUnderLine = new Paint();
        columnValueUnderLine.setStrokeWidth(0.5f);
        canvas.drawLine(5, YAxis + 2, 157, YAxis + 2, columnValueUnderLine);
        YAxis = YAxis + 2;

        //table footer 1
        Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
        columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        columnFooter.setTextSize(2f);
        columnFooter.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("TOTAL", 112, YAxis + 5, columnFooter);
//        canvas.drawText("2.958", 123, YAxis + 5, columnFooter);
//        canvas.drawText("0.000", 130, YAxis + 5, columnFooter);
        canvas.drawText("23", 128, YAxis + 5, columnFooter);

        YAxis = YAxis + 5;

        //footer
        Paint footer = new Paint(Paint.LINEAR_TEXT_FLAG);
        footer.setTextSize(2.5f);
        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("SALES AMOUNT BEFORE DISCOUNT", 5, YAxis + 20, footer);
        canvas.drawText("SPECIAL DISCOUNT AMOUNT", 5, YAxis + 23, footer);
        canvas.drawText(":", 50, YAxis + 20, footer);
        canvas.drawText(":", 50, YAxis + 23, footer);

        canvas.drawText("TODAY SALES", 5, YAxis + 29, footer);
        canvas.drawText("RETURN SALES", 5, YAxis + 32, footer);
        canvas.drawText("CASH PAID", 5, YAxis + 35, footer);
        canvas.drawText("PREVIOUS BALANCE", 5, YAxis + 38, footer);
        canvas.drawText(":", 35, YAxis + 29, footer);
        canvas.drawText(":", 35, YAxis + 32, footer);
        canvas.drawText(":", 35, YAxis + 35, footer);
        canvas.drawText(":", 35, YAxis + 38, footer);
        canvas.drawText("S.SUPERVISOR :", 120, YAxis + 45, footer);

        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("مبلغ المبيعات قبل الخصم", 157, YAxis + 20, footer);
        canvas.drawText("2.950", 120, YAxis + 20, footer);
        canvas.drawText("مبلغ الخصم الخاص", 157, YAxis + 23, footer);
        canvas.drawText("0.000", 120, YAxis + 23, footer);
        canvas.drawText("مبيعات اليوم", 55, YAxis + 29, footer);
        canvas.drawText("2.950", 70, YAxis + 29, footer);
        canvas.drawText("عودة المبيعات", 55, YAxis + 32, footer);
        canvas.drawText("0.000", 70, YAxis + 32, footer);
        canvas.drawText("النقدية المدفوعة", 55, YAxis + 35, footer);
        canvas.drawText("0.000", 70, YAxis + 35, footer);
        canvas.drawText("الرصيد السابق", 55, YAxis + 38, footer);
        canvas.drawText("0.000", 70, YAxis + 38, footer);
        canvas.drawText("مشرف", 157, YAxis + 45, footer);
        footer.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("ORIGINAL", 81, YAxis + 50, footer);

        pdfDocument.finishPage(myPage);
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/", "RP4.pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            Toast.makeText(VanStockActivity.this, "PDF file generated successfully.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {

            e.printStackTrace();
        }
        pdfDocument.close();
    }

    public String setStringLength(String str, int length) {
        return str.length() < length ? str : str.substring(0, length);
    }
    private void createFolderForPrinting(){
        String path =  Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print";
        File root = new File(path);
        if (!root.exists()) {
            root.mkdirs();
        }
    }


    @Override
    public void OnSuccessPrinting(String msg) {
        //Toast.makeText(this,msg,Toast.LENGTH_SHORT).show();

        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
//                        "", "","");

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok), "", "", "");
            }
        });
    }

    @Override
    public void OnErrorPrinting(String msg) {

        //Toast.makeText(this,msg,Toast.LENGTH_SHORT).show();
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "", "");
            }
        });
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (tag.equals("vanstock"))
        {
               getVanstockApproval();
        }

    }

    private void getVanstockApproval() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + InsVanStockApprovalRequestlPhp)
                    .setKeys(Constants.InsVanStockApprovalRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                    .setTag(InsVanStockApprovalRequestTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
//            else {
//                showAlertDialog("", "Alert", "No internet connection",
//                        "Ok", "", "");
//            }
//        }catch (Exception e){}
        progressBar.dismiss();
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == InsVanStockApprovalRequestTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.Approval_Not_Send_Successfully), getString(R.string.ok), "", "","");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockApprovalRequestJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

                            VanstockRequestApprovalFragment vanstockRequestApprovalFragment = new VanstockRequestApprovalFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("response_id", res[0][0]);
//                            bundle.putString("revertType", String.valueOf(supplementary));
//                            revertRequestApprovalFragment.setArguments(bundle);
                            vanstockRequestApprovalFragment.setArguments(bundle); // ❗ Add this line
                            vanstockRequestApprovalFragment.show(getSupportFragmentManager(), "VanstockRequestApprovalFragment");
                            return;


                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    "OK", "", "Approval","");
                        }

                    } else {
                        showAlertDialog("Error", "An error occurred while Sending Data to Backend.", "OK", "", "","");
                    }
                }catch (Exception e) {
                    e.printStackTrace();
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog(Constants.RevertRequestApprovalPHP);
//                        logFile.generateKeyValueLog("response", response);
//                        logFile.generateKeyValueLog("exception", e.toString());
//                    }

                }

            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }
        else if (tag == OpeningStockDetailTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.OpeningStockDetailTag);
                    logFile.generateKeyValueLog("Response", response);

                }

            } else {
                handleResponseLoadInListNw(response);
            }

        }
       else if (tag == GetSelVanstockBatchTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                updateMasterdatanotification(mdnId);
                //   PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            } else {
                //CustomerTableAdapter.deleteCustomerData();
                try {
                    StockTableAdapter.deleteStockItemsData();
                    BadStockTableAdapter.deleteStockItemsData();
                    StockBatchTableAdapter.deleteTempTable();
                    BadStockBatchTableAdapter.deleteTempTable();
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    StockTableAdapter.InsertAllGRBR(String.valueOf(resultArray));
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog("vanstock batch php called : " + SelVanStockNwPHP);
//                        logFile.generateKeyValueLog("response", response);
//                        logFile.generateKeyValueLog("exception", e.toString());
//
//                    }

                }
//                InsertLoadinHeader();
            }
        }
       else if(tag==InsLoadInTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);

            }
            else {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadInJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        if (res[0][1].contains("Success")) {

                            /*
                            if(NeedDownload.equals("Y")){
                                pbDownload.show();
                                pbDownload.setDescription("Downloading details...");
                                downloadCustomer();
                            }

                            else{
                                pbDownload.show();
                                pbDownload.setDescription("Downloading  details...");
                                downloadDeliveryHeader();
                            }

                             */
                         //   if ((status.equals("DD") && (!getStatus().equals("D"))) || status.equals("D")) {

                                LoadHeaderDataModel model = new LoadHeaderDataModel();
//                                model.setLih_TransID(transactionId);
//                                model.setDate(date);
//                                model.setTime(time);
//                                model.setStatus("LD");
//                                model.setLih_ID(lih_ID);

                                model.setLih_TransID(customer_list.get(0).getTransactionId());
                                model.setDate(customer_list.get(0).getDate());
                                model.setTime(customer_list.get(0).getTime());
                                model.setStatus("LD");
                                model.setLih_ID(customer_list.get(0).getLih_ID());

                                    model.setSignature(null);
                                    model.setComment("");

                                int lih_head_ID = LoadHeaderTableAdapter.IsLoadAlreadyAdded(model.getLih_ID());
                                if (lih_head_ID == 0) {
                                    int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
                                    if (pkey > 0) {
                                        //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
                                        ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                                        for (int i = 0; i < item_list.size(); i++) {
                                            LoadDetailsDataModel list = new LoadDetailsDataModel();
                                            list.setLoad_header_id(String.valueOf(pkey));
                                            list.setLoad_id(item_list.get(i).getLid_ID());
                                            list.setItem_id(item_list.get(i).getLid_prd_ID());
                                            list.setSys_hi_qty(item_list.get(i).getFinal_H_Qty());
                                            list.setSys_lo_qty(item_list.get(i).getFinal_L_Qty());
                                            list.setSys_hi_uom(item_list.get(i).getFinal_H_UOM());
                                            list.setSys_lo_uom(item_list.get(i).getFinal_L_UOM());
                                            list.setAdj_hi_qty(item_list.get(i).getLid_AdjHigherQty());
                                            list.setAdj_lo_qty(item_list.get(i).getLid_AdjLowerQty());
                                            list.setAdj_hi_uom(item_list.get(i).getAdj_H_UOM());
                                            list.setAdj_lo_uom(item_list.get(i).getAdj_L_UOM());
                                            list.setLoadin_hi_qty(item_list.get(i).getLI_H_Qty());
                                            list.setLoadin_lo_qty(item_list.get(i).getLI_L_Qty());
                                            list.setLoadin_hi_uom(item_list.get(i).getLI_H_UOM());
                                            list.setLoadin_lo_uom(item_list.get(i).getLI_L_UOM());
//                                            if(item_list.get(i).getWeighingItem().equals("Y")){
//                                                double Hloadinqty = Double.parseDouble(item_list.get(i).getLI_H_Qty());
//                                                double Lloadinqty = Double.parseDouble(item_list.get(i).getLI_L_Qty());
//                                                double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
//                                                double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
//                                                double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
//                                                list.setLoadin_total_qty(String.valueOf(totLoadinQty));
//                                            }else
                                                {
                                                double Hloadinqty = Double.parseDouble(item_list.get(i).getLI_H_Qty());
                                                double Lloadinqty = Double.parseDouble(item_list.get(i).getLI_L_Qty());
                                                int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
                                                int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                                list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                            }

                                            list.setOpen_hi_qty(item_list.get(i).getLod_EndStock_H_Qty());
                                            list.setOpen_lo_qty(item_list.get(i).getLod_EndStock_L_Qty());
                                            list.setOpen_hi_uom(item_list.get(i).getEndStock_H_UOM());
                                            list.setOpen_lo_uom(item_list.get(i).getEndStock_L_UOM());
                                            list.setFresh_hi_qty(item_list.get(i).getFresh_HigherQty());
                                            list.setFresh_lo_qty(item_list.get(i).getFresh_LowerQty());
                                            list.setFresh_hi_uom(item_list.get(i).getFresh_H_UOM());
                                            list.setFresh_lo_uom(item_list.get(i).getFresh_L_UOM());
                                            //int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                            //Loggable.d("upc", "" + upc);
                                            //list.setUpc(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
//                                        int qty = (Integer.parseInt(item_list.get(i).getCsLiQty()) * Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId())))
//                                                + Integer.parseInt(item_list.get(i).getPcLiQty());
//                                        list.setLoadin_total_qty(String.valueOf(qty));
//                                        int openqty = (Integer.parseInt(item_list.get(i).getCsOpnQty()) * Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId())))
//                                                + Integer.parseInt(item_list.get(i).getPcOpnQty());
//                                        list.setOpen_qty(String.valueOf(openqty));
//                                        int freshqty = (Integer.parseInt(item_list.get(i).getCsFreshQty()) * Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId())))
//                                                + Integer.parseInt(item_list.get(i).getPcFreshQty());
//                                        list.setFresh_qty(String.valueOf(freshqty));
                                            Dmodel.add(list);
                                        }

                                        LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);
                                        //ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                        ArrayList<StockDataModel> Smodel = new ArrayList<>();
                                        for (int i = 0; i < item_list.size(); i++) {
                                            StockDataModel list = new StockDataModel();
                                            list.setItem_id(item_list.get(i).getLid_prd_ID());
                                            list.setWeighingItem(item_list.get(i).getWeighingItem());
//                                            if(item_list.get(i).getWeighingItem().equals("Y")){
//                                                double higherupc = 0;
//                                                double lowwerupc = 0;
//
//                                                //uomList.clear();
//                                                higherupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
//                                                lowwerupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
//                                                //list.setCase_qty(item_list.get(i).getCsLiQty());
//                                                //list.setPiece_qty(item_list.get(i).getPcLiQty());
//                                                //int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
//                                                //Loggable.d("upc", "" + upc);
//                                                //list.setUpc(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
//                                                double qty = (Double.parseDouble(item_list.get(i).getLI_H_Qty()) * higherupc)
//                                                        + (Double.parseDouble(item_list.get(i).getLI_L_Qty()) * lowwerupc);
//                                                list.setQuantity(String.valueOf(qty));
//                                            }
//                                            else
                                                {
                                                int higherupc = 0;
                                                int lowwerupc = 0;
                                                //uomList.clear();
                                                higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
                                                lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                //list.setCase_qty(item_list.get(i).getCsLiQty());
                                                //list.setPiece_qty(item_list.get(i).getPcLiQty());
                                                //int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                                //Loggable.d("upc", "" + upc);
                                                //list.setUpc(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                                double qty = (Double.parseDouble(item_list.get(i).getLI_H_Qty()) * higherupc)
                                                        + (Double.parseDouble(item_list.get(i).getLI_L_Qty()) * lowwerupc);
                                                list.setQuantity(String.valueOf(qty));
                                            }

                                            Smodel.add(list);
                                        }
                                        StockTableAdapter.insertAllStockDetails(Smodel);

                                        for (int i = 0; i < item_list.size(); i++) {
                                            if(item_list.get(i).getSpec().equals("Y")) {
                                                ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchData(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id(),"Y");
                                                StockBatchTableAdapter.insertAllBatchData(model1);
                                            }
                                            else if(item_list.get(i).getSpec().equals("S")){
                                                ArrayList<BatchArrayList> model2 = LoadInBatchTableAdapter.getAllSerialData(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id());
                                                StockBatchTableAdapter.insertAllBatchData(model2);

                                            }
////                                                else if(item_li  }st.get(i).getSpec().equals("S")){
//                                                    ArrayList<BatchArrayList> model1 = LoadInSerialTableAdapter.getAllSerialData(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id());
//                                                    StockSerialTableAdapter.insertAllSerialData(model1);
//                                                }
                                            // ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchData(ItemId, dspId);


                                        }
                                        StartEndDayProcessSharedPref.setIsStockdata("Y");

                                        CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                        if (statusnew.isConnected() != null) {
                                            insertVanStockPhp();
                                        }

//                                    if (logFile != null) {
//
//                                    }

                                    } else {
//                                        finish();
                                    }
                                } else {
//                                    finish();
                                }
//                            }
//                            else {
//
//                                finish();
//                            }
//                            finish();
                        } else {

                            if (progressBar != null && progressBar.isShowing()){
                                progressBar.dismiss();
                            }
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Load in data insertion" + Constants.InsLoadInPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            }
        }
       else if (tag==InsVanStockTag)
        {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
            }
            else {
//                if (progressBar != null && progressBar.isShowing()) {
//                    // Check if the activity is still running before dismissing
//                    if (!isFinishing() && !isDestroyed()) {
//                        progressBar.dismiss();
//                    }
//                }
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
//                        if (res[0][1].contains("Success")) {
//
//                            Toast.makeText(this, getResources().getString(R.string.LoadIn_has_been_done_successfully), Toast.LENGTH_SHORT).show();
//                            finish();
//                        }
                        if (res[0][1].contains("Success")) {
                            status = "N";
                            loh_Id = "0";

                            Toast.makeText(this, getResources().getString(R.string.Opening_Stock_done_successfully), Toast.LENGTH_SHORT).show();
//                            finish();
                            pageAdapter = new PageAdapter(getSupportFragmentManager(), tabLayout.getTabCount());
                            viewPager.setAdapter(pageAdapter);

                            tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                                @Override
                                public void onTabSelected(TabLayout.Tab tab) {
                                    viewPager.setCurrentItem(tab.getPosition());

                                    if (tab.getPosition() == 0 || tab.getPosition() == 1)
                                        pageAdapter.notifyDataSetChanged();
                                }

                                @Override
                                public void onTabUnselected(TabLayout.Tab tab) {

                                }

                                @Override
                                public void onTabReselected(TabLayout.Tab tab) {

                                }

                            });
                            if (progressBar != null && progressBar.isShowing()){
                                progressBar.dismiss();
                            }

                        }
                        else {
                            if (progressBar != null && progressBar.isShowing()){
                                progressBar.dismiss();
                            }

                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("vanstock insertion php" + Constants.InsVanStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void getvanstock() {
        getNewvanstock();

    }

    private void handleResponseLoadInList(String response) {
        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OpeningStockDetailItemJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            int i = 0;
            for (String[] re : res) {
                LoadInDetailsArrayList model = new LoadInDetailsArrayList();
                model.setLid_prd_ID(re[0]);
                model.setPrd_Name(re[1]);
                model.setPrd_NameArabic(re[2]);
                model.setPrd_Code(re[3]);
                model.setLid_ID(re[4]);
                model.setEndStock_H_UOM(re[5]);
                model.setLod_EndStock_H_Qty(re[6]);
                model.setEndStock_L_UOM(re[7]);
                model.setLod_EndStock_L_Qty(re[8]);
                model.setFresh_H_UOM(re[9]);
                model.setFresh_HigherQty(re[10]);
                model.setFresh_L_UOM(re[11]);
                model.setFresh_LowerQty(re[12]);
                model.setFinal_H_UOM(re[13]);
                model.setFinal_H_Qty(re[14]);
                model.setFinal_L_UOM(re[15]);
                model.setFinal_L_Qty(re[16]);
                model.setAdj_H_UOM(re[17]);
                model.setAdj_L_UOM(re[18]);
                model.setLid_AdjHigherQty(re[19]);
                model.setLid_AdjLowerQty(re[20]);
                model.setLI_H_UOM(re[21]);
                model.setLI_H_Qty(re[22]);
                model.setLI_L_UOM(re[23]);
                model.setLI_L_Qty(re[24]);
                model.setCatId(re[25]);
                model.setSubCatId(re[26]);
                model.setIndex(String.valueOf(i));
                model.setSpec(re[28]);
                model.setLih_id(loh_Id);
                model.setStatus(status);
                i++;
                item_list.add(model);


            }

            for (String[] re : res) {
                String batchJson = "{\"BatchSerial\":" + re[27] + "}";
//                    if (re[28].equals("Y")) {
                ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelBatchJson,
                        Constants.JSON_ARRAY_BATCH);
                for (int j = 0; j < resNew.length; j++) {
                    BatchArrayList model1 = new BatchArrayList();
                    model1.setDspSerialId(resNew[j][9]);
                    model1.setDspDetailId(resNew[j][1]);
                    model1.setItemId(re[0]);
                    model1.setBatch_Code(resNew[j][2]);
                    model1.setBatch_Date(resNew[j][3]);
                    model1.setBatch_Uom(resNew[j][4]);
                    model1.setSysQty(resNew[j][5]);
                    model1.setAdjQty(resNew[j][6]);
                    model1.setLiQty(resNew[j][7]);
                    model1.setLih_id(loh_Id);
                    model1.setSpec(re[28]);
                    //model1.setLineNumber(re[23]);
                    batchArray.add(model1);

                }
                if (re[28].equals("Y") || re[28].equals("S")) {
                    LoadInBatchTableAdapter.insertAllBatchData(batchArray);
                }
//                        else if (re[28].equals("S")) {
//                            LoadInSerialTableAdapter.insertAllSerialData(batchArray);
//                        }
//                    }

            }
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }

        }
        else{
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OpeningStockDetailTag);
                logFile.generateKeyValueLog("Response", response);

            }
        }
    }

    private void handleResponseLoadInListNw(String response) {
        try{
        String ConfirmFlag = "N";

        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.OpeningStockDetailJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            customer_list.clear();
            for (int i = 0; i < res.length; i++) {
                LoadInHomeArrayList model = new LoadInHomeArrayList();
                model.setTransactionId(res[i][0]);
                model.setTime(res[i][1]);
                model.setDate(res[i][2]);
                if(res[i][3].equals("LD")){
                    int flag = LoadHeaderTableAdapter.IsLoadExists((res[i][4]));
                    if(flag > 0){
                        model.setStatus(res[i][3]);
                        model.setLoadStatusManualUpdateFlag("N");
                    }
                    else {
                        model.setStatus("DD");
                        model.setLoadStatusManualUpdateFlag("Y");
                    }
                }
                else {
                    model.setStatus(res[i][3]);
                    model.setLoadStatusManualUpdateFlag("N");
                }

                model.setLih_ID(loh_Id);
                model.setEmp_ID("0");
                if(res[i][5].equals("Success")) {
                    ConfirmFlag = "Y";
//                if (!res[i][9].equals("[]") ){
                if (!"[]".equals(res[i][9]) && res[i][9] != null) {
                    String batchJsonNw = "{\"details\":" + res[i][9] + "}";
                    if (!res[i][9].equals("[]")) {

                        String[][] resNew1 = CustomVolleyRequest.returnResponse(batchJsonNw, Constants.OpeningStockDetailItemJson,
                                Constants.JSON_DETAIL);
                        for (String[] re : resNew1) {
                            LoadInDetailsArrayList model1 = new LoadInDetailsArrayList();
                            model1.setLid_prd_ID(re[0]);
                            model1.setPrd_Name(re[1]);
                            model1.setPrd_NameArabic(re[2]);
                            model1.setPrd_Code(re[3]);
                            model1.setLid_ID(re[4]);
                            model1.setEndStock_H_UOM(re[5]);
                            model1.setLod_EndStock_H_Qty(re[6]);
                            model1.setEndStock_L_UOM(re[7]);
                            model1.setLod_EndStock_L_Qty(re[8]);
                            model1.setFresh_H_UOM(re[9]);
                            model1.setFresh_HigherQty(re[10]);
                            model1.setFresh_L_UOM(re[11]);
                            model1.setFresh_LowerQty(re[12]);
                            model1.setFinal_H_UOM(re[13]);
                            model1.setFinal_H_Qty(re[14]); //first row
                            model1.setFinal_L_UOM(re[15]);
                            model1.setFinal_L_Qty(re[16]); //first row
                            model1.setAdj_H_UOM(re[17]);
                            model1.setAdj_L_UOM(re[18]);
                            model1.setLid_AdjHigherQty(re[19]); //second row
                            model1.setLid_AdjLowerQty(re[20]); //second row
                            model1.setLI_H_UOM(re[21]);
                            model1.setLI_H_Qty(re[22]); //last row
                            model1.setLI_L_UOM(re[23]);
                            model1.setLI_L_Qty(re[24]); //last row
                            model1.setCatId(re[25]);
                            model1.setSubCatId(re[26]);
                            model1.setSpec(re[28]);
                            model1.setIndex(String.valueOf(i));

                            String batchJson = "{\"BatchSerial\":" + re[27] + "}";
                            ArrayList<BatchArrayList> batchArray = new ArrayList<>();

                            if (!re[27].equals("[]")){
                                String[][] resNew2 = CustomVolleyRequest.returnResponse(batchJson, Constants.SelOpeningStockBatchJson,
                                        Constants.JSON_ARRAY_BATCH);
                                for (String[] re1 : resNew2) {
                                    BatchArrayList model2 = new BatchArrayList();
                                    model2.setDspSerialId(re1[9]);
                                    model2.setDspDetailId(re1[1]);
                                    model2.setItemId(re[0]);
                                    model2.setBatch_Code(re1[2]);
                                    model2.setBatch_Date(re1[3]);
                                    model2.setBatch_Uom(re1[4]);
                                    model2.setSysQty(re1[5]);
                                    model2.setAdjQty(re1[6]);
                                    model2.setLiQty(re1[7]);
                                    model2.setLih_id(loh_Id);
                                    model2.setSpec(re[28]);
                                    //model1.setLineNumber(re[23]);
                                    batchArray.add(model2);
                                }
                            }
                            if (re[28].equals("Y") ||  re[28].equals("Y")) {
                                LoadInBatchTableAdapter.insertAllBatchData(batchArray);

                            }
                            i++;
                            item_list.add(model1);


                        }


                    }
                }

//
                customer_list.add(model);

                }else {
                    ConfirmFlag = "N";
                    if (progressBar != null && progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                    showAlertDialog("",
                            getResources().getString(R.string.Opening_Stock_done_conversion_is_Failed),
                            getResources().getString(R.string.ok), "", "", null);
                }


            }

            if(ConfirmFlag.equals("Y"))
                updateTables();
            else
            if (progressBar != null && progressBar.isShowing()){
                progressBar.dismiss();
            }


        }else{
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OpeningStockDetailTag);
                logFile.generateKeyValueLog("Response", response);

            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void getNewvanstock() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetSelVanstockBatchPhp)
                    .setKeys(Constants.GetSelVanstockBatchKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId()})
                    .setTag(GetSelVanstockBatchTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
//            else {
//                showAlertDialog("", "Alert", "No internet connection",
//                        "Ok", "", "");
//            }
//        }catch (Exception e){}
        progressBar.dismiss();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void updateTables() {
        try{
        String itemNullFlag = "0",itemUomNullFlag = "0";
        boolean hasZeroQtyItem = false;
        for(int i=0;i<item_list.size();i++) {
            if (String.valueOf(RouteItemsTableAdapter.IsItemExistsInDb(item_list.get(i).getLid_prd_ID())).equals("0")) {
                itemNullFlag = "1";

            }
            if((!(item_list.get(i).getLI_H_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_H_UOM(),item_list.get(i).getLid_prd_ID())).equals("0") || ((!(item_list.get(i).getLI_L_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_L_UOM(),item_list.get(i).getLid_prd_ID())).equals("0"))){
                itemUomNullFlag = "1";

            }
            // quantity check
            String hQty = String.valueOf(item_list.get(i).getLI_H_Qty()).trim();
            String lQty = String.valueOf(item_list.get(i).getLI_L_Qty()).trim();

            if ((hQty.equals("0") || hQty.isEmpty()) && (lQty.equals("0") || lQty.isEmpty())) {
                hasZeroQtyItem = true;
                break;
            }
        }
        if (hasZeroQtyItem) {
            showAlertDialog("",
                    getResources().getString(R.string.An_item_with_a_quantity_of_zero_was_found_Please_review_the_red_colored_items_in_the_list_and_coordinate_with_the_backend_team),
                    getResources().getString(R.string.ok), "", "error", null);
        }
        else if(itemNullFlag.equals("1") && itemUomNullFlag.equals("1")){

            showAlertDialog("", getResources().getString(R.string.Item_and_uom_not_exist), getResources().getString(R.string.ok), "", "error", null);
        }
        else if(itemNullFlag.equals("1")) {

            showAlertDialog("", getResources().getString(R.string.Item_not_exist), getResources().getString(R.string.ok), "", "error", null);
        }
        else if(itemUomNullFlag.equals("1")) {

            showAlertDialog("", getResources().getString(R.string.Item_uom_not_exist), getResources().getString(R.string.ok), "", "error", null);
        }
        else {

            for (int i=0;i<customer_list.size();i++){
                if (customer_list.get(i).getStatus().equals("D")) {
                    Bundle bundle = new Bundle();
                    bundle.putString("pageType", Variables.LOAD_IN_DISCREPANCY);
                    bundle.putString("NeedDownload", "");
                    EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                    employeeDialog.setArguments(bundle);
                    //employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(this);
                    if (status.isConnected() != null) {
                        //  status1 = loadInHomeIntentParcelable.getStatus();
//                        if (LoginSharedPref.getEnableLoadinSign().equals("Y") &&
//                                ((customer_list.get(i).getStatus().equals("DD") && (!getStatus().equals("D"))) || customer_list.get(i).getStatus().equals("D"))) {
//                            LoadInConfirmFragment confirmDialog = new LoadInConfirmFragment();
//                            confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
//                        } else
                            {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            getLocation();
                            insertLoadInCall("", null);
                        }
                    } else {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

                    }

                }
            }
        }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "LD";
        for (int i = 0; i < item_list.size(); i++) {
            if ((((Double.parseDouble(item_list.get(i).getLid_AdjHigherQty())) > 0 && !customer_list.get(0).getStatus().equals("D")) ||
                    ((Double.parseDouble(item_list.get(i).getLid_AdjLowerQty())) > 0 && !customer_list.get(0).getStatus().equals("D")))) {
                flag = "D";
            }
        }
        return flag;
    }


    private void getLocation() {

        try {


            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_CODE);
                return;
            }

            fusedLocationClient.getLastLocation()
                    .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                        @Override
                        public void onSuccess(Location location) {
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = location.getLongitude();
                                Log.d("Location", "Latitude: " + latitude + ", Longitude: " + longitude);
                                geoCodeNew = "" + latitude + "," + longitude;
                                // Do something with the location
                            }
                        }
                    });
        }
        catch (Exception ex)
        {

        }
    }


    public void insertLoadInCall(String comment, Bitmap img) {
        try{

        if(logFile != null){
            logFile.generateHeadLineLog(InsLoadInTag);
        }
        String sign = "", commnt = "";
        {
            sign = "";
            commnt = "";
        }




//        new CustomVolleyRequest.Builder()
//                .with(this)
//                .setUrl(URL + Constants.InsLoadInPHP)
//                .setTag(Constants.InsLoadInTag)
//                .setKeys(Constants.InsLoadInRequestKeys)
//                .setValues(new String[]{customer_list.get(0).getLih_ID(), getLoadInItemsJson(), "0", getStatus(), LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),sign,commnt,geoCodeNew,getString(R.string.datakey)})
//                .setListener(this)
//                .setLogfile(true)
//                .setFullResponsePrint(true)
//                .setExcludePrinting("Signature")
//                .start();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsLoadInPHP)
                .setTag(InsLoadInTag)
                .setKeys(Constants.InsLoadInRequestKeys)
                .setValues(new String[]{customer_list.get(0).getLih_ID(), getLoadInItemsJson(), "0", getStatus(), LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),sign,commnt,getItemBatchInfo(),geoCodeNew,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .setExcludePrinting("Signature")
                .start();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data = LoadInBatchTableAdapter.getAllBatchDataForUpload(loh_Id);


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {

                    obj.put("DisDetailId", data.get(i).getDspDetailId());
                    obj.put("Number", data.get(i).getBatch_Code());
                    obj.put("AdjustedQty", data.get(i).getAdjQty());
                    obj.put("LoadInQty", data.get(i).getLiQty());
                    obj.put("prdID", data.get(i).getItemId());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                // }
                //return String.valueOf(jsonArray);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


        return String.valueOf(jsonArray);
    }

    private String getLoadInItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {

                obj.put("Adj_H_UOM", item_list.get(i).getAdj_H_UOM());
                obj.put("Adj_H_Qty", item_list.get(i).getLid_AdjHigherQty());
                obj.put("Adj_L_UOM", item_list.get(i).getAdj_L_UOM());
                obj.put("Adj_L_Qty", item_list.get(i).getLid_AdjLowerQty());
                obj.put("LI_H_UOM", item_list.get(i).getLI_H_UOM());
                obj.put("LI_H_Qty", item_list.get(i).getLI_H_Qty());
                obj.put("LI_L_UOM", item_list.get(i).getLI_L_UOM());
                obj.put("LI_L_Qty", item_list.get(i).getLI_L_Qty());
                obj.put("Final_H_UOM", item_list.get(i).getFinal_H_UOM());
                obj.put("Final_L_UOM", item_list.get(i).getFinal_L_UOM());
                obj.put("Final_H_Qty", item_list.get(i).getFinal_H_Qty());
                obj.put("Final_L_Qty", item_list.get(i).getFinal_L_Qty());
                obj.put("lidID", item_list.get(i).getLid_ID());
                obj.put("prdID", item_list.get(i).getLid_prd_ID());
                obj.put("Opn_HUOM", item_list.get(i).getEndStock_H_UOM());
                obj.put("Opn_HQty", item_list.get(i).getLod_EndStock_H_Qty());
                obj.put("Opn_LUOM", item_list.get(i).getEndStock_L_UOM());
                obj.put("Opn_LQty", item_list.get(i).getLod_EndStock_L_Qty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }


    public void insertVanStockPhp() {
        try{

        //progressBar.setTitle("Please wait");
        //progressBar.setDescription("Sync VanStock...");

        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }

//         try {
//
//         }
//        catch (Exception ex)
//        {
//
//        }

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(Constants.InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private String getVanStockBatchJson() {
        String type;
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        HashSet<String> uniqueBatches = new HashSet<>(); // To store unique batch codes

        for (int i = 0; i < vanStock_list.size(); i++) {
            type = vanStock_list.get(i).getItemType();
            ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllItemsGRBR(type);

            for (int j = 0; j < vanStockList.size(); j++) {
                BatchArrayList batch = vanStockList.get(j);
                String uniqueKey = batch.getBatch_Code() + batch.getBatch_Date() + batch.getItemId() + batch.getLiQty();

                // Only add the batch if it hasn't been added before
                if (!uniqueBatches.contains(uniqueKey)) {
                    uniqueBatches.add(uniqueKey);
                    obj = new JSONObject();
                    try {
                        obj.put("vsb_Code", batch.getBatch_Code());
                        obj.put("vsb_Qty", batch.getLiQty());
                        obj.put("vsb_prd_ID", batch.getItemId());
                        obj.put("vsb_Date", batch.getBatch_Date());
                        obj.put("baseUom", batch.getBatch_Uom());
                        obj.put("vsn_Type", batch.getType());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                }
            }
        }

        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }
    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list = StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void ConvertToOpeningStock(String status, String loh_Id) {
        callForOpeningStockUpdation(loh_Id);

    }
}