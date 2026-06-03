package com.product.sfa;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ArPrintingStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoicePrintingStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.StartDayTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutBadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

import static java.lang.Double.parseDouble;
import static java.lang.String.format;


public class PrintMIP480 {
    Context context;
    PrintCallBack callBack;
    OutputStream outStream;
    OutputStream outStream1;

    private arabic682x arabic;

    String pkey,custid;
    String FGSeperate="N";
    int pageno=1;
    private BluetoothDevice printerDevice;
    int GrCount=0,BrCount=0,SlCount=0;

    Double subtotal=0.0;
    Double subtotalgr=0.0;
    Double subtotalbr=0.0;
    Double subtotalret=0.0;
    Double subtotalfg=0.0;
    Double subtotalfc=0.0;

    Double linetotal=0.0;
    Double linetotalgr=0.0;
    Double linetotalbr=0.0;
    Double linetotalret=0.0;
    Double linetotalfg=0.0;
    Double linetotalfc=0.0;
    Double disc=0.0;
    Double discgr=0.0;
    Double discbr=0.0;
    Double discret=0.0;
    Double discfg=0.0;
    Double discfc=0.0;


    Double vattotal=0.0;
    Double totalaftervat=0.0;

    Double vattotalgr=0.0;
    Double totalaftervatgr=0.0;

    Double vattotalbr=0.0;
    Double totalaftervatbr=0.0;





    int lineheadercount=0;
    // int linetoal=66;    //70
    int linetoal=64;//For Meliha
    int lineNumber=0;
    //int footerlines=18;//23;  //15+8//21;//25;//23//17//23; //18  //20//11 //15  //13  //14           16   14    40
    int footerlines=15;  //for Meliha
    int footerlinesinventory=8;  //0+8;
    int footerlinesloadin=15;   //5+10
    int footerlinesloadout=15;  //5+10
    int footerlinesloadoutbad=15; //5+10
    int footerlinesar=8;   //8+8
    private LogFile logFile;
    CustomerDataModel cusModel;
    DeliveryDetailsDataModel DelDetailsData;
    ManualDownloadCallback listener;
    private RequestQueue rQueue;
    public static final UUID MY_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public Handler updateConversationHandler;
    public boolean TaskProgress = false;

    byte[] PrinterSet = {29, 67, 111, 83, 55, 0, 0, 0, 0, 0, 5, -120, 0, 65, 0, 0, 0, 0, 0, 0, 2, 1, 0, 0, 1, 0, 0, 4, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    byte[] boldOn = {27, 71};
    byte[] boldOff = {27, 72};
    byte[] DoubleHighOn = {0};
    byte[] DoubleHighOff = {0};
    byte[] newLine = {13, 10};
    byte[] formfeed = {12};
    byte[] horizontaltabon = {27, 68,80};
    byte[] horizontaltaboff = {27, 68,0};

    //invoice
    SalesHeaderDataModel invHeaderDataModel;
    ArrayList<SalesDetailDataModel> invDetailDataModels;
    private ArrayList<SalesHeaderDataModel> invoice_list = new ArrayList<>();


    //AR
    ARCollectionHeaderDataModel arCollectionHeaderDataModel;
    ArrayList<ARCollectionDetailDataModel> arCollectionDetailDataModels;
    private ArrayList<ARCollectionHeaderDataModel> ar_list = new ArrayList<>();



    private String deviceAddress = "00:16:A4:A3:32:F4";
    //------------------------------------------
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothDevice mDevice = null;
    String macID="",duplicatestatus="",reportname="",printermodel="";

    //printstatus   duplicate or original
    public PrintMIP480(Context context, String pkey,String custid, Activity activity,String duplicatestatus,String macID,String reportname,String printermodel) {
        this.context = context;
        this.pkey = pkey;
        this.custid = custid;
        this.macID=macID;
        this.duplicatestatus=duplicatestatus;
        this.reportname=reportname;
        this.printermodel=printermodel;
        if (logFile == null)
            logFile = new LogFile(context);
        InvoiceHeaderTableAdapter.init(context);
        InvoiceDetailTableAdapter.init(context);
        ARCollectionHeaderTableAdapter.init(context);
        ARCollectionDetailTableAdapter.init(context);
        ARCollectionTableMasterAdapter.init(context);
        RouteItemsTableAdapter.init(context);
        PrinterTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(context);
        CustomerTableAdapter.init(context);
        CustomerVisitStatusTableAdapter.init(context);
        StockTableAdapter.init(context);
        BadStockTableAdapter.init(context);
        StartDayTableAdapter.init(context);
        LoadDetailsTableAdapter.init(context);
        LoadHeaderTableAdapter.init(context);
        LoadOutDetailsTableAdapter.init(context);
        LoadOutHeaderTableAdapter.init(context);
        LoadOutBadDetailsTableAdapter.init(context);
        LoadOutBadHeaderTableAdapter.init(context);
        InvoicePrintingStatusTableAdapter.init(context);
        ArPrintingStatusTableAdapter.init(context);
        if(custid!="") {
            cusModel = CustomerTableAdapter.getPDFRouteCustomers(custid);
        }
        mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
//        if (mBluetoothAdapter == null) {
//            // Device does not support Bluetooth
//        } else if (!mBluetoothAdapter.isEnabled()) {
//            mBluetoothAdapter.enable();
//
//        }
        updateConversationHandler = new Handler();
    }


    private static final String[] units = {"", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve",
            "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen",
            "Nineteen"};

    private static final String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"};

    public static String convertAmountToWords(String amount1) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        double amount = Double.parseDouble(decimalFormat.format(Double.parseDouble(amount1)));
        BigDecimal decimalValue = new BigDecimal(amount1);
        DecimalFormat df = new DecimalFormat("##.##");
        String[] numParts = df.format(decimalValue).split("\\.");
        int dollars = Integer.parseInt(numParts[0]);
        int cents =0;
        try {
            if (numParts[1].length() < 2) {
                cents = Integer.parseInt(numParts[1] + "0");
            } else {
                cents = Integer.parseInt(numParts[1]);
            }
        }
        catch (Exception ex)
        {

        }


        if (dollars == 0 && cents == 0) {
            return "Zero Dirhams";
        }

        String words = "";
        if (dollars > 0) {
            // words += convert(dollars) + " Dirhams";
            words += convert(dollars) + " ";
        }
        if (cents > 0) {
            words += " and " + convert(cents) + " Fils";
        }

        return words;
    }

    private static String convert(int n) {
        if (n < 20) {
            return units[n];
        }
        if (n < 100) {
            return tens[n / 10] + ((n % 10 != 0) ? " " + units[n % 10] : "");
        }
        if (n < 1000) {
            return units[n / 100] + " Hundred" + ((n % 100 != 0) ? " " + convert(n % 100) : "");
        }
        if (n < 1000000) {
            return convert(n / 1000) + " Thousand" + ((n % 1000 != 0) ? " " + convert(n % 1000) : "");
        }
        if (n < 1000000000) {
            return convert(n / 1000000) + " Million" + ((n % 1000000 != 0) ? " " + convert(n % 1000000) : "");
        }
        return convert(n / 1000000000) + " Billion" + ((n % 1000000000 != 0) ? " " + convert(n % 1000000000) : "");
    }



    public interface PrintCallBack {
        void OnSuccessPrinting(String msg);

        void OnErrorPrinting(String msg,String id,String cusid);
    }

    public void printData() {
        //new Print.ConnectTo().execute(new String[]{deviceAddress, "TestPrint"});
        //macID=PrinterTableAdapter.GetPrinterMacID();
        callBack = (PrintCallBack) context;
        new PrintMIP480.ConnectTo().execute(new String[]{macID, "TestPrint"});
    }
    /*
        private void copyAssetFiles()
        {
            InputStream input = null;
            OutputStream output = null;
            // Copy the asset files we delivered with the application to a location
            // where the LinePrinter can access them.
            try
            {
                AssetManager assetManager = getAssets();
                String[] files = {"honeywell_logo.bmp" };

                for (String filename : files)
                {
                    input = assetManager.open(filename);
                    File outputFile = new File(getExternalFilesDir(null), filename);

                    output = new FileOutputStream(outputFile);

                    byte[] buf = new byte[1024];
                    int len;
                    while ((len = input.read(buf)) > 0)
                    {
                        output.write(buf, 0, len);
                    }
                    input.close();
                    input = null;

                    output.flush();
                    output.close();
                    output = null;
                }
            }
            catch (Exception ex)
            {
                //textMsg.append("Error copying asset files.");
            }
            finally
            {
                try
                {
                    if (input != null)
                    {
                        input.close();
                        input = null;
                    }

                    if (output != null)
                    {
                        output.close();
                        output = null;
                    }
                }
                catch (IOException e){}
            }
        }
    */
    private ArrayList<SalesDetailDataModel> getInvFilterByType(String type) {
        ArrayList<SalesDetailDataModel> filteredData = new ArrayList<>();
        for (int i = 0; i < invDetailDataModels.size(); i++) {
            if (invDetailDataModels.get(i).getTransactionType().equals(type)) {
                filteredData.add(invDetailDataModels.get(i));
            }
        }
        return filteredData;
    }


    public static String fixedLengthString(String string, int length) {
        return String.format("%1$"+length+ "s", string);
    }


    public class ConnectTo extends AsyncTask<String, Void, String> {
        public ConnectTo() {
        }

