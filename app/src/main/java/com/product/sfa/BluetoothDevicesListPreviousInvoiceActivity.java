package com.product.sfa;

//import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnNewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4PreviousInvoicePrinter;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHTag;
import static com.product.sfa.utils.volley.Constants.InsRoutePrinterTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemPHP;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemRequestKeys;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemTag;
import static com.product.sfa.utils.volley.Constants.returnItemsPHP;
import static com.product.sfa.utils.volley.Constants.returnItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.returnItemsTag;

public class BluetoothDevicesListPreviousInvoiceActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,BluetoothDeviceListListener, Rp4PreviousInvoicePrinter.Rp4PrinterCallBack, PrintMIP480.PrintCallBack,PrintPreviousData.PrintCallBack, PrintMIP480forMIPOnly.PrintCallBack  {
    View albView;
    Spinner Spinner1,spinner2;
    CardView cvSpinner1,cvSpinner2,CvSearch;
    RecyclerView rvItemInvoice;
    private static BluetoothDevicesListPreviousInvoiceActivity activity;
    ImageView ivSearchInvoice,ivBack,ivClear;
    private static final int REQUEST_NEARBY_PERMISSION = 100;
    EditText etSearchInvoice;
    private BluetoothAdapter mBluetoothAdapter;
    TextView tvItem,tvActivityTitle,tvnodata,tv_bluetooth_device,tv_status;
    RelativeLayout rlBack,rlRefresh,rlPrint,rlPair;
    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;
    Context mContext;
    ProgressBar progressBar;
    String PrinterName1="";
    int i=0;
    String Print="";
    //public static final UUID MY_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    String printcustid="";
    String printpkey="";
    LanguageManager languageManager;
    BluetoothSocket btSocket=null;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList= new ArrayList<>();;
    private ArrayList<SpinnerDataModel> subCatList= new ArrayList<>();;
    String deviceAddress="";
    String customer_id, oty_id,isPage, type;
    String[] itemcode={"101","102"};
    String[] itemName={"UECOF Honey leam Fla Her Candy","UECOF Honey leam Fla Her Can"};
    private ArrayList<ReturnItemsDataModel> summaryList = new ArrayList<>() ;
    private BluetoothDevicesListAdapter returnItemFilterAdapter;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        PrinterTableAdapter.init(this);
        PrinterTempTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bluetooth_device_list);
        getIntentValues();
        cast();
        mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        initItemRecyclerView();
        initValuesToView();
        //getItemData();
        listener();
