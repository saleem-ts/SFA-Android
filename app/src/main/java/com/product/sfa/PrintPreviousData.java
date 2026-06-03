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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

import static java.lang.Double.parseDouble;
import static java.lang.String.format;

public class PrintPreviousData {
    Context context;
    PrintCallBack callBack;
    OutputStream outStream;
    OutputStream outStream1;

    private arabic682x arabic;

    String pkey,custid;
    String FGSeperate="N";
    int pageno=1;

    Double subtotal=0.0;
    Double subtotalret=0.0;
    Double subtotalfg=0.0;

    Double linetotal=0.0;
    Double linetotalret=0.0;
    Double linetotalfg=0.0;
    Double disc=0.0;
    Double discret=0.0;
    Double discfg=0.0;





    int lineheadercount=0;
    int linetoal=66;    //70
    int lineNumber=0;
    int footerlines=23;  //15+8//21;//25;//23//17//23; //18  //20//11 //15  //13  //14           16   14    40
    int footerlinesinventory=8;  //0+8;
    int footerlinesloadin=15;   //5+10
    int footerlinesloadout=15;  //5+10
    int footerlinesloadoutbad=15; //5+10
    int footerlinesar=16;   //8+8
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


    ArrayList<StockDataModel> vanStockGoodDataModel ;
    ArrayList<BadStockDataModel> vanStockBadDataModel;

    //load in
    LoadHeaderDataModel loadHeaderDataModel;
    ArrayList<LoadInDetailsArrayList> loadDetailsDataModel;
    //load out Good
    LoadOutHeaderDataModel loadOutGoodHeaderDataModel;
    ArrayList<LoadOutDetailsDataModel> loadOutGoodDetailsDataModels;
    //load out bad
    LoadOutBadHeaderDataModel loadOutBadHeaderDataModel;
    ArrayList<LoadOutBadDetailsDataModel> loadOutBadDetailsDataModels;

    private String deviceAddress = "00:16:A4:A3:32:F4";
    //------------------------------------------
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothDevice mDevice = null;
    String macID="",duplicatestatus="",reportname="";

    //printstatus   duplicate or original
    public PrintPreviousData(Context context, String pkey,String custid, Activity activity,String duplicatestatus,String macID,String reportname) {
        this.context = context;
        this.pkey = pkey;
        this.custid = custid;
        this.macID=macID;
        this.duplicatestatus=duplicatestatus;
        this.reportname=reportname;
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



    public interface PrintCallBack {
        void OnSuccessPrinting(String msg);

        void OnErrorPrinting(String msg);
    }

    public void printData() {
        //new Print.ConnectTo().execute(new String[]{deviceAddress, "TestPrint"});
        //macID=PrinterTableAdapter.GetPrinterMacID();
        callBack = (PrintCallBack) context;
        new PrintPreviousData.ConnectTo().execute(new String[]{macID, "TestPrint"});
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
            try {
                arabic = new arabic682x();
                BluetoothDevice device = mBluetoothAdapter.getRemoteDevice(address[0]);
                BluetoothSocket btSocket = device.createRfcommSocketToServiceRecord(Print.MY_UUID);
                String devicename="";
                try {
                    devicename= device.getName();
                }
                catch (Exception ex)
                {
                    DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                    String date = df.format(Calendar.getInstance().getTime());
                    logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                    logFile.generateValueLog("Error: Near by device permission needed,if it is already allowed,then just unallow and set allow");
                    callBack.OnErrorPrinting("Error: Near by device permission needed,if it is already allowed,then just unallow and set allow");
                }
                boolean connected = false;
                int i = 1;
                while (true) {
                    if (i >= 4) {
                        break;
                    }
                    try {
                        btSocket.connect();
                        updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Connected at attempt : " + Integer.toString(i)));
                        connected = true;
                        break;
                    } catch (IOException e) {
                        PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Retrying" + Integer.toString(i)));
                        i++;
                    }
                }
                if (!connected) {
                    PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Unable connect to Socket. Trying InSecure mode.."));
                    try {
                        BluetoothDevice device2 = PrintPreviousData.this.mBluetoothAdapter.getRemoteDevice(address[0]);
                        btSocket = device2.createInsecureRfcommSocketToServiceRecord(Print.MY_UUID);
                        devicename = device2.getName();
                        int i2 = 1;
                        while (true) {
                            if (i2 >= 4) {
                                break;
                            }
                            try {
                                btSocket.connect();
                                PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Connected at attempt : " + Integer.toString(i2)));
                                connected = true;
                                break;
                            } catch (IOException e2) {
                                PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Retrying" + Integer.toString(i2)));
                                i2++;
                            }
                        }
                    } catch (IOException e3) {
                        boolean unused = PrintPreviousData.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:" + address[0] + "\nSocket create failed\nTry again!");
                        callBack.OnErrorPrinting("Error:" + address[0] + "\nSocket create failed\nTry again!");
                        return "Error:" + address[0] + "\nSocket create failed\nTry again!";
                    } catch (IllegalArgumentException e4) {
                        boolean unused2 = PrintPreviousData.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:is not a valid Bluetooth Address");
                        callBack.OnErrorPrinting("Error:is not a valid Bluetooth Address");
                        return "Error:is not a valid Bluetooth Address";
                    }
                }
                if (!connected) {
                    boolean unused3 = PrintPreviousData.this.TaskProgress = false;
                    PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Error:Unable connect to Socket. Try again"));
                    DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                    String date = df.format(Calendar.getInstance().getTime());
                    logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                    logFile.generateValueLog("Error:Unable connect to Socket. Try again");
                    callBack.OnErrorPrinting("Error:Unable connect to Socket. Try again");
                    return "";
                }
                try {
                    outStream = btSocket.getOutputStream();
                    // outStream1 = btSocket.getOutputStream();

                    PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Stream Connected."));
                    PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread(devicename + "\n" + address[0] + " Connected."));
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e5) {
                    }
                    try {
                        if (address[1] == "SetArabic") {
                            PrintPreviousData.this.updateConversationHandler.post(new PrintPreviousData.ConnectTo.updateUIThread("Sending data..."));
                            outStream.write(PrintPreviousData.this.PrinterSet);
                        } else if (address[1].equals("TestPrint")) {

                            //Print.this.updateConversationHandler.post(new Print.ConnectTo.updateUIThread("Sending Test Print..."));

                            if (reportname.equals("InvoiceReportPrevious")) {
                                InvoicePrint();
                            } else if (reportname.equals("VanStockReport")) {
                                VanStockPrint();
                            }
                            else if (reportname.equals("TestPrint")) {
                                outStream.write(newLine);
                                outStream.write(newLine);
                                outStream.write("Test Print.............".getBytes());
                            }
                            else if(reportname.equals("LoadInReport")) {
                                LoadInPrint();
                            }
                            else if(reportname.equals("LoadOutReport")) {
                                LoadOutPrint();
                            }
                            else if(reportname.equals("LoadOutBadReport")) {
                                LoadOutBadPrint();
                            }
                            else if(reportname.equals("ARReport")) {
                                ArPrint();
                            }


                        }
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e6) {
                            boolean unused4 = PrintPreviousData.this.TaskProgress = false;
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
                            boolean unused5 = PrintPreviousData.this.TaskProgress = false;
                        }
                    }
                    if (btSocket != null) {
                        try {
                            btSocket.close();
                        } catch (IOException e8) {
                            //callBack.OnErrorPrinting(e8.getLocalizedMessage());
                        }
                    }
                    boolean unused6 = PrintPreviousData.this.TaskProgress = false;
                    return devicename + " Completed.";
                } catch (IOException e9) {
                    try {
                        btSocket.close();
                        boolean unused7 = PrintPreviousData.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:" + address[0] + "\n" + devicename + "\nError connecting to Socket\nTry again!");
                        callBack.OnErrorPrinting("Error:" + address[0] + "\n" + devicename + "\nError connecting to Socket\nTry again!");
                        return "Error:" + address[0] + "\n" + devicename + "\nError connecting to Socket\nTry again!";
                    } catch (IOException e10) {
                        boolean unused8 = PrintPreviousData.this.TaskProgress = false;
                        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                        String date = df.format(Calendar.getInstance().getTime());
                        logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                        logFile.generateValueLog("Error:" + address[0] + "\n" + devicename + "\nError closing Socket\nTry again!");
                        callBack.OnErrorPrinting("Error:" + address[0] + "\n" + devicename + "\nError closing Socket\nTry again!");
                        return "Error:" + address[0] + "\n" + devicename + "\nError closing Socket\nTry again!";
                    }
                }
            } catch (IOException e11) {
                boolean unused9 = PrintPreviousData.this.TaskProgress = false;
                //Log.d("alert123",e11.getMessage());
                //callBack.OnErrorPrinting("Error:" + address[0] + "\nSocket create failed\nTry again!");
                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                logFile.generateValueLog("Error: Please Enable Bluetooth!..");
                callBack.OnErrorPrinting("Error: Please Enable Bluetooth!..");
                return "Error:" + address[0] + "\nSocket create failed\nTry again!";
            } catch (IllegalArgumentException e12) {
                boolean unused10 = PrintPreviousData.this.TaskProgress = false;
                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("App Crash  priniting 6824    Time: " + date);
                logFile.generateValueLog("Error:is not a valid Address");
                callBack.OnErrorPrinting("Error:is not a valid Address");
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






        public void printLoadInHeader() throws IOException {


            loadHeaderDataModel = new LoadHeaderDataModel();
            loadHeaderDataModel = LoadHeaderTableAdapter.getPDFSingleLoadInData(pkey);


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

            //outStream.write(("                     LOAD IN        ").getBytes());
            outStream.write(("             DAILY LOAD IN  ").getBytes());
            outStream.write(arabic.Convert("تحميل يومي في",false));
            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            outStream.write("LOADIN NO     : ".getBytes());

            outStream.write(getAccurateText(loadHeaderDataModel.getLih_TransID(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("                 ".getBytes());
            outStream.write(getAccurateText("", 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("               ",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(loadHeaderDataModel.getLih_TransID(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("        ".getBytes());
            outStream.write(arabic.Convert("رقم التحميل",false));

            outStream.write(newLine);
            outStream.write("LOADIN DATE   : ".getBytes());
            outStream.write(getAccurateText( loadHeaderDataModel.getCreated_date_time(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("                 ".getBytes());
            outStream.write(getAccurateText("", 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("               ",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText( loadHeaderDataModel.getCreated_date_time(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("     ".getBytes());
            outStream.write(arabic.Convert("تحميل البيانات",false));

            outStream.write(newLine);
            outStream.write("PAGE #        : ".getBytes());
            outStream.write(getAccurateText(String.valueOf(pageno), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("ROUTE# & NAME  : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getRouteCode()+" - "+LoginSharedPref.getRouteName(), 30,0).getBytes());
            //outStream.write("".getBytes());
            outStream.write(arabic.Convert("رمز الطريق واسمه",false));
            outStream.write(newLine);

            outStream.write(getAccurateText("", 39,0).getBytes());
            outStream.write("         ".getBytes());
            outStream.write("SM#  & NAME    : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+" - "+LoginSharedPref.getUserName(), 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز واسم البائع",false));
            outStream.write(newLine);
            //outStream.write(DoubleHighOn);
            //outStream.write(new byte[]{27, 15});
            //outStream.write("DOCUMENT#: 1234567890".getBytes());
            //outStream.write(new byte[]{18});
            //outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            lineheadercount=17;//15;   //12      //18;  //16  //header data count   OLD  13
            outStream.write(new byte[]{18});
        }
        public void LoadInPrint() throws IOException, InterruptedException {
            printLoadInHeader();
            loadDetailsDataModel = new ArrayList<>();
            loadDetailsDataModel.addAll(LoadDetailsTableAdapter.getAllLoadDetails(pkey));
            if (loadDetailsDataModel.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);

                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringLoadIn("-----------------------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});
                //outStream.write(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM  H.PRICE  L.PRICE DISC   NETAMT".getBytes());
                //printString(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM   H.PRICE  L.PRICE DISC   NETAMT");
                outStream.write(boldOn);

                //printString("ITEM NO    ENGLISH DESCRIPTION    ARABIC DESCRIPTION          NET LOAD         NET RET        TRANSFER OUT        NET SALES        FREE QTY        AVAILABLE");
                printStringLoadIn("ITEM #     ENG DESCR.           ARB DESCR.               UOM          OPEN QTY           FRESH QTY          LOADIN QTY          ADJUST QTY    FINAL LOADIN QTY");
                outStream.write(newLine);

                outStream.write(" ".getBytes());

                outStream.write(arabic.Convert("الصنف",false));

                outStream.write("          ".getBytes());

                outStream.write(arabic.Convert("الوصف بالانجليزي",false) );
                outStream.write("        ".getBytes());
                outStream.write(arabic.Convert("الوصف بالعربي",false) );
                outStream.write("    ".getBytes());

                outStream.write(arabic.Convert("الشد",false) );
                outStream.write("        ".getBytes());
                outStream.write(arabic.Convert("فتح الكمية",false) );
                outStream.write("      ".getBytes());
                outStream.write(arabic.Convert("الكمية الطازجة",false) );
                outStream.write("        ".getBytes());
                outStream.write(arabic.Convert("تحميل الكمية",false) );
                outStream.write("          ".getBytes());
                outStream.write(arabic.Convert("ضبط الكمية",false) );

                outStream.write("  ".getBytes());
                outStream.write(arabic.Convert("نهائي تحميل الكمية",false) );
                outStream.write(newLine);

                //printString("   ");
                outStream.write("   ".getBytes());
                outStream.write(arabic.Convert("رقم ",false));
                outStream.write("         ".

                        getBytes());



                outStream.write(boldOff);
                outStream.write(newLine);
                outStream.write(new byte[]{18});
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringLoadIn("-----------------------------------------------------------------------------------------------");
                outStream.write(new byte[]{27, 15});







                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                for (int inv = 0; inv < loadDetailsDataModel.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);
                    Log.d(RouteItemsTableAdapter.getSingleItemCode(loadDetailsDataModel.get(inv).getLid_prd_ID()), "itemid");
                    printStringLoadIn(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(loadDetailsDataModel.get(inv).getLid_prd_ID()),10,0));
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(loadDetailsDataModel.get(inv).getLid_prd_ID()),20,0).getBytes());
                    outStream.write(" ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(loadDetailsDataModel.get(inv).getLid_prd_ID());
                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                    }
//                                    else if(len>20) {
//                                        arbitemname=arbitemname.substring(0,19);
//                                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19);
                        arbitemname=arbitemname.substring(0,20);
                    }
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));

                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("     ".getBytes());

                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(loadDetailsDataModel.get(inv).getLid_prd_ID());
                    outStream.write(getAccurateText(uom,3,2).getBytes());
                    outStream.write("   ".getBytes());

//                    ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_H_UOM()) + " : " +  loadDetailsDataModel.get(0).getLod_EndStock_H_Qty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLod_EndStock_L_Qty(),
//                            ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFresh_HigherQty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_L_UOM()) + " : " +loadDetailsDataModel.get(0).getFresh_LowerQty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getFinal_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFinal_L_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_L_Qty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getAdj_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjHigherQty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getAdj_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjLowerQty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getLI_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getLI_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_L_Qty()};
                    String openhuom="";
                    String openluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getLod_EndStock_H_Qty()),4,2)).getBytes());
                    openhuom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getEndStock_H_UOM());
                    if(openhuom.equals("0"))
                    {
                        openhuom="  ";
                    }
                    outStream.write((" "+openhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getLod_EndStock_L_Qty()),4,2)).getBytes());
                    openluom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getEndStock_L_UOM());
                    if(openluom.equals("0"))
                    {
                        openluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+openluom+"").getBytes());
                    outStream.write("     ".getBytes());


                    String freshhuom="";
                    String freshluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getFresh_HigherQty()),4,2)).getBytes());
                    freshhuom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getFresh_H_UOM());
                    if(freshhuom.equals("0"))
                    {
                        freshhuom="  ";
                    }
                    outStream.write((" "+freshhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getFresh_LowerQty()),4,2)).getBytes());
                    freshluom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getFresh_L_UOM());
                    if(freshluom.equals("0"))

                    {
                        freshluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+freshluom+"").getBytes());
                    outStream.write("     ".getBytes());




                    String lihuom="";
                    String liluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getFinal_H_Qty()),4,2)).getBytes());
                    lihuom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getFinal_H_UOM());
                    if(lihuom.equals("0"))
                    {
                        lihuom="  ";
                    }
                    outStream.write((" "+lihuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getFinal_L_Qty()),4,2)).getBytes());
                    liluom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getFinal_L_UOM());
                    if(liluom.equals("0"))
                    {
                        liluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+liluom+"").getBytes());
                    outStream.write("     ".getBytes());


                    String adjhuom="";
                    String adjluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getLid_AdjHigherQty()),4,2)).getBytes());
                    adjhuom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getAdj_H_UOM());
                    if(adjhuom.equals("0"))
                    {
                        adjhuom="  ";
                    }
                    outStream.write((" "+adjhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getLid_AdjLowerQty()),4,2)).getBytes());
                    adjluom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getAdj_L_UOM());
                    if(adjluom.equals("0"))
                    {
                        adjluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+adjluom+"").getBytes());
                    outStream.write("     ".getBytes());




                    String finlihuom="";
                    String finliluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getLI_H_Qty()),4,2)).getBytes());
                    finlihuom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getLI_H_UOM());
                    if(finlihuom.equals("0"))
                    {
                        finlihuom="  ";
                    }
                    outStream.write((" "+finlihuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadDetailsDataModel.get(inv).getLI_L_Qty()),4,2)).getBytes());
                    finliluom=RouteItemsSelUOMTableAdapter.getUomName(loadDetailsDataModel.get(inv).getLid_prd_ID(),loadDetailsDataModel.get(inv).getLI_L_UOM());
                    if(finliluom.equals("0"))
                    {
                        finliluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+finliluom+"").getBytes());
                    outStream.write("  ".getBytes());



                }
                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printStringLoadIn("-----------------------------------------------------------------------------------------------");


            }





            int balLine =   (linetoal-lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if(footerlinesloadin < balLine  )  {
                for(int k=0; k<(balLine-footerlinesloadin);k++)
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printLoadInFooter();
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
                printLoadInHeader();
                for(int k=0; k<((linetoal-lineheadercount)-footerlinesloadin);k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printLoadInFooter();
                outStream.write(formfeed);
                lineNumber=0;

            }




        }
        public void printLoadInFooter() throws IOException {
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(DoubleHighOn);
            outStream.write(getAccurateText("STORE KEEPER SIGN:................." , 35,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("توقيع حارس المتجر",false));
            outStream.write(getAccurateText("  " , 2,0).getBytes());
            outStream.write(getAccurateText("SALESMAN SIGN: ..............." , 30,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("علامة البائع",false));
            outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            //outStream.write(newLine);
            outStream.write(boldOn);
//            if(printstatus.equals("original")) {
//                outStream.write("                               ORIGINAL".getBytes());
//            }
//            else
//            {
//                outStream.write("                              DUPLICATE".getBytes());
//            }
            outStream.write(boldOff);

            // outStream.write(newLine);
            // outStream.write(newLine);
            /////////////////////////
            // outStream.write(newLine);
            // outStream.write(newLine);
            // outStream.write(formfeed);
        }
        public void printStringLoadIn(String str) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if(lineNumber <(linetoal-lineheadercount)-7){   //7 for preprinted
                outStream.write((str).getBytes());
                lineNumber ++;
            }else{
                outStream.write(newLine);
                outStream.write(("Continue...").getBytes());

                outStream.write(formfeed);
                outStream.write(new byte[]{18});
                lineNumber = 0;
                pageno=pageno+1;
                printLoadInHeader();
                outStream.write(new byte[]{27, 15});
                outStream.write(newLine);
                outStream.write(newLine);
                lineNumber=lineNumber+2;
                outStream.write((str).getBytes());
                lineNumber ++;
            }

        }

        public void printLoadOutHeader() throws IOException, InterruptedException {


            loadOutGoodHeaderDataModel = new LoadOutHeaderDataModel();
            loadOutGoodHeaderDataModel = LoadOutHeaderTableAdapter.getPDFAllLoadOutHeaderData(pkey);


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

            //outStream.write(("                LOAD OUT GOOD        ").getBytes());
            outStream.write(("END OF DAY GOOD STOCK REPORT (LOAD OUT) ").getBytes());
            outStream.write(newLine);
            outStream.write(("                 ").getBytes());
            outStream.write(arabic.Convert("تقرير مخزون جيد في نهاية اليوم",false));
            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            outStream.write("LOADOUT NO    : ".getBytes());
            Thread.sleep(200);
            outStream.write(getAccurateText(loadOutGoodHeaderDataModel.getHeaderId(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("                 ".getBytes());
            outStream.write(getAccurateText("", 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("               ",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(loadOutGoodHeaderDataModel.getHeaderId(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("        ".getBytes());
            outStream.write(arabic.Convert("رقم التحميل",false));

            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("LOADOUT DATE  : ".getBytes());
            outStream.write(getAccurateText( loadOutGoodHeaderDataModel.getCreate_date_time(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("                 ".getBytes());
            outStream.write(getAccurateText("", 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("               ",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText( loadOutGoodHeaderDataModel.getCreate_date_time(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("     ".getBytes());
            outStream.write(arabic.Convert("تحميل البيانات",false));

            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("PAGE #        : ".getBytes());
            outStream.write(getAccurateText(String.valueOf(pageno), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("ROUTE# & NAME  : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getRouteCode()+" - "+LoginSharedPref.getRouteName(), 30,0).getBytes());
            //outStream.write("".getBytes());
            outStream.write(arabic.Convert("رمز الطريق واسمه",false));
            outStream.write(newLine);

            outStream.write(getAccurateText("", 39,0).getBytes());
            outStream.write("         ".getBytes());
            outStream.write("SM#  & NAME    : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+" - "+LoginSharedPref.getUserName(), 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز واسم البائع",false));
            outStream.write(newLine);
            Thread.sleep(200);
            //outStream.write(DoubleHighOn);
            //outStream.write(new byte[]{27, 15});
            //outStream.write("DOCUMENT#: 1234567890".getBytes());
            //outStream.write(new byte[]{18});
            //outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            lineheadercount=18;   //12        //18;  //16  //header data count   OLD  13
            outStream.write(new byte[]{18});
        }
        public void LoadOutPrint() throws IOException, InterruptedException {
            printLoadOutHeader();
            loadOutGoodDetailsDataModels = new ArrayList<>();
            loadOutGoodDetailsDataModels.addAll(LoadOutDetailsTableAdapter.getPDFAllLoadOutGdStkData(pkey));
            if (loadOutGoodDetailsDataModels.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                Thread.sleep(200);
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringLoadOut("-----------------------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});
                //outStream.write(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM  H.PRICE  L.PRICE DISC   NETAMT".getBytes());
                //printString(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM   H.PRICE  L.PRICE DISC   NETAMT");
                outStream.write(boldOn);

                //printString("ITEM NO    ENGLISH DESCRIPTION    ARABIC DESCRIPTION          NET LOAD         NET RET        TRANSFER OUT        NET SALES        FREE QTY        AVAILABLE");
                printStringLoadOut("ITEM #     ENG DESCR.             ARB DESCR.             UOM       CURR. STOCK           END STOCK             OFFLOAD        VARIANCE QTY");


                outStream.write(newLine);
                outStream.write(" ".getBytes());

                outStream.write(arabic.Convert("الصنف",false));

                outStream.write("          ".

                        getBytes());


                outStream.write(arabic.Convert("الوصف بالانجليزي",false));
                outStream.write("        ".

                        getBytes());
                outStream.write(arabic.Convert("الوصف بالعربي",false));
                outStream.write("    ".

                        getBytes());
                outStream.write(arabic.Convert("الشد",false));
                outStream.write("    ".

                        getBytes());



                outStream.write(arabic.Convert("المخزون الحالي",false) );
                outStream.write("       ".getBytes());
                outStream.write(arabic.Convert("نهاية المخزون",false) );
                outStream.write("               ".getBytes());
                outStream.write(arabic.Convert("تفريغ",false) );
                outStream.write("      ".getBytes());
                outStream.write(arabic.Convert("الكمية التباين",false) );

                outStream.write(newLine);

                //printString("   ");
                outStream.write("   ".getBytes());
                outStream.write(arabic.Convert("رقم ",false));



                outStream.write(boldOff);
                outStream.write(newLine);
                outStream.write(new byte[]{18});
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringLoadOut("-----------------------------------------------------------------------------------------------");
                outStream.write(new byte[]{27, 15});







                //int inv = 0;
                //outStream.write(new byte[]{27, 15});
                Thread.sleep(200);
                for (int inv = 0; inv < loadOutGoodDetailsDataModels.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);
                    Log.d(RouteItemsTableAdapter.getSingleItemCode(loadOutGoodDetailsDataModels.get(inv).getItem_id()), "itemid");
                    printStringLoadOut(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(loadOutGoodDetailsDataModels.get(inv).getItem_id()),10,0));
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(loadOutGoodDetailsDataModels.get(inv).getItem_id()),20,0).getBytes());
                    outStream.write(" ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(loadOutGoodDetailsDataModels.get(inv).getItem_id());
                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                    }
//                                    else if(len>20) {
//                                        arbitemname=arbitemname.substring(0,19);
//                                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19);
                        arbitemname=arbitemname.substring(0,20);
                    }
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));

                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("     ".getBytes());

                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(loadOutGoodDetailsDataModels.get(inv).getItem_id());
                    outStream.write(getAccurateText(uom,3,2).getBytes());
                    outStream.write("   ".getBytes());

//                    ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_H_UOM()) + " : " +  loadDetailsDataModel.get(0).getLod_EndStock_H_Qty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLod_EndStock_L_Qty(),
//                            ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFresh_HigherQty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_L_UOM()) + " : " +loadDetailsDataModel.get(0).getFresh_LowerQty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getFinal_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFinal_L_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_L_Qty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getAdj_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjHigherQty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getAdj_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjLowerQty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getLI_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getLI_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_L_Qty()};
                    String currhuom="";
                    String currluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getCurr_stk_case_qty()),4,2)).getBytes());
                    currhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getCurr_stk_case_uom());
                    if(currhuom.equals("0"))
                    {
                        currhuom="  ";
                    }
                    outStream.write((" "+currhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getCurr_stk_piece_qty()),4,2)).getBytes());
                    currluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getCurr_stk_piece_uom());
                    if(currluom.equals("0"))
                    {
                        currluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+currluom+"").getBytes());
                    outStream.write("     ".getBytes());


                    String endhuom="";
                    String endluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getEnd_Stk_case_qty()),4,2)).getBytes());
                    endhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getEnd_Stk_case_uom());
                    if(endhuom.equals("0"))
                    {
                        endhuom="  ";
                    }
                    outStream.write((" "+endhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getEnd_Stk_piece_qty()),4,2)).getBytes());
                    endluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getEnd_Stk_piece_uom());
                    if(endluom.equals("0"))

                    {
                        endluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+endluom+"").getBytes());
                    outStream.write("     ".getBytes());




                    String offhuom="";
                    String offluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getOffload_case_qty()),4,2)).getBytes());
                    offhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getOffload_case_uom());
                    if(offhuom.equals("0"))
                    {
                        offhuom="  ";
                    }
                    outStream.write((" "+offhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getOffload_piece_qty()),4,2)).getBytes());
                    offluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getOffload_piece_uom());
                    if(offluom.equals("0"))
                    {
                        offluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+offluom+"").getBytes());
                    outStream.write("     ".getBytes());


                    String adjhuom="";
                    String adjluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getAdj_case_qty()),4,2)).getBytes());
                    adjhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getAdj_case_uom());
                    if(adjhuom.equals("0"))
                    {
                        adjhuom="  ";
                    }
                    outStream.write((" "+adjhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getAdj_piece_qty()),4,2)).getBytes());
                    adjluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getAdj_piece_uom());
                    if(adjluom.equals("0"))
                    {
                        adjluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+adjluom+"").getBytes());
                    outStream.write("     ".getBytes());