        /* access modifiers changed from: protected */
        public String doInBackground(String... address) {
            BluetoothSocket btSocket=null;
            try {
                arabic = new arabic682x();

                //BluetoothDevice device = mBluetoothAdapter.getRemoteDevice(address[0]);

                String devicename="";
                devicename=address[0];
                //devicename="MIP480 2101019027";

                DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date1 = df1.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("Assigned Device -"+devicename+"     Time: " + date1);

                try {
                    for (BluetoothDevice device : mBluetoothAdapter.getBondedDevices()) {
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("Device -"+device.getName()+"     Time: " + date);
                        if (device.getName().equals(devicename)) { // Replace "MIP480" with your printer's name
                            logFile.generateHeadLineLog("Connected Device -"+device.getName()+"     Time: " + date);
                            printerDevice = device;
                            break;
                        }
                    }
                }
                catch (Exception ex)
                {

                }

//                try {
////devicename= device.getName();
//                }

                if (printerDevice != null) {
                    btSocket = printerDevice.createRfcommSocketToServiceRecord(Print.MY_UUID);
                }
                else
                {
                    DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                    String date = df.format(Calendar.getInstance().getTime());
                    logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                    logFile.generateValueLog("Error:Device not connected! Near by device permission needed,if it is already allowed,then just unallow and set allow");
                    callBack.OnErrorPrinting("Error:Device not connected!  Near by device permission needed,if it is already allowed,then just unallow and set allow",pkey,custid);

                }

//                catch (Exception ex)
//                {
//                    DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
//                    String date = df.format(Calendar.getInstance().getTime());
//                    logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
//                    logFile.generateValueLog("Error: Near by device permission needed,if it is already allowed,then just unallow and set allow");
//                    callBack.OnErrorPrinting("Error: Near by device permission needed,if it is already allowed,then just unallow and set allow");
//                }



                boolean connected = false;
                int i = 1;
                while (true) {
                    if (i >= 2) {
                        break;
                    }
                    try {
                        if (btSocket != null) {
                            btSocket.close();
                        }
                        if (printerDevice != null) {
                            btSocket = printerDevice.createRfcommSocketToServiceRecord(Print.MY_UUID);
                        }
                        btSocket.connect();
                        updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Connected at attempt : " + Integer.toString(i)));
                        connected = true;
                        break;
                    } catch (IOException e) {
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog(e.getLocalizedMessage()+"    Time: " + date);
                        PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Retrying" + Integer.toString(i)));
                        i++;
                    }
                }
                if (!connected) {
                    PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Unable connect to Socket. Trying InSecure mode.."));
                    try {
                        //BluetoothDevice device2 = PrintMIP480.this.mBluetoothAdapter.getRemoteDevice(address[0]);
                        // btSocket = device2.createInsecureRfcommSocketToServiceRecord(Print.MY_UUID);
                        // devicename = device2.getName();



                        devicename=address[0];
                        //devicename="MIP480 2101019027";
                        for (BluetoothDevice device : mBluetoothAdapter.getBondedDevices()) {
                            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                            String date = df.format(Calendar.getInstance().getTime());
                            logFile.generateHeadLineLog("Device -"+device.getName()+"     Time: " + date);
                            if (device.getName().equals(devicename)) { // Replace "MIP480" with your printer's name
                                logFile.generateHeadLineLog("Connected Device -"+device.getName()+"     Time: " + date);
                                printerDevice = device;
                                break;
                            }
                        }

                        if (printerDevice != null) {
                            btSocket = printerDevice.createRfcommSocketToServiceRecord(Print.MY_UUID);
                        }
                        else
                        {
                            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                            String date = df.format(Calendar.getInstance().getTime());
                            logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                            logFile.generateValueLog("Error:Device not connected! Near by device permission needed,if it is already allowed,then just unallow and set allow");
                            callBack.OnErrorPrinting("Error:Device not connected! Near by device permission needed,if it is already allowed,then just unallow and set allow",pkey,custid);

                        }

                        int i2 = 1;
                        while (true) {
                            if (i2 >= 2) {
                                break;
                            }
                            try {
                                if (btSocket != null) {
                                    btSocket.close();
                                }
                                if (printerDevice != null) {
                                    btSocket = printerDevice.createRfcommSocketToServiceRecord(Print.MY_UUID);
                                }
                                btSocket.connect();
                                PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Connected at attempt : " + Integer.toString(i2)));
                                connected = true;
                                break;
                            } catch (IOException e2) {
                                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                                String date = df.format(Calendar.getInstance().getTime());
                                logFile.generateHeadLineLog(e2.getLocalizedMessage()+"    Time: " + date);
                                PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Retrying" + Integer.toString(i2)));
                                i2++;
                            }
                        }
                    } catch (IOException e3) {
                        boolean unused = PrintMIP480.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:" + address[0] + "\nSocket create failed\nTry again!");
                        callBack.OnErrorPrinting("Error:" + address[0] + "\nSocket create failed\nTry again!",pkey,custid);
                        return "Error:" + address[0] + "\nSocket create failed\nTry again!";
                    } catch (IllegalArgumentException e4) {
                        boolean unused2 = PrintMIP480.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:is not a valid Bluetooth Address");
                        callBack.OnErrorPrinting("Error:is not a valid Bluetooth Address",pkey,custid);
                        return "Error:is not a valid Bluetooth Address";
                    }
                }
                if (!connected) {
                    boolean unused3 = PrintMIP480.this.TaskProgress = false;
                    PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Error:Unable connect to Socket. Try again. \nIf the issue persists, restart the printer or enable Bluetooth."));
                    DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                    String date = df.format(Calendar.getInstance().getTime());
                    logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                    logFile.generateValueLog("Error:Unable connect to Socket. Try again");
                    callBack.OnErrorPrinting("Error:Unable connect to Socket. Try again. \nIf the issue persists, restart the printer or enable Bluetooth.",pkey,custid);
                    return "";
                }
                try {
                    outStream = btSocket.getOutputStream();
                    // outStream1 = btSocket.getOutputStream();

                    PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Stream Connected."));
                    PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread(devicename + "\n" + address[0] + " Connected."));
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e5) {
                    }
                    try {
                        if (address[1] == "SetArabic") {
                            PrintMIP480.this.updateConversationHandler.post(new PrintMIP480.ConnectTo.updateUIThread("Sending data..."));
                            outStream.write(PrintMIP480.this.PrinterSet);
                        } else if (address[1].equals("TestPrint")) {

                            //Print.this.updateConversationHandler.post(new Print.ConnectTo.updateUIThread("Sending Test Print..."));

                            if (reportname.equals("InvoiceReport")) {
                                InvoicePrint();
                            }
                            else if(reportname.equals("ARReport")) {
                                ArPrint();
                            }
                            else if (reportname.equals("TestPrint")) {
                                outStream.write(newLine);
                                outStream.write(newLine);
                                outStream.write("Test Print.............".getBytes());
                            }


                        }
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e6) {
                            boolean unused4 = PrintMIP480.this.TaskProgress = false;
                        }
                        outStream.flush();
                        callBack.OnSuccessPrinting("Success");

                    } catch (IOException e1) {
                        e1.printStackTrace();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if (outStream != null) {
                        try {
                            outStream.close();
                        } catch (IOException e7) {
                            boolean unused5 = PrintMIP480.this.TaskProgress = false;
                        }
                    }
                    if (btSocket != null) {
                        try {
                            btSocket.close();
                        } catch (IOException e8) {
                            //callBack.OnErrorPrinting(e8.getLocalizedMessage());
                        }
                    }
                    boolean unused6 = PrintMIP480.this.TaskProgress = false;
                    return devicename + " Completed.";
                } catch (IOException e9) {
                    try {
                        btSocket.close();
                        boolean unused7 = PrintMIP480.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:" + address[0] + "\n" + devicename + "\nError connecting to Socket\nTry again!");
                        callBack.OnErrorPrinting("Error:" + address[0] + "\n" + devicename + "\nError connecting to Socket\nTry again!",pkey,custid);
                        return "Error:" + address[0] + "\n" + devicename + "\nError connecting to Socket\nTry again!";
                    } catch (IOException e10) {
                        boolean unused8 = PrintMIP480.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:" + address[0] + "\n" + devicename + "\nError closing Socket\nTry again!");
                        callBack.OnErrorPrinting("Error:" + address[0] + "\n" + devicename + "\nError closing Socket\nTry again!",pkey,custid);
                        return "Error:" + address[0] + "\n" + devicename + "\nError closing Socket\nTry again!";
                    }
                }
            }
            catch (IOException e11) {
                boolean unused9 = PrintMIP480.this.TaskProgress = false;
                //Log.d("alert123",e11.getMessage());
                //callBack.OnErrorPrinting("Error:" + address[0] + "\nSocket create failed\nTry again!");
                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                logFile.generateValueLog("Error: Please Enable Bluetooth!..");
                callBack.OnErrorPrinting("Error: Please Enable Bluetooth!..",pkey,custid);
                return "Error:" + address[0] + "\nSocket create failed\nTry again!";
            } catch (IllegalArgumentException e12) {
                boolean unused10 = PrintMIP480.this.TaskProgress = false;
                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                logFile.generateValueLog("Error:is not a valid Address");
                callBack.OnErrorPrinting("Error:is not a valid Address",pkey,custid);
                return "Error:is not a valid Address";
            }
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