//rlRefresh.setVisibility(View.GONE);


        try {


            if (mBluetoothAdapter == null) {
                Log.e("Bluetooth", "Bluetooth not supported");

                Toast.makeText(this, "Bluetooth not supported on this device", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!mBluetoothAdapter.isEnabled()) {
                Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivityForResult(enableBtIntent, 1);
            }


            getreturnData();
            // Start discovering devices
            //mBluetoothAdapter.startDiscovery();

//            // Register for broadcasts when a device is found
//            IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_FOUND);
//            registerReceiver(receiver, filter);
//
//            // Register for pairing request broadcast
//            filter = new IntentFilter(BluetoothDevice.ACTION_PAIRING_REQUEST);
//            registerReceiver(receiver, filter);
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
            tv_bluetooth_device.setText(getResources().getString(R.string.No_Printer_Available));
            if (printerlist.size() == 1) {
                deviceAddress = printerlist.get(0).getMacID();
                tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                tv_status.setText(R.string.unpaired);
                tv_status.setTextColor(getResources().getColor(R.color.red_4));
                rlPair.setVisibility(View.VISIBLE);
                rlPrint.setVisibility(View.GONE);

                // Get the set of paired (bonded) devices
                Set<BluetoothDevice> pairedDevices = mBluetoothAdapter.getBondedDevices();

                // Iterate through paired devices to check if the target device is in the list
                tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                tv_status.setText(R.string.unpaired);
                tv_status.setTextColor(getResources().getColor(R.color.red_4));
                rlPair.setVisibility(View.VISIBLE);
                rlPrint.setVisibility(View.GONE);
                i=0;
                for (BluetoothDevice device : pairedDevices) {
                    i++;
                    if (device.getName().equals(deviceAddress)) {


                        tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                        tv_status.setText("Paired");
                        tv_status.setTextColor(getResources().getColor(R.color.green_4));
                        rlPair.setVisibility(View.GONE);
                        rlPrint.setVisibility(View.VISIBLE);
                        break;
                    }
                }
            }
            else
            {
                rlPair.setVisibility(View.GONE);
            }
            if(i==0) {
                Toast.makeText(this,"Error: No Bluetooth device found! If Nearby Device permission is not allowed, please enable it.", Toast.LENGTH_SHORT).show();

            }





        }
        catch(Exception ex)
        {
            //Toast.makeText(this, "Bluetooth not supported on this device", Toast.LENGTH_SHORT).show();
            String s="";
        }


    }

    private void getIntentValues() {
        if (getIntent().hasExtra("Print")) {
            Print = getIntent().getStringExtra("Print");
            printcustid = getIntent().getStringExtra("printcustid");
            printpkey = getIntent().getStringExtra("printpkey");
        } else {
            throw new RuntimeException("No PRINT has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState( Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Print = savedInstanceState.getString("Print");
        printcustid = savedInstanceState.getString("printcustid");
        printpkey = savedInstanceState.getString("printpkey");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("Print", Print);
        outState.putString("printcustid", printcustid);
        outState.putString("printpkey", printpkey);

    }



    @Override
    protected void onResume() {
        super.onResume();
        try {


            if (mBluetoothAdapter == null) {
                Log.e("Bluetooth", "Bluetooth not supported");

                Toast.makeText(this, "Bluetooth not supported on this device", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!mBluetoothAdapter.isEnabled()) {
                Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivityForResult(enableBtIntent, 1);
            }

            getreturnData();
            // Start discovering devices
            // mBluetoothAdapter.startDiscovery();

//            // Register for broadcasts when a device is found
//            IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_FOUND);
//            registerReceiver(receiver, filter);
//
//            // Register for pairing request broadcast
//            filter = new IntentFilter(BluetoothDevice.ACTION_PAIRING_REQUEST);
//            registerReceiver(receiver, filter);
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
            tv_bluetooth_device.setText(getResources().getString(R.string.No_Printer_Available));
            if (printerlist.size() == 1) {
                deviceAddress = printerlist.get(0).getMacID();
                tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                tv_status.setText(R.string.unpaired);
                tv_status.setTextColor(getResources().getColor(R.color.red_4));
                rlPair.setVisibility(View.VISIBLE);
                rlPrint.setVisibility(View.GONE);

                // Get the set of paired (bonded) devices
                Set<BluetoothDevice> pairedDevices = mBluetoothAdapter.getBondedDevices();

                // Iterate through paired devices to check if the target device is in the list
                tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                tv_status.setText(R.string.unpaired);
                tv_status.setTextColor(getResources().getColor(R.color.red_4));
                rlPair.setVisibility(View.VISIBLE);
                rlPrint.setVisibility(View.GONE);
                i=0;
                for (BluetoothDevice device1 : pairedDevices) {
                    i++;
                    if (device1.getName().equals(deviceAddress)) {
                        tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                        tv_status.setText("Paired");
                        tv_status.setTextColor(getResources().getColor(R.color.green_4));
                        rlPair.setVisibility(View.GONE);
                        rlPrint.setVisibility(View.VISIBLE);
                        break;
                    }
                }
                if(i==0) {
                    Toast.makeText(this,"Error: No Bluetooth device found! If Nearby Device permission is not allowed, please enable it.", Toast.LENGTH_SHORT).show();

                }
            }
            else
            {
                rlPair.setVisibility(View.GONE);
            }

        }
        catch (Exception ex)
        {
            String s="";
        }

    }

    private void initValuesToView() {
        tvActivityTitle.setText(R.string.bluetooth_configuration);

    }



    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
//        rlRefresh.setOnClickListener(view -> {
//        });
        rlPrint.setOnClickListener(view -> {

            PrinterName1=deviceAddress;
            PrinterTempTableAdapter.deleteReasonData();
            PrinterTempTableAdapter.insertPrinterDetails(deviceAddress);
            if(Print.equals("TestPrint")) {
                if (languageManager.getLang().equals("en")) {
                    showAlertDialog("", getResources().getString(R.string.Test_Print_do),
                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "TestPrint");
                } else {
                    showAlertDialog("", getResources().getString(R.string.Test_Print_do),
                            getResources().getString(R.string.no), getResources().getString(R.string.yes), "TestPrintA");
                }
            }
            else if(Print.equals("InvoiceReportPrevious")) {
                try
                {


                    printerlist.clear();
                    printerlist.addAll(PrinterTempTableAdapter.getPrinterDetails("RP"));
                    if (printerlist.size() == 1) {
                        String dupl_status = "N";// InvoiceHeaderTableAdapter.getDuplicateStatus(printpkey);
                        if (printerlist.get(0).getPrinterModel().equals("6824")) {
                            progressBar.setCancelable(false);
                            progressBar.setTitle("");
                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                            progressBar.show();

                            PrintMIP480 print = new PrintMIP480(BluetoothDevicesListPreviousInvoiceActivity.this, printpkey, printcustid, BluetoothDevicesListPreviousInvoiceActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReportPrevious", printerlist.get(0).getPrinterModel());
                            print.printData();
                            //finish();

                        } else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                            progressBar.setCancelable(false);
                            progressBar.setTitle("");
                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                            progressBar.show();

                            PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(BluetoothDevicesListPreviousInvoiceActivity.this, printpkey, printcustid, BluetoothDevicesListPreviousInvoiceActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReportPrevious", printerlist.get(0).getPrinterModel());
                            print.printData();
                            //finish();
                        } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                            progressBar.setCancelable(false);
                            progressBar.setTitle("");
                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                            progressBar.show();
                            String macAdd = printerlist.get(0).getMacID();
                            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                            Rp4PreviousInvoicePrinter printer = new Rp4PreviousInvoicePrinter(BluetoothDevicesListPreviousInvoiceActivity.this, path, macAdd, "inv", printpkey, printcustid, dupl_status);
                            printer.print();
                        }
                    } else {
                        rlPair.setVisibility(View.GONE);

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                getResources().getString(R.string.ok), "", "Add_printer", null);
                    }
                }

                catch(Exception ex)
                {
                    showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                            getResources().getString(R.string.ok), "", "");
                }
            }
        });
        rlPair.setOnClickListener(view -> {
            try {


                if (!mBluetoothAdapter.isEnabled()) {
                    Toast.makeText(BluetoothDevicesListPreviousInvoiceActivity.this, "Enabling Bluetooth...", Toast.LENGTH_SHORT).show();
                    Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                    startActivityForResult(enableBtIntent, 1);
                } else {
                    pairWithDevice();
                }
                // Register BroadcastReceiver for pairing events
                IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_BOND_STATE_CHANGED);
                registerReceiver(bondStateReceiver, filter);
            }
            catch (Exception ex)
            {
                showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                        getResources().getString(R.string.ok), "", "");
            }
        });

    }

    private void pairWithDevice() {
        try {


//            Set<BluetoothDevice> pairedDevices = mBluetoothAdapter.getBondedDevices();
//
//            if (pairedDevices.size() > 0) {
//                for (BluetoothDevice device : pairedDevices) {
//                    if(device.getName().equals(deviceAddress)) {
//                        Toast.makeText(this, "Already paired: " + device.getName(), Toast.LENGTH_SHORT).show();
//                    }
//                }
//            } else {

            Toast.makeText(this, "Scanning for devices...Please wait..", Toast.LENGTH_SHORT).show();
            mBluetoothAdapter.startDiscovery();

            IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_FOUND);
            registerReceiver(deviceDiscoveryReceiver, filter);



//            }
        }
        catch (Exception ex)
        {
//            showAlertDialog(getResources().getString(R.string.alert), "Nearby Device permission needed",
//                    getResources().getString(R.string.ok), "", "Near_by_device");
            // openAppSettings(this);
            showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                    getResources().getString(R.string.ok), "", "");
        }
    }
    public void openAppSettings(Context context) {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", context.getPackageName(), null);
        intent.setData(uri);
        context.startActivity(intent);
    }

    private final BroadcastReceiver deviceDiscoveryReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {


                String action = intent.getAction();
                if (BluetoothDevice.ACTION_FOUND.equals(action)) {
                    BluetoothDevice device = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);
                    if (device != null) {
                        if(device.getName().equals(deviceAddress))
                        {
                            Toast.makeText(BluetoothDevicesListPreviousInvoiceActivity.this, "Found: " + device.getName(), Toast.LENGTH_SHORT).show();
                            device.createBond(); // Initiates pairing

                        }
                    }

                }
            }
            catch (Exception ex)
            {
                showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                        getResources().getString(R.string.ok), "", "");
