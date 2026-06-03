package com.product.sfa;


import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import honeywell.connection.ConnectionBase;
import honeywell.printer.DocumentDPL;
import honeywell.printer.DocumentEZ;
import honeywell.printer.DocumentExPCL_LP;
import honeywell.printer.DocumentExPCL_PP;
import honeywell.printer.DocumentLP;
import honeywell.printer.ParametersDPL;
import honeywell.printer.ParametersEZ;
import honeywell.printer.ParametersExPCL_LP;
import honeywell.printer.ParametersExPCL_PP;

public class PrintRP4PDF {


    private int m_printHeadWidth = 832;  //4 in.
    static final String FOLDER_NAME_KEY = "com.honeywell.doprint.Folder_Name_Key";
    static final String FOLDER_PATH_KEY = "com.honeywell.doprint.Folder_Path_Key";

    //Keys to pass data to Connection Activity
    static final String CONNECTION_MODE_KEY = "com.honeywell.doprint.Connection_Mode_Key";
    static final String PRINTER_IPADDRESS_KEY = "com.honeywell.doprint.PRINTER_IPAddress_Key";
    static final String PRINTER_TCPIPPORT_KEY = "com.honeywell.doprint.PRINTER_TCPIPPort_Key";
    static final String BLUETOOTH_DEVICE_NAME_KEY = "com.honeywell.doprint.PRINTER_Bluetooth_Device_Name_Key";
    static final String BLUETOOTH_DEVICE_ADDR_KEY = "com.honeywell.doprint.PRINTER_Bluetooth_Device_Addr_Key";

    //Variable for folder content
    private String m_selectedPath;

    //Variable for Connection information
    private String m_printerIP = null;
    private String m_printerMAC = null;
    private int m_printerPort = 515;
    private String connectionType;
    ConnectionBase conn = null;


    //Variable for connection status
    private String g_PrintStatusStr;

    ArrayAdapter<CharSequence> adapter = null;

    //array to contain the filenames inside a directory
    List<String> filesList = new ArrayList<>();

    static final int CONFIG_CONNECTION_REQUEST = 0; // for Connection Settings
    private static final int REQUEST_PICK_FILE = 1; //for File browsing

    //Document and Parameter Objects
    private DocumentEZ docEZ;
    private DocumentLP docLP;
    private DocumentDPL docDPL;
    private DocumentExPCL_LP docExPCL_LP;
    private DocumentExPCL_PP docExPCL_PP;

    private ParametersEZ paramEZ;
    private ParametersDPL paramDPL;
    private ParametersExPCL_LP paramExPCL_LP;
    private ParametersExPCL_PP paramExPCL_PP;
    // use to update the UI information.
    private Handler m_handler = new Handler(); // Main thread

    private String m_printerMode = "DPL";
    private int selectedItemIndex = 0;

    //====UI Controls========//
    //Buttons
    Button m_browseButton;
    Button m_printButton;
    Button m_saveButton;
    Button m_configConnectionButton;
    RadioGroup m_performTaskRadioGroup;
    RadioButton m_printRadioButton;
    RadioButton m_queryRadioButton;

    //EditText
    TextView m_connectionInfoStatus;
    TextView m_actionTextView;

    //Spinners
    Spinner m_connectionSpinner;
    Spinner m_printerModeSpinner;
    Spinner m_printItemsSpinner;
    Spinner m_printHeadSpinner;

    byte[] printData = {0};

    // Configuration files to load
    String ApplicationConfigFilename = "applicationconfig.dat";

    RP2_4PrintSettings g_appSettings = new RP2_4PrintSettings("","", 0, "/", "", 0,0,0,0);



    public PrintRP4PDF(Context context, String pkey, String custid, Activity activity) {
//        this.context = context;
//        this.pkey = pkey;
//        this.custid = custid;
//        if (logFile == null)
//            logFile = new LogFile(context);
//        InvoiceHeaderTableAdapter.init(context);
//        InvoiceDetailTableAdapter.init(context);
//        RouteItemsTableAdapter.init(context);
//        RouteItemsSelUOMTableAdapter.init(context);
//        CustomerTableAdapter.init(context);
//        CustomerVisitStatusTableAdapter.init(context);
//        cusModel = CustomerTableAdapter.getPDFRouteCustomers(custid);
//        mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
//        updateConversationHandler = new Handler();
    }