        public void printArHeaderold() throws IOException, InterruptedException {
            arCollectionHeaderDataModel = new ARCollectionHeaderDataModel();
            arCollectionHeaderDataModel = ARCollectionHeaderTableAdapter.getPDFSingleArCollectionHeaderData(pkey);
            outStream.write(boldOn);
            outStream.write(new byte[]{27, 87, 1});
            outStream.write(DoubleHighOn);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            //outStream.write("SALES ORDER           ".getBytes());

            String arcollectionar="جمع ع";
            Thread.sleep(200);
            outStream.write(("           AR COLLECTION    ").getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert(arcollectionar,false));
            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            //outStream.write("INVOICE #      : ".getBytes());
            outStream.write("CUSTOMER MAIN #: ".getBytes());
            String groupcode="";
            if(!cusModel.getAlternateGroupCode().equals(""))
            {
                groupcode=cusModel.getGroupCode()+" / "+cusModel.getAlternateGroupCode();
            }
            else
            {
                groupcode=cusModel.getGroupCode();
            }
            outStream.write(getAccurateText(groupcode, 30,0).getBytes());
            outStream.write(getAccurateText(" ", 35,0).getBytes());
            outStream.write(getAccurateText(" ", 32,0).getBytes());

            outStream.write(getAccurateText(groupcode, 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز العميل الرئيسي",false));
            outStream.write(newLine);
            outStream.write("CUST. MAIN NAME: ".getBytes());
            outStream.write(getAccurateText(cusModel.getGroupName(), 30,0).getBytes());
            outStream.write(getAccurateText(" ", 36,0).getBytes());
            String arbitemname=cusModel.getCusNameArabic();
            //String arbitemname="اسم الزبون";

            int  len=arbitemname.length();
            if(len<30) {
                int arbspace=30-len;
                for (int k = 0; k < arbspace; k++) {
                    outStream.write(" ".getBytes());
                }
            }
            else {
                arbitemname=arbitemname.substring(0,30);
            }
            outStream.write(getAccurateText(" ", 22,0).getBytes());
            outStream.write(arabic.Convert(arbitemname,false));
            outStream.write(" : ".getBytes());
            outStream.write("         ".getBytes());
            outStream.write(arabic.Convert("اسم الزبون",false));

            outStream.write(newLine);
            Thread.sleep(200);
            //cusModel.getCus_Address().substring(0, Math.min(cusModel.getCus_Address().length(), 30));
            outStream.write("CUSTOMER BRN # : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,0).getBytes());
            outStream.write(getAccurateText("", 6,0).getBytes());


            outStream.write(getAccurateText("       START TIME : ", 20,0).getBytes());
            outStream.write(getAccurateText(CustomerVisitStatusTableAdapter.getStartTime(arCollectionHeaderDataModel.getTransactionID()), 5,0).getBytes());
            outStream.write(getAccurateText(" END TIME : ", 13,0).getBytes());
            outStream.write(getAccurateText(arCollectionHeaderDataModel.getTime(), 5,0).getBytes());

            outStream.write("        ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("     ".getBytes());
            outStream.write(arabic.Convert("كود فرع العميل",false));
            outStream.write(newLine);
            outStream.write("CUST. BRN NAME : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Name(), 30,0).getBytes());
            outStream.write(getAccurateText(" ", 36,0).getBytes());
            String arbitemname1=cusModel.getCusNameArabic();
            //String arbitemname="اسم الزبون";

            int  len1=arbitemname1.length();
            if(len1<30) {
                int arbspace=30-len1;
                for (int k = 0; k < arbspace; k++) {
                    outStream.write(" ".getBytes());
                }
            }
            else {
                arbitemname1=arbitemname1.substring(0,30);
            }
            outStream.write(getAccurateText(" ", 22,0).getBytes());
            outStream.write(arabic.Convert(arbitemname1,false));
            outStream.write(" : ".getBytes());
            outStream.write("     ".getBytes());
            outStream.write(arabic.Convert("اسم فرع العميل",false));
            outStream.write(newLine);
            outStream.write("ADDRESS        : ".getBytes());
            outStream.write(getAccurateText(String.format(Locale.US,"%s",cusModel.getCus_Address()), 30,0).getBytes());
            outStream.write(getAccurateText(" ", 35,0).getBytes());
            String arbitemname2=cusModel.getCusAddressArabic();
            //String arbitemname="اسم الزبون";

            int  len2=arbitemname2.length();
            Log.d("addressarabiclength",String.valueOf(len2));
            if(len2<30) {
                int arbspace=30-len2;
                for (int k = 0; k < arbspace; k++) {
                    outStream.write(" ".getBytes());
                }
                Log.d("address123","0");
            }
            else {
                arbitemname2=arbitemname2.substring(0,30);
                Log.d("addressarabic",arbitemname2);
            }
            outStream.write(getAccurateText(" ", 22,0).getBytes());
            outStream.write(arabic.Convert(arbitemname2,false));
            outStream.write(" : ".getBytes());
            outStream.write("              ".getBytes());
            outStream.write(arabic.Convert("عنوان",false));
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("AR NO #        : ".getBytes());
            outStream.write(getAccurateText(arCollectionHeaderDataModel.getArCollectionID(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("CUST CATG      : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCat_NAME(), 30,0).getBytes());
            outStream.write("     ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("فئة العملاء",false));
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(arCollectionHeaderDataModel.getArCollectionID(), 20,2).getBytes());
            outStream.write(" :".getBytes());
            //outStream.write("".getBytes());
            outStream.write(arabic.Convert("رقم الحساب المدين به",false));

            DateTimeModel model = new DateTimeModel();
            model.setValue(arCollectionHeaderDataModel.getCreatedDate());
            //model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            //model.setToFormat(DateTimeModel.DD_MM_YYYY);
            outStream.write(newLine);
            outStream.write("AR DATE        : ".getBytes());
            outStream.write(getAccurateText(arCollectionHeaderDataModel.getCreatedDate(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("SM#  & NAME    : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+" - "+LoginSharedPref.getUserName(), 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز واسم البائع",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(arCollectionHeaderDataModel.getCreatedDate(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("".getBytes());
            outStream.write(arabic.Convert("تاريخ استلام الحساب",false));
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("PAGE #         : ".getBytes());
            outStream.write(getAccurateText(String.valueOf(pageno), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("ROUTE# & NAME  : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getRouteCode()+" - "+LoginSharedPref.getRouteName(), 30,0).getBytes());
            //outStream.write("".getBytes());
            outStream.write(arabic.Convert("رمز الطريق واسمه",false));
//            outStream.write("  ".getBytes());
//            outStream.write(getAccurateText(cusModel.getCus_Code(), 20,2).getBytes());
//            outStream.write(" : ".getBytes());
//            outStream.write("         ".getBytes());
//            outStream.write(arabic.Convert("كود العميل",false));

            //String  S= "\u0639\u0644\u0649";
            //S.getBytes("UTF-8");
            //outStream.write(S.getBytes("UTF-8")).getBytes());

            // String s="تسوية الحساب";
//                            String s="صلاحية أسطوانة الغاز";
//                            byte [] bytes=s.getBytes("ISO-8859-6");
//                            outStream.write(bytes);
            //outStream.write(Print.this.PrinterSet);
            //outStream.write(new byte[]{27, 43, 1, -55, 27, 43, 1, -42, 27, 43, 1, -47, 27, 43, 1, -88, 27, 43, 1, -39, 27, 43, 1, 32, 27, 43, 1, -55, 27, 43, 1, -24, 27, 43, 1, -41, 27, 43, 1, -50, 27, 43, 1, 58, 27, 43, 1, 32, 27, 43, 1, -63, 27, 43, 1, -99, 27, 43, 1, -27, 27, 43, 1, -20, 27, 43, 1, -28, 27, 43, 1, -57});
            outStream.write(newLine);
            //outStream.write(DoubleHighOn);
            //outStream.write(new byte[]{27, 15});
            //outStream.write("DOCUMENT#: 1234567890".getBytes());
            //outStream.write(new byte[]{18});
            //outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            lineheadercount=21;         //18;  //16  //header data count   OLD  13
            outStream.write(new byte[]{18});
        }
        public void printArHeader() throws IOException, InterruptedException {
            arCollectionHeaderDataModel = new ARCollectionHeaderDataModel();
            arCollectionHeaderDataModel = ARCollectionHeaderTableAdapter.getPDFSingleArCollectionHeaderData(pkey);







            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            //outStream.write(new byte[]{27, 15});
            outStream.write("ROUTE#: ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getRouteCode(), 17,0).getBytes());
            outStream.write("".getBytes());
            outStream.write("SALESMAN#: ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode(), 19,0).getBytes());
            outStream.write("".getBytes());
            outStream.write("DATE: ".getBytes());


            DateTimeModel model = new DateTimeModel();
            model.setValue(arCollectionHeaderDataModel.getCreatedDate());
            //2024-03-31-22-26-18-915
            model.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            model.setToFormat(DateTimeModel.DD_MM_YYYY_2);
            //String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
            outStream.write(getAccurateText(model.getValue().toString(), 18,0).getBytes());
            //outStream.write(new byte[]{18});
            outStream.write(newLine);
            //if(invHeaderDataModel.getPayment_type().equals("CR"))
            Thread.sleep(200);
            outStream.write(boldOn);
            outStream.write(new byte[]{27, 87, 1});
            outStream.write(DoubleHighOn);




            outStream.write(("             PAYMENT RECEIPT ").getBytes());
            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);


            Thread.sleep(200);
            outStream.write("RECEIPT NO    : ".getBytes());
            outStream.write(getAccurateText(arCollectionHeaderDataModel.getArCollectionID(), 30,0).getBytes());
            outStream.write("         ".getBytes());
            outStream.write("PAGE NO : ".getBytes());
            outStream.write(getAccurateText(String.valueOf(pageno), 5, 0).getBytes());
            outStream.write(newLine);
            outStream.write("CUSTOMER ID   : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,0).getBytes());
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("CUSTOMER      : ".getBytes());

            String originalString =cusModel.getCus_Name();
            String firstLine = "";
            String secondLine = "";
            String formattedText = formatString(originalString);
            String[] parts = formattedText.split("\n");


            // Assign the two parts to separate variables
            firstLine = parts[0];
            secondLine = parts.length > 1 ? parts[1] : "";

//            if (originalString.length() <= 50) {
//                // If the original string is 30 characters or less, it fits entirely on the first line
//                firstLine = originalString;
//            } else {
//                // Split the string into two lines
//                firstLine = originalString.substring(0, 50);
//                secondLine = originalString.substring(50);
//            }

            outStream.write(getAccurateText(firstLine,50,0).getBytes());
            outStream.write(newLine);
            printString(getAccurateText("",16,0),false);
            outStream.write(getAccurateText(secondLine,50,0).getBytes());

            //outStream.write(getAccurateText(cusModel.getCus_Name(), 50,0).getBytes());
            outStream.write(newLine);


            outStream.write("ADDRESS       : ".getBytes());

            String originalStringadd =cusModel.getCus_Address();
            String firstLineadd = "";
            String secondLineadd = "";

            formattedText = formatString(originalStringadd);
            parts = formattedText.split("\n");


            // Assign the two parts to separate variables
            firstLineadd = parts[0];
            secondLineadd = parts.length > 1 ? parts[1] : "";

//            if (originalStringadd.length() <= 50) {
//                // If the original string is 30 characters or less, it fits entirely on the first line
//                firstLineadd = originalStringadd;
//            } else {
//                // Split the string into two lines
//                firstLineadd = originalStringadd.substring(0, 50);
//                secondLineadd = originalStringadd.substring(50);
//            }

            outStream.write(getAccurateText(firstLineadd,50,0).getBytes());
            outStream.write(newLine);
            printString(getAccurateText("",16,0),false);
            outStream.write(getAccurateText(secondLineadd,50,0).getBytes());



            //outStream.write(getAccurateText(String.format(Locale.US,"%s",cusModel.getCus_Address()), 30,0).getBytes());
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("CUSTOMER TRN  : ".getBytes());
            outStream.write(getAccurateText(String.format(Locale.US,"%s",cusModel.getCsh_TRN()), 30,0).getBytes());
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(newLine);
            lineheadercount=18; //17   //21     //18;  //16  //header data count   OLD  13
            outStream.write(new byte[]{27, 15});
            outStream.write(new byte[]{18});
        }


        public  String addDays(String dateString, int daysToAdd) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yy", Locale.getDefault());

            try {
                Date date = dateFormat.parse(dateString);

                // Create a Calendar instance and set it to the parsed date
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);

                // Add days to the date
                calendar.add(Calendar.DAY_OF_MONTH, daysToAdd);

                // Format the updated date back into the desired format
                return dateFormat.format(calendar.getTime());
            } catch (ParseException e) {
                e.printStackTrace();
                // Handle parsing exception
            }

            return null; // Return null in case of parsing error
        }

        public void ArPrint() throws IOException, InterruptedException {
            printArHeader();



            double amountpaid = 0.0;
            double finalbalanceamount = 0.0;


            arCollectionDetailDataModels = new ArrayList<>();
            arCollectionDetailDataModels.addAll(ARCollectionDetailTableAdapter.getPDFAllArCollectionDetailData(pkey));

            Thread.sleep(200);
            if (arCollectionDetailDataModels.size() > 0) {

                //outStream.write(newLine);
                //outStream.write(newLine);

                outStream.write(newLine);
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringAr("-------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});
                outStream.write(boldOn);
                Thread.sleep(200);
                printStringAr("INVOICE NO             INVOICE DATE        DUE DATE           DUE AMOUNT           INVOICE BALANCE           AMOUNT PAID ");
                outStream.write(boldOff);
                outStream.write(newLine);
                outStream.write(new byte[]{18});
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringAr("--------------------------------------------------------------------------------");
                outStream.write(new byte[]{27, 15});
                Thread.sleep(200);


                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                for (int inv = 0; inv < arCollectionDetailDataModels.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);

                    Log.d(RouteItemsTableAdapter.getSingleItemCode(arCollectionDetailDataModels.get(inv).getInvNumber()), "itemid");
                    printStringAr(getAccurateText(arCollectionDetailDataModels.get(inv).getInvNumber(), 21, 0));
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(arCollectionDetailDataModels.get(inv).getInvDate(), 19, 0).getBytes());
                    outStream.write(" ".getBytes());

                    String originalDate = arCollectionDetailDataModels.get(inv).getInvDate(); // Example original date in "dd MMM yy" format
                    int daysToAdd = Integer.parseInt(cusModel.getRcs_CreditDays()); // Example number of days to add
                    String updatedDate ="";
                    try {
                        updatedDate = addDays(originalDate, daysToAdd);
                    }
                    catch (Exception ex)
                    {

                    }
                    outStream.write(getAccurateText(updatedDate, 15, 0).getBytes());
                    outStream.write("      ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt())), 9, 2)).getBytes());
                    outStream.write("                ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt()) - parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt())), 9, 2)).getBytes());
                    outStream.write("              ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt())), 9, 2)).getBytes());
                    amountpaid = amountpaid + parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt());
                    finalbalanceamount = finalbalanceamount + (parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt()) - parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt()));
                    Thread.sleep(200);


                }
                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printStringAr("--------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 15});
                //printStringAr("                                                                                                           TOTAL             ");
                printStringAr("                                                                                 TOTAL  :           ");
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amountpaid), 10, 2)).getBytes());

                outStream.write(new byte[]{18});
                outStream.write(boldOff);

            }


            outStream.write(newLine);
            outStream.write(newLine);
            lineNumber=lineNumber+2;

            Thread.sleep(200);
            outStream.write(boldOn);
            outStream.write(new byte[]{27, 87, 1});
            outStream.write(DoubleHighOn);




            outStream.write(("             PAYMENT DETAILS ").getBytes());
            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);
            outStream.write(("                                     ").getBytes());
            String payment = "";
            if (arCollectionHeaderDataModel.getCashSubType().equals("HC") || arCollectionHeaderDataModel.getCashSubType().equals("OP") || arCollectionHeaderDataModel.getCashSubType().equals("POS")) {
                outStream.write((getAccurateText("CASH:"+String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amountpaid), 20, 0)).getBytes());

            } else {
                outStream.write((getAccurateText("CHEQUE:"+String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amountpaid), 20, 0)).getBytes());

            }
            outStream.write(newLine);
            lineNumber=lineNumber+2;

            if (!arCollectionHeaderDataModel.getChequeNo().equals(""))
            {
                Thread.sleep(200);
                outStream.write(newLine);
                printStringAr("--------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});
                outStream.write(boldOn);
                printStringAr("CHEQUE NO	       CHEQUE DATE	               BANK                           CHEQUE AMT");
                outStream.write(boldOff);
                outStream.write(newLine);
                outStream.write(new byte[]{18});
                printStringAr("--------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});

                printStringAr(getAccurateText(arCollectionHeaderDataModel.getChequeNo(), 22, 0));
                //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                outStream.write(" ".getBytes());
                outStream.write(getAccurateText(arCollectionHeaderDataModel.getChequeDate(), 22, 0).getBytes());
                outStream.write("          ".getBytes());
                outStream.write(getAccurateText(arCollectionHeaderDataModel.getBankName(), 30, 0).getBytes());
                outStream.write("  ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount())), 9, 2)).getBytes());
                //outStream.write("            ".getBytes());
                outStream.write(new byte[]{18});
                Thread.sleep(200);
                outStream.write(newLine);
                printStringAr("--------------------------------------------------------------------------------");


            }



            int balLine =   (linetoal-lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if(footerlinesar < balLine  )  {
                for(int k=0; k<(balLine-footerlinesar);k++)
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printArFooter();
                outStream.write(formfeed);

                lineNumber=0;

            }else{
                outStream.write(newLine);
                outStream.write(("Continue...").getBytes());
                lineNumber++;
//                for(int k=0; k<(balLine-1);k++)
//                {
//                    outStream.write(newLine);
//                    lineNumber++;
//                }
                outStream.write(formfeed);
                lineNumber = 0;
                pageno=pageno+1;
                printArHeader();
                for(int k=0; k<((linetoal-lineheadercount) -footerlinesar);k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printArFooter();
                outStream.write(formfeed);
                lineNumber=0;

            }




        }
        public void printArFooter() throws IOException, InterruptedException {
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);

        }
        public void printInventoryHeader() throws IOException, InterruptedException {

            String Date1= StartDayTableAdapter.getstartdatetime();
            outStream.write(boldOn);
            outStream.write(new byte[]{27, 87, 1});
            outStream.write(DoubleHighOn);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            //outStream.write(("                   INVENTORY REPORT    ").getBytes());
            outStream.write(("       VAN INVENTORY REPORT  ").getBytes());
            outStream.write(arabic.Convert("تقرير المخزونات",false));

            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            outStream.write("DATE         : ".getBytes());
            outStream.write(getAccurateText(Date1, 24,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("SM#  & NAME    : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+" - "+LoginSharedPref.getUserName(), 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز واسم البائع",false));

            Thread.sleep(200);
            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(Date1, 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("                         ".getBytes());
            outStream.write(arabic.Convert("تاريخ",false));

            outStream.write(newLine);
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
            String currentDate = sdf.format(new Date());
            SimpleDateFormat sdfT = new SimpleDateFormat("HH:mm", Locale.US);
            String currentTime = sdfT.format(new Date());


            outStream.write("PAGE #       : ".getBytes());
            outStream.write(getAccurateText(String.valueOf(pageno), 24,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("ROUTE# & NAME  : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getRouteCode()+" - "+LoginSharedPref.getRouteName(), 30,0).getBytes());
            //outStream.write("".getBytes());
            outStream.write(arabic.Convert("رمز الطريق واسمه",false));
            outStream.write(newLine);
            outStream.write("CREATED TIME : ".getBytes());
            outStream.write(getAccurateText(currentDate+" "+currentTime, 24,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("                 ".getBytes());
            outStream.write(getAccurateText("", 45,0).getBytes());
            outStream.write(" ".getBytes());

            Thread.sleep(200);
            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(currentDate+" "+currentTime, 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("          ".getBytes());
            outStream.write(arabic.Convert("الوقت الذي تم إنشاؤه",false));

            outStream.write(newLine);
            //outStream.write(DoubleHighOn);
            //outStream.write(new byte[]{27, 15});
            //outStream.write("DOCUMENT#: 1234567890".getBytes());
            //outStream.write(new byte[]{18});
            //outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            Thread.sleep(200);
            lineheadercount=16;   //10;         //18;  //16  //header data count   OLD  13
            outStream.write(new byte[]{18});
        }

        public void printStringAr(String str) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if (footerlines < ((linetoal - lineheadercount)- lineNumber) ){
                outStream.write((str).getBytes());
                lineNumber ++;
            }else{
                outStream.write(newLine);
                outStream.write(("Continue...").getBytes());

                outStream.write(formfeed);
                outStream.write(new byte[]{18});
                lineNumber = 0;
                pageno=pageno+1;
                printInventoryHeader();
                outStream.write(new byte[]{27, 15});
                outStream.write(newLine);
                outStream.write(newLine);
                lineNumber=lineNumber+2;
                outStream.write((str).getBytes());
                lineNumber ++;
            }

        }

        public void printInvoiceHeader() throws IOException, InterruptedException {
            invHeaderDataModel = new SalesHeaderDataModel();
            invHeaderDataModel = InvoiceHeaderTableAdapter.getPDFSingleSalesHeaderData(pkey);






            //Modified for Meliha
            //outStream.write(newLine);
            //outStream.write(newLine);

            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);

            //added for Meliha
            outStream.write(boldOn);
            outStream.write(new byte[]{27, 15});


            //outStream.write(new byte[]{27, 15});
            outStream.write("ROUTE#: ".getBytes());
            //outStream.write(getAccurateText(LoginSharedPref.getRouteCode(), 17,0).getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getRouteCode(), 20,0).getBytes());
            outStream.write("".getBytes());
            outStream.write("SALESMAN#: ".getBytes());
            //outStream.write(getAccurateText(LoginSharedPref.getUserCode()+"-"+LoginSharedPref.getUserName(), 19,0).getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+"-"+LoginSharedPref.getUserName(), 36,0).getBytes());
            outStream.write("                                    ".getBytes());
            outStream.write("DATE: ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getCreatedDateTime(), 18,0).getBytes());
            //outStream.write(new byte[]{18});
            outStream.write(newLine);
            //if(invHeaderDataModel.getPayment_type().equals("CR"))
            Thread.sleep(200);

            outStream.write(new byte[]

                    {
                            18
                    });

            outStream.write(boldOn);
            outStream.write(new byte[]{27, 87, 1});
            outStream.write(DoubleHighOn);



            invDetailDataModels = new ArrayList<>();
            invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetails(pkey));
            //invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetailsTEMP());
            ArrayList<SalesDetailDataModel> invSaleDetails = new ArrayList<>();
            invSaleDetails.addAll(getInvFilterByType("GR"));
            GrCount=0;
            if (invSaleDetails.size() > 0) {
                GrCount=1;
            }
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("GR"));
            BrCount=0;
            if (invSaleDetails.size() > 0) {
                BrCount=1;
            }
            if(GrCount>0 || BrCount>0) {
                outStream.write(("           CREDIT NOTE INVOICE ").getBytes());
            }
            else
            {
                outStream.write(("               TAX INVOICE ").getBytes());
            }
            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);


            //added for Meliha
            outStream.write(boldOn);
            outStream.write(new byte[]{27, 15});

            Thread.sleep(200);
            outStream.write("INVOICE NO    : ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber(), 30, 0).getBytes());
            outStream.write("         ".getBytes());
            outStream.write("                                                                  ".getBytes());
            outStream.write("PAGE NO : ".getBytes());
            outStream.write(getAccurateText(String.valueOf(pageno), 5, 0).getBytes());
            outStream.write(newLine);
            outStream.write("INVOICE TYPE  : ".getBytes());
            if(invHeaderDataModel.getPayment_type().equals("CR"))
            {
                outStream.write("CREDIT ".getBytes());
            }
            else
            {
                outStream.write("CASH".getBytes());
            }

            //////////////////////////////
            outStream.write(newLine);
            outStream.write("                     ".getBytes());
            outStream.write("CUSTOMER DETAILS   : ".getBytes());
            outStream.write("                     ".getBytes());
            outStream.write("                     ".getBytes());
            outStream.write("MELIHA DETAILS   : ".getBytes());
            //////////////////////////////
            outStream.write(newLine);
            outStream.write("CUSTOMER ID   : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,0).getBytes());

            //////////////////////
            outStream.write("                               ".getBytes());
            outStream.write("NAME           : ".getBytes());
            //outStream.write("MELIHA DIARY COMPANY".getBytes());
            outStream.write("Meliha Dairy.Co.LLC.S P".getBytes());
            /////////////////////
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("CUSTOMER      : ".getBytes());

            String originalString =cusModel.getCus_Name();
            String firstLine = "";
            String secondLine = "";


            String formattedText = formatString(originalString);
            String[] parts = formattedText.split("\n");

            // Assign the two parts to separate variables
            firstLine = parts[0];
            secondLine = parts.length > 1 ? parts[1] : "";

//            if (originalString.length() <= 50) {
//                // If the original string is 30 characters or less, it fits entirely on the first line
//                firstLine = originalString;
//            } else {
//                // Split the string into two lines
//                firstLine = originalString.substring(0, 50);
//                secondLine = originalString.substring(50);
//            }

            outStream.write(getAccurateText(firstLine,50,0).getBytes());

            //////////////////////
            outStream.write("           ".getBytes());
            outStream.write("ADDRESS        : ".getBytes());
            outStream.write("MELIHA ST-WAREHOUSES LANDS-SHARJAH".getBytes());
            /////////////////////

            outStream.write(newLine);
            printString(getAccurateText("",16,0),false);
            outStream.write(getAccurateText(secondLine,50,0).getBytes());

            //////////////////////
            outStream.write("           ".getBytes());
            outStream.write("PO BOX         : ".getBytes());
            outStream.write("5500 -SHARJAH".getBytes());
            /////////////////////

            //outStream.write(getAccurateText(cusModel.getCus_Name(), 50,0).getBytes());
            outStream.write(newLine);


            outStream.write("ADDRESS       : ".getBytes());

            String originalStringadd =cusModel.getCus_Address();
            String firstLineadd = "";
            String secondLineadd = "";


            formattedText = formatString(originalStringadd);
            parts = formattedText.split("\n");


            // Assign the two parts to separate variables
            firstLineadd = parts[0];
            secondLineadd = parts.length > 1 ? parts[1] : "";

//            if (originalStringadd.length() <= 50) {
//                // If the original string is 30 characters or less, it fits entirely on the first line
//                firstLineadd = originalStringadd;
//            } else {
//                // Split the string into two lines
//                firstLineadd = originalStringadd.substring(0, 50);
//                secondLineadd = originalStringadd.substring(50);
//            }



            outStream.write(getAccurateText(firstLineadd,50,0).getBytes());

            //////////////////////
            outStream.write("           ".getBytes());
            outStream.write("VAT REG        : ".getBytes());
            outStream.write("104301058400003".getBytes());
            /////////////////////

            outStream.write(newLine);
            printString(getAccurateText("",16,0),false);
            outStream.write(getAccurateText(secondLineadd,50,0).getBytes());



            //outStream.write(getAccurateText(String.format(Locale.US,"%s",cusModel.getCus_Address()), 30,0).getBytes());
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("CUSTOMER TRN  : ".getBytes());
            outStream.write(getAccurateText(String.format(Locale.US,"%s",cusModel.getCsh_TRN()), 30,0).getBytes());
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("LPO NUMBER    : ".getBytes());
            outStream.write(getAccurateText(String.format(Locale.US,"%s",invHeaderDataModel.getLPO_NUMBER()), 30,0).getBytes());

            outStream.write(new byte[]{27, 87, 0});
            outStream.write(newLine);
            //lineheadercount=19; //17   //21     //18;  //16  //header data count   OLD  13
            lineheadercount=19;//for Meliha
            outStream.write(new byte[]{27, 15});
            outStream.write(new byte[]{18});
        }



        public void InvoicePrint() throws IOException, InterruptedException {
            printInvoiceHeader();

            Thread.sleep(200);

            int totalunitqty=0;
            int totalunitqtyret=0;
            subtotal=0.0;
            subtotalret=0.0;
            subtotalfg=0.0;
            subtotalfc=0.0;
            disc=0.0;
            discret=0.0;
            discfg=0.0;
            discfc=0.0;
            linetotal=0.0;
            linetotalret=0.0;
            linetotalfg=0.0;
            linetotalfc=0.0;
            invDetailDataModels = new ArrayList<>();
            invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetails(pkey));
            //invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetailsTEMP());
            ArrayList<SalesDetailDataModel> invSaleDetails = new ArrayList<>();
            invSaleDetails.addAll(getInvFilterByType("SL"));
            if (invSaleDetails.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());

                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});
                //outStream.write(DoubleHighOn);

                printString("                SALES      ",false);

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);



                columnHeader();




                //added for Meliha
                outStream.write(boldOn);


                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                int sale_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {
                    sale_sn=sale_sn+1;
                    outStream.write(newLine);

                    printString(getAccurateText(String.valueOf(sale_sn),3,0),false);
                    outStream.write("   ".getBytes());
                    // printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0),false);
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),15,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),30,0),"TEXR");
                    String originalString = RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id());
                    String firstLine = "";
                    String secondLine = "";

                    if (originalString.length() <= 30) {
                        // If the original string is 30 characters or less, it fits entirely on the first line
                        firstLine = originalString;
                    } else {
                        // Split the string into two lines
                        firstLine = originalString.substring(0, 30);
                        secondLine = originalString.substring(30);
                    }

                    outStream.write(getAccurateText(firstLine,30,0).getBytes());
                    outStream.write(newLine);
                    // printString(getAccurateText("",17,0),false);
                    printString(getAccurateText("",22,0),false);
                    outStream.write("".getBytes());
                    outStream.write(getAccurateText(secondLine,30,0).getBytes());

                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));

                    outStream.write((getAccurateText("",11,2)).getBytes());

                    outStream.write((""+getAccurateText(invSaleDetails.get(inv).getCaseQty(),6,2)).getBytes());

                    String uom1="   ";
                    uom1=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom1="   ";
                    }
                    //outStream.write((" "+uom1+"").getBytes());
                    outStream.write((" "+getAccurateText(uom1,3,0)).getBytes());
                    outStream.write(("").getBytes());

                    String uom2="   ";
                    uom2=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom2="   ";
                    }


//                    outStream.write((" "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),6,2)).getBytes());
//                    //outStream.write((" "+uom2+"").getBytes());
//                    outStream.write((" "+getAccurateText(uom2,3,2)).getBytes());
//                    outStream.write(" ".getBytes());




                    outStream.write((getAccurateText("",3,0)).getBytes());
                    outStream.write("  ".getBytes());
                    if(invSaleDetails.get(inv).getCaseQty().equals("0"))
                    {
                        outStream.write((getAccurateText("",7,2)).getBytes());
                    }
                    else {
                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getCasePrice())), 7, 2)).getBytes());
                    }
                    outStream.write("   ".getBytes());

//                    if(invSaleDetails.get(inv).getPieceQty().equals("0"))
//                    {
//                        outStream.write((getAccurateText("",7,2)).getBytes());
//                    }
//                    else {
//                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getPiecePrice())), 7, 2)).getBytes());
//                    }


                    //outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())),8,2)).getBytes());
                    outStream.write("  ".getBytes());
                    //Double linevalue=parseDouble(invSaleDetails.get(inv).getLineTotal());
                    Double linevalue=parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",parseDouble(invSaleDetails.get(inv).getLineTotal()) ));
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",parseDouble(invSaleDetails.get(inv).getDiscount()) ),7,2)).getBytes());

                    //Double linedisc=parseDouble(invSaleDetails.get(inv).getDiscount());
                    Double linedisc=parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",parseDouble(invSaleDetails.get(inv).getDiscount()) ));

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (linevalue-linedisc)),9,2)).getBytes());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getVatPercent())),6,2)).getBytes());


                    outStream.write("".getBytes());
                    //Double vatamount=(linevalue-linedisc)*parseDouble(invSaleDetails.get(inv).getVatPercent())/100.0;
                    Double vatamount= Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (linevalue-linedisc)*parseDouble(invSaleDetails.get(inv).getVatPercent())/100.0));
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamount),8,2)).getBytes());

                    //Double grandtotal=linevalue-linedisc+vatamount;
                    Double grandtotal=Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linevalue-linedisc+vatamount));
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandtotal),9,2)).getBytes());

                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                    subtotal=subtotal+linevalue;
                    linetotal=linetotal+ (linevalue-linedisc);
                    disc=disc+linedisc;
                    vattotal = vattotal+vatamount;
                    totalaftervat = totalaftervat+grandtotal;
                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("--------------------------------------------------------------------------------",false);
                outStream.write(newLine);








            }

            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("GR"));
            if (invSaleDetails.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());

                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});
                //outStream.write(DoubleHighOn);

                printString("            GOOD RETURN       ",false);

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);



                columnHeader();


                //added for Meliha
                outStream.write(boldOn);




                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                int gr_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {
                    gr_sn=gr_sn+1;
                    outStream.write(newLine);

                    printString(getAccurateText(String.valueOf(gr_sn),3,0),false);
                    outStream.write("   ".getBytes());
                    // printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0),false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),15,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),30,0),"TEXR");
                    String originalString = RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id());
                    String firstLine = "";
                    String secondLine = "";

                    if (originalString.length() <= 30) {
                        // If the original string is 30 characters or less, it fits entirely on the first line
                        firstLine = originalString;
                    } else {
                        // Split the string into two lines
                        firstLine = originalString.substring(0, 30);
                        secondLine = originalString.substring(30);
                    }

                    outStream.write(getAccurateText(firstLine,30,0).getBytes());
                    outStream.write(newLine);
                    printString(getAccurateText("",22,0),false);
                    outStream.write("".getBytes());
                    outStream.write(getAccurateText(secondLine,30,0).getBytes());

                    outStream.write((getAccurateText("",11,2)).getBytes());

                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    outStream.write((""+getAccurateText(invSaleDetails.get(inv).getCaseQty(),6,2)).getBytes());

                    String uom1="   ";
                    uom1=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom1="   ";
                    }
                    //outStream.write((" "+uom1+"").getBytes());
                    outStream.write(getAccurateText(uom1,3,0).getBytes());
                    outStream.write(("").getBytes());

                    String uom2="   ";
                    uom2=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom2="   ";
                    }