//            showAlertDialog(getResources().getString(R.string.alert), "Nearby Device permission needed",
//                    getResources().getString(R.string.ok), "", "Near_by_device");
            }
        }
    };

    private final BroadcastReceiver bondStateReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {


                String action = intent.getAction();
                if (BluetoothDevice.ACTION_BOND_STATE_CHANGED.equals(action)) {
                    BluetoothDevice device = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);
                    if (device != null) {
                        switch (device.getBondState()) {
                            case BluetoothDevice.BOND_BONDED:
                                Toast.makeText(BluetoothDevicesListPreviousInvoiceActivity.this, "Paired with: " + device.getName(), Toast.LENGTH_SHORT).show();
                                updateUIAfterPairing(device);
                                break;
                            case BluetoothDevice.BOND_NONE:
                                Toast.makeText(BluetoothDevicesListPreviousInvoiceActivity.this, R.string.unpaired, Toast.LENGTH_SHORT).show();
                                updateUIAfterPairing(device);
                                break;
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                        getResources().getString(R.string.ok), "", "");
//            showAlertDialog(getResources().getString(R.string.alert), "Nearby Device permission needed",
//                    getResources().getString(R.string.ok), "", "Near_by_device");
            }
        }
    };

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {


            unregisterReceiver(deviceDiscoveryReceiver);
            unregisterReceiver(bondStateReceiver);


        }
        catch (Exception ex)
        {

        }
    }


    private void initItemRecyclerView() {
        rvItemInvoice=findViewById(R.id.rv_items_invoice_summary);
        setCustomerLayoutManager();
        returnItemFilterAdapter = new BluetoothDevicesListAdapter( this,summaryList);
        rvItemInvoice.setAdapter(returnItemFilterAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItemInvoice.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }



    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        // rlRefresh = albView.findViewById(R.id.rl_refresh_layout);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);


        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        tv_bluetooth_device= findViewById(R.id.tv_bluetooth_device);
        tv_status= findViewById(R.id.tv_status);
        // tv_status_new= findViewById(R.id.tv_status_new);
//        Spinner1=findViewById(R.id.sp_categories);
//        spinner2=findViewById(R.id.sp_sub_categories);
        cvSpinner1=findViewById(R.id.cv_spinner1);
        cvSpinner2=findViewById(R.id.cv_spinner2);
        CvSearch=findViewById(R.id.cv_search_invoice_summary);
        ivSearchInvoice=findViewById(R.id.iv_search_invoice_summary);
        ivClear=findViewById(R.id.iv_clear_invoice_summary);
        etSearchInvoice=findViewById(R.id.et_search_invoice_summary);
        tvItem=findViewById(R.id.tv_item);
        tvnodata=findViewById(R.id.tv_nodata);
        rlPrint=findViewById(R.id.rl_iv_printer);
        rlPair=findViewById(R.id.rl_iv_pair);
        progressBar=new ProgressBar(this);
        languageManager=new LanguageManager(this);
    }




    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case InsRoutePrinterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }


                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsRoutePrinterJson,
                            Constants.JSON_ARRAY_RESULT);


                    try {
                        if(res[0][1].contains("Success"))
                        {
                            try {


                                if (mBluetoothAdapter == null) {
                                    Log.e("Bluetooth", "Bluetooth not supported");

                                    Toast.makeText(this, "Bluetooth not supported on this device", Toast.LENGTH_SHORT).show();
                                    return;
                                }

                                if (!mBluetoothAdapter.isEnabled()) {
                                    Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                                    startActivityForResult(enableBtIntent, 1);
                                }

                                getreturnData();
                                // Start discovering devices
                                // mBluetoothAdapter.startDiscovery();

//            // Register for broadcasts when a device is found
//            IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_FOUND);
//            registerReceiver(receiver, filter);
//
//            // Register for pairing request broadcast
//            filter = new IntentFilter(BluetoothDevice.ACTION_PAIRING_REQUEST);
//            registerReceiver(receiver, filter);
                                printerlist.clear();
                                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                                tv_bluetooth_device.setText(getResources().getString(R.string.No_Printer_Available));
                                if (printerlist.size() == 1) {
                                    deviceAddress = printerlist.get(0).getMacID();
                                    tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                                    tv_status.setText(R.string.unpaired);
                                    tv_status.setTextColor(getResources().getColor(R.color.red_4));
                                    rlPair.setVisibility(View.VISIBLE);
                                    rlPrint.setVisibility(View.GONE);

                                    // Get the set of paired (bonded) devices
                                    Set<BluetoothDevice> pairedDevices = mBluetoothAdapter.getBondedDevices();

                                    // Iterate through paired devices to check if the target device is in the list
                                    tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                                    tv_status.setText(R.string.unpaired);
                                    tv_status.setTextColor(getResources().getColor(R.color.red_4));
                                    rlPair.setVisibility(View.VISIBLE);
                                    rlPrint.setVisibility(View.GONE);
                                    i=0;
                                    for (BluetoothDevice device1 : pairedDevices) {
                                        i++;
                                        if (device1.getName().equals(deviceAddress)) {
                                            tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                                            tv_status.setText("Paired");
                                            tv_status.setTextColor(getResources().getColor(R.color.green_4));
                                            rlPair.setVisibility(View.GONE);
                                            rlPrint.setVisibility(View.VISIBLE);
                                            break;
                                        }
                                    }
                                    if(i==0) {
                                        Toast.makeText(this,"Error: No Bluetooth device found! If Nearby Device permission is not allowed, please enable it.", Toast.LENGTH_SHORT).show();

                                    }
                                }
                                else
                                {
                                    rlPair.setVisibility(View.GONE);
                                }
                            }
                            catch (Exception ex)
                            {
                                String s="";
                            }
                            showAlertDialog(getResources().getString(R.string.alert), "Printer successfully added",
                                    getResources().getString(R.string.ok), "", "");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    //                   returnItemFilterAdapter.notifyDataSetChanged();
//                    tvServicejobCount.setText(String.valueOf(summaryList.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;

        }
    }






    private void getreturnData() {

        try {


            summaryList.clear();


            String id = "0";
            for (BluetoothDevice device : mBluetoothAdapter.getBondedDevices()) {
                if (isPrinter(device)) {
                    ReturnItemsDataModel model = new ReturnItemsDataModel();
                    model.setItm_Name(device.getName());//(RouteItemsTableAdapter.getSingleItemName(list.get(i).getDld_itm_ID()));
                    summaryList.add(model);
                }

            }
            returnItemFilterAdapter.notifyDataSetChanged();
        }catch (Exception ex)
        {
            String s="1223";
        }
    }

    private boolean isPrinter(BluetoothDevice device) {
        // Check the device name or class to determine if it's a printer
        String deviceName = device.getName();
        int deviceClass = device.getBluetoothClass().getDeviceClass();

        // Common printer device classes
        final int PRINTER_CLASS = 0x260; // Peripheral Imaging class (printer)

        return (deviceName != null && (deviceName.contains("6824") || deviceName.contains("MIP") || deviceName.contains("RP4"))) ||
                (deviceClass == PRINTER_CLASS);
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == InsRoutePrinterTag) {
            progressBar.dismiss();
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok),"", InsRoutePrinterTag);
        }
        if (tag == SalesPromoAssignItemTag) {
            progressBar.dismiss();
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SalesPromoAssignItemTag);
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

    @Override
    public void SelectItem(int pos, String ItemCode, String ItemName) {
        Intent intent = new Intent(this, ReturnNewActivity.class);
        intent.putExtra("ItemCode",ItemCode);
        intent.putExtra("ItemName", ItemName);
        intent.putExtra("customer_id", customer_id);
        setResult(RESULT_OK, intent);
        finish();
    }

    @Override
    public void testPrint() {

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
    public void ChangePrinter(String printername) {
        PrinterName1=printername;
        PrinterTempTableAdapter.deleteReasonData();
        PrinterTempTableAdapter.insertPrinterDetails(printername);
        if(Print.equals("TestPrint")) {
            if (languageManager.getLang().equals("en")) {
                showAlertDialog("", getResources().getString(R.string.Test_Print_do),
                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "TestPrint");
            } else {
                showAlertDialog("", getResources().getString(R.string.Test_Print_do),
                        getResources().getString(R.string.no), getResources().getString(R.string.yes), "TestPrintA");
            }
        }
        else if(Print.equals("InvoiceReportPrevious"))

        {
            printerlist.clear();
            printerlist.addAll(PrinterTempTableAdapter.getPrinterDetails("RP"));
            if (printerlist.size() == 1) {
                String dupl_status = "N";//InvoiceHeaderTableAdapter.getDuplicateStatus(printpkey);
                if (printerlist.get(0).getPrinterModel().equals("6824")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                    progressBar.show();

                    //PrintMIP480 print = new PrintMIP480(BluetoothDevicesListActivity.this, printpkey, printcustid, BluetoothDevicesListActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReportPrevious", printerlist.get(0).getPrinterModel());
                    //print.printData();
                    PrintPreviousData print = new PrintPreviousData(BluetoothDevicesListPreviousInvoiceActivity.this, printpkey, printcustid, BluetoothDevicesListPreviousInvoiceActivity.activity, "Y", printerlist.get(0).getMacID(), "InvoiceReportPrevious");
                    print.printData();
                    //finish();

                } else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                    progressBar.show();

                    PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(BluetoothDevicesListPreviousInvoiceActivity.this, printpkey, printcustid, BluetoothDevicesListPreviousInvoiceActivity.activity, "Y", printerlist.get(0).getMacID(), "InvoiceReportPrevious", printerlist.get(0).getPrinterModel());
                    print.printData();
                    //finish();
                } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                    progressBar.show();
                    String macAdd = printerlist.get(0).getMacID();
                    String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                    Rp4PreviousInvoicePrinter printer = new Rp4PreviousInvoicePrinter(BluetoothDevicesListPreviousInvoiceActivity.this, path, macAdd, "inv", printpkey, printcustid, "Y");
                    printer.print();
                }
            } else {

                rlPair.setVisibility(View.GONE);

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                        getResources().getString(R.string.ok), "", "Add_printer", null);
            }
        }


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("TestPrint")) {
            try
            {


                printerlist.clear();
                printerlist.addAll(PrinterTempTableAdapter.getPrinterDetailsBoth("'RP','DP'"));
                if (printerlist.size() >= 1) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription("Test Printing...");
                    progressBar.show();
                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        PrintMIP480 print = new PrintMIP480(BluetoothDevicesListActivity.this, "", "", BluetoothDevicesListActivity.activity, "duplicate", printerlist.get(0).getMacID(), "TestPrint", printerlist.get(0).getPrinterModel());
//                        print.printData();
                        PrintPreviousData print = new PrintPreviousData(BluetoothDevicesListPreviousInvoiceActivity.this, "", "", BluetoothDevicesListPreviousInvoiceActivity.activity, "Y", printerlist.get(0).getMacID(), "TestPrint");
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                        PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(BluetoothDevicesListPreviousInvoiceActivity.this, "", "", BluetoothDevicesListPreviousInvoiceActivity.activity, "Y", printerlist.get(0).getMacID(), "TestPrint", printerlist.get(0).getPrinterModel());
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(HomeActivity.this, path, macAdd, "van", "", "", "");
//                        printer.print();
                        String macAdd = printerlist.get(0).getMacID();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                        Rp4PreviousInvoicePrinter printer = new Rp4PreviousInvoicePrinter(BluetoothDevicesListPreviousInvoiceActivity.this, path, macAdd, "TestPrint", "", "", "Y");
                        printer.print();
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_DP_Added),
                            getResources().getString(R.string.ok), "", "");
                }
            } catch (Exception ex) {
                showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                        getResources().getString(R.string.ok), "", "");
            }
        }
        if (String.valueOf(tag).equals("Near_by_device")) {
            openAppSettings(this);
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("TestPrintA")) {
            try
            {


                printerlist.clear();
                printerlist.addAll(PrinterTempTableAdapter.getPrinterDetailsBoth("'RP','DP'"));
                if (printerlist.size() >= 1) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription("طباعة تجريبية...");
                    progressBar.show();
                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        PrintMIP480 print = new PrintMIP480(BluetoothDevicesListActivity.this, "", "", BluetoothDevicesListActivity.activity, "duplicate", printerlist.get(0).getMacID(), "TestPrint", printerlist.get(0).getPrinterModel());
//                        print.printData();
                        PrintPreviousData print = new PrintPreviousData(BluetoothDevicesListPreviousInvoiceActivity.this, "", "", BluetoothDevicesListPreviousInvoiceActivity.activity, "Y", printerlist.get(0).getMacID(), "TestPrint");
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                        PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(BluetoothDevicesListPreviousInvoiceActivity.this, "", "", BluetoothDevicesListPreviousInvoiceActivity.activity, "Y", printerlist.get(0).getMacID(), "TestPrint", printerlist.get(0).getPrinterModel());
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(HomeActivity.this, path, macAdd, "van", "", "", "");
//                        printer.print();
                        String macAdd = printerlist.get(0).getMacID();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                        Rp4PreviousInvoicePrinter printer = new Rp4PreviousInvoicePrinter(BluetoothDevicesListPreviousInvoiceActivity.this, path, macAdd, "TestPrint", "", "", "Y");
                        printer.print();
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_DP_Added),
                            getResources().getString(R.string.ok), "", "");
                }
            } catch (Exception ex) {
                showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                        getResources().getString(R.string.ok), "", "");
            }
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

        try {

            if(!PrinterName1.equals(deviceAddress)) {
                PrinterTempTableAdapter.deleteReasonData();
                PrinterTableAdapter.deleteReasonData();
                PrinterTableAdapter.insertPrinterDetails(PrinterName1);
                sendPrinterDetails();
            }
            else
            {
                PrinterTempTableAdapter.deleteReasonData();
            }





        }
        catch (Exception ex)
        {
            String s="5";
        }

    }

    @Override
    public void OnErrorPrinting(String msg, String id, String cusid) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "");