//
//                    String balhuom="";
//                    String balluom="";
//                    outStream.write((""+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getBal_stk_case_qty()),4,2)).getBytes());
//                    balhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getBal_stk_case_uom());
//                    if(balhuom.equals("0"))
//                    {
//                        balhuom="  ";
//                    }
//                    outStream.write((" "+balhuom+"").getBytes());
//
//                    outStream.write((" "+getAccurateText(String.valueOf(loadOutGoodDetailsDataModels.get(inv).getBal_stk_piece_qty()),4,2)).getBytes());
//                    balluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getBal_stk_piece_uom());
//                    if(balluom.equals("0"))
//                    {
//                        balluom="  ";
//                    }
//                    outStream.write("".getBytes());
//                    outStream.write((" "+balluom+"").getBytes());
//                    outStream.write("  ".getBytes());

                    Thread.sleep(200);

                }
                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printStringLoadOut("-----------------------------------------------------------------------------------------------");
                Thread.sleep(200);

            }




            int balLine =   (linetoal-lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if(footerlinesloadout < balLine  )  {
                for(int k=0; k<(balLine-footerlinesloadout);k++)
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printLoadOutFooter();;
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
                printLoadOutHeader();
                for(int k=0; k<((linetoal-lineheadercount)-footerlinesloadout);k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printLoadOutFooter();
                outStream.write(formfeed);
                lineNumber=0;

            }




        }
        public void printLoadOutFooter() throws IOException {
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(DoubleHighOn);
            outStream.write(getAccurateText("STORE KEEPER SIGN:................." , 35,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("توقيع حارس المتجر",false));
            outStream.write(getAccurateText("  " , 2,0).getBytes());
            outStream.write(getAccurateText("SALESMAN SIGN: ..............." , 30,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("علامة البائع",false));
            outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            //outStream.write(newLine);
            outStream.write(boldOn);
//            if(printstatus.equals("original")) {
//                outStream.write("                               ORIGINAL".getBytes());
//            }
//            else
//            {
//                outStream.write("                              DUPLICATE".getBytes());
//            }
            outStream.write(boldOff);

        }
        public void printStringLoadOut(String str) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if(lineNumber <(linetoal-lineheadercount)-7){
                outStream.write((str).getBytes());
                lineNumber ++;
            }else{
                outStream.write(newLine);
                outStream.write(("Continue...").getBytes());

                outStream.write(formfeed);
                outStream.write(new byte[]{18});
                lineNumber = 0;
                pageno=pageno+1;
                printLoadOutHeader();;
                outStream.write(new byte[]{27, 15});
                outStream.write(newLine);
                outStream.write(newLine);
                lineNumber=lineNumber+2;
                outStream.write((str).getBytes());
                lineNumber ++;
            }

        }


        public void printLoadOutBadHeader() throws IOException {


            loadOutBadHeaderDataModel = new LoadOutBadHeaderDataModel();
            loadOutBadHeaderDataModel = LoadOutBadHeaderTableAdapter.getPDFAllLoadOutHeaderData(pkey);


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

            outStream.write(("END OF DAY BAD STOCK REPORT (LOAD OUT)  ").getBytes());
            outStream.write(newLine);
            outStream.write(("            ").getBytes());
            outStream.write(arabic.Convert("تقرير تحميل نهاية اليوم سيئ للمخزون",false));
            outStream.write(boldOff);
            outStream.write(new byte[]{27, 87, 0});
            outStream.write(DoubleHighOff);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            outStream.write("LOADOUT NO    : ".getBytes());

            outStream.write(getAccurateText(loadOutBadHeaderDataModel.getHeaderId(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("                 ".getBytes());
            outStream.write(getAccurateText("", 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("               ",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(loadOutBadHeaderDataModel.getHeaderId(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("        ".getBytes());
            outStream.write(arabic.Convert("رقم التحميل",false));

            outStream.write(newLine);
            outStream.write("LOADOUT DATE  : ".getBytes());
            outStream.write(getAccurateText( loadOutBadHeaderDataModel.getCreate_date_time(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("                 ".getBytes());
            outStream.write(getAccurateText("", 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("               ",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText( loadOutBadHeaderDataModel.getCreate_date_time(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("     ".getBytes());
            outStream.write(arabic.Convert("تحميل البيانات",false));

            outStream.write(newLine);
            outStream.write("PAGE #        : ".getBytes());
            outStream.write(getAccurateText(String.valueOf(pageno), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("ROUTE# & NAME  : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getRouteCode()+" - "+LoginSharedPref.getRouteName(), 30,0).getBytes());
            //outStream.write("".getBytes());
            outStream.write(arabic.Convert("رمز الطريق واسمه",false));
            outStream.write(newLine);

            outStream.write(getAccurateText("", 39,0).getBytes());
            outStream.write("         ".getBytes());
            outStream.write("SM#  & NAME    : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+" - "+LoginSharedPref.getUserName(), 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز واسم البائع",false));
            outStream.write(newLine);
            //outStream.write(DoubleHighOn);
            //outStream.write(new byte[]{27, 15});
            //outStream.write("DOCUMENT#: 1234567890".getBytes());
            //outStream.write(new byte[]{18});
            //outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            lineheadercount=18;    //17       //18;  //16  //header data count   OLD  13
            outStream.write(new byte[]{18});
        }
        public void LoadOutBadPrint() throws IOException, InterruptedException {
            printLoadOutBadHeader();
            loadOutBadDetailsDataModels = new ArrayList<>();
            loadOutBadDetailsDataModels.addAll(LoadOutBadDetailsTableAdapter.getPDFAllLoadOutBdStkData(pkey));
            if (loadOutBadDetailsDataModels.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);

                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringLoadOutBad("-----------------------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});
                //outStream.write(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM  H.PRICE  L.PRICE DISC   NETAMT".getBytes());
                //printString(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM   H.PRICE  L.PRICE DISC   NETAMT");
                outStream.write(boldOn);


                //printString("ITEM NO    ENGLISH DESCRIPTION    ARABIC DESCRIPTION          NET LOAD         NET RET        TRANSFER OUT        NET SALES        FREE QTY        AVAILABLE");
                printStringLoadOutBad("ITEM #     ENG DESCR.             ARB DESCR.             UOM       CURR. STOCK           END STOCK             OFFLOAD        VARIANCE QTY");


                outStream.write(newLine);
                outStream.write(" ".getBytes());

                outStream.write(arabic.Convert("الصنف",false));

                outStream.write("          ".

                        getBytes());


                outStream.write(arabic.Convert("الوصف بالانجليزي",false));
                outStream.write("        ".

                        getBytes());
                outStream.write(arabic.Convert("الوصف بالعربي",false));
                outStream.write("    ".

                        getBytes());
                outStream.write(arabic.Convert("الشد",false));
                outStream.write("    ".

                        getBytes());



                outStream.write(arabic.Convert("المخزون الحالي",false) );
                outStream.write("       ".getBytes());
                outStream.write(arabic.Convert("نهاية المخزون",false) );
                outStream.write("               ".getBytes());
                outStream.write(arabic.Convert("تفريغ",false) );
                outStream.write("      ".getBytes());
                outStream.write(arabic.Convert("الكمية التباين",false) );

                outStream.write(newLine);

                //printString("   ");
                outStream.write("   ".getBytes());
                outStream.write(arabic.Convert("رقم ",false));
                outStream.write(boldOff);
                outStream.write(newLine);
                outStream.write(new byte[]{18});
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringLoadOutBad("-----------------------------------------------------------------------------------------------");
                outStream.write(new byte[]{27, 15});







                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                for (int inv = 0; inv < loadOutBadDetailsDataModels.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);
                    Log.d(RouteItemsTableAdapter.getSingleItemCode(loadOutBadDetailsDataModels.get(inv).getItem_id()), "itemid");
                    printStringLoadOutBad(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(loadOutBadDetailsDataModels.get(inv).getItem_id()),10,0));
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(loadOutBadDetailsDataModels.get(inv).getItem_id()),20,0).getBytes());
                    outStream.write(" ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(loadOutBadDetailsDataModels.get(inv).getItem_id());
                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                    }
//                                    else if(len>20) {
//                                        arbitemname=arbitemname.substring(0,19);
//                                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19);
                        arbitemname=arbitemname.substring(0,20);
                    }
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));

                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("     ".getBytes());

                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(loadOutBadDetailsDataModels.get(inv).getItem_id());
                    outStream.write(getAccurateText(uom,3,2).getBytes());
                    outStream.write("   ".getBytes());

//                    ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_H_UOM()) + " : " +  loadDetailsDataModel.get(0).getLod_EndStock_H_Qty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getEndStock_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLod_EndStock_L_Qty(),
//                            ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFresh_HigherQty() + "/" +  ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFresh_L_UOM()) + " : " +loadDetailsDataModel.get(0).getFresh_LowerQty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getFinal_H_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getFinal_L_UOM()) + " : " + loadDetailsDataModel.get(0).getFinal_L_Qty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getAdj_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjHigherQty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getAdj_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLid_AdjLowerQty(),
//                            ItemsUOMTableAdapter.getSingleUomName( loadDetailsDataModel.get(0).getLI_H_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_H_Qty() + "/" + ItemsUOMTableAdapter.getSingleUomName(loadDetailsDataModel.get(0).getLI_L_UOM()) + " : " + loadDetailsDataModel.get(0).getLI_L_Qty()};
                    String currhuom="";
                    String currluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getCurr_stk_case_qty()),4,2)).getBytes());
                    currhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getCurr_stk_case_uom());
                    if(currhuom.equals("0"))
                    {
                        currhuom="  ";
                    }
                    outStream.write((" "+currhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getCurr_stk_piece_qty()),4,2)).getBytes());
                    currluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getCurr_stk_piece_uom());
                    if(currluom.equals("0"))
                    {
                        currluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+currluom+"").getBytes());
                    outStream.write("     ".getBytes());


                    String endhuom="";
                    String endluom="";
                    outStream.write((""+getAccurateText("0",4,2)).getBytes());
                    //endhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getEnd_Stk_case_uom());
                    //if(endhuom.equals("0"))
                    //{
                    endhuom="  ";
                    //}
                    outStream.write((" "+endhuom+"").getBytes());

                    outStream.write((" "+getAccurateText("0",4,2)).getBytes());
                    //endluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutGoodDetailsDataModels.get(inv).getItem_id(),loadOutGoodDetailsDataModels.get(inv).getEnd_Stk_piece_uom());
                    //if(endluom.equals("0"))

                    //{
                    endluom="  ";
                    //}
                    outStream.write("".getBytes());
                    outStream.write((" "+endluom+"").getBytes());
                    outStream.write("     ".getBytes());




                    String offhuom="";
                    String offluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getOffload_case_qty()),4,2)).getBytes());
                    offhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getOffload_case_uom());
                    if(offhuom.equals("0"))
                    {
                        offhuom="  ";
                    }
                    outStream.write((" "+offhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getOffload_piece_qty()),4,2)).getBytes());
                    offluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getOffload_piece_uom());
                    if(offluom.equals("0"))
                    {
                        offluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+offluom+"").getBytes());
                    outStream.write("     ".getBytes());


                    String adjhuom="";
                    String adjluom="";
                    outStream.write((""+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getAdj_case_qty()),4,2)).getBytes());
                    adjhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getAdj_case_uom());
                    if(adjhuom.equals("0"))
                    {
                        adjhuom="  ";
                    }
                    outStream.write((" "+adjhuom+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getAdj_piece_qty()),4,2)).getBytes());
                    adjluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getAdj_piece_uom());
                    if(adjluom.equals("0"))
                    {
                        adjluom="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+adjluom+"").getBytes());
                    outStream.write("     ".getBytes());




//                    String balhuom="";
//                    String balluom="";
//                    outStream.write((""+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getBal_stk_case_qty()),4,2)).getBytes());
//                    balhuom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getBal_stk_case_uom());
//                    if(balhuom.equals("0"))
//                    {
//                        balhuom="  ";
//                    }
//                    outStream.write((" "+balhuom+"").getBytes());
//
//                    outStream.write((" "+getAccurateText(String.valueOf(loadOutBadDetailsDataModels.get(inv).getBal_stk_piece_qty()),4,2)).getBytes());
//                    balluom=RouteItemsSelUOMTableAdapter.getUomName(loadOutBadDetailsDataModels.get(inv).getItem_id(),loadOutBadDetailsDataModels.get(inv).getBal_stk_piece_uom());
//                    if(balluom.equals("0"))
//                    {
//                        balluom="  ";
//                    }
//                    outStream.write("".getBytes());
//                    outStream.write((" "+balluom+"").getBytes());
//                    outStream.write("  ".getBytes());



                }
                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printStringLoadOutBad("-----------------------------------------------------------------------------------------------");


            }




            int balLine =   (linetoal-lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if(footerlinesloadoutbad < balLine  )  {
                for(int k=0; k<(balLine-footerlinesloadoutbad);k++)
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printLoadOutBadFooter();;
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
                printLoadOutBadHeader();
                for(int k=0; k<((linetoal-lineheadercount)-footerlinesloadoutbad);k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printLoadOutBadFooter();
                outStream.write(formfeed);
                lineNumber=0;

            }




        }
        public void printLoadOutBadFooter() throws IOException {
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(DoubleHighOn);
            outStream.write(getAccurateText("STORE KEEPER SIGN:................." , 35,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("توقيع حارس المتجر",false));
            outStream.write(getAccurateText("  " , 2,0).getBytes());
            outStream.write(getAccurateText("SALESMAN SIGN: ..............." , 30,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("علامة البائع",false));
            outStream.write(DoubleHighOff);
            //outStream.write(newLine);
            //outStream.write(newLine);
            outStream.write(boldOn);
//            if(printstatus.equals("original")) {
//                outStream.write("                               ORIGINAL".getBytes());
//            }
//            else
//            {
//                outStream.write("                              DUPLICATE".getBytes());
//            }
            outStream.write(boldOff);

        }
        public void printStringLoadOutBad(String str) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if(lineNumber <(linetoal-lineheadercount)-7){
                outStream.write((str).getBytes());
                lineNumber ++;
            }else{
                outStream.write(newLine);
                outStream.write(("Continue...").getBytes());

                outStream.write(formfeed);
                outStream.write(new byte[]{18});
                lineNumber = 0;
                pageno=pageno+1;
                printLoadOutBadHeader();
                outStream.write(new byte[]{27, 15});
                outStream.write(newLine);
                outStream.write(newLine);
                lineNumber=lineNumber+2;
                outStream.write((str).getBytes());
                lineNumber ++;
            }

        }

        public void printArHeader() throws IOException, InterruptedException {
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
        public void ArPrint() throws IOException, InterruptedException {
            printArHeader();



            double amountpaid = 0.0;
            double finalbalanceamount = 0.0;


            arCollectionDetailDataModels = new ArrayList<>();
            arCollectionDetailDataModels.addAll(ARCollectionDetailTableAdapter.getPDFAllArCollectionDetailData(pkey));
            outStream.write(newLine);
            outStream.write(newLine);
            lineNumber=lineNumber+2;
            Thread.sleep(200);
            outStream.write(getAccurateText("PREVIOUS OUTSTANDING BALANCE : ", 31, 0).getBytes());

            outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(arCollectionHeaderDataModel.getTotalBalanceAmount())+Double.parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount())), 9, 2)).getBytes());

            outStream.write(getAccurateText("          ", 19, 0).getBytes());
            outStream.write(arabic.Convert("رصيد مميز سابق", false));
            if (arCollectionDetailDataModels.size() > 0) {

                //outStream.write(newLine);
                //outStream.write(newLine);

                outStream.write(newLine);
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringAr("-----------------------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});
                //outStream.write(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM  H.PRICE  L.PRICE DISC   NETAMT".getBytes());
                //printString(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM   H.PRICE  L.PRICE DISC   NETAMT");
                outStream.write(boldOn);
                Thread.sleep(200);
                printStringAr("");
                outStream.write(arabic.Convert("رقم الفاتورة", false));

                outStream.write("           ".getBytes());

                outStream.write(arabic.Convert("تاريخ الفاتورة", false));
                outStream.write("                ".getBytes());
                outStream.write(arabic.Convert("قيمة الفاتورة", false));
                outStream.write("              ".getBytes());
                outStream.write(arabic.Convert("رصيد الفاتورة", false));
                outStream.write("       ".getBytes());
                outStream.write(arabic.Convert("المبلغ المدفوع", false));
                outStream.write("    ".getBytes());
                outStream.write(arabic.Convert("رصيد الفاتورة النهائية", false));


                outStream.write(newLine);
                //printStringInventory("ITEM NO    ENGLISH DESCRIPTION    ARABIC DESCRIPTION          NET LOAD         NET RET        TRANSFER OUT        NET SALES        FREE QTY        AVAILABLE");
                printStringAr("INVOICE NO	       INVOICE DATE	               INVOICE AMT            INVOICE BALANCE	       AMOUNT PAID     FINAL INVOICE BALANCE");
                outStream.write(boldOff);
                outStream.write(newLine);
                outStream.write(new byte[]{18});
                //outStream.write(" ------------------------------------------------------------------------------".getBytes());
                printStringAr("-----------------------------------------------------------------------------------------------");
                outStream.write(new byte[]{27, 15});
                Thread.sleep(200);


                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                for (int inv = 0; inv < arCollectionDetailDataModels.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);

                    Log.d(RouteItemsTableAdapter.getSingleItemCode(arCollectionDetailDataModels.get(inv).getInvNumber()), "itemid");
                    printStringAr(getAccurateText(arCollectionDetailDataModels.get(inv).getInvNumber(), 22, 0));
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(arCollectionDetailDataModels.get(inv).getInvDate(), 22, 0).getBytes());
                    outStream.write("            ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getInvAmt())), 9, 2)).getBytes());
                    outStream.write("                  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt())), 9, 2)).getBytes());
                    outStream.write("            ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt())), 9, 2)).getBytes());
                    outStream.write("                 ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt()) - parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt())), 9, 2)).getBytes());
                    amountpaid = amountpaid + parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt());
                    finalbalanceamount = finalbalanceamount + (parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt()) - parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt()));
                    Thread.sleep(200);


                }
                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printStringAr("-----------------------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 15});
                //printStringAr("                                                                                                           TOTAL             ");
                printStringAr("                                                                                 TOTAL                  ");
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amountpaid), 10, 2)).getBytes());
                outStream.write("                ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", finalbalanceamount), 10, 2)).getBytes());

                outStream.write(new byte[]{18});
                outStream.write(boldOff);

            }


            outStream.write(newLine);
            outStream.write(newLine);
            lineNumber=lineNumber+2;

            Thread.sleep(200);
            outStream.write(getAccurateText("MODE OF PAYMENT              : ", 31, 0).getBytes());
            String payment = "";
            if (arCollectionHeaderDataModel.getCashSubType().equals("HC") || arCollectionHeaderDataModel.getCashSubType().equals("OP") || arCollectionHeaderDataModel.getCashSubType().equals("POS")) {
                payment = "CASH -" + arCollectionHeaderDataModel.getCashSubType();
            } else {
                payment = "CHEQUE";
            }
            outStream.write((getAccurateText(payment, 31, 0)).getBytes());
            outStream.write(getAccurateText(" ", 18, 0).getBytes());
            outStream.write(arabic.Convert("طريقة الدفع", false));
            outStream.write(newLine);
            lineNumber=lineNumber+1;

            if (!arCollectionHeaderDataModel.getChequeNo().equals(""))
            {
                Thread.sleep(200);
                outStream.write(newLine);
                printStringAr("-----------------------------------------------------------------------------------------------");
                outStream.write(newLine);
                outStream.write(new byte[]{27, 15});
                outStream.write(boldOn);
                printStringAr("CHEQUE NO	       CHEQUE DATE	               BANK                           CHEQUE AMT");
                outStream.write(boldOff);
                outStream.write(newLine);
                outStream.write(new byte[]{18});
                printStringAr("-----------------------------------------------------------------------------------------------");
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
                printStringAr("-----------------------------------------------------------------------------------------------");


            }

            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);

            Thread.sleep(200);
            outStream.write(getAccurateText("AR AMOUNT                    : ", 31, 0).getBytes());

            outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount())), 9, 2)).getBytes());

            outStream.write(getAccurateText(" ", 9, 0).getBytes());
            outStream.write(arabic.Convert("المبلغ المسترد من الحساب", false));


            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText("CURRENT OUTSTANDING BALANCE  : ", 31, 0).getBytes());

            outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", ARCollectionTableMasterAdapter.GetCurrentOutstanding(custid)), 9, 2)).getBytes());

            outStream.write(getAccurateText(" ", 20, 0).getBytes());
            outStream.write(arabic.Convert("الرصيد الحالي", false));
            outStream.write(newLine);

            lineNumber=lineNumber+5;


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
            outStream.write(DoubleHighOn);
            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(getAccurateText("SALESMAN SIGN: ................" , 31,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("بودنملا عيقوت",false));
            outStream.write(getAccurateText("  " , 2,0).getBytes());
            outStream.write(getAccurateText("CUSTOMER SIGN & STAMP: ..........." , 35,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("ليمعلا متخو عيقوت",false));
            //outStream.write("                                               SIGNATURE / STORE STAMP".getBytes());
            //SIGNATURE / STORE STAMP".getBytes());
            outStream.write(DoubleHighOff);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(boldOn);
            if(duplicatestatus.equals("N")) {
                outStream.write("                                      ORIGINAL".getBytes());
                ARCollectionHeaderTableAdapter.updateDuplicateStatus(pkey);
            }
            else
            {
                outStream.write("                                     DUPLICATE".getBytes());
            }

            ar_list = ARCollectionHeaderTableAdapter.getPrintingStatusDatas(pkey);
            ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
            for (int i = 0; i < ar_list.size(); i++) {
                ARCollectionHeaderDataModel list = new ARCollectionHeaderDataModel();
                list.setArh_ID(String.valueOf(pkey));
                list.setArCollectionID(ar_list.get(i).getArCollectionID());
                list.setOldDuplicateStatus(duplicatestatus);
                list.setNewDuplicateStatus(ar_list.get(i).getNewDuplicateStatus());
                list.setPrinterName("6824");
                list.setCreatedDateTime(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                if(duplicatestatus.equals("N")){
                    list.setOrgDupStatus("O");
                }else {
                    list.setOrgDupStatus("D");
                }
                model.add(list);
            }
            ArPrintingStatusTableAdapter.insertAllPrintingData(model);

            outStream.write(boldOff);

            // outStream.write(newLine);
            // outStream.write(newLine);
            /////////////////////////
            // outStream.write(newLine);
            // outStream.write(newLine);
            // outStream.write(formfeed);
        }
        public void printStringAr(String str) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if(lineNumber <(linetoal-lineheadercount)-7){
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
            String paymenttype="";
            String paymenttypearb="";
            FGSeperate=invHeaderDataModel.getFgseperate();
            if(invHeaderDataModel.getPayment_type().equals("CR"))
            {
                paymenttype="CREDIT";
                paymenttypearb="الإئتمان";
                //paymenttypearb="بيع بالأجــــل";

            }
            else
            {
                paymenttype="CASH";
                paymenttypearb="السيولة النقدية";
            }
            String invoicear="فاتورة";
            Thread.sleep(200);
            outStream.write(("         "+paymenttype+" INVOICE    ").getBytes());
            outStream.write(arabic.Convert(paymenttypearb,false));
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert(invoicear,false));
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
            String arbitemname="";//cusModel.getGroupNameArabic();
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
            //outStream.write("         ".getBytes());
            //outStream.write(arabic.Convert("اسم الزبون",false));
            outStream.write("         ".getBytes());
            outStream.write(arabic.Convert("اسم العميل",false));
            outStream.write(newLine);
            Thread.sleep(200);
            //cusModel.getCus_Address().substring(0, Math.min(cusModel.getCus_Address().length(), 30));
            outStream.write("CUSTOMER BRN # : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,0).getBytes());
            outStream.write(getAccurateText("", 6,0).getBytes());


            outStream.write(getAccurateText("       START TIME : ", 20,0).getBytes());
            outStream.write(getAccurateText(CustomerVisitStatusTableAdapter.getStartTime(invHeaderDataModel.getTransactionID()), 5,0).getBytes());
            outStream.write(getAccurateText(" END TIME : ", 13,0).getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getTransactionTime(), 5,0).getBytes());

            outStream.write("        ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,2).getBytes());
            outStream.write(" : ".getBytes());
            //outStream.write("     ".getBytes());
            //outStream.write(arabic.Convert("كود فرع العميل",false));
            outStream.write("          ".getBytes());
            outStream.write(arabic.Convert("كود الفرع",false));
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
            //outStream.write("     ".getBytes());
            //outStream.write(arabic.Convert("اسم فرع العميل",false));
            outStream.write("          ".getBytes());
            outStream.write(arabic.Convert("اسم الفرع",false));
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
            ///////////////////////
            outStream.write("INVOICE #      : ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber(), 30, 0).getBytes());

            //outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber()+" ("+invHeaderDataModel.getAltinvnumber()+")", 30, 0).getBytes());

            outStream.write("  ".getBytes());
            outStream.write(getAccurateText("", 58,0).getBytes());
            outStream.write("     ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("       ".getBytes());
            outStream.write(arabic.Convert("رقم الفاتورة",false));

            //DateTimeModel model = new DateTimeModel();
            //model.setValue(invHeaderDataModel.getCreatedDateTime());
            //model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            //model.setToFormat(DateTimeModel.DD_MM_YYYY);
            outStream.write(newLine);
            Thread.sleep(200);
            //////////////////////////////

            outStream.write("INVOICE # (KFH): ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getAltinvnumber(), 30, 0).getBytes());

            //outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber()+" ("+invHeaderDataModel.getAltinvnumber()+")", 30, 0).getBytes());

            outStream.write("  ".getBytes());
            outStream.write("CUST CATG      : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCat_NAME(), 30,0).getBytes());
            outStream.write("     ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("فئة العملاء",false));
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getAltinvnumber(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write(" (KFH) ".getBytes());
            outStream.write(arabic.Convert("رقم الفاتورة",false));

            //DateTimeModel model = new DateTimeModel();
            //model.setValue(invHeaderDataModel.getCreatedDateTime());
            //model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            //model.setToFormat(DateTimeModel.DD_MM_YYYY);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("INVOICE DATE   : ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getCreatedDateTime(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("SM#  & NAME    : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+" - "+LoginSharedPref.getUserName(), 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز واسم البائع",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getCreatedDateTime(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("     ".getBytes());
            outStream.write(arabic.Convert("تاريخ الفاتورة",false));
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
            lineheadercount=22;    //21     //18;  //16  //header data count   OLD  13
            outStream.write(new byte[]{18});
        }
        public void printInvoiceHeaderFGOnly() throws IOException, InterruptedException {
            invHeaderDataModel = new SalesHeaderDataModel();
            invHeaderDataModel = InvoiceHeaderTableAdapter.getPDFSingleSalesHeaderData(pkey);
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
            String paymenttype="";
            String paymenttypearb="";
            FGSeperate=invHeaderDataModel.getFgseperate();
            if(invHeaderDataModel.getPayment_type().equals("CR"))
            {
                paymenttype="CREDIT";
                paymenttypearb="الإئتمان";
                //paymenttypearb="بيع بالأجــــل";

            }
            else
            {
                paymenttype="CASH";
                paymenttypearb="السيولة النقدية";
            }
            String invoicear="فاتورة";
            Thread.sleep(200);
            outStream.write(("         "+paymenttype+" INVOICE    ").getBytes());
            outStream.write(arabic.Convert(paymenttypearb,false));
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert(invoicear,false));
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
            //outStream.write("         ".getBytes());
            //outStream.write(arabic.Convert("اسم الزبون",false));
            outStream.write("         ".getBytes());
            outStream.write(arabic.Convert("اسم العميل",false));
            outStream.write(newLine);
            Thread.sleep(200);
            //cusModel.getCus_Address().substring(0, Math.min(cusModel.getCus_Address().length(), 30));
            outStream.write("CUSTOMER BRN # : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,0).getBytes());
            outStream.write(getAccurateText("", 6,0).getBytes());


            outStream.write(getAccurateText("       START TIME : ", 20,0).getBytes());
            outStream.write(getAccurateText(CustomerVisitStatusTableAdapter.getStartTime(invHeaderDataModel.getTransactionID()), 5,0).getBytes());
            outStream.write(getAccurateText(" END TIME : ", 13,0).getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getTransactionTime(), 5,0).getBytes());

            outStream.write("        ".getBytes());
            outStream.write(getAccurateText(cusModel.getCus_Code(), 30,2).getBytes());
            outStream.write(" : ".getBytes());
            //outStream.write("     ".getBytes());
            //outStream.write(arabic.Convert("كود فرع العميل",false));
            outStream.write("          ".getBytes());
            outStream.write(arabic.Convert("كود الفرع",false));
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
            //outStream.write("     ".getBytes());
            //outStream.write(arabic.Convert("اسم فرع العميل",false));
            outStream.write("          ".getBytes());
            outStream.write(arabic.Convert("اسم الفرع",false));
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
            ///////////////////////
            outStream.write("INVOICE #      : ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber()+"F", 30, 0).getBytes());

            //outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber()+" ("+invHeaderDataModel.getAltinvnumber()+")", 30, 0).getBytes());

            outStream.write("  ".getBytes());
            outStream.write(getAccurateText("", 58,0).getBytes());
            outStream.write("     ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber()+"F", 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("       ".getBytes());
            outStream.write(arabic.Convert("رقم الفاتورة",false));

            //DateTimeModel model = new DateTimeModel();
            //model.setValue(invHeaderDataModel.getCreatedDateTime());
            //model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            //model.setToFormat(DateTimeModel.DD_MM_YYYY);
            outStream.write(newLine);
            Thread.sleep(200);
            //////////////////////////////

            outStream.write("INVOICE # (KFH): ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getAltinvnumber(), 30, 0).getBytes());

            //outStream.write(getAccurateText(invHeaderDataModel.getSaleNumber()+" ("+invHeaderDataModel.getAltinvnumber()+")", 30, 0).getBytes());

            outStream.write("  ".getBytes());
            outStream.write("CUST CATG      : ".getBytes());
            outStream.write(getAccurateText(cusModel.getCat_NAME(), 30,0).getBytes());
            outStream.write("     ".getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("فئة العملاء",false));
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getAltinvnumber(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write(" (KFH) ".getBytes());
            outStream.write(arabic.Convert("رقم الفاتورة",false));

            //DateTimeModel model = new DateTimeModel();
            //model.setValue(invHeaderDataModel.getCreatedDateTime());
            //model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            //model.setToFormat(DateTimeModel.DD_MM_YYYY);
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("INVOICE DATE   : ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getCreatedDateTime(), 30,0).getBytes());
            outStream.write("  ".getBytes());
            outStream.write("SM#  & NAME    : ".getBytes());
            outStream.write(getAccurateText(LoginSharedPref.getUserCode()+" - "+LoginSharedPref.getUserName(), 30,0).getBytes());
            outStream.write(" ".getBytes());
            outStream.write(arabic.Convert("رمز واسم البائع",false));

            // String arb2="رمز واسم البائع";
            // Log.d(String.valueOf(arb2.length()),"len2");
            outStream.write("  ".getBytes());
            outStream.write(getAccurateText(invHeaderDataModel.getCreatedDateTime(), 20,2).getBytes());
            outStream.write(" : ".getBytes());
            outStream.write("     ".getBytes());
            outStream.write(arabic.Convert("تاريخ الفاتورة",false));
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
            lineheadercount=22;    //21     //18;  //16  //header data count   OLD  13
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
            disc=0.0;
            discret=0.0;
            discfg=0.0;
            linetotal=0.0;
            linetotalret=0.0;
            linetotalfg=0.0;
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
                outStream.write(arabic.Convert("مبيعات",false));
                //outStream.write(DoubleHighOff);
                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);




                lineNumber=lineNumber+1;

                columnHeader();




                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                int sale_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {
                    sale_sn=sale_sn+1;
                    outStream.write(newLine);

                    printString(getAccurateText(String.valueOf(sale_sn),3,0),false);
                    outStream.write(" ".getBytes());
                    // printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0),false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),9,0).getBytes());
                    //outStream.write(" ".getBytes());
                    //outStream.write(getAccurateText(invSaleDetails.get(inv).getCus_itm_code(),12,0).getBytes());
                    outStream.write(getAccurateText(invSaleDetails.get(inv).getCus_itm_code(),9,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),20,0),"TEXR");
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),20,0).getBytes());

                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());


                    outStream.write("    ".getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id());


                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                        Log.d("0","len less 20");
                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19)+".";
                        arbitemname=arbitemname.substring(0,20);
                        Log.d("1","len equal 20");
                    }
                    //Log.d(String.valueOf(arbitemname.length()),"0000000000");
                    //Log.d(String.valueOf(arbitemname.length()),arbitemname+"--");
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));
                    //outStream.write(getAccurateText("",20,0).getBytes());



                    //byte[] a=Arrays.copyOfRange(arabic.Convert(arbitemname.trim(),false), 1, arabic.Convert(arbitemname.trim(),false).length);
                    //String strarr=Arrays.toString(arabic.Convert(arbitemname.trim(),false));
                    //Log.d("arb_item_name", strarr);


                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("123",3,2).getBytes());
                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(invSaleDetails.get(inv).getCld_itm_id());
                    outStream.write(getAccurateText(uom,3,2).getBytes());




                    outStream.write(("   "+getAccurateText(invSaleDetails.get(inv).getCaseQty(),4,2)).getBytes());

                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    String huom="  ";
                    huom=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(huom.equals("0"))
                    {
                        huom="  ";
                    }
                    outStream.write((" "+huom+"").getBytes());
                    String luom="  ";
                    luom=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());

                    outStream.write(("   "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),4,2)).getBytes());
                    if(luom.equals("0"))
                    {
                        luom="  ";
                    }
                    outStream.write(" ".getBytes());
                    outStream.write((" "+luom+"").getBytes());
                    outStream.write("   ".getBytes());
                    //model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));

                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getCasePrice())),9,2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getPiecePrice())),9,2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())),9,2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getDiscount())),9,2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())-parseDouble(invSaleDetails.get(inv).getDiscount())),9,2)).getBytes());
                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                    subtotal=subtotal+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())));
                    linetotal=linetotal+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())-parseDouble(invSaleDetails.get(inv).getDiscount())));
                    disc=disc+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getDiscount())));

                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("-----------------------------------------------------------------------------------------------",false);
                outStream.write(newLine);
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 15});
                printString("                                                                                                           SUBTOTAL            ",false);
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subtotal),10,2)).getBytes());
                outStream.write(" ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", disc),10,2)).getBytes());
                outStream.write("  ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetotal),10,2)).getBytes());

                outStream.write(new byte[]{18});
                outStream.write(boldOff);
                //outStream.write(newLine);




            }


            if(FGSeperate.equals("N"))
            {
                invSaleDetails.clear();
                invSaleDetails.addAll(getInvFilterByType("FG"));

                if (invSaleDetails.size() > 0) {
                    //outStream.write(newLine);
                    outStream.write(newLine);
                    //outStream.write((" SALES").getBytes());
                    outStream.write(boldOn);
                    outStream.write(new byte[]{27, 87, 1});

                    printString("           FREE GOODS ", false);
                    //outStream.write(arabic.Convert("مجاني جيد", false));
                    outStream.write(arabic.Convert("بضائع مجانية", false));

                    outStream.write(new byte[]{27, 87, 0});
                    outStream.write(boldOff);
                    //outStream.write(newLine);

                    lineNumber = lineNumber + 1;

                    printString("", true);


                    //int inv = 0;
                    //outStream.write(new byte[]{27, 15});

                    int fg_sn=0;
                    for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                        //    for (int inv1 = 0; inv1 < 80; inv1++) {

                        outStream.write(newLine);

                        fg_sn=fg_sn+1;


                        printString(getAccurateText(String.valueOf(fg_sn),3,0),false);
                        outStream.write(" ".getBytes());
                        //printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()), 10, 0), false);
                        outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),9,0).getBytes());
                        outStream.write(" ".getBytes());
                        outStream.write(getAccurateText(invSaleDetails.get(inv).getCus_itm_code(), 9, 0).getBytes());

                        // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                        outStream.write(" ".getBytes());
                        Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()), 20, 0), "TEXR");
                        outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()), 20, 0).getBytes());
                        outStream.write("     ".getBytes());
                        //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());


                        outStream.write("    ".getBytes());
                        String arbitemname = RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id());


                        int len = arbitemname.length();


                        Log.d("0", "arb name");
                        Log.d(String.valueOf(len), arbitemname);
                        if (len < 20) {
                            int arbspace = 20 - len;
                            // for (int k = 0; k < arbspace-1; k++) {
                            for (int k = 0; k < arbspace; k++) {
                                outStream.write(" ".getBytes());
                            }
                            Log.d("0", "len less 20");
                        } else {

                            //arbitemname=arbitemname.substring(0,19)+".";
                            arbitemname = arbitemname.substring(0, 20);
                            Log.d("1", "len equal 20");
                        }
                        //Log.d(String.valueOf(arbitemname.length()),"0000000000");
                        //Log.d(String.valueOf(arbitemname.length()),arbitemname+"--");
                        //outStream.write(arabic.Convert("حليب ط              " ,false));
                        outStream.write(arabic.Convert(arbitemname.trim(), false));
                        //outStream.write(getAccurateText("",20,0).getBytes());


                        //byte[] a=Arrays.copyOfRange(arabic.Convert(arbitemname.trim(),false), 1, arabic.Convert(arbitemname.trim(),false).length);
                        //String strarr=Arrays.toString(arabic.Convert(arbitemname.trim(),false));
                        //Log.d("arb_item_name", strarr);


                        //  outStream.write("حليب طازج 2.850     ".getBytes());
                        outStream.write("     ".getBytes());
                        //outStream.write(getAccurateText("123",3,2).getBytes());
                        String uom = RouteItemsSelUOMTableAdapter.getHigherUom(invSaleDetails.get(inv).getCld_itm_id());
                        outStream.write(getAccurateText(uom, 3, 2).getBytes());


                        outStream.write(("   " + getAccurateText(invSaleDetails.get(inv).getCaseQty(), 4, 2)).getBytes());

                        //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                        String huom = "  ";
                        huom = RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(), invSaleDetails.get(inv).getH_uom_id());
                        if (huom.equals("0")) {
                            huom = "  ";
                        }
                        outStream.write((" " + huom + "").getBytes());
                        String luom = "  ";
                        luom = RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(), invSaleDetails.get(inv).getL_uom_id());

                        outStream.write(("   " + getAccurateText(invSaleDetails.get(inv).getPieceQty(), 4, 2)).getBytes());
                        if (luom.equals("0")) {
                            luom = "  ";
                        }
                        outStream.write(" ".getBytes());
                        outStream.write((" " + luom + "").getBytes());
                        outStream.write("   ".getBytes());
                        //model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));

                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getCasePrice())), 9, 2)).getBytes());
                        outStream.write("  ".getBytes());
                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getPiecePrice())), 9, 2)).getBytes());
                        outStream.write("   ".getBytes());
                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getLineTotal())), 9, 2)).getBytes());
                        outStream.write("  ".getBytes());
                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 9, 2)).getBytes());
                        outStream.write("   ".getBytes());
                        outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getLineTotal())), 9, 2)).getBytes());
                        //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                        //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                        subtotalfg = subtotalfg + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                        linetotalfg = linetotalfg + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                        discfg = discfg + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

                        Thread.sleep(200);


                    }


                    Log.d("linenumber", String.valueOf(lineNumber));

                    outStream.write(new byte[]{18});
                    outStream.write(newLine);
                    printString("-----------------------------------------------------------------------------------------------", false);
                    outStream.write(newLine);
                    outStream.write(boldOn);
                    outStream.write(new byte[]{27, 15});
                    Thread.sleep(200);
                    printString("                                                                                                           SUBTOTAL            ", false);
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subtotalfg), 10, 2)).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discfg), 10, 2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalfg), 10, 2)).getBytes());

                    outStream.write(new byte[]{18});
                    outStream.write(boldOff);
                    //outStream.write(newLine);


                }
            }

            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("FC"));
            if (invSaleDetails.size() > 0) {
                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});


                printString("           FREE GOODS ", false);
                //outStream.write(arabic.Convert("مجاني جيد", false));
                outStream.write(arabic.Convert("بضائع مجانية", false));

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);
                //outStream.write(newLine);

                lineNumber=lineNumber+1;

                printString("",true);





                //int inv = 0;
                //outStream.write(new byte[]{27, 15});
                int fc_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);
                    fc_sn=fc_sn+1;


                    printString(getAccurateText(String.valueOf(fc_sn),3,0),false);
                    outStream.write(" ".getBytes());

                    // printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0),false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),9,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(invSaleDetails.get(inv).getCus_itm_code(),9,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),20,0),"TEXR");
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),20,0).getBytes());
                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());


                    outStream.write("    ".getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id());


                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                        Log.d("0","len less 20");
                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19)+".";
                        arbitemname=arbitemname.substring(0,20);
                        Log.d("1","len equal 20");
                    }
                    //Log.d(String.valueOf(arbitemname.length()),"0000000000");
                    //Log.d(String.valueOf(arbitemname.length()),arbitemname+"--");
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));
                    //outStream.write(getAccurateText("",20,0).getBytes());



                    //byte[] a=Arrays.copyOfRange(arabic.Convert(arbitemname.trim(),false), 1, arabic.Convert(arbitemname.trim(),false).length);
                    //String strarr=Arrays.toString(arabic.Convert(arbitemname.trim(),false));
                    //Log.d("arb_item_name", strarr);


                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("123",3,2).getBytes());
                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(invSaleDetails.get(inv).getCld_itm_id());
                    outStream.write(getAccurateText(uom,3,2).getBytes());




                    outStream.write(("   "+getAccurateText(invSaleDetails.get(inv).getCaseQty(),4,2)).getBytes());

                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    String huom="  ";
                    huom=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(huom.equals("0"))
                    {
                        huom="  ";
                    }
                    outStream.write((" "+huom+"").getBytes());
                    String luom="  ";
                    luom=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());

                    outStream.write(("   "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),4,2)).getBytes());
                    if(luom.equals("0"))
                    {
                        luom="  ";
                    }
                    outStream.write(" ".getBytes());
                    outStream.write((" "+luom+"").getBytes());
                    outStream.write("   ".getBytes());
                    //model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));

                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getCasePrice())),9,2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getPiecePrice())),9,2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())),9,2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),9,2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",parseDouble(invSaleDetails.get(inv).getLineTotal())),9,2)).getBytes());
                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                    subtotalfg=subtotalfg+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));
                    linetotalfg=linetotalfg+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));
                    discfg=discfg+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));

                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("-----------------------------------------------------------------------------------------------",false);
                outStream.write(newLine);
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 15});
                Thread.sleep(200);
                printString("                                                                                                           SUBTOTAL            ",false);
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subtotalfg),10,2)).getBytes());
                outStream.write(" ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", discfg),10,2)).getBytes());
                outStream.write("  ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetotalfg),10,2)).getBytes());

                outStream.write(new byte[]{18});
                outStream.write(boldOff);
                //outStream.write(newLine);




            }

            //outStream.write(new byte[]{18});
            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("BR"));
            if (invSaleDetails.size() > 0) {
                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});

                printString("                RETURNS    ",false);
                outStream.write(arabic.Convert("عائدات",false));

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);
                //outStream.write(newLine);

                lineNumber=lineNumber+1;

                printString("",true);





                //int inv = 0;
                //outStream.write(new byte[]{27, 15});
                int br_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);
                    br_sn=br_sn+1;


                    printString(getAccurateText(String.valueOf(br_sn),3,0),false);
                    outStream.write(" ".getBytes());

                    //printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),9,0),false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),9,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(invSaleDetails.get(inv).getCus_itm_code(),9,0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),20,0),"TEXR");
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()),20,0).getBytes());
                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());


                    outStream.write("    ".getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id());


                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                        Log.d("0","len less 20");
                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19)+".";
                        arbitemname=arbitemname.substring(0,20);
                        Log.d("1","len equal 20");
                    }
                    //Log.d(String.valueOf(arbitemname.length()),"0000000000");
                    //Log.d(String.valueOf(arbitemname.length()),arbitemname+"--");
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));
                    //outStream.write(getAccurateText("",20,0).getBytes());



                    //byte[] a=Arrays.copyOfRange(arabic.Convert(arbitemname.trim(),false), 1, arabic.Convert(arbitemname.trim(),false).length);
                    //String strarr=Arrays.toString(arabic.Convert(arbitemname.trim(),false));
                    //Log.d("arb_item_name", strarr);


                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("123",3,2).getBytes());
                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(invSaleDetails.get(inv).getCld_itm_id());
                    outStream.write(getAccurateText(uom,3,2).getBytes());




                    outStream.write(("   "+getAccurateText(invSaleDetails.get(inv).getCaseQty(),4,2)).getBytes());

                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    String huom="  ";
                    huom=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getH_uom_id());
                    if(huom.equals("0"))
                    {
                        huom="  ";
                    }
                    outStream.write((" "+huom+"").getBytes());
                    String luom="  ";
                    luom=RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(),invSaleDetails.get(inv).getL_uom_id());

                    outStream.write(("   "+getAccurateText(invSaleDetails.get(inv).getPieceQty(),4,2)).getBytes());
                    if(luom.equals("0"))
                    {
                        luom="  ";
                    }
                    outStream.write(" ".getBytes());
                    outStream.write((" "+luom+"").getBytes());
                    outStream.write("   ".getBytes());
                    //model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));

                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getCasePrice())),9,2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getPiecePrice())),9,2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", -parseDouble(invSaleDetails.get(inv).getLineTotal())),9,2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", -0.00),9,2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",-parseDouble(invSaleDetails.get(inv).getLineTotal())),9,2)).getBytes());
                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                    subtotalret=subtotalret+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())));
                    linetotalret=linetotalret+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())));
                    discret=discret+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));

                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("-----------------------------------------------------------------------------------------------",false);
                outStream.write(newLine);
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 15});
                Thread.sleep(200);
                printString("                                                                                                           SUBTOTAL            ",false);
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", -subtotalret),10,2)).getBytes());
                outStream.write(" ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", -discret),10,2)).getBytes());
                outStream.write("  ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", -linetotalret),10,2)).getBytes());

                outStream.write(new byte[]{18});
                outStream.write(boldOff);
                //outStream.write(newLine);




            }







            Thread.sleep(200);
            int balLine =   (linetoal-lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if(footerlines < balLine   )  {
                for(int k=0; k<(balLine-footerlines);k++)
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInvoiceFooter();
                outStream.write(formfeed);

                lineNumber=0;

            }else{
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
                pageno=pageno+1;
                printInvoiceHeader();
                for(int k=0; k<((linetoal-lineheadercount)-footerlines);k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInvoiceFooter();
                outStream.write(formfeed);
                lineNumber=0;

            }


            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("FG"));
            if(FGSeperate.equals("Y") && invSaleDetails.size() > 0) {
                pageno=pageno+1;
                InvoicePrintFGonly();
            }





        }
        public void InvoicePrintFGonly() throws IOException, InterruptedException {
            printInvoiceHeaderFGOnly();
            Thread.sleep(200);

            int totalunitqty=0;
            int totalunitqtyret=0;
            subtotal=0.0;
            subtotalret=0.0;
            subtotalfg=0.0;
            disc=0.0;
            discret=0.0;
            discfg=0.0;
            linetotal=0.0;
            linetotalret=0.0;
            linetotalfg=0.0;
            invDetailDataModels = new ArrayList<>();
            invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetails(pkey));
            //invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetailsTEMP());
            ArrayList<SalesDetailDataModel> invSaleDetails = new ArrayList<>();


            invSaleDetails.clear();
            invSaleDetails.addAll(getInvFilterByType("FG"));
            if (invSaleDetails.size() > 0) {
                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});

                printString("              FREE GOODS ", false);
                //outStream.write(arabic.Convert("مجاني جيد", false));
                outStream.write(arabic.Convert("بضائع مجانية", false));

                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);
                //outStream.write(newLine);

                lineNumber = lineNumber + 1;

                printString("", true);


                //int inv = 0;
                //outStream.write(new byte[]{27, 15});
                int fg_sn=0;
                for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);
                    fg_sn=fg_sn+1;


                    printString(getAccurateText(String.valueOf(fg_sn),3,0),false);
                    outStream.write(" ".getBytes());

                    //printString(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()), 9, 0), false);
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),9,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(invSaleDetails.get(inv).getCus_itm_code(), 9, 0).getBytes());

                    // outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),12,0).getBytes());

                    outStream.write(" ".getBytes());
                    Log.d(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()), 20, 0), "TEXR");
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()), 20, 0).getBytes());
                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());


                    outStream.write("    ".getBytes());
                    String arbitemname = RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id());


                    int len = arbitemname.length();


                    Log.d("0", "arb name");
                    Log.d(String.valueOf(len), arbitemname);
                    if (len < 20) {
                        int arbspace = 20 - len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                        Log.d("0", "len less 20");
                    } else {

                        //arbitemname=arbitemname.substring(0,19)+".";
                        arbitemname = arbitemname.substring(0, 20);
                        Log.d("1", "len equal 20");
                    }
                    //Log.d(String.valueOf(arbitemname.length()),"0000000000");
                    //Log.d(String.valueOf(arbitemname.length()),arbitemname+"--");
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(), false));
                    //outStream.write(getAccurateText("",20,0).getBytes());


                    //byte[] a=Arrays.copyOfRange(arabic.Convert(arbitemname.trim(),false), 1, arabic.Convert(arbitemname.trim(),false).length);
                    //String strarr=Arrays.toString(arabic.Convert(arbitemname.trim(),false));
                    //Log.d("arb_item_name", strarr);


                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("     ".getBytes());
                    //outStream.write(getAccurateText("123",3,2).getBytes());
                    String uom = RouteItemsSelUOMTableAdapter.getHigherUom(invSaleDetails.get(inv).getCld_itm_id());
                    outStream.write(getAccurateText(uom, 3, 2).getBytes());


                    outStream.write(("   " + getAccurateText(invSaleDetails.get(inv).getCaseQty(), 4, 2)).getBytes());

                    //printString((" "+fixedLengthString(invSaleDetails.get(inv).getCaseQty(),3)));
                    String huom = "  ";
                    huom = RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(), invSaleDetails.get(inv).getH_uom_id());
                    if (huom.equals("0")) {
                        huom = "  ";
                    }
                    outStream.write((" " + huom + "").getBytes());
                    String luom = "  ";
                    luom = RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(), invSaleDetails.get(inv).getL_uom_id());

                    outStream.write(("   " + getAccurateText(invSaleDetails.get(inv).getPieceQty(), 4, 2)).getBytes());
                    if (luom.equals("0")) {
                        luom = "  ";
                    }
                    outStream.write(" ".getBytes());
                    outStream.write((" " + luom + "").getBytes());
                    outStream.write("   ".getBytes());
                    //model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));

                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getCasePrice())), 9, 2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getPiecePrice())), 9, 2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getLineTotal())), 9, 2)).getBytes());
                    outStream.write("  ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 9, 2)).getBytes());
                    outStream.write("   ".getBytes());
                    outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getLineTotal())), 9, 2)).getBytes());
                    //totalunitqty=totalunitqty+Integer.parseInt(invSaleDetails.get(inv).getOdd_TotalQty());
                    //subtotal=subtotal+Integer.parseInt(invSaleDetails.get(inv).getLineTotal());
                    subtotalfg = subtotalfg + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                    linetotalfg = linetotalfg + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                    discfg = discfg + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

                    Thread.sleep(200);


                }


                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printString("-----------------------------------------------------------------------------------------------", false);
                outStream.write(newLine);
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 15});
                Thread.sleep(200);
                printString("                                                                                                           SUBTOTAL            ", false);
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subtotalfg), 10, 2)).getBytes());
                outStream.write(" ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discfg), 10, 2)).getBytes());
                outStream.write("  ".getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalfg), 10, 2)).getBytes());

                outStream.write(new byte[]{18});
                outStream.write(boldOff);
                //outStream.write(newLine);


            }







            Thread.sleep(200);
            int balLine =   (linetoal-lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if(footerlines < balLine   )  {
                for(int k=0; k<(balLine-footerlines);k++)
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInvoiceFooterFGonly();
                outStream.write(formfeed);

                lineNumber=0;

            }else{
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
                pageno=pageno+1;
                printInvoiceHeaderFGOnly();
                for(int k=0; k<((linetoal-lineheadercount)-footerlines);k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInvoiceFooterFGonly();
                outStream.write(formfeed);
                lineNumber=0;

            }






        }
        public void columnHeader() throws IOException, InterruptedException {

            outStream.write(newLine);

            outStream.write("-----------------------------------------------------------------------------------------------".getBytes());
            //printString("-----------------------------------------------------------------------------------------------");
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            //outStream.write(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM  H.PRICE  L.PRICE DISC   NETAMT".getBytes());
            //printString(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM   H.PRICE  L.PRICE DISC   NETAMT");
            outStream.write(boldOn);

            //printString("ITEM NO    CUST ITEM    ENGLISH DESCRIPTION       ARABIC DESCRIPTION     UOM     H.UOM     L.UOM      H.PRICE     L.PRICE     SUB.TOT       DISC     LINEAMT");
            //printString("ITEM #     CUST ITEM #  ENG DESCR.                  ARB DESCR.                UOM    H. UOM     L. UOM    H. PRICE   L. PRICE       TOTAL       DISC  TOTAL AMT.");
            //outStream.write("ITEM #     CUST ITEM #  ENG DESCR.                  ARB DESCR.                UOM    H. QTY     L. QTY    H. PRICE   L. PRICE       TOTAL       DISC  TOTAL AMT.".getBytes());
            outStream.write("SN  ITEM #  CUST ITEM # ENG DESCR.                  ARB DESCR.                UOM    H. QTY     L. QTY    H. PRICE   L. PRICE       TOTAL       DISC  TOTAL AMT.".getBytes());

            outStream.write(newLine);

            //printString(" ");



            outStream.write(arabic.Convert("مسلسل",false));




            outStream.write(" ".getBytes());

            outStream.write(arabic.Convert("الصنف",false));

//            outStream.write("          ".
//
//                    getBytes());
            outStream.write("     ".

                    getBytes());

            outStream.write(arabic.Convert("العميل",false));
            outStream.write("       ".

                    getBytes());
            outStream.write(arabic.Convert("الوصف بالانجليزي",false));
            outStream.write("                ".

                    getBytes());
            outStream.write(arabic.Convert("الوصف بالعربي",false));
            outStream.write("    ".

                    getBytes());
            outStream.write(arabic.Convert("الشد",false));
            outStream.write("    ".

                    getBytes());
            outStream.write(arabic.Convert("/ أعلى",false));
            outStream.write("      ".

                    getBytes());
            outStream.write(arabic.Convert("/ أقل",false));
            outStream.write("      ".

                    getBytes());
            outStream.write(arabic.Convert("/ اعلى",false));
            outStream.write("      ".

                    getBytes());
            outStream.write(arabic.Convert("/ أقل",false));
            outStream.write("     ".

                    getBytes());
            outStream.write(arabic.Convert("المجموع",false));
            outStream.write("      ".

                    getBytes());
            outStream.write(arabic.Convert("الخصم",false));
            outStream.write("     ".

                    getBytes());
            outStream.write(arabic.Convert("الاجمالي",false));

            outStream.write(newLine);



            outStream.write(arabic.Convert("رقم",false));

            //printString("   ");
            outStream.write("   ".getBytes());
            outStream.write(arabic.Convert("رقم ",false));
            outStream.write("      ".

                    getBytes());
            outStream.write(arabic.Convert("رقم صنف",false));
            outStream.write("                                                               ".

                    getBytes());
            //outStream.write(arabic.Convert("شد",false));
            outStream.write(arabic.Convert("الكمية",false));

            outStream.write("     ".

                    getBytes());
            //outStream.write(arabic.Convert("شد",false));
            outStream.write(arabic.Convert("الكمية",false));
            outStream.write("         ".

                    getBytes());
            outStream.write(arabic.Convert("سعر",false));
            outStream.write("       ".

                    getBytes());
            outStream.write(arabic.Convert("سعر",false));


            outStream.write(boldOff);
            outStream.write(newLine);
            outStream.write(new byte[]

                    {
                            18
                    });


            outStream.write("-----------------------------------------------------------------------------------------------".getBytes());
            //printString("-----------------------------------------------------------------------------------------------");
            outStream.write(new byte[]

                    {
                            27, 15
                    });

            lineNumber=lineNumber+5;

        }
        public void printInvoiceFooter() throws IOException, InterruptedException {
            outStream.write(newLine);


            Thread.sleep(200);
            outStream.write(getAccurateText("SALES AMOUNT BEFORE DISCOUNT : " , 31,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subtotal),31,2)).getBytes());
            outStream.write(getAccurateText(" " , 11,0).getBytes());
            outStream.write(arabic.Convert("مبلغ المبيعات قبل الخصم",false));
            outStream.write(newLine);
            outStream.write(getAccurateText("SPECIAL DISCOUNT AMOUNT      : " , 31,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", disc),31,2)).getBytes());
            outStream.write(getAccurateText(" " , 6,0).getBytes());
            outStream.write(getAccurateText(" " , 12,0).getBytes());
            outStream.write(arabic.Convert("مبلغ الخصم الخاص",false));

            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(getAccurateText("TODAY SALES       : " , 20,0).getBytes());
            outStream.write(getAccurateText(" " , 4,0).getBytes());
            outStream.write(arabic.Convert("مبيعات اليوم",false));
            outStream.write(getAccurateText(" " , 3,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetotal),8,2)).getBytes());
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText("RETURN SALES      : " , 20,0).getBytes());
            //outStream.write(getAccurateText(" " , 3,0).getBytes());
            //outStream.write(arabic.Convert("عودة المبيعات",false));
            outStream.write(getAccurateText(" " , 7,0).getBytes());
            outStream.write(arabic.Convert("المرتجعات",false));
            outStream.write(getAccurateText(" " , 3,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", -linetotalret),8,2)).getBytes());
            outStream.write(newLine);
            //outStream.write("NET SALES                ".getBytes());
            // outStream.write((getAccurateText(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetotal-linetotalret),8,2)).getBytes());
            //outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText("FINAL AMOUNT      : " , 20,0).getBytes());
            //outStream.write(getAccurateText(" " , 4,0).getBytes());
            outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("القيمة النهائية",false));
            outStream.write(getAccurateText(" " , 3,0).getBytes());
            //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalAmoutPaid()),8)).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetotal-linetotalret),8,2)).getBytes());
            outStream.write(newLine);

            Thread.sleep(200);
            if(!cusModel.getCus_type().equals("CR")) {
                outStream.write(getAccurateText("CASH PAID         : ", 20, 0).getBytes());
                //outStream.write(getAccurateText(" " , 4,0).getBytes());
                outStream.write(arabic.Convert("النقدية المدفوعة", false));
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalAmoutPaid()),8)).getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invHeaderDataModel.getTotalAmoutPaid()), 8, 2)).getBytes());
            }
            else
            {
                outStream.write(getAccurateText(" " , 47,0).getBytes());
            }
            outStream.write(newLine);
            double balanceamt=0.0;
            balanceamt=0.0;//(subtotal-subtotalret)-invHeaderDataModel.getTotalAmoutPaid();

            Thread.sleep(200);
            if(cusModel.getCus_type().equals("TC")) {
                outStream.write(getAccurateText("PREVIOUS BALANCE  : ", 20, 0).getBytes());
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                outStream.write(arabic.Convert("الرصيد السابق", false));
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", balanceamt),8)).getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt), 8, 2)).getBytes());
            }
            else
            {
                outStream.write(getAccurateText(" " , 47,0).getBytes());
            }
            outStream.write(getAccurateText(" " , 5,0).getBytes());
            outStream.write(getAccurateText( LoginSharedPref.getSupervisor(), 30,0).getBytes());
            outStream.write(newLine);

            Thread.sleep(200);
            if(cusModel.getCus_type().equals("TC")) {
                outStream.write(getAccurateText("CURRENT BALANCE   : ", 20, 0).getBytes());
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                outStream.write(arabic.Convert("الرصيد الحالي", false));
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", balanceamt),8)).getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt + ((linetotal - linetotalret) - invHeaderDataModel.getTotalAmoutPaid())), 8, 2)).getBytes());
            }
            else
            {
                outStream.write(getAccurateText(" " , 47,0).getBytes());
            }
            String mob="";
            if(!LoginSharedPref.getMobile().equals(""))
            {
                mob= LoginSharedPref.getMobile();  //" - MOB# "+
            }
            outStream.write(getAccurateText(" " , 5,0).getBytes());
            outStream.write(getAccurateText( mob, 30,0).getBytes());



            outStream.write(newLine);
            //outStream.write(newLine);

            outStream.write(DoubleHighOn);
            Thread.sleep(200);
            outStream.write(getAccurateText(" " , 52,0).getBytes());
            outStream.write(getAccurateText("S.SUPERVISOR: " , 14,0).getBytes());
            outStream.write(getAccurateText("", 22,0).getBytes());
            //outStream.write(getAccurateText(" " , 5,0).getBytes());
            outStream.write(arabic.Convert("مشرف أول",false));
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            /*
            outStream.write(getAccurateText("SALESMAN SIGN: ................" , 31,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("بودنملا عيقوت",false));
            outStream.write(getAccurateText("  " , 2,0).getBytes());
            outStream.write(getAccurateText("CUSTOMER SIGN & STAMP: ..........." , 35,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("ليمعلا متخو عيقوت",false));
            //outStream.write("                                               SIGNATURE / STORE STAMP".getBytes());
            */
            outStream.write(DoubleHighOff);


            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(boldOn);
            if(duplicatestatus.equals("N")) {
                outStream.write("                                           ORIGINAL".getBytes());
                if(FGSeperate.equals("N")) {
                    InvoiceHeaderTableAdapter.updateDuplicateStatus(pkey);
                }
            }
            else
            {
                outStream.write("                                         DUPLICATE".getBytes());
            }
            invoice_list = InvoiceHeaderTableAdapter.getPrintingStatusDatas(pkey);
            ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
            for (int i = 0; i < invoice_list.size(); i++) {
                SalesHeaderDataModel list = new SalesHeaderDataModel();
                list.setSalId(String.valueOf(pkey));
                list.setSaleNumber(invoice_list.get(i).getSaleNumber());
                list.setOldDuplicateStatus(duplicatestatus);
                list.setNewDuplicateStatus(invoice_list.get(i).getNewDuplicateStatus());
                list.setPrinterName("6824");
                list.setCreatedDateTime(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                if(duplicatestatus.equals("N")){
                    list.setOrgDupStatus("O");
                }else {
                    list.setOrgDupStatus("D");
                }
                model.add(list);
            }
            InvoicePrintingStatusTableAdapter.insertAllPrintingData(model);



            outStream.write(boldOff);

            // outStream.write(newLine);
            // outStream.write(newLine);
            /////////////////////////
            // outStream.write(newLine);
            // outStream.write(newLine);
            // outStream.write(formfeed);
        }
        public void printInvoiceFooterFGonly() throws IOException, InterruptedException {
            outStream.write(newLine);


            Thread.sleep(200);
            outStream.write(getAccurateText("SALES AMOUNT BEFORE DISCOUNT : " , 31,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),31,2)).getBytes());
            outStream.write(getAccurateText(" " , 11,0).getBytes());
            outStream.write(arabic.Convert("مبلغ المبيعات قبل الخصم",false));
            outStream.write(newLine);
            outStream.write(getAccurateText("SPECIAL DISCOUNT AMOUNT      : " , 31,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),31,2)).getBytes());
            outStream.write(getAccurateText(" " , 6,0).getBytes());
            outStream.write(getAccurateText(" " , 12,0).getBytes());
            outStream.write(arabic.Convert("مبلغ الخصم الخاص",false));

            Thread.sleep(200);
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(getAccurateText("TODAY SALES       : " , 20,0).getBytes());
            outStream.write(getAccurateText(" " , 4,0).getBytes());
            outStream.write(arabic.Convert("مبيعات اليوم",false));
            outStream.write(getAccurateText(" " , 3,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),8,2)).getBytes());
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText("RETURN SALES      : " , 20,0).getBytes());
            //outStream.write(getAccurateText(" " , 3,0).getBytes());
            //outStream.write(arabic.Convert("عودة المبيعات",false));
            outStream.write(getAccurateText(" " , 7,0).getBytes());
            outStream.write(arabic.Convert("المرتجعات",false));
            outStream.write(getAccurateText(" " , 3,0).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", -0.00),8,2)).getBytes());
            outStream.write(newLine);
            //outStream.write("NET SALES                ".getBytes());
            // outStream.write((getAccurateText(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", linetotal-linetotalret),8,2)).getBytes());
            //outStream.write(newLine);
            Thread.sleep(200);
            outStream.write(getAccurateText("FINAL AMOUNT      : " , 20,0).getBytes());
            //outStream.write(getAccurateText(" " , 4,0).getBytes());
            outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("القيمة النهائية",false));
            outStream.write(getAccurateText(" " , 3,0).getBytes());
            //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalAmoutPaid()),8)).getBytes());
            outStream.write((getAccurateText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00),8,2)).getBytes());
            outStream.write(newLine);

            Thread.sleep(200);
            if(!cusModel.getCus_type().equals("CR")) {
                outStream.write(getAccurateText("CASH PAID         : ", 20, 0).getBytes());
                //outStream.write(getAccurateText(" " , 4,0).getBytes());
                outStream.write(arabic.Convert("النقدية المدفوعة", false));
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", invHeaderDataModel.getTotalAmoutPaid()),8)).getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 8, 2)).getBytes());
            }
            else
            {
                outStream.write(getAccurateText(" " , 47,0).getBytes());
            }
            outStream.write(newLine);
            double balanceamt=0.0;
            balanceamt=0.0;//(subtotal-subtotalret)-invHeaderDataModel.getTotalAmoutPaid();

            Thread.sleep(200);
            if(cusModel.getCus_type().equals("TC")) {
                outStream.write(getAccurateText("PREVIOUS BALANCE  : ", 20, 0).getBytes());
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                outStream.write(arabic.Convert("الرصيد السابق", false));
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", balanceamt),8)).getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt), 8, 2)).getBytes());
            }
            else
            {
                outStream.write(getAccurateText(" " , 47,0).getBytes());
            }
            outStream.write(getAccurateText(" " , 5,0).getBytes());
            outStream.write(getAccurateText( LoginSharedPref.getSupervisor(), 30,0).getBytes());
            outStream.write(newLine);

            Thread.sleep(200);
            if(cusModel.getCus_type().equals("TC")) {
                outStream.write(getAccurateText("CURRENT BALANCE   : ", 20, 0).getBytes());
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                outStream.write(arabic.Convert("الرصيد الحالي", false));
                outStream.write(getAccurateText(" ", 3, 0).getBytes());
                //outStream.write((" "+fixedLengthString(format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", balanceamt),8)).getBytes());
                outStream.write((getAccurateText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt + 0.00), 8, 2)).getBytes());
            }
            else
            {
                outStream.write(getAccurateText(" " , 47,0).getBytes());
            }
            String mob="";
            if(!LoginSharedPref.getMobile().equals(""))
            {
                mob= LoginSharedPref.getMobile();  //" - MOB# "+
            }
            outStream.write(getAccurateText(" " , 5,0).getBytes());
            outStream.write(getAccurateText( mob, 30,0).getBytes());



            outStream.write(newLine);
            //outStream.write(newLine);

            outStream.write(DoubleHighOn);
            Thread.sleep(200);
            outStream.write(getAccurateText(" " , 52,0).getBytes());
            outStream.write(getAccurateText("S.SUPERVISOR: " , 14,0).getBytes());
            outStream.write(getAccurateText("", 22,0).getBytes());
            //outStream.write(getAccurateText(" " , 5,0).getBytes());
            outStream.write(arabic.Convert("مشرف أول",false));
            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(newLine);
            /*
            outStream.write(getAccurateText("SALESMAN SIGN: ................" , 31,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("بودنملا عيقوت",false));
            outStream.write(getAccurateText("  " , 2,0).getBytes());
            outStream.write(getAccurateText("CUSTOMER SIGN & STAMP: ..........." , 35,0).getBytes());
            //outStream.write(getAccurateText(" " , 1,0).getBytes());
            outStream.write(arabic.Convert("ليمعلا متخو عيقوت",false));
            //outStream.write("                                               SIGNATURE / STORE STAMP".getBytes());
            */
            outStream.write(DoubleHighOff);


            outStream.write(newLine);
            outStream.write(newLine);
            outStream.write(boldOn);
            if(duplicatestatus.equals("N")) {
                outStream.write("                                           ORIGINAL".getBytes());
                InvoiceHeaderTableAdapter.updateDuplicateStatus(pkey);
            }
            else
            {
                outStream.write("                                         DUPLICATE".getBytes());
            }
            invoice_list = InvoiceHeaderTableAdapter.getPrintingStatusDatas(pkey);
            ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
            for (int i = 0; i < invoice_list.size(); i++) {
                SalesHeaderDataModel list = new SalesHeaderDataModel();
                list.setSalId(String.valueOf(pkey));
                list.setSaleNumber(invoice_list.get(i).getSaleNumber());
                list.setOldDuplicateStatus(duplicatestatus);
                list.setNewDuplicateStatus(invoice_list.get(i).getNewDuplicateStatus());
                list.setPrinterName("6824");
                list.setCreatedDateTime(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                if(duplicatestatus.equals("N")){
                    list.setOrgDupStatus("O");
                }else {
                    list.setOrgDupStatus("D");
                }
                model.add(list);
            }
            InvoicePrintingStatusTableAdapter.insertAllPrintingData(model);



            outStream.write(boldOff);

            // outStream.write(newLine);
            // outStream.write(newLine);
            /////////////////////////
            // outStream.write(newLine);
            // outStream.write(newLine);
            // outStream.write(formfeed);
        }
        public void printString(String str,boolean Columnheader) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if(Columnheader)
            {
                if (lineNumber < (linetoal - lineheadercount) - 7-6) {      //7 for footer preprinted  // 6 for remaining space check for column header print or not
                    columnHeader();
                }
                else {
                    outStream.write(newLine);
                    outStream.write(("Continue...").getBytes());

                    outStream.write(formfeed);
                    outStream.write(new byte[]{18});
                    lineNumber = 0;
                    pageno = pageno + 1;
                    if (FGSeperate.equals("Y"))
                    {
                        printInvoiceHeaderFGOnly();
                    }
                    else {
                        printInvoiceHeader();
                    }
                    outStream.write(new byte[]{27, 15});
                    outStream.write(newLine);
                    outStream.write(newLine);
                    lineNumber = lineNumber + 2;
                    outStream.write((str).getBytes());
                    lineNumber++;
                    columnHeader();
                }
            }
            else {
                if (lineNumber < (linetoal - lineheadercount) - 7-2) {  //7 for footer preprinted    //2 for continue printing
                    outStream.write((str).getBytes());
                    lineNumber++;
                } else {
                    outStream.write(newLine);
                    outStream.write(("Continue...").getBytes());

                    outStream.write(formfeed);
                    outStream.write(new byte[]{18});
                    lineNumber = 0;
                    pageno = pageno + 1;
                    if (FGSeperate.equals("Y"))
                    {
                        printInvoiceHeaderFGOnly();
                    }
                    else {
                        printInvoiceHeader();
                    }
                    outStream.write(new byte[]{27, 15});
                    outStream.write(newLine);
                    outStream.write(newLine);
                    lineNumber = lineNumber + 2;
                    outStream.write((str).getBytes());
                    lineNumber++;
                }
            }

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
        public void VanStockPrint() throws IOException, InterruptedException {
            printInventoryHeader();



            int totalunitqty=0;
            int totalunitqtyret=0;
            subtotal=0.0;
            subtotalret=0.0;
            disc=0.0;
            discret=0.0;
            linetotal=0.0;
            linetotalret=0.0;
            vanStockGoodDataModel = new ArrayList<>();
            vanStockGoodDataModel.addAll(StockTableAdapter.getPDFAllItems());
            if (vanStockGoodDataModel.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());

                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});
                //outStream.write(DoubleHighOn);
                printStringInventory("                GOOD STOCK   ",false);
                outStream.write(arabic.Convert("مخزون جيد",false));
                //outStream.write(DoubleHighOff);
                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);


                columnInventoryGoodHeader();




                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                for (int inv = 0; inv < vanStockGoodDataModel.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);

                    Log.d(RouteItemsTableAdapter.getSingleItemCode(vanStockGoodDataModel.get(inv).getItem_id()), "itemid");
                    printStringInventory(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(vanStockGoodDataModel.get(inv).getItem_id()),10,0),false);
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(vanStockGoodDataModel.get(inv).getItem_id()),20,0).getBytes());
                    outStream.write(" ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(vanStockGoodDataModel.get(inv).getItem_id());
                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                    }