//                    outStream.write((" "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),6,2)).getBytes());
//                    //outStream.write((" "+uom2+"").getBytes());
//                    outStream.write(getAccurateText(uom2,3,0).getBytes());
//                    outStream.write(" ".getBytes());

                    outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write("  ".getBytes());
                    if(invSaleDetails.get(inv).getCaseQty().equals("0"))
                    {
                        outStream.write((getAccurateText("",7,2)).getBytes());
                    }
                    else {
                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getCasePrice())), 7, 2)).getBytes());
                    }

                    outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write(" ".getBytes());
//                    if(invSaleDetails.get(inv).getPieceQty().equals("0"))
//                    {
//                        outStream.write((getAccurateText("",7,2)).getBytes());
//                    }
//                    else {
//                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getPiecePrice())), 7, 2)).getBytes());
//                    }
                    //outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())),8,2)).getBytes());
                    outStream.write("  ".getBytes());
                    Double linevaluegr=parseDouble(invSaleDetails.get(inv).getLineTotal());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",parseDouble(invSaleDetails.get(inv).getDiscount()) ),7,2)).getBytes());

                    Double linediscgr=parseDouble(invSaleDetails.get(inv).getDiscount());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (linevaluegr-linediscgr)),9,2)).getBytes());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getVatPercent())),6,2)).getBytes());


                    outStream.write("".getBytes());
                    Double vatamountgr=(linevaluegr-linediscgr)*parseDouble(invSaleDetails.get(inv).getVatPercent())/100.0;
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamountgr),8,2)).getBytes());

                    Double grandtotalgr=linevaluegr-linediscgr+vatamountgr;
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandtotalgr),9,2)).getBytes());

                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                    subtotalgr=subtotalgr+linevaluegr;
                    linetotalgr=linetotalgr+ (linevaluegr-linediscgr);
                    discgr=discgr+linediscgr;
                    vattotalgr = vattotalgr+vatamountgr;
                    totalaftervatgr = totalaftervatgr+grandtotalgr;
                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("--------------------------------------------------------------------------------",false);
                outStream.write(newLine);







            }


            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("BR"));
            if (invSaleDetails.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());

                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});
                //outStream.write(DoubleHighOn);

                printString("             BAD RETURN      ",false);

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);



                columnHeader();



                //added for Meliha
                outStream.write(boldOn);


                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                int br_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {
                    br_sn=br_sn+1;
                    outStream.write(newLine);

                    printString(getAccurateText(String.valueOf(br_sn),3,0),false);
                    outStream.write("   ".getBytes());
                    // printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0),false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),15,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),30,0),"TEXR");
                    String originalString = RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id());
                    String firstLine = "";
                    String secondLine = "";

                    if (originalString.length() <= 30) {
                        // If the original string is 30 characters or less, it fits entirely on the first line
                        firstLine = originalString;
                    } else {
                        // Split the string into two lines
                        firstLine = originalString.substring(0, 30);
                        secondLine = originalString.substring(30);
                    }

                    outStream.write(getAccurateText(firstLine,30,0).getBytes());
                    outStream.write(newLine);
                    printString(getAccurateText("",22,0),false);
                    outStream.write("".getBytes());
                    outStream.write(getAccurateText(secondLine,30,0).getBytes());

                    outStream.write((getAccurateText("",11,2)).getBytes());
                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    outStream.write((""+getAccurateText(invSaleDetails.get(inv).getCaseQty(),6,2)).getBytes());

                    String uom1="   ";
                    uom1=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom1="   ";
                    }
                    //outStream.write((" "+uom1+"").getBytes());
                    outStream.write(getAccurateText(uom1,3,0).getBytes());
                    outStream.write(("").getBytes());

                    String uom2="   ";
                    uom2=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom2="   ";
                    }