    public void printinvoice() {
        //new Print.ConnectTo().execute(new String[]{deviceAddress, "TestPrint"});
        String macID= PrinterTableAdapter.GetPrinterMacID();
        PDFprint();
    }

    public void PDFprint() {
        try {
            printData = new byte[]{0};
            selectedItemIndex = m_printItemsSpinner.getSelectedItemPosition();
            docDPL = new DocumentDPL();
            docEZ = new DocumentEZ("MF204");
            docLP = new DocumentLP("!");
            docExPCL_LP = new DocumentExPCL_LP(3);
            docExPCL_PP = new DocumentExPCL_PP(DocumentExPCL_PP.PaperWidth.PaperWidth_384);

            paramEZ = new ParametersEZ();
            paramDPL = new ParametersDPL();
            paramExPCL_LP = new ParametersExPCL_LP();
            paramExPCL_PP = new ParametersExPCL_PP();
            //if we are printing
            if (m_printRadioButton.isChecked()) {
                //Checks current Mode
                switch (m_printerMode) {
                    //DPL printers
                    case "DPL":

                        //User selected a browsed file

                            boolean isImage = false;
                            String selectedItem = (String) m_printItemsSpinner.getSelectedItem();
                            //Check if item is an image
                            String[] okFileExtensions = new String[]{".jpg", ".png", ".gif", ".jpeg", ".bmp", ".tif", ".tiff", ".pcx"};
                            for (String extension : okFileExtensions) {
                                if (selectedItem.toLowerCase(Locale.US).endsWith(extension)) {
                                    isImage = true;
                                    break;
                                }
                            }
                            //selected item is a pdf file
                            if (selectedItem.toLowerCase(Locale.US).endsWith(".pdf")) {
                                docDPL.writePDF(selectedItem, m_printHeadWidth, 0, 0);
                                printData = docDPL.getDocumentData();
                            }
                            //selected item is not an image file
                            else if (!isImage) {
                                File file = new File(selectedItem);
                                byte[] readBuffer = new byte[(int) file.length()];
                                InputStream inputStream = new BufferedInputStream(new FileInputStream(file));
                                if (inputStream.read(readBuffer) == 0)
                                    throw new Exception("Unable to read file or file is empty.");
                                inputStream.close();
                                printData = readBuffer;
                            } else {
                                DisplayPrintingStatusMessage("Processing image..");
                                DocumentDPL.ImageType imgType = DocumentDPL.ImageType.Other;
                                if (selectedItem.toLowerCase().endsWith(".pcx")) {
                                    imgType = DocumentDPL.ImageType.PCXFlipped_8Bit;
                                }

                                Bitmap anImage = BitmapFactory.decodeFile(selectedItem);

                                docDPL.writeImage(anImage, 150, 0, 0, paramDPL);
                                printData = docDPL.getDocumentData();
                            }//end else

                        break;
                }
                //case end
            }
            //=====================Start Connection Thread=======================================//
            //new Thread(RP2_4PrintMainActivity.this, "PrintingTask").start();
            //new Thread(PrintRP4PDF.this, "PrintingTask").start();
        }
        catch (Exception e) {
            // Application error message box
            e.printStackTrace();
//            AlertDialog.Builder builder = new AlertDialog.Builder(RP2_4PrintMainActivity.this);
//            builder.setTitle("Application Error")
//                    .setMessage(e.getMessage())
//                    .setCancelable(false)
//                    .setNegativeButton("Close",new DialogInterface.OnClickListener() {
//                        public void onClick(DialogInterface dialog, int id) {
//                            dialog.cancel();
//                        }
//                    });
//            AlertDialog alert = builder.create();
//            alert.show();
        }

    }

    public void DisplayPrintingStatusMessage(String MsgStr) {
        g_PrintStatusStr = MsgStr;

        m_handler.post(new Runnable() {
            public void run() {
                //((TextView)findViewById(R.id.printing_status_textview)).setText(g_PrintStatusStr);
            }// run()
        });
    }



}