//                                    else if(len>20) {
//                                        arbitemname=arbitemname.substring(0,19);
//                                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19);
                        arbitemname=arbitemname.substring(0,20);
                    }
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));

                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("   ".getBytes());
                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(vanStockGoodDataModel.get(inv).getItem_id());
                    outStream.write(getAccurateText(uom,3,2).getBytes());
                    outStream.write(" ".getBytes());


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



                    int TotLoadinQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getLoadinqty());
                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                    String[] returnArrayH = getQtyDistribution(uomList,String.valueOf(TotLoadinQty));
                    int Loadinhigheruomqty=Integer.parseInt(returnArrayH[1]);
                    String LoadinHigherUOMname=returnArrayH[3];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int Loadinhloweruomqty=Integer.parseInt(returnArrayL[1]);
                    String LoadinLowerUOMname=returnArrayL[3];


                    outStream.write((""+getAccurateText(String.valueOf(Loadinhigheruomqty),4,2)).getBytes());
                    if(LoadinHigherUOMname.equals("0"))
                    {
                        LoadinHigherUOMname="  ";
                    }
                    outStream.write((" "+LoadinHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(Loadinhloweruomqty),4,2)).getBytes());
                    if(LoadinLowerUOMname.equals("0"))
                    {
                        LoadinLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+LoadinLowerUOMname+"").getBytes());
                    outStream.write(" ".getBytes());


                    int TotGrQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getGrqty());


                    ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                    uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                    String[] returnArrayH1 = getQtyDistribution(uomList1,String.valueOf(TotGrQty));
                    int Grhigheruomqty=Integer.parseInt(returnArrayH1[1]);
                    String GrHigherUOMname=returnArrayH1[3];

                    String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                    int Grhloweruomqty=Integer.parseInt(returnArrayL1[1]);
                    String GrLowerUOMname=returnArrayL1[3];


                    outStream.write((""+getAccurateText(String.valueOf(Grhigheruomqty),4,2)).getBytes());
                    if(GrHigherUOMname.equals("0"))
                    {
                        GrHigherUOMname="  ";
                    }
                    outStream.write((" "+GrHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(Grhloweruomqty),4,2)).getBytes());
                    if(GrLowerUOMname.equals("0"))
                    {
                        GrLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+GrLowerUOMname+"").getBytes());
                    outStream.write(" ".getBytes());

                    int TotOffloadQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getOffloadqty());

                    ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                    uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                    String[] returnArrayH3 = getQtyDistribution(uomList3,String.valueOf(TotOffloadQty));
                    int Offloadhigheruomqty=Integer.parseInt(returnArrayH3[1]);
                    String OffloadHigherUOMname=returnArrayH3[3];

                    String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                    int Offloadhloweruomqty=Integer.parseInt(returnArrayL3[1]);
                    String OffloadLowerUOMname=returnArrayL3[3];


                    outStream.write(("-"+getAccurateText(String.valueOf(Offloadhigheruomqty),4,2)).getBytes());
                    if(OffloadHigherUOMname.equals("0"))
                    {
                        OffloadHigherUOMname="  ";
                    }
                    outStream.write((" "+OffloadHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(Offloadhloweruomqty),4,2)).getBytes());
                    if(OffloadLowerUOMname.equals("0"))
                    {
                        OffloadLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+OffloadLowerUOMname+"").getBytes());
                    outStream.write(" ".getBytes());





                    int TotSlQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getSlqty());

                    ArrayList<SpinnerDataModelUOM> uomList2 = new ArrayList<>();
                    uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                    String[] returnArrayH2 = getQtyDistribution(uomList2,String.valueOf(TotSlQty));
                    int Slhigheruomqty=Integer.parseInt(returnArrayH2[1]);
                    String SlHigherUOMname=returnArrayH2[3];

                    String[] returnArrayL2 = getLQtyDistribution(uomList2, returnArrayH2[2]);
                    int Slhloweruomqty=Integer.parseInt(returnArrayL2[1]);
                    String SlLowerUOMname=returnArrayL2[3];

                    outStream.write(("-"+getAccurateText(String.valueOf(Slhigheruomqty),4,2)).getBytes());
                    if(SlHigherUOMname.equals("0"))
                    {
                        SlHigherUOMname="  ";
                    }
                    outStream.write((" "+SlHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(Slhloweruomqty),4,2)).getBytes());
                    if(SlLowerUOMname.equals("0"))
                    {
                        SlLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+SlLowerUOMname+"").getBytes());
                    outStream.write(" ".getBytes());


                    int TotfreeQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getFreeqty());

                    ArrayList<SpinnerDataModelUOM> uomList5 = new ArrayList<>();
                    uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                    String[] returnArrayH5 = getQtyDistribution(uomList5,String.valueOf(TotfreeQty));
                    int freehigheruomqty=Integer.parseInt(returnArrayH5[1]);
                    String freeHigherUOMname=returnArrayH5[3];

                    String[] returnArrayL5 = getLQtyDistribution(uomList5, returnArrayH5[2]);
                    int freehloweruomqty=Integer.parseInt(returnArrayL5[1]);
                    String freeLowerUOMname=returnArrayL5[3];

                    outStream.write(("-"+getAccurateText(String.valueOf(freehigheruomqty),4,2)).getBytes());
                    if(freeHigherUOMname.equals("0"))
                    {
                        freeHigherUOMname="  ";
                    }
                    outStream.write((" "+freeHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(freehloweruomqty),4,2)).getBytes());
                    if(freeLowerUOMname.equals("0"))
                    {
                        freeLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+freeLowerUOMname+"").getBytes());
                    outStream.write(" ".getBytes());






                    ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                    uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));

                    String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockGoodDataModel.get(inv).getQuantity());
                    int VanSthigheruomqty=Integer.parseInt(returnArrayH4[1]);
                    String VanStkHigherUOMname=returnArrayH4[3];

                    String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                    int VanSthloweruomqty=Integer.parseInt(returnArrayL4[1]);
                    String VanStLowerUOMname=returnArrayL4[3];




                    outStream.write((""+getAccurateText(String.valueOf(VanSthigheruomqty),4,2)).getBytes());
                    if(VanStkHigherUOMname.equals("0"))
                    {
                        VanStkHigherUOMname="  ";
                    }
                    outStream.write((" "+VanStkHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(VanSthloweruomqty),4,2)).getBytes());
                    if(VanStLowerUOMname.equals("0"))
                    {
                        VanStLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+VanStLowerUOMname+"").getBytes());
                    outStream.write("".getBytes());
                    Thread.sleep(200);



                }
                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printStringInventory("-----------------------------------------------------------------------------------------------",false);


            }

            vanStockBadDataModel = new ArrayList<>();
            vanStockBadDataModel.addAll(BadStockTableAdapter.getPDFAllItems());
            if (vanStockBadDataModel.size() > 0) {

                //outStream.write(newLine);
                outStream.write(newLine);
                //outStream.write((" SALES").getBytes());
                Thread.sleep(200);
                outStream.write(boldOn);
                outStream.write(new byte[]{27, 87, 1});
                //outStream.write(DoubleHighOn);
                printStringInventory("                 BAD STOCK   ",false);
                outStream.write(arabic.Convert("مخزون سيء",false));
                //outStream.write(DoubleHighOff);
                outStream.write(new byte[]{27, 87, 0});
                outStream.write(boldOff);



                columnInventoryBadHeader();




                //int inv = 0;
                //outStream.write(new byte[]{27, 15});

                for (int inv = 0; inv < vanStockBadDataModel.size(); inv++) {
                    //    for (int inv1 = 0; inv1 < 80; inv1++) {

                    outStream.write(newLine);
                    Log.d(RouteItemsTableAdapter.getSingleItemCode(vanStockBadDataModel.get(inv).getItem_id()), "itemid");
                    printStringInventory(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(vanStockBadDataModel.get(inv).getItem_id()),10,0),false);
                    //outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),10,0).getBytes());
                    outStream.write(" ".getBytes());
                    outStream.write(getAccurateText(RouteItemsTableAdapter.getSingleItemDesc(vanStockBadDataModel.get(inv).getItem_id()),20,0).getBytes());
                    outStream.write(" ".getBytes());
                    //outStream.write(getAccurateText("حليب طازج 2.850",20,2).getBytes());
                    String arbitemname=RouteItemsTableAdapter.getSingleArabicItemName(vanStockBadDataModel.get(inv).getItem_id());
                    int  len=arbitemname.length();



                    Log.d("0","arb name");
                    Log.d(String.valueOf(len),arbitemname);
                    if(len<20) {
                        int arbspace=20-len;
                        // for (int k = 0; k < arbspace-1; k++) {
                        for (int k = 0; k < arbspace; k++) {
                            outStream.write(" ".getBytes());
                        }
                    }
//                                    else if(len>20) {
//                                        arbitemname=arbitemname.substring(0,19);
//                                    }
                    else {

                        //arbitemname=arbitemname.substring(0,19);
                        arbitemname=arbitemname.substring(0,20);
                    }
                    //outStream.write(arabic.Convert("حليب ط              " ,false));
                    outStream.write(arabic.Convert(arbitemname.trim(),false));

                    //  outStream.write("حليب طازج 2.850     ".getBytes());
                    outStream.write("   ".getBytes());

                    outStream.write("   ".getBytes());
                    String uom=RouteItemsSelUOMTableAdapter.getHigherUom(vanStockGoodDataModel.get(inv).getItem_id());
                    outStream.write(getAccurateText(uom,3,2).getBytes());
                    outStream.write("   ".getBytes());





                    ArrayList<ItemsHigherLowerUOMDataModel> Brhigheruomlist = new ArrayList<>();
                    ArrayList<ItemsHigherLowerUOMDataModel> Brloweruomlist = new ArrayList<>();
                    int Brhigheruom=1;
                    int Brloweruom=1;

                    ArrayList<ItemsHigherLowerUOMDataModel> Offloadhigheruomlist = new ArrayList<>();
                    ArrayList<ItemsHigherLowerUOMDataModel> Offloadloweruomlist = new ArrayList<>();
                    int Offloadhigheruom=1;
                    int Offloadloweruom=1;





                    int TotBrQty=Integer.parseInt(vanStockBadDataModel.get(inv).getBrqty());


                    ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                    uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));
                    String[] returnArrayH1 = getQtyDistribution(uomList1,String.valueOf(TotBrQty));
                    int Brhigheruomqty=Integer.parseInt(returnArrayH1[1]);
                    String BrHigherUOMname=returnArrayH1[3];

                    String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                    int Brhloweruomqty=Integer.parseInt(returnArrayL1[1]);
                    String BrLowerUOMname=returnArrayL1[3];


                    outStream.write((" "+getAccurateText(String.valueOf(Brhigheruomqty),4,2)).getBytes());
                    if(BrHigherUOMname.equals("0"))
                    {
                        BrHigherUOMname="  ";
                    }
                    outStream.write((" "+BrHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(Brhloweruomqty),4,2)).getBytes());
                    if(BrLowerUOMname.equals("0"))
                    {
                        BrLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+BrLowerUOMname+"").getBytes());
                    outStream.write("      ".getBytes());


                    int TotOffloadQty=Integer.parseInt(vanStockBadDataModel.get(inv).getOffloadqty());

                    ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                    uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));
                    String[] returnArrayH3 = getQtyDistribution(uomList3,String.valueOf(TotOffloadQty));
                    int Offloadhigheruomqty=Integer.parseInt(returnArrayH3[1]);
                    String OffloadHigherUOMname=returnArrayH3[3];

                    String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                    int Offloadhloweruomqty=Integer.parseInt(returnArrayL3[1]);
                    String OffloadLowerUOMname=returnArrayL3[3];


                    outStream.write(("-"+getAccurateText(String.valueOf(Offloadhigheruomqty),4,2)).getBytes());
                    if(OffloadHigherUOMname.equals("0"))
                    {
                        OffloadHigherUOMname="  ";
                    }
                    outStream.write((" "+OffloadHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(Offloadhloweruomqty),4,2)).getBytes());
                    if(OffloadLowerUOMname.equals("0"))
                    {
                        OffloadLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+OffloadLowerUOMname+"").getBytes());
                    outStream.write("     ".getBytes());







                    ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                    uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));

                    String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockBadDataModel.get(inv).getQuantity());
                    int VanSthigheruomqty=Integer.parseInt(returnArrayH4[1]);
                    String VanStkHigherUOMname=returnArrayH4[3];

                    String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                    int VanSthloweruomqty=Integer.parseInt(returnArrayL4[1]);
                    String VanStLowerUOMname=returnArrayL4[3];




                    outStream.write((""+getAccurateText(String.valueOf(VanSthigheruomqty),4,2)).getBytes());
                    if(VanStkHigherUOMname.equals("0"))
                    {
                        VanStkHigherUOMname="  ";
                    }
                    outStream.write((" "+VanStkHigherUOMname+"").getBytes());

                    outStream.write((" "+getAccurateText(String.valueOf(VanSthloweruomqty),4,2)).getBytes());
                    if(VanStLowerUOMname.equals("0"))
                    {
                        VanStLowerUOMname="  ";
                    }
                    outStream.write("".getBytes());
                    outStream.write((" "+VanStLowerUOMname+"").getBytes());
                    outStream.write(" ".getBytes());

                    Thread.sleep(200);


                }
                Log.d("linenumber", String.valueOf(lineNumber));

                outStream.write(new byte[]{18});
                outStream.write(newLine);
                printStringInventory("-----------------------------------------------------------------------------------------------",false);


            }



            int balLine =   (linetoal-lineheadercount) - lineNumber;  //56 //53  // 52   54      57
            if(footerlinesinventory < balLine  )  {
                for(int k=0; k<(balLine-footerlinesinventory);k++)
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInventoryFooter();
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
                printInventoryHeader();
                for(int k=0; k<((linetoal-lineheadercount) -footerlinesinventory);k++)  //56  //53 //52  //54  //57
                {
                    outStream.write(newLine);
                    lineNumber++;
                }
                printInventoryFooter();
                outStream.write(formfeed);
                lineNumber=0;

            }




        }
        public void columnInventoryGoodHeader() throws IOException, InterruptedException {

            outStream.write(newLine);
            //outStream.write(" ------------------------------------------------------------------------------".getBytes());
            printStringInventory("-----------------------------------------------------------------------------------------------",false);
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            //outStream.write(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM  H.PRICE  L.PRICE DISC   NETAMT".getBytes());
            //printString(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM   H.PRICE  L.PRICE DISC   NETAMT");
            outStream.write(boldOn);
            Thread.sleep(200);
            printStringInventory("ITEM #     ENG DESCR.             ARB DESCR.           UOM        NET LOAD       G.RET QTY     TRANSFER OUT        NET SALES         FREE QTY       AVAILABLE",false);
            outStream.write(newLine);





            printStringInventory("",false);

            outStream.write(arabic.Convert("الصنف",false) );

            outStream.write("           ".getBytes());

            outStream.write(arabic.Convert("الوصف بالانجليزي",false) );
            outStream.write("        ".getBytes());
            outStream.write(arabic.Convert("الوصف بالعربي",false) );
            outStream.write("  ".getBytes());

            outStream.write(arabic.Convert("الشد",false));
            outStream.write("    ".getBytes());
            outStream.write(arabic.Convert("صافي التحميل",false) );
            outStream.write("   ".getBytes());
            outStream.write(arabic.Convert("العائد الصافي",false) );
            outStream.write("      ".getBytes());
            outStream.write(arabic.Convert("انقله خارجا",false) );
            outStream.write("    ".getBytes());
            outStream.write(arabic.Convert("صافي المبيعات",false) );
            outStream.write("  ".getBytes());
            outStream.write(arabic.Convert("الكمية المجانية",false) );
            outStream.write("            ".getBytes());
            outStream.write(arabic.Convert("متاح",false) );

            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("   ".getBytes());
            outStream.write(arabic.Convert("رقم ",false));



            outStream.write(boldOff);
            outStream.write(newLine);
            outStream.write(new byte[]{18});
            //outStream.write(" ------------------------------------------------------------------------------".getBytes());
            printStringInventory("-----------------------------------------------------------------------------------------------",false);
            outStream.write(new byte[]{27, 15});
            Thread.sleep(200);

            lineNumber=lineNumber+5;

        }
        public void columnInventoryBadHeader() throws IOException, InterruptedException {

            outStream.write(newLine);
            //outStream.write(" ------------------------------------------------------------------------------".getBytes());
            outStream.write("-----------------------------------------------------------------------------------------------".getBytes());
            outStream.write(newLine);
            outStream.write(new byte[]{27, 15});
            //outStream.write(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM  H.PRICE  L.PRICE DISC   NETAMT".getBytes());
            //printString(" PRD.CODE DESCRIPTION        TOT QTY  HUOM  LUOM   H.PRICE  L.PRICE DISC   NETAMT");
            outStream.write(boldOn);
            outStream.write("ITEM #     ENG DESCR.             ARB DESCR.              UOM          B.RET QTY          TRANSFER OUT           AVAILABLE".getBytes());
            outStream.write(newLine);
            outStream.write(" ".getBytes());

            outStream.write(arabic.Convert("الصنف",false));

            outStream.write("           ".getBytes());

            outStream.write(arabic.Convert("الوصف بالانجليزي",false) );
            outStream.write("         ".getBytes());
            outStream.write(arabic.Convert("الوصف بالعربي",false) );
            outStream.write("    ".getBytes());

            outStream.write(arabic.Convert("الشد",false));
            outStream.write("      ".

                    getBytes());

            outStream.write(arabic.Convert("العائد الصافي",false) );
            outStream.write("           ".getBytes());
            outStream.write(arabic.Convert("انقله خارجا",false) );
            outStream.write("               ".getBytes());
            outStream.write(arabic.Convert("متاح",false) );
            outStream.write(newLine);
            Thread.sleep(200);
            outStream.write("   ".getBytes());
            outStream.write(arabic.Convert("رقم ",false));



            outStream.write(boldOff);
            outStream.write(newLine);
            outStream.write(new byte[]{18});
            //outStream.write(" ------------------------------------------------------------------------------".getBytes());
            outStream.write("-----------------------------------------------------------------------------------------------".getBytes());
            outStream.write(new byte[]{27, 15});

            lineNumber=lineNumber+5;

        }
        public void printInventoryFooter() throws IOException {
            //outStream.write(newLine);
            //outStream.write(newLine);
            //outStream.write(newLine);
            //outStream.write(DoubleHighOn);
            //outStream.write(getAccurateText(" " , 47,0).getBytes());
            //outStream.write(getAccurateText("S. SUPERVISOR: " , 15,0).getBytes());
            //outStream.write(getAccurateText(" " , 15,0).getBytes());
            //outStream.write(getAccurateText(" " , 5,0).getBytes());
            //outStream.write(arabic.Convert("مشرف أول",false));
            //outStream.write("                                               SIGNATURE / STORE STAMP".getBytes());
            //outStream.write("---------------------------------------------------------------------------------------------".getBytes());
            //outStream.write(DoubleHighOff);
            //outStream.write(boldOn);
//            if(printstatus.equals("original")) {
//                outStream.write("                               ORIGINAL".getBytes());
//            }
//            else
//            {
//                outStream.write("                              DUPLICATE".getBytes());
//            }
            //outStream.write(boldOff);
        }
        public void printStringInventory(String str,boolean Columnheader) throws IOException, InterruptedException {
            //if(lineNumber <((linetoal-lineheadercount)-lineNumber)){  //54 //61  //53  //52  //54
            if(Columnheader) {
                if (lineNumber < (linetoal - lineheadercount) - 7-6) {   //7 for preprinted, 6 for column header bad stock space checking
                    columnInventoryBadHeader();
                } else {
                    outStream.write(newLine);
                    outStream.write(("Continue...").getBytes());

                    outStream.write(formfeed);
                    outStream.write(new byte[]{18});
                    lineNumber = 0;
                    pageno = pageno + 1;
                    printInventoryHeader();
                    outStream.write(new byte[]{27, 15});
                    outStream.write(newLine);
                    outStream.write(newLine);
                    lineNumber = lineNumber + 2;
                    outStream.write((str).getBytes());
                    lineNumber++;
                    columnInventoryBadHeader();
                }
            }
            else
            {
                if (lineNumber < (linetoal - lineheadercount) - 7-2) {   //7 for preprinted, 6 for column header bad stock space checking
                    outStream.write((str).getBytes());
                    lineNumber++;
                } else {
                    outStream.write(newLine);
                    outStream.write(("Continue...").getBytes());

                    outStream.write(formfeed);
                    outStream.write(new byte[]{18});
                    lineNumber = 0;
                    pageno = pageno + 1;
                    printInventoryHeader();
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

}