//                    outStream.write((" "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),6,2)).getBytes());
//                    //outStream.write((" "+uom2+"").getBytes());
//                    outStream.write(getAccurateText(uom2,3,0).getBytes());
//                    outStream.write(" ".getBytes());


                    outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write("  ".getBytes());

                    if(invSaleDetails.get(inv).getCaseQty().equals("0"))
                    {
                        outStream.write((getAccurateText("",7,2)).getBytes());
                    }
                    else {
                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getCasePrice())), 7, 2)).getBytes());
                    }
                    outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write(" ".getBytes());
//                    outStream.write("   ".getBytes());
//                    if(invSaleDetails.get(inv).getPieceQty().equals("0"))
//                    {
//                        outStream.write((getAccurateText("",7,2)).getBytes());
//                    }
//                    else {
//                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getPiecePrice())), 7, 2)).getBytes());
//                    }
                    //outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())),8,2)).getBytes());
                    outStream.write("  ".getBytes());
                    Double linevaluebr=parseDouble(invSaleDetails.get(inv).getLineTotal());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",parseDouble(invSaleDetails.get(inv).getDiscount()) ),7,2)).getBytes());

                    Double linediscbr=parseDouble(invSaleDetails.get(inv).getDiscount());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (linevaluebr-linediscbr)),9,2)).getBytes());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getVatPercent())),6,2)).getBytes());


                    outStream.write("".getBytes());
                    Double vatamountbr=(linevaluebr-linediscbr)*parseDouble(invSaleDetails.get(inv).getVatPercent())/100.0;
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamountbr),8,2)).getBytes());

                    Double grandtotalbr=linevaluebr-linediscbr+vatamountbr;
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandtotalbr),9,2)).getBytes());

                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                    subtotalbr=subtotalbr+linevaluebr;
                    linetotalbr=linetotalbr+ (linevaluebr-linediscbr);
                    discbr=discbr+linediscbr;
                    vattotalbr = vattotalbr+vatamountbr;
                    totalaftervatbr = totalaftervatbr+grandtotalbr;
                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("--------------------------------------------------------------------------------",false);
                outStream.write(newLine);







            }

            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("FG"));
            if (invSaleDetails.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());

                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});
                //outStream.write(DoubleHighOn);

                printString("             PROMOTION FOC      ",false);

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);



                columnHeader();



                //added for Meliha
                outStream.write(boldOn);

                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                int br_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {
                    br_sn=br_sn+1;
                    outStream.write(newLine);

                    printString(getAccurateText(String.valueOf(br_sn),3,0),false);
                    outStream.write("   ".getBytes());
                    // printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0),false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),15,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),30,0),"TEXR");
                    String originalString = RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id());
                    String firstLine = "";
                    String secondLine = "";

                    if (originalString.length() <= 30) {
                        // If the original string is 30 characters or less, it fits entirely on the first line
                        firstLine = originalString;
                    } else {
                        // Split the string into two lines
                        firstLine = originalString.substring(0, 30);
                        secondLine = originalString.substring(30);
                    }

                    outStream.write(getAccurateText(firstLine,30,0).getBytes());
                    outStream.write(newLine);
                    printString(getAccurateText("",22,0),false);
                    outStream.write("".getBytes());
                    outStream.write(getAccurateText(secondLine,30,0).getBytes());


                    outStream.write((getAccurateText("",11,2)).getBytes());
                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    outStream.write((""+getAccurateText(invSaleDetails.get(inv).getCaseQty(),6,2)).getBytes());

                    String uom1="   ";
                    uom1=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom1="   ";
                    }
                    //outStream.write((" "+uom1+"").getBytes());
                    outStream.write(getAccurateText(uom1,3,0).getBytes());
                    outStream.write(("").getBytes());

                    String uom2="   ";
                    uom2=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom2="   ";
                    }
