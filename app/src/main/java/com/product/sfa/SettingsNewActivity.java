package com.product.sfa;

import androidx.appcompat.app.AlertDialog;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.customer.customeroperation.startexitprocess.StartDayListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.revertrequests.RevertRequestActivity;
import com.product.sfa.routesetting.RouteSettingActivity;
import com.product.sfa.sequence.SequenceActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontActivity;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSink;
import okio.Okio;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsDatabaseImportRequestPHP;
import static com.product.sfa.utils.volley.Constants.InsDatabaseImportRequestTag;

public class SettingsNewActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack,PrintMIP480forMIPOnly.PrintCallBack,CustomVolleyRequest.OnCustomVolleyRequestCallBack, StartDayListener {

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivCopy;
    TextView tvTitle;
    private static SettingsNewActivity activity;
    TextView tv_appLang, tv_currency, tv_decPlace, tv_appVersion, tv_deviceId, tvFont,tvPrinter,tvCusTrans,tvInvTrans,tvSettlement;
    RelativeLayout rlLanguage,rlBack, rlFont,rlPrinter,rlDividerSettlement,rlsettlement,rl_printer_test,rlRevertRequest,rlRevertDivider,rlRevertRequestParent,rlRouteSetting,rlImportDatabase,rlImportDatabaseDivider,rlSequence,rlDividerSeq;
    LanguageManager languageManager;
    ProgressBar progressBar;
    ProgressBar pbDownloadDatabase;
    private LogFile logFile;
    private ArrayList<PrinterDataModel> printer_List = new ArrayList<>();
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings_new);
        PrinterTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        cast();
        initValuesToViews();
        listner();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if(languageManager.getLang().equals("en")) {
            tvFont.setText(Variables.getFont()[FontSharedPref.getItemCodeFont()] + "," + Variables.getFont()[FontSharedPref.getItemNameFont()] + "," + Variables.getFont()[FontSharedPref.getPriceQtyFont()] + "," + Variables.getFont()[FontSharedPref.getItemFooterFont()]);
        }else {
            tvFont.setText(Variables.getFontArabic()[FontSharedPref.getItemCodeFont()] + "," + Variables.getFontArabic()[FontSharedPref.getItemNameFont()] + "," + Variables.getFontArabic()[FontSharedPref.getPriceQtyFont()] + "," + Variables.getFontArabic()[FontSharedPref.getItemFooterFont()]);
        }
    }


    @Override
    public void onBackPressed() {
//        Intent intent = new Intent(SettingsNewActivity.this, HomeActivity.class);
//        startActivity(intent);
        finish();
    }

    private void cast() {
        inventView = findViewById(R.id.appbar);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        ivBack = inventView.findViewById(R.id.iv_back);
        tv_appLang = findViewById(R.id.tv_lang1_settings);
        tv_currency = findViewById(R.id.tv_curr1_settings);
        tv_decPlace = findViewById(R.id.tv_dec1_settings);
        tv_appVersion = findViewById(R.id.tv_ver1_settings);
        tv_deviceId = findViewById(R.id.tv_dev_id1_settings);
        rlLanguage = findViewById(R.id.rl_lang1_settings);
        rlFont = findViewById(R.id.rl_Font_settings);
        ivCopy = findViewById(R.id.iv_copy_settings);
        tvFont = findViewById(R.id.tv_Font_type_settings);

        rlPrinter = findViewById(R.id.rl_printer1_settings);
        tvPrinter = findViewById(R.id.tv_printer1_settings);
        tvCusTrans = findViewById(R.id.tv_CusTr1_settings);
        tvInvTrans = findViewById(R.id.tv_InvTr1_settings);
        rlDividerSettlement = findViewById(R.id.dividerSET_settings);
        rlsettlement = findViewById(R.id.rl_settle_settings);
        rl_printer_test = findViewById(R.id.rl_printer_test);
        tvSettlement = findViewById(R.id.tv_settlement_settings);
        rlRevertRequest = findViewById(R.id.rl_rev_requests_settings);
        rlRevertRequestParent = findViewById(R.id.rl_rev_req_settings);
        rlRevertDivider = findViewById(R.id.dividerrev_req_settings);
        rlRouteSetting = findViewById(R.id.rl_route_settings);
        rlSequence = findViewById(R.id.rl_sequence1_settings);
        rlDividerSeq = findViewById(R.id.divider_seq_settings);
        rlImportDatabase = findViewById(R.id.rl_import_database);
        rlImportDatabaseDivider = findViewById(R.id.divider6_settings);
        progressBar = new ProgressBar(SettingsNewActivity.this);
        languageManager = new LanguageManager(this);
        logFile = new LogFile(this);
        pbDownloadDatabase = new ProgressBar(SettingsNewActivity.this);

    }


    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.settings));
        tv_appLang.setText(getResources().getString(R.string.language));
        tv_currency.setText(StartEndDayProcessSharedPref.getCurrency());
        tv_decPlace.setText(StartEndDayProcessSharedPref.getDecimalcount());
        tv_deviceId.setText(getDeviceUniqueID());
        tv_appVersion.setText(LoginSharedPref.getPlatform()+"_v" + BuildConfig.VERSION_NAME+"\n01/04/2023");

        if (LoginSharedPref.getRouteType().equals("OA") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("SL")) {
            rlSequence.setVisibility(View.VISIBLE);
            rlDividerSeq.setVisibility(View.VISIBLE);
            if (StartEndDayProcessSharedPref.getIsStartDay()) {

                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                    rlSequence.setAlpha(0.3f);
                    rlSequence.setEnabled(false);

                }else {
                    rlSequence.setAlpha(1f);
                    rlSequence.setEnabled(true);
                }

            } else {
                rlSequence.setAlpha(0.3f);
                rlSequence.setEnabled(false);
            }
        }else {
            rlSequence.setVisibility(View.GONE);
            rlDividerSeq.setVisibility(View.GONE);
        }

        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
            rlDividerSettlement.setVisibility(View.GONE);
            rlsettlement.setVisibility(View.GONE);
        }else {
            rlDividerSettlement.setVisibility(View.VISIBLE);
            rlsettlement.setVisibility(View.VISIBLE);
        }

        if (StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
            tvSettlement.setText(getResources().getString(R.string.From_App));
        }else {
            tvSettlement.setText(getResources().getString(R.string.From_Backoffice));
        }

        getPrinterData();
        String printer ="";
        if (printer_List.size()<=0){
            tvPrinter.setText(getResources().getString(R.string.No_Printer_Available));
        }
        else{

            for (int i = 0; i < printer_List.size(); i++) {
                if (printer_List.get(i).getPrinterType().equals("RP")){
                    printer = printer+ getResources().getString(R.string.Route_Printer );
                }else{
                    printer = printer+ getResources().getString(R.string.Depot_Printer );
                }
                if (i!=printer_List.size()-1){
                    printer=printer + ",";
                }
            }
            tvPrinter.setText(printer);
        }

        if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf"))
        {
            tvCusTrans.setText(getResources().getString(R.string.Digital));
        }
        else{
            tvCusTrans.setText(getResources().getString(R.string.Printing));
        }

        if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf"))
        {
            tvInvTrans.setText(getResources().getString(R.string.Digital));
        }
        else{
            tvInvTrans.setText(getResources().getString(R.string.Printing));
        }

        if (LoginSharedPref.getRotEnableRevertrequest().equals("Y")){
            rlRevertDivider.setVisibility(View.VISIBLE);
            rlRevertRequestParent.setVisibility(View.VISIBLE);
            rlRevertRequest.setVisibility(View.VISIBLE);
        }else {
            rlRevertDivider.setVisibility(View.GONE);
            rlRevertRequestParent.setVisibility(View.GONE);
            rlRevertRequest.setVisibility(View.GONE);
        }
        if(LoginSharedPref.getRotImportDatabase().equals("Y")) {
            rlImportDatabase.setVisibility(View.VISIBLE);
            rlImportDatabaseDivider.setVisibility(View.VISIBLE);
        }
        else{
            rlImportDatabase.setVisibility(View.GONE);
            rlImportDatabaseDivider.setVisibility(View.GONE);
        }

    }


    private void getPrinterData() {
        printer_List.clear();
        ArrayList<PrinterDataModel> list = PrinterTableAdapter.GetAllPrinter();
        for (int i = 0; i < list.size(); i++) {
            PrinterDataModel model = new PrinterDataModel();
            model.setPrinterType(list.get(i).getPrinterType());
            printer_List.add(model);

        }

    }


    private void listner() {
        rlBack.setOnClickListener(view -> {
            Intent intent = new Intent(SettingsNewActivity.this, NewHomeActivity.class);
//            Intent intent = new Intent(SettingsNewActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        });
//        tvTitle.setOnClickListener(view -> {
//            Intent intent = new Intent(SettingsNewActivity.this, HomeActivity.class);
//            startActivity(intent);
//            finish();
//        });


        ivBack.setOnClickListener(view -> {
            finish();
        });
        rlLanguage.setOnClickListener(v -> {
            changeLanguagePopup();
        });
        rlFont.setOnClickListener(view -> {
            Intent intent = new Intent(SettingsNewActivity.this, FontActivity.class);
            startActivity(intent);

        });


        rlPrinter.setOnClickListener(view -> {
            if(printer_List.size()>0) {
                Intent intent = new Intent(SettingsNewActivity.this, PrinterActivity.class);
                startActivity(intent);
            }

        });

        rl_printer_test.setOnClickListener(view -> {

            Intent intent = new Intent(SettingsNewActivity.this, BluetoothDevicesListActivity.class);
            intent.putExtra("Print", "TestPrint");
            intent.putExtra("printcustid", "");
            intent.putExtra("printpkey", "");
            startActivity(intent);
//            if (languageManager.getLang().equals("en")) {
//                showAlertDialog("", getResources().getString(R.string.Test_Print_do),
//                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "TestPrint");
//            } else {
//                showAlertDialog("", getResources().getString(R.string.Test_Print_do),
//                        getResources().getString(R.string.no), getResources().getString(R.string.yes), "TestPrintA");
//            }

        });


        ivCopy.setOnClickListener(v -> {

            // Code to Copy the content of Text View to the Clip board.
            ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("simple text", tv_deviceId.getText());
            clipboard.setPrimaryClip(clip);
            Toast.makeText(getApplicationContext(), "Device ID Copied",
                    Toast.LENGTH_LONG).show();
        });
        rlRevertRequest.setOnClickListener(view -> {
            Intent intent = new Intent(SettingsNewActivity.this, RevertRequestActivity.class);
            startActivity(intent);

        });
        rlRouteSetting.setOnClickListener(view -> {
            Intent intent = new Intent(SettingsNewActivity.this, RouteSettingActivity.class);
            startActivity(intent);

        });
        rlSequence.setOnClickListener(view -> {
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
            } else {
                Intent intent = new Intent(SettingsNewActivity.this, SequenceActivity.class);
                startActivity(intent);
            }

        });
        rlImportDatabase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//              7/+  dismiss();
                ImportDatabase();
            }
        });
    }

    private void ImportDatabase() {
        if (languageManager.getLang().equals("en")) {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_import_database), getResources().getString(R.string.yes), getResources().getString(R.string.no), "import");
        } else {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_import_database), getResources().getString(R.string.no), getResources().getString(R.string.yes), "importA");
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

    public String getDeviceUniqueID() {
        String device_unique_id = Settings.Secure.getString(getContentResolver(),
                Settings.Secure.ANDROID_ID);
        return device_unique_id;
    }

    private void changeLanguagePopup() {

        int itemChecked = -1;
        if (languageManager.getLang().equals("en")) {
            itemChecked = 0;
        } else if (languageManager.getLang().equals("ar")) {
            itemChecked = 1;
        }

        final String[] languageArray = {"English", "عربي"};
        AlertDialog.Builder mBuilder = new AlertDialog.Builder(this);
        mBuilder.setTitle(getResources().getString(R.string.Choose_Language));
        mBuilder.setSingleChoiceItems(languageArray, itemChecked, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                if (i == 0) {
                    languageManager.updateResources("en");
                } else if (i == 1) {
                    languageManager.updateResources("ar");
                }

                Intent intent = new Intent(SettingsNewActivity.this, SettingsNewActivity.class);
                finish();
                overridePendingTransition(0, 0);
                startActivity(intent);
                overridePendingTransition(0, 0);
                dialog.dismiss();
                Intent Bintent = new Intent("changeLanguage");
                LocalBroadcastManager.getInstance(SettingsNewActivity.this).sendBroadcast(Bintent);
            }
        });
        mBuilder.show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("TestPrint")) {
            try {

                Intent intent = new Intent(SettingsNewActivity.this, BluetoothDevicesListActivity.class);
                startActivity(intent);

//                printerlist.clear();
//                printerlist.addAll(PrinterTableAdapter.getPrinterDetailsBoth("'RP','DP'"));
//                if (printerlist.size() >= 1) {
//                    progressBar.setCancelable(false);
//                    progressBar.setTitle("");
//                    progressBar.setDescription("Test Printing...");
//                    progressBar.show();
//                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        PrintMIP480 print = new PrintMIP480(SettingsNewActivity.this, "", "", SettingsNewActivity.activity, "duplicate", printerlist.get(0).getMacID(), "TestPrint");
//                        print.printData();
//                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
////                        String macAdd = printerlist.get(0).getMacID();
////                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
////                        Rp4Printer printer = new Rp4Printer(HomeActivity.this, path, macAdd, "van", "", "", "");
////                        printer.print();
//                    }
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_DP_Added),
//                            getResources().getString(R.string.ok), "", "");
//                }
            }
            catch (Exception ex)
            {
                showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                        getResources().getString(R.string.ok), "", "");
            }
        }
        else if (String.valueOf(tag).equals("import")) {
            importDatabaseApproval();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("TestPrintA")) {

        }
        else if (String.valueOf(tag).equals("importA")) {

            importDatabaseApproval();

        }
    }

    @Override
    public void OnSuccessPrinting(String msg) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "");
            }
        });

    }

    @Override
    public void OnErrorPrinting(String msg, String id, String cusid) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