//                Intent intent = new Intent(BluetoothDevicesListActivity.this, BluetoothDevicesListActivity.class);
//                intent.putExtra("Print", "TestPrint");
//                intent.putExtra("printcustid", cusid);
//                intent.putExtra("printpkey", id);
//                startActivity(intent);
            }
        });
    }


    private void sendPrinterDetails() {
        try {


            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                String model="6824";
                if(PrinterName1.contains("MIP"))
                {
                    model="MIP";
                }
                if(PrinterName1.contains("RP4"))
                {
                    model="RP4";
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.InsRoutePrinterPHP)
                        .setTag(InsRoutePrinterTag)
                        .setKeys(Constants.InsRoutePrinterKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),PrinterName1,"RP",model})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.InsRoutePrinterTag);
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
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



    private void updateUIAfterPairing(BluetoothDevice device) {
        runOnUiThread(() -> {
            try {


                if (mBluetoothAdapter == null) {
                    Log.e("Bluetooth", "Bluetooth not supported");

                    Toast.makeText(this, "Bluetooth not supported on this device", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!mBluetoothAdapter.isEnabled()) {
                    Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                    startActivityForResult(enableBtIntent, 1);
                }

                getreturnData();
                // Start discovering devices
                // mBluetoothAdapter.startDiscovery();

//            // Register for broadcasts when a device is found
//            IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_FOUND);
//            registerReceiver(receiver, filter);
//
//            // Register for pairing request broadcast
//            filter = new IntentFilter(BluetoothDevice.ACTION_PAIRING_REQUEST);
//            registerReceiver(receiver, filter);
                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                tv_bluetooth_device.setText(getResources().getString(R.string.No_Printer_Available));
                if (printerlist.size() == 1) {
                    deviceAddress = printerlist.get(0).getMacID();
                    tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                    tv_status.setText(R.string.unpaired);
                    tv_status.setTextColor(getResources().getColor(R.color.red_4));
                    rlPair.setVisibility(View.VISIBLE);
                    rlPrint.setVisibility(View.GONE);

                    // Get the set of paired (bonded) devices
                    Set<BluetoothDevice> pairedDevices = mBluetoothAdapter.getBondedDevices();

                    // Iterate through paired devices to check if the target device is in the list
                    tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                    tv_status.setText("UnPaired");
                    tv_status.setTextColor(getResources().getColor(R.color.red_4));
                    rlPair.setVisibility(View.VISIBLE);
                    rlPrint.setVisibility(View.GONE);
                    i=0;
                    for (BluetoothDevice device1 : pairedDevices) {
                        i++;
                        if (device1.getName().equals(deviceAddress)) {
                            tv_bluetooth_device.setText(printerlist.get(0).getMacID());
                            tv_status.setText("Paired");
                            tv_status.setTextColor(getResources().getColor(R.color.green_4));
                            rlPair.setVisibility(View.GONE);
                            rlPrint.setVisibility(View.VISIBLE);
                            break;
                        }
                    }
                    if(i==0) {
                        Toast.makeText(this,"Error: No Bluetooth device found! If Nearby Device permission is not allowed, please enable it.", Toast.LENGTH_SHORT).show();

                    }
                }
                else
                {
                    rlPair.setVisibility(View.GONE);
                }
            }
            catch (Exception ex)
            {
                String s="";
            }
        });
    }



}