//                    outStream.write((" "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),6,2)).getBytes());
//                    //outStream.write((" "+uom2+"").getBytes());
//                    outStream.write(getAccurateText(uom2,3,0).getBytes());
//                    outStream.write(" ".getBytes());

                    outStream.write((getAccurateText("",3,0)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),7,2)).getBytes());

                    //outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write(" ".getBytes());

                    //outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),7,2)).getBytes());
                    //outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())),8,2)).getBytes());
                    outStream.write("  ".getBytes());
                    Double linevaluefg=0.00;//parseDouble(invSaleDetails.get(inv).getLineTotal());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.00 ),7,2)).getBytes());

                    Double linediscfg=0.00;//parseDouble(invSaleDetails.get(inv).getDiscount());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (linevaluefg-linediscfg)),9,2)).getBytes());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),6,2)).getBytes());


                    outStream.write("".getBytes());
                    Double vatamountfg=0.00;//(linevaluefg-linediscfg)*parseDouble(invSaleDetails.get(inv).getVatPercent())/100.0;
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamountfg),8,2)).getBytes());

                    Double grandtotalfg=0.00;//linevaluebr-linediscbr+vatamountbr;
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandtotalfg),9,2)).getBytes());

                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
//                    subtotalfg=subtotalfg+linevaluefg;
//                    linetotalfg=linetotalfg+ (linevaluefg-linediscfg);
//                    discfg=discbr+linediscfg;
//                    vattotalfg = vattotalfg+vatamountfg;
//                    totalaftervatfg = totalaftervatfg+grandtotalfg;
                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("--------------------------------------------------------------------------------",false);
                outStream.write(newLine);







            }

            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("FC"));
            if (invSaleDetails.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());

                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});
                //outStream.write(DoubleHighOn);

                printString("             MANUAL FOC      ",false);

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);



                columnHeader();



                //added for Meliha
                outStream.write(boldOn);

                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                int br_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {
                    br_sn=br_sn+1;
                    outStream.write(newLine);

                    printString(getAccurateText(String.valueOf(br_sn),3,0),false);
                    outStream.write("   ".getBytes());
                    // printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0),false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),15,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),30,0),"TEXR");
                    String originalString = RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id());
                    String firstLine = "";
                    String secondLine = "";

                    if (originalString.length() <= 30) {
                        // If the original string is 30 characters or less, it fits entirely on the first line
                        firstLine = originalString;
                    } else {
                        // Split the string into two lines
                        firstLine = originalString.substring(0, 30);
                        secondLine = originalString.substring(30);
                    }

                    outStream.write(getAccurateText(firstLine,30,0).getBytes());
                    outStream.write(newLine);
                    printString(getAccurateText("",22,0),false);
                    outStream.write("".getBytes());
                    outStream.write(getAccurateText(secondLine,30,0).getBytes());

                    outStream.write((getAccurateText("",11,2)).getBytes());
                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    outStream.write((""+getAccurateText(invSaleDetails.get(inv).getCaseQty(),6,2)).getBytes());

                    String uom1="   ";
                    uom1=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom1="   ";
                    }
                    //outStream.write((" "+uom1+"").getBytes());
                    outStream.write(getAccurateText(uom1,3,0).getBytes());
                    outStream.write(("").getBytes());

                    String uom2="   ";
                    uom2=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());
                    if(uom1.equals("0"))
                    {
                        uom2="   ";
                    }