//                        "", "");
                Intent intent = new Intent(SettingsNewActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "TestPrint");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
                startActivity(intent);
            }
        });
    }



    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "");
            }
        });
    }
    private void importDatabaseApproval() {

        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsDatabaseImportRequestPHP)
                        .setTag(InsDatabaseImportRequestTag)
                        .setListener(this)
                        .setKeys(Constants.InsDatabaseImportRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");

        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
               if (tag == Constants.InsDatabaseImportRequestTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog("", getString(R.string.No_data_available), getString(R.string.Ok), "", "");
            } else {

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsDatabaseImportRequestJson,
                        Constants.JSON_ARRAY_RESULT);
                if (res[0][1].contains("Success") ) {
                    DatabaseDownloadApprovalFragment approvalFragment = new DatabaseDownloadApprovalFragment();
                    approvalFragment.setCancelable(true);
                    Bundle bundle = new Bundle();
                    bundle.putString("TransID", res[0][2]);
                    approvalFragment.setArguments(bundle);
                    approvalFragment.show(getSupportFragmentManager(), "approvalFragment");
                } else {
                    showAlertDialog(getString(R.string.alert), getString(R.string.something_went_wrong_please_try_again), getString(R.string.Ok), "", "");
                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(InsDatabaseImportRequestTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsDatabaseImportRequestPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void ExitSuccessful(String date, String time, String udpID) {

    }

    @Override
    public void RejectedStatus() {

    }

    @Override
    public void importDatabase(String dbURL) {

        if (!pbDownloadDatabase.isShowing()) {
            pbDownloadDatabase.setCancelable(false);
            pbDownloadDatabase.setTitle(getResources().getString(R.string.Please_wait));
            pbDownloadDatabase.setDescription(getResources().getString(R.string.downloading_files));
            pbDownloadDatabase.show();

        }
        downloadDatabase(dbURL, "SFAAPPDB.DB");

    }
    private void downloadDatabase(String fileUrl, String fileName) {
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url(fileUrl)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (!response.isSuccessful()) {
                    throw new IOException("Unexpected code " + response);
                }

                // Save temp file
                File file = new File(getApplicationContext().getFilesDir(), fileName);
                try (BufferedSink sink = Okio.buffer(Okio.sink(file))) {
                    sink.writeAll(response.body().source());
                }

                Log.d("Download", "Database downloaded: " + file.getAbsolutePath());

                // Replace existing database
                replaceDatabase(file, "SFAAPPDB.DB"); // <- make sure this matches your local DB name
            }
        });
    }
    private void replaceDatabase(File downloadedFile, String dbName) {
        File dbPath = getDatabasePath(dbName);

        try {
            // 1. Validate downloaded file
            try (RandomAccessFile raf = new RandomAccessFile(downloadedFile, "r")) {
                byte[] header = new byte[16];
                raf.read(header);
                String headerStr = new String(header, StandardCharsets.US_ASCII);
                if (!headerStr.startsWith("SQLite format 3")) {
                    throw new IOException("Downloaded file is not a valid SQLite DB");
                }
            }

            // 2. Close any open connections
            SQLiteDatabase.releaseMemory();

            // 3. Delete old DB if exists
            if (dbPath.exists()) {
                boolean deleted = dbPath.delete();
                Log.d("DBReplace", "Old DB deleted: " + deleted);
            }

            // 4. Move downloaded file to databases directory
            File targetDir = dbPath.getParentFile();
            if (!targetDir.exists()) targetDir.mkdirs();

            File newFile = new File(targetDir, dbName);
            boolean moved = downloadedFile.renameTo(newFile);
            Log.d("DBReplace", "New DB moved: " + moved + " -> " + newFile.getAbsolutePath());

            if (pbDownloadDatabase != null && pbDownloadDatabase.isShowing()) {
                pbDownloadDatabase.dismiss();
            }
            new Handler(Looper.getMainLooper()).post(() -> {
                showAlertDialog(
                        "",
                        getResources().getString(R.string.download_completed_successfully),
                        getResources().getString(R.string.ok),
                        "",
                        ""
                );
            });


        } catch (Exception e) {
            Log.e("DBReplace", "Failed to replace DB: " + e.getMessage(), e);
            if (downloadedFile.exists()) downloadedFile.delete(); // cleanup bad file
        }

    }
}