//                    outStream.write((" "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),6,2)).getBytes());
//                    //outStream.write((" "+uom2+"").getBytes());
//                    outStream.write(getAccurateText(uom2,3,0).getBytes());
//                    outStream.write(" ".getBytes());

                    outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),7,2)).getBytes());
                    //outStream.write((getAccurateText("",3,0)).getBytes());

                    //outStream.write("   ".getBytes());
                    //outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),7,2)).getBytes());
                    //outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())),8,2)).getBytes());

                    outStream.write((getAccurateText("",3,0)).getBytes());

                    outStream.write(" ".getBytes());

                    outStream.write("  ".getBytes());
                    Double linevaluefc=0.00;//parseDouble(invSaleDetails.get(inv).getLineTotal());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.00 ),7,2)).getBytes());

                    Double linediscfc=0.00;//parseDouble(invSaleDetails.get(inv).getDiscount());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (linevaluefc-linediscfc)),9,2)).getBytes());

                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),6,2)).getBytes());


                    outStream.write("".getBytes());
                    Double vatamountfc=0.00;//(linevaluefc-linediscfc)*parseDouble(invSaleDetails.get(inv).getVatPercent())/100.0;
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamountfc),8,2)).getBytes());

                    Double grandtotalfc=0.00;//linevaluefc-linediscfc+vatamountfc;
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandtotalfc),9,2)).getBytes());

                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
//                    subtotalfc=subtotalfc+linevaluefc;
//                    linetotalbr=linetotalbr+ (linevaluebr-linediscbr);
//                    discbr=discbr+linediscbr;
//                    vattotalbr = vattotalbr+vatamountbr;
//                    totalaftervatbr = totalaftervatbr+grandtotalbr;
                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("--------------------------------------------------------------------------------",false);
                outStream.write(newLine);







            }


            //added for Meliha
            outStream.write(boldOn);

            double amount = invHeaderDataModel.getTotalInvoiceAmt();
            double amountnew=0.0;
            if(amount<0)
            {
                amountnew=-(amount);
            }
            else
            {
                amountnew=amount;
            }
            String amt ="";

            amt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amountnew);
            outStream.write(new byte[]{18});
            String amountinwordsfixedline ="";
            String amountinwords ="";
            amountinwordsfixedline="Total Amount in Words :";
            amountinwordsfixedline=amountinwordsfixedline.toUpperCase();
            printString(getAccurateText(String.valueOf(amountinwordsfixedline),80,0),false);
            amountinwords = "AED " + convertAmountToWords(amt);

            amountinwords=amountinwords.toUpperCase();
            outStream.write(newLine);
            //printString("                         ",false);
            printString(getAccurateText(String.valueOf(amountinwords),80,0),false);











            Thread.sleep(200);
            int balLine = (linetoal - lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if (footerlines < balLine) {
                for (int k = 0; k < (balLine - footerlines); k++) {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInvoiceFooter();
                outStream.write(formfeed);

                lineNumber = 0;

            } else {
                outStream.write(newLine);
                outStream.write(("Continue...").getBytes());
//                lineNumber++;
//                for(int k=0; k<(balLine-1);k++)
//                {
//                    outStream.write(newLine);
//                    lineNumber++;
//                }
                outStream.write(formfeed);
                lineNumber = 0;
                pageno = pageno + 1;
                printInvoiceHeader();
                for (int k = 0; k < ((linetoal - lineheadercount) - footerlines); k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInvoiceFooter();
                outStream.write(formfeed);
                lineNumber = 0;

            }




        }



        public void columnHeader() throws IOException, InterruptedException {

            outStream.write(newLine);

            outStream.write("--------------------------------------------------------------------------------".getBytes());
            //printString("-----------------------------------------------------------------------------------------------");
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});

            outStream.write(boldOn);

            //  outStream.write("Sr    ItemCode  Description                         H.Uom     L.Uom     Higher    Lower      Disc      Total    Vat%      Vat      Amount".getBytes());
            outStream.write("Sr    ItemCode        Description                                   Uom        Price         Disc      Total    Vat%      Vat      Amount".getBytes());

            outStream.write(newLine);
            //outStream.write("No                                                                       Price    Price    Amount        Amt              Amt       (AED)".getBytes());
            outStream.write("No                                                                                           Amount      Amt              Amt       (AED)".getBytes());





            outStream.write(boldOff);
            outStream.write(newLine);
            outStream.write(new byte[]

                    {
                            18
                    });


            outStream.write("--------------------------------------------------------------------------------".getBytes());
            //printString("-----------------------------------------------------------------------------------------------");
            outStream.write(new byte[]

                    {
                            27, 15
                    });

            lineNumber=lineNumber+4;

        }
        public void printInvoiceFooter() throws IOException, InterruptedException {

            //added for Meliha
            outStream.write(boldOn);

            outStream.write(new byte[]{18});
            outStream.write(newLine);



            Thread.sleep(200);
            outStream.write(getAccurateText(" " , 45,0).getBytes());
            outStream.write(getAccurateText("Total Before Tax(AED)  : " , 25,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subtotal-subtotalgr-subtotalbr),10,2)).getBytes());


            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText(" " , 45,0).getBytes());
            outStream.write(getAccurateText("Invoice Discount(AED)  : " , 25,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", disc-discgr-discbr),10,2)).getBytes());


            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText(" " , 45,0).getBytes());
            outStream.write(getAccurateText("Net Amount(AED)        : " , 25,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetotal-linetotalgr-linetotalbr),10,2)).getBytes());

            Thread.sleep(200);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText(" " , 45,0).getBytes());
            outStream.write(getAccurateText("Vat(AED)               : " , 25,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vattotal-vattotalgr-vattotalbr),10,2)).getBytes());
            Thread.sleep(200);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText(" " , 45,0).getBytes());
            outStream.write(getAccurateText("Total Amount(AED)      : " , 25,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", totalaftervat-totalaftervatgr-totalaftervatbr),10,2)).getBytes());
            Thread.sleep(200);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(newLine);

//          Modified for Meliha
//            outStream.write(newLine);
//            Thread.sleep(200);
//            outStream.write(newLine);
//            outStream.write(newLine);
            Thread.sleep(200);


        }

        public void printString(String str,boolean Columnheader) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if(Columnheader)
            {
                //if (lineNumber < (linetoal - lineheadercount) - 7-6) {      //7 for footer preprinted  // 6 for remaining space check for column header print or not
                if (footerlines < ((linetoal - lineheadercount)- lineNumber) ){
                    columnHeader();
                }
                else {
                    outStream.write(newLine);
                    outStream.write(("Continue...").getBytes());

                    outStream.write(formfeed);
                    outStream.write(new byte[]{18});
                    lineNumber = 0;
                    pageno = pageno + 1;

                    printInvoiceHeader();

                    outStream.write(new byte[]{27, 15});
                    outStream.write(newLine);
                    outStream.write(newLine);
                    lineNumber = lineNumber + 2;

                    if(str.contains("TOTAL AMOUNT IN WORDS"))
                    {
                        outStream.write(new byte[]{18});
                    }
                    outStream.write((str).getBytes());
                    lineNumber++;
                    columnHeader();
                }
            }
            else {
                //if (lineNumber < (linetoal - lineheadercount) - 7-2) {  //7 for footer preprinted    //2 for continue printing
                if (footerlines < ((linetoal - lineheadercount)- lineNumber) ){
                    outStream.write((str).getBytes());
                    lineNumber++;
                } else {
                    outStream.write(newLine);
                    outStream.write(("Continue...").getBytes());

                    outStream.write(formfeed);
                    outStream.write(new byte[]{18});
                    lineNumber = 0;
                    pageno = pageno + 1;

                    printInvoiceHeader();

                    outStream.write(new byte[]{27, 15});
                    outStream.write(newLine);
                    outStream.write(newLine);
                    lineNumber = lineNumber + 2;
                    outStream.write((str).getBytes());
                    lineNumber++;
                }
            }

        }

        //Arabic Converter
        byte[] ArabicConversion(String ArabicChar) throws UnsupportedEncodingException {

            return ArabicLetterbytes(convertBytes(ArabicChar.getBytes("iso-8859-6")));
        }

        //switch byte
        public byte[] convertBytes (byte[] b){
            byte[] x = b;
            byte[] y = new byte[x.length];
            for(int i = 1 ;i <= y.length ;i++){
                y[y.length - i] = x[(i) - 1];
            }
            return y;
        }

        //Enable Arabic character
        public byte[] ArabicLetterbytes(byte[] b){
            int counter =0;
            byte[] c = new byte[]{27, 43, 1};
            byte[] xx = new byte[b.length * 4];
            for (int i = 0 ; i < xx.length ; i+=4){
                xx[i] = 27;
                xx[i+1] = 43;
                xx[i+2] = 1;
                xx[i+3] = b[counter];
                counter++;
            }
            return xx;
        }


        private String getAccurateText(String text, int width, int position) {
            String finalText = "";
            if (text.length() == width) {
                Log.d("Matched String", text);
                finalText = text;
            } else if (text.length() > width) {

                finalText = text.substring(0, width);
            } else {
                finalText = text;
                Log.d("String", finalText);
                switch (position) {
                    case 0:
                        for (int i = 0; i < (width - text.length()); i++) {
                            finalText = finalText.concat(" ");
                        }

                        break;
                    case 1:
                        for (int i = 0; i < (width - text.length()); i++) {
                            if (i < (width - text.length()) / 2) {
                                finalText = " " + finalText;
                            } else {
                                finalText = finalText + " ";
                            }

                        }

                        break;
                    case 2:
                        for (int i = 0; i < (width - text.length()); i++) {
                            finalText = " " + finalText;
                        }
                        break;
                    default:
                        break;
                }

            }

            return finalText;

        }

        class updateUIThread implements Runnable {
            private String msg;

            public updateUIThread(String str) {
                this.msg = str;
            }

            public void run() {
                if (this.msg.trim().length() > 0) {
                    // MainActivity.this.setstatus(this.msg.trim());
                    Toast.makeText(context, this.msg.trim(), Toast.LENGTH_LONG).show();
                }
            }
        }
    }

    public static String formatString(String input) {
        StringBuilder formattedString = new StringBuilder();
        int maxLineLength = 50;

        // Replace commas with a space temporarily for length calculation
        String[] words = input.split(" ");

        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {
            // Check if adding this word would exceed the line length
            if (currentLine.length() + word.length() + 1 > maxLineLength) {
                // If it exceeds, start a new line
                formattedString.append(currentLine.toString().trim()).append("\n");
                currentLine.setLength(0); // Clear current line
            }
            // Add the word (commas and spaces preserved in the output)
            currentLine.append(word).append(" ");
        }

        // Append any remaining content in the current line
        if (currentLine.length() > 0) {
            formattedString.append(currentLine.toString().trim());
        }

        return formattedString.toString();
    }


}