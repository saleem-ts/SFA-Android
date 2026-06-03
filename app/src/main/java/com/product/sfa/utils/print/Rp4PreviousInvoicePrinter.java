package com.product.sfa.utils.print;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfDocument;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.util.DisplayMetrics;

import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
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
import com.product.sfa.utils.sqlite.adapter.PreviousInvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PreviousInvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.StartDayTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import honeywell.connection.ConnectionBase;
import honeywell.connection.Connection_Bluetooth;
import honeywell.printer.DocumentDPL;
import honeywell.printer.DocumentLP;

import static java.lang.Double.parseDouble;
import static java.lang.String.format;

public class Rp4PreviousInvoicePrinter implements Runnable {

    Context context;
    Rp4PrinterCallBack callBack;

    byte[] printData = {0};
    private DocumentDPL docDPL;
    private DocumentLP docLP;
    private int m_printHeadWidth = 832;
    private String filePath = "";
    private String pdfType = "";
    private String id = "";
    private String cusId = "";
    String printstatus = "";
    private ArrayList<SalesHeaderDataModel> invoice_list = new ArrayList<>();
    private ArrayList<ARCollectionHeaderDataModel> ar_list = new ArrayList<>();
    private LogFile logFile;
    String FGSeperate = "N";

    ConnectionBase conn = null;
    private String m_printerMAC = null;

    public Rp4PreviousInvoicePrinter(Context context, String filePath, String m_printerMAC, String pdfType, String id, String cusId, String docStatus) {
        this.context = context;
        this.filePath = filePath;
        this.m_printerMAC = m_printerMAC;
        this.pdfType = pdfType;
        this.cusId = cusId;
        this.id = id;
        this.printstatus = docStatus;
        if (logFile == null)
            logFile = new LogFile(context);
    }
//DPL
//    public void print() {
//        callBack = (Rp4PrinterCallBack) context;
//
//        Pattern pattern = Pattern.compile("[0-9A-Fa-f]{12}");
//        Matcher matcher = pattern.matcher(m_printerMAC);
//        if (matcher.matches()) {
//            if (!m_printerMAC.contains(":")) {
//                m_printerMAC = formatBluetoothAddress(m_printerMAC);
//            }
//
//        }
//        if (!BluetoothAdapter.checkBluetoothAddress(m_printerMAC)) {
//
//            callBack.OnErrorPrinting("Invalid Bluetooth Address format");
//        }
//
//        if (pdfType.equals("inv")) {
//            createInvPdf();
//        } else if (pdfType.equals("van")) {
//            createVanPdf();
//        } else if (pdfType.equals("ar")) {
//            createArPdf();
//        }
//
//        try {
//            printData = new byte[]{0};
//            docDPL = new DocumentDPL();
//            docDPL.writePDF(filePath, m_printHeadWidth, 0, 0);
//            printData = docDPL.getDocumentData();
//
//            new Thread(Rp4Printer.this, "PrintingTask").start();
//        } catch (Exception e) {
//            callBack.OnErrorPrinting(e.getLocalizedMessage());
//            e.printStackTrace();
//
//        }
//    }

    public void print() {
        callBack = (Rp4PrinterCallBack) context;

        Pattern pattern = Pattern.compile("[0-9A-Fa-f]{12}");
        Matcher matcher = pattern.matcher(m_printerMAC);
        if (matcher.matches()) {
            if (!m_printerMAC.contains(":")) {
                m_printerMAC = formatBluetoothAddress(m_printerMAC);
            }

        }
        if (!BluetoothAdapter.checkBluetoothAddress(m_printerMAC)) {

            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("App Crash  priniting RP4    Time: " + date);
            logFile.generateValueLog("Invalid Bluetooth Address format");
            callBack.OnErrorPrinting("Invalid Bluetooth Address format");
        }

        if (pdfType.equals("inv")) {
            createInvPdf();
        } else if (pdfType.equals("van")) {
            createVanPdf();
        } else if (pdfType.equals("ar")) {
            createArPdf();
        }

        try {
            printData = new byte[]{0};
            docLP = new DocumentLP("!");
            docLP.writePDF(filePath, m_printHeadWidth);
            printData = docLP.getDocumentData();

            new Thread(Rp4PreviousInvoicePrinter.this, "PrintingTask").start();
        } catch (Exception e) {
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("App Crash  priniting RP4    Time: " + date);
            logFile.generateValueLog(e.getLocalizedMessage());

            callBack.OnErrorPrinting(e.getLocalizedMessage());
            e.printStackTrace();

        }
    }

    @Override
    public void run() {
        try {
            conn = null;
            Looper.prepare();
            conn = Connection_Bluetooth.createClient(m_printerMAC, false);
            if (!conn.getIsOpen()) {
                conn.open();
            }
            int bytesWritten = 0;
            int bytesToWrite = 1024;
            int totalBytes = printData.length;
            int remainingBytes = totalBytes;
            while (bytesWritten < totalBytes) {
                if (remainingBytes < bytesToWrite)
                    bytesToWrite = remainingBytes;

                conn.write(printData, bytesWritten, bytesToWrite);
                bytesWritten += bytesToWrite;
                remainingBytes = remainingBytes - bytesToWrite;
                Thread.sleep(100);
            }
            conn.close();
            if (pdfType.equals("inv")) {
                //PreviousInvoiceHeaderTableAdapter.updateDuplicateStatus(id);
//                invoice_list = PreviousInvoiceHeaderTableAdapter.getPrintingStatusDatas(id);
//                ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
//                for (int i = 0; i < invoice_list.size(); i++) {
//                    SalesHeaderDataModel list = new SalesHeaderDataModel();
//                    list.setSalId(String.valueOf(id));
//                    list.setSaleNumber(invoice_list.get(i).getSaleNumber());
//                    list.setOldDuplicateStatus(printstatus);
//                    list.setNewDuplicateStatus(invoice_list.get(i).getNewDuplicateStatus());
//                    list.setPrinterName("RP4");
//                    list.setCreatedDateTime(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
//                    if (printstatus.equals("N")) {
//                        list.setOrgDupStatus("O");
//                    } else {
//                        list.setOrgDupStatus("D");
//                    }
//                    model.add(list);
//                }
//                InvoicePrintingStatusTableAdapter.insertAllPrintingData(model);
            } else if (pdfType.equals("ar")) {
                ARCollectionHeaderTableAdapter.updateDuplicateStatus(id);
                ar_list = ARCollectionHeaderTableAdapter.getPrintingStatusDatas(id);
                ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
                for (int i = 0; i < ar_list.size(); i++) {
                    ARCollectionHeaderDataModel list = new ARCollectionHeaderDataModel();
                    list.setArh_ID(String.valueOf(id));
                    list.setArCollectionID(ar_list.get(i).getArCollectionID());
                    list.setOldDuplicateStatus(printstatus);
                    list.setNewDuplicateStatus(ar_list.get(i).getNewDuplicateStatus());
                    list.setPrinterName("RP4");
                    list.setCreatedDateTime(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    if (printstatus.equals("N")) {
                        list.setOrgDupStatus("O");
                    } else {
                        list.setOrgDupStatus("D");
                    }
                    model.add(list);
                }
                ArPrintingStatusTableAdapter.insertAllPrintingData(model);
            }

            callBack.OnSuccessPrinting("success");

        } catch (InterruptedException e) {
            e.printStackTrace();
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("App Crash  priniting RP4    Time: " + date);
            logFile.generateValueLog(e.getLocalizedMessage());
            callBack.OnErrorPrinting(e.getLocalizedMessage());
        } catch (Exception e) {
            e.printStackTrace();
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("App Crash  priniting RP4    Time: " + date);
            logFile.generateValueLog(e.getLocalizedMessage());
            callBack.OnErrorPrinting(e.getLocalizedMessage());
        }
    }

    public interface Rp4PrinterCallBack {
        void OnSuccessPrinting(String msg);

        void OnErrorPrinting(String msg);
    }

    public String formatBluetoothAddress(String bluetoothAddr) {
        //Format MAC address string
        StringBuilder formattedBTAddress = new StringBuilder(bluetoothAddr);
        for (int bluetoothAddrPosition = 2; bluetoothAddrPosition <= formattedBTAddress.length() - 2; bluetoothAddrPosition += 3)
            formattedBTAddress.insert(bluetoothAddrPosition, ":");
        return formattedBTAddress.toString();
    }


    public void createInvPdf() {


        Double subtotal = 0.0;
        Double linetotal = 0.0;
        Double disc = 0.0;
        Double linetotalret = 0.0;
        double balanceamt = 0.0;
        Double subtotalret = 0.0;
        Double discret = 0.0;

        Double subtotalfg = 0.0;
        Double discfg = 0.0;
        Double linetotalfg = 0.0;


        PreviousInvoiceHeaderTableAdapter.init(context);
        CustomerTableAdapter.init(context);
        CustomerVisitStatusTableAdapter.init(context);
        PreviousInvoiceDetailTableAdapter.init(context);
        RouteItemsTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(context);
        InvoicePrintingStatusTableAdapter.init(context);
        ArPrintingStatusTableAdapter.init(context);

        //path creation if not exists
        createFolderForPrinting();

        //Data fetching
        SalesHeaderDataModel invHeaderDataModel = new SalesHeaderDataModel();
        invHeaderDataModel = PreviousInvoiceHeaderTableAdapter.getPDFSingleSalesHeaderData();
        CustomerDataModel cusModel = CustomerTableAdapter.getPDFRouteCustomers(cusId);
        ArrayList<SalesDetailDataModel> invDetailDataModels = new ArrayList<>();
        invDetailDataModels.addAll(PreviousInvoiceDetailTableAdapter.getPDFAllSalesDetails());
        ArrayList<SalesDetailDataModel> invSaleDetails = new ArrayList<>();
        ArrayList<SalesDetailDataModel> invReturnDetails = new ArrayList<>();
        ArrayList<SalesDetailDataModel> invFGDetails = new ArrayList<>();
        ArrayList<SalesDetailDataModel> invFCDetails = new ArrayList<>();
        invSaleDetails.addAll(getInvFilterByType(invDetailDataModels, "SL"));
        invReturnDetails.addAll(getInvFilterByType(invDetailDataModels, "BR"));
        invFGDetails.addAll(getInvFilterByType(invDetailDataModels, "FG"));
        invFCDetails.addAll(getInvFilterByType(invDetailDataModels, "FC"));
        FGSeperate = invHeaderDataModel.getFgseperate();

        int pageHeight = 77;
        if (invSaleDetails.size() > 0) {
            pageHeight = pageHeight + (invSaleDetails.size() * 9) + 25;
        }

        if (invReturnDetails.size() > 0) {
            pageHeight = pageHeight + (invReturnDetails.size() * 9) + 25;
        }
        if (FGSeperate.equals("N")) {
            if (invFGDetails.size() > 0) {
                pageHeight = pageHeight + (invFGDetails.size() * 9) + 25;
            }
        }

        if (invFCDetails.size() > 0) {
            pageHeight = pageHeight + (invFCDetails.size() * 9) + 25;
        }

        if(FGSeperate.equals("Y")){
            if (invFGDetails.size() > 0) {
                pageHeight = pageHeight + 77+ 70;
                pageHeight = pageHeight + (invFGDetails.size() * 9) + 25;
            }
        }
        pageHeight = pageHeight + 100;


        //pdf init
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo mypageInfo = new PdfDocument.PageInfo.Builder(162, pageHeight, 1).create();
        PdfDocument.Page myPage = pdfDocument.startPage(mypageInfo);
        Canvas canvas = myPage.getCanvas();


        //Header
        Paint headerTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headerTitle.setTextSize(3f);
        headerTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("KUWAIT DAIRY COMPANY", 5, 10, headerTitle);
        canvas.drawText("Salebyia block 1 building 68-69,", 5, 13f, headerTitle);
        canvas.drawText("P.O.BOX 3240,Safat 13033 Kuwait", 5, 16f, headerTitle);
        canvas.drawText("Tel:(+965)22257212", 5, 19f, headerTitle);
        canvas.drawText("Fax:(+965)24676612", 5, 22f, headerTitle);


        Bitmap bmp = getBitmapFromVectorDrawable(context, R.drawable.ic_kdcow_logo);
        bmp.setDensity(DisplayMetrics.DENSITY_XXXHIGH);
        canvas.drawBitmap(bmp, 60f, 0f, null);


        headerTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("اشركة الكويتية الألبان", 157, 10, headerTitle);
        canvas.drawText("الصليبية قطعة 1 بناية 69-68", 157, 13, headerTitle);
        canvas.drawText(" صندوق بريد 3240 الصفاة 13033 الكويت", 157, 16, headerTitle);
        canvas.drawText("هاتف:(+965)22257212", 157, 19, headerTitle);
        canvas.drawText("فاكس:(+965)24676612", 157, 22, headerTitle);

        //Invoice Header

        //Larger heading 1
        Paint generatedHeadTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedHeadTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        generatedHeadTitle.setTextAlign(Paint.Align.CENTER);
        generatedHeadTitle.setTextSize(4.5f);
        if (invHeaderDataModel.getPayment_type().equals("CR")) {
            canvas.drawText("CREDIT INVOICE      الإئتمان فاتورة", 81, 37, generatedHeadTitle);
        } else {
            canvas.drawText("CASH INVOICE    نقدية فاتورة", 81, 37, generatedHeadTitle);
        }


        //Heading details
        Paint generatedTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedTitle.setTextAlign(Paint.Align.LEFT);
        generatedTitle.setTextSize(3f);
//        canvas.drawText("CUSTOMER MAIN #", 5, 42, generatedTitle);
//        canvas.drawText(": " + cusModel.getGroupCode(), 32, 42, generatedTitle);
//        canvas.drawText("CUST. MAIN NAME", 5, 46, generatedTitle);
//        canvas.drawText(": " + setStringLength(cusModel.getGroupName(), 29), 32, 46, generatedTitle);
        canvas.drawText("CUSTOMER BRN #", 5, 42, generatedTitle);
        canvas.drawText(": " + cusModel.getCus_Code(), 32, 42, generatedTitle);
        canvas.drawText("CUST. BRN NAME", 5, 46, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCus_Name(), 29), 32, 46, generatedTitle);
        canvas.drawText("ADDRESS", 5, 50, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCus_Address(), 29), 32, 50, generatedTitle);
        canvas.drawText("INVOICE #", 5, 54, generatedTitle);
        canvas.drawText(": " + invHeaderDataModel.getSaleNumber(), 32, 54, generatedTitle);
        canvas.drawText("INVOICE # (KFH)", 5, 58, generatedTitle);
        canvas.drawText(": " + invHeaderDataModel.getAltinvnumber(), 32, 58, generatedTitle);
        canvas.drawText("INVOICE DATE", 5, 62, generatedTitle);
        canvas.drawText(": " + invHeaderDataModel.getCreatedDateTime(), 32, 62, generatedTitle);
        canvas.drawText("CUST CATG", 5, 66, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCat_NAME(), 29), 32, 66, generatedTitle);
        canvas.drawText("SM#  & NAME", 5, 70, generatedTitle);
        canvas.drawText(": ", 32, 70, generatedTitle);
        canvas.drawText("ROUTE# & NAME", 5, 74, generatedTitle);
        canvas.drawText(": ", 32, 74, generatedTitle);

        generatedTitle.setTextAlign(Paint.Align.RIGHT);
//        canvas.drawText("كود العميل", 157, 42, generatedTitle);
//        canvas.drawText(cusModel.getGroupCode() + " :", 133, 42, generatedTitle);
//        canvas.drawText("اسم العميل", 157, 46, generatedTitle);
//        canvas.drawText(": " + setStringLength(cusModel.getCusNameArabic(), 29), 133, 46, generatedTitle);
        canvas.drawText("كود الفرع", 157, 42, generatedTitle);
        canvas.drawText(cusModel.getCus_Code() + " :", 133, 42, generatedTitle);
        canvas.drawText("اسم الفرع", 157, 46, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCusNameArabic(), 29), 133, 46, generatedTitle);
        canvas.drawText("العنوان", 157, 50, generatedTitle);
        canvas.drawText(setStringLength(cusModel.getCusAddressArabic(), 29) + " :", 133, 50, generatedTitle);
        canvas.drawText("رقم الفاتورة", 157, 54, generatedTitle);
        canvas.drawText(invHeaderDataModel.getSaleNumber() + " :", 133, 54, generatedTitle);
        canvas.drawText("رقم الفاتورة (KFH)", 157, 58, generatedTitle);
        canvas.drawText(invHeaderDataModel.getAltinvnumber() + " :", 133, 58, generatedTitle);
        canvas.drawText("تاريخ الفاتورة", 157, 62, generatedTitle);
        canvas.drawText(invHeaderDataModel.getCreatedDateTime() + " :", 133, 62, generatedTitle);
        canvas.drawText("فئة العملاء", 157, 66, generatedTitle);
        canvas.drawText(setStringLength(cusModel.getCat_NAME(), 29) + " :", 133, 66, generatedTitle);
        canvas.drawText("كود - اسم المندوب", 157, 70, generatedTitle);
        canvas.drawText(" :", 133, 70, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(LoginSharedPref.getUserCode() + " - " + LoginSharedPref.getUserName(), 81, 70, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("كود - اسم خط السير", 157, 74, generatedTitle);
        canvas.drawText(" :", 133, 74, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName(), 81, 74, generatedTitle);


        //Larger heading 2
        Paint headingTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headingTitle.setTextAlign(Paint.Align.CENTER);
        headingTitle.setTextSize(3.5f);
        canvas.drawText("START TIME : " + CustomerVisitStatusTableAdapter.getStartTime(invHeaderDataModel.getTransactionID()) +
                "  END TIME : " + invHeaderDataModel.getTransactionTime(), 81, 81, headingTitle);


        int y = 81;
        //Invoice Details

        //Return
        if (invReturnDetails.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTextAlign(Paint.Align.CENTER);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(4f);
            canvas.drawText("RETURNS  مرتجع", 81, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(3.5f);
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            //5 - 16
            canvas.drawText("ITEM #", 5, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("رقم", 16, y + 22, columnNameTitle);
            canvas.drawText("الصنف", 16, y + 26, columnNameTitle);

//            //17- 28
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("CUST ", 17, y + 18, columnNameTitle);
//            canvas.drawText("ITEM #", 17, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("رقم صنف ", 28, y + 24, columnNameTitle);
//            canvas.drawText("العميل", 28, y + 27, columnNameTitle);

            //19-55
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("DESCRIPTION", 19, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("وصف", 55, y + 22, columnNameTitle);

            //59-68
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("UOM", 59, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الشد", 68, y + 22, columnNameTitle);

            //72 - 84
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("H.QTY", 72, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أعلى /", 84, y + 22, columnNameTitle);
            canvas.drawText("الكمية", 84, y + 26, columnNameTitle);

            //88 - 100
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("L.QTY", 88, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أقل / ", 100, y + 22, columnNameTitle);
            canvas.drawText("الكمية", 100, y + 26, columnNameTitle);

            //104 - 120
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("H.PRICE", 104, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أعلى / ", 120, y + 22, columnNameTitle);
            canvas.drawText("سعر", 120, y + 26, columnNameTitle);

            //124 - 139
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("L.PRICE", 124, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أقل / ", 139, y + 24, columnNameTitle);
            canvas.drawText("سعر", 139, y + 27, columnNameTitle);

            //143 - 157
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("TOTAL", 143, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("المجموع", 157, y + 24, columnNameTitle);

//            //137 - 144
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("DISC", 137, y + 18, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الخصم", 144, y + 24, columnNameTitle);

//            //147 - 157
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("TOTAL", 147, y + 18, columnNameTitle);
//            canvas.drawText("AMT.", 147, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الاجمالي", 157, y + 24, columnNameTitle);

            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 28, 157, y + 28, columnNameUnderLine);


            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(3.5f);

            y = y + 28;

            for (int inv = 0; inv < invReturnDetails.size(); inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(invReturnDetails.get(inv).getCld_itm_id()), 4), 5, y2, columnValueTitle);
                //  canvas.drawText(setStringLength(invReturnDetails.get(inv).getCus_itm_code(), 6), 17, y2, columnValueTitle);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(invReturnDetails.get(inv).getCld_itm_id()), 20), 19, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(invReturnDetails.get(inv).getCld_itm_id()), 20), 55, y2 + 4, columnValueTitle);
                canvas.drawText(RouteItemsSelUOMTableAdapter.getHigherUom(invReturnDetails.get(inv).getCld_itm_id()), 68, y2, columnValueTitle);
                canvas.drawText(invReturnDetails.get(inv).getCaseQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invReturnDetails.get(inv).getCld_itm_id(), invReturnDetails.get(inv).getH_uom_id()), 84, y2, columnValueTitle);
                canvas.drawText(invReturnDetails.get(inv).getPieceQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invReturnDetails.get(inv).getCld_itm_id(), invReturnDetails.get(inv).getL_uom_id()), 100, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invReturnDetails.get(inv).getCasePrice())), 120, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invReturnDetails.get(inv).getPiecePrice())), 139, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -parseDouble(invReturnDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 144, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invReturnDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
                y = y + 9;
                subtotalret = subtotalret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invReturnDetails.get(inv).getLineTotal())));
                linetotalret = linetotalret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invReturnDetails.get(inv).getLineTotal())));
                discret = discret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
            }


            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;

            //table footer 1
            Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnFooter.setTextSize(3.5f);
            columnFooter.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("TOTAL", 136, y + 5, columnFooter);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -subtotalret), 157, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discret), 144, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalret), 157, y + 5, columnFooter);
            y = y + 5;


        }

        //sales
        if (invSaleDetails.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTextAlign(Paint.Align.CENTER);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(4f);
            canvas.drawText("SALES  مبيعات", 81, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(3.5f);
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            //5 - 14
            canvas.drawText("ITEM #", 5, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("رقم", 16, y + 22, columnNameTitle);
            canvas.drawText("الصنف", 16, y + 26, columnNameTitle);

//            //17- 28
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("CUST ", 17, y + 18, columnNameTitle);
//            canvas.drawText("ITEM #", 17, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("رقم صنف ", 28, y + 24, columnNameTitle);
//            canvas.drawText("العميل", 28, y + 27, columnNameTitle);

            //19-55
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("DESCRIPTION", 19, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("وصف", 55, y + 22, columnNameTitle);

            //59-68
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("UOM", 59, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الشد", 68, y + 22, columnNameTitle);

            //72 - 84
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("H.QTY", 72, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أعلى /", 84, y + 22, columnNameTitle);
            canvas.drawText("الكمية", 84, y + 26, columnNameTitle);

            //88 - 100
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("L.QTY", 88, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أقل / ", 100, y + 22, columnNameTitle);
            canvas.drawText("الكمية", 100, y + 26, columnNameTitle);

            //104 - 120
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("H.PRICE", 104, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أعلى / ", 120, y + 22, columnNameTitle);
            canvas.drawText("سعر", 120, y + 26, columnNameTitle);

            //124 - 139
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("L.PRICE", 124, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أقل / ", 139, y + 24, columnNameTitle);
            canvas.drawText("سعر", 139, y + 27, columnNameTitle);

            //143 - 157
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("TOTAL", 143, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("المجموع", 157, y + 24, columnNameTitle);

//            //137 - 144
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("DISC", 137, y + 18, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الخصم", 144, y + 24, columnNameTitle);

//            //147 - 157
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("TOTAL", 147, y + 18, columnNameTitle);
//            canvas.drawText("AMT.", 147, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الاجمالي", 157, y + 24, columnNameTitle);


            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 28, 157, y + 28, columnNameUnderLine);


            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(3.5f);

            y = y + 28;

            for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                int y2 = y + 5;

                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()), 4), 5, y2, columnValueTitle);
                //  canvas.drawText(setStringLength(invReturnDetails.get(inv).getCus_itm_code(), 6), 17, y2, columnValueTitle);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()), 20), 19, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id()), 20), 55, y2 + 4, columnValueTitle);
                canvas.drawText(RouteItemsSelUOMTableAdapter.getHigherUom(invSaleDetails.get(inv).getCld_itm_id()), 68, y2, columnValueTitle);
                canvas.drawText(invSaleDetails.get(inv).getCaseQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(), invSaleDetails.get(inv).getH_uom_id()), 84, y2, columnValueTitle);
                canvas.drawText(invSaleDetails.get(inv).getPieceQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invSaleDetails.get(inv).getCld_itm_id(), invSaleDetails.get(inv).getL_uom_id()), 100, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getCasePrice())), 120, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getPiecePrice())), 139, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getLineTotal())-parseDouble(invSaleDetails.get(inv).getDiscount())), 157, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 144, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invReturnDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
                y = y + 9;

                subtotal = subtotal + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getLineTotal())));
                //               linetotal = linetotal + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getLineTotal())));
//                disc = disc + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

                linetotal=linetotal+Double.parseDouble(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", parseDouble(invSaleDetails.get(inv).getLineTotal())-parseDouble(invSaleDetails.get(inv).getDiscount())));

                disc= disc + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invSaleDetails.get(inv).getDiscount())));

            }


            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;

            //table footer 1
            Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnFooter.setTextSize(3.5f);
            columnFooter.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("TOTAL", 139, y + 5, columnFooter);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal), 157, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc), 144, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal), 157, y + 5, columnFooter);
            y = y + 5;

        }

        //Free Good
        if (FGSeperate.equals("N")) {
            if (invFGDetails.size() > 0) {

                Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
                detailTitle.setTextAlign(Paint.Align.CENTER);
                detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                detailTitle.setTextSize(4f);
                canvas.drawText("FREE GOODS  بضائع مجانية", 81, y + 7, detailTitle);


                //Line 1
                Paint columnNameUnderLine = new Paint();
                columnNameUnderLine.setStrokeWidth(0.5f);
                canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


                //Table column name
                Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
                columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                columnNameTitle.setTextSize(3.5f);
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                //5 - 16
                canvas.drawText("ITEM #", 5, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("رقم", 16, y + 22, columnNameTitle);
                canvas.drawText("الصنف", 16, y + 26, columnNameTitle);

//            //17- 28
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("CUST ", 17, y + 18, columnNameTitle);
//            canvas.drawText("ITEM #", 17, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("رقم صنف ", 28, y + 24, columnNameTitle);
//            canvas.drawText("العميل", 28, y + 27, columnNameTitle);

                //19-55
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("DESCRIPTION", 19, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("وصف", 55, y + 22, columnNameTitle);

                //59-68
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("UOM", 59, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("الشد", 68, y + 22, columnNameTitle);

                //72 - 84
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("H.QTY", 72, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أعلى /", 84, y + 22, columnNameTitle);
                canvas.drawText("الكمية", 84, y + 26, columnNameTitle);

                //88 - 100
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("L.QTY", 88, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أقل / ", 100, y + 22, columnNameTitle);
                canvas.drawText("الكمية", 100, y + 26, columnNameTitle);

                //104 - 120
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("H.PRICE", 104, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أعلى / ", 120, y + 22, columnNameTitle);
                canvas.drawText("سعر", 120, y + 26, columnNameTitle);

                //124 - 139
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("L.PRICE", 124, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أقل / ", 139, y + 24, columnNameTitle);
                canvas.drawText("سعر", 139, y + 27, columnNameTitle);

                //143 - 157
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("TOTAL", 143, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("المجموع", 157, y + 24, columnNameTitle);

//            //137 - 144
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("DISC", 137, y + 18, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الخصم", 144, y + 24, columnNameTitle);

//            //147 - 157
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("TOTAL", 147, y + 18, columnNameTitle);
//            canvas.drawText("AMT.", 147, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الاجمالي", 157, y + 24, columnNameTitle);

                //Line 2
                columnNameUnderLine.setStrokeWidth(0.5f);
                canvas.drawLine(5, y + 28, 157, y + 28, columnNameUnderLine);


                //Table Coloum Value
                Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
                columnValueTitle.setTextSize(3.5f);

                y = y + 28;

                for (int inv = 0; inv < invFGDetails.size(); inv++) {
                    int y2 = y + 5;
                    columnValueTitle.setTextAlign(Paint.Align.LEFT);
                    canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(invFGDetails.get(inv).getCld_itm_id()), 4), 5, y2, columnValueTitle);
                    //  canvas.drawText(setStringLength(invFGDetails.get(inv).getCus_itm_code(), 6), 17, y2, columnValueTitle);
                    canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(invFGDetails.get(inv).getCld_itm_id()), 20), 19, y2, columnValueTitle);
                    columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                    canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(invFGDetails.get(inv).getCld_itm_id()), 20), 55, y2 + 4, columnValueTitle);
                    canvas.drawText(RouteItemsSelUOMTableAdapter.getHigherUom(invFGDetails.get(inv).getCld_itm_id()), 68, y2, columnValueTitle);
                    canvas.drawText(invFGDetails.get(inv).getCaseQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invFGDetails.get(inv).getCld_itm_id(), invFGDetails.get(inv).getH_uom_id()), 84, y2, columnValueTitle);
                    canvas.drawText(invFGDetails.get(inv).getPieceQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invFGDetails.get(inv).getCld_itm_id(), invFGDetails.get(inv).getL_uom_id()), 100, y2, columnValueTitle);
                    canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getCasePrice())), 120, y2, columnValueTitle);
                    canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getPiecePrice())), 139, y2, columnValueTitle);
                    canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -parseDouble(invFGDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 144, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
                    y = y + 9;
                    subtotalfg = subtotalfg + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getLineTotal())));
//                linetotalret = linetotalret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getLineTotal())));
//                discret = discret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                }


                //Line 3
                Paint columnValueUnderLine = new Paint();
                columnValueUnderLine.setStrokeWidth(0.5f);
                canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
                y = y + 2;

                //table footer 1
                Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
                columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                columnFooter.setTextSize(3.5f);
                columnFooter.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("TOTAL", 136, y + 5, columnFooter);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subtotalfg), 157, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discret), 144, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalret), 157, y + 5, columnFooter);
                y = y + 5;


            }
        }

        //manual free good
        if (invFCDetails.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTextAlign(Paint.Align.CENTER);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(4f);
            //canvas.drawText("MANUAL FREE GOOD دليل مجاني جيد", 81, y + 7, detailTitle);
            canvas.drawText("FREE GOODS  بضائع مجانية", 81, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(3.5f);
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            //5 - 16
            canvas.drawText("ITEM #", 5, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("رقم", 16, y + 22, columnNameTitle);
            canvas.drawText("الصنف", 16, y + 26, columnNameTitle);

//            //17- 28
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("CUST ", 17, y + 18, columnNameTitle);
//            canvas.drawText("ITEM #", 17, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("رقم صنف ", 28, y + 24, columnNameTitle);
//            canvas.drawText("العميل", 28, y + 27, columnNameTitle);

            //19-55
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("DESCRIPTION", 19, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("وصف", 55, y + 22, columnNameTitle);

            //59-68
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("UOM", 59, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الشد", 68, y + 22, columnNameTitle);

            //72 - 84
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("H.QTY", 72, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أعلى /", 84, y + 22, columnNameTitle);
            canvas.drawText("الكمية", 84, y + 26, columnNameTitle);

            //88 - 100
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("L.QTY", 88, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أقل / ", 100, y + 22, columnNameTitle);
            canvas.drawText("الكمية", 100, y + 26, columnNameTitle);

            //104 - 120
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("H.PRICE", 104, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أعلى / ", 120, y + 22, columnNameTitle);
            canvas.drawText("سعر", 120, y + 26, columnNameTitle);

            //124 - 139
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("L.PRICE", 124, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("أقل / ", 139, y + 24, columnNameTitle);
            canvas.drawText("سعر", 139, y + 27, columnNameTitle);

            //143 - 157
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("TOTAL", 143, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("المجموع", 157, y + 24, columnNameTitle);

//            //137 - 144
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("DISC", 137, y + 18, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الخصم", 144, y + 24, columnNameTitle);

//            //147 - 157
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("TOTAL", 147, y + 18, columnNameTitle);
//            canvas.drawText("AMT.", 147, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الاجمالي", 157, y + 24, columnNameTitle);

            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 28, 157, y + 28, columnNameUnderLine);


            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(3.5f);

            y = y + 28;

            for (int inv = 0; inv < invFCDetails.size(); inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(invFCDetails.get(inv).getCld_itm_id()), 4), 5, y2, columnValueTitle);
                //  canvas.drawText(setStringLength(invFCDetails.get(inv).getCus_itm_code(), 6), 17, y2, columnValueTitle);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(invFCDetails.get(inv).getCld_itm_id()), 20), 19, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(invFCDetails.get(inv).getCld_itm_id()), 20), 55, y2 + 4, columnValueTitle);
                canvas.drawText(RouteItemsSelUOMTableAdapter.getHigherUom(invFCDetails.get(inv).getCld_itm_id()), 68, y2, columnValueTitle);
                canvas.drawText(invFCDetails.get(inv).getCaseQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invFCDetails.get(inv).getCld_itm_id(), invFCDetails.get(inv).getH_uom_id()), 84, y2, columnValueTitle);
                canvas.drawText(invFCDetails.get(inv).getPieceQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invFCDetails.get(inv).getCld_itm_id(), invFCDetails.get(inv).getL_uom_id()), 100, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFCDetails.get(inv).getCasePrice())), 120, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFCDetails.get(inv).getPiecePrice())), 139, y2, columnValueTitle);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -parseDouble(invFCDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 144, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFCDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
                y = y + 9;
                subtotalfg = subtotalfg + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFCDetails.get(inv).getLineTotal())));
//                linetotalret = linetotalret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFCDetails.get(inv).getLineTotal())));
//                discret = discret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
            }


            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;

            //table footer 1
            Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnFooter.setTextSize(3.5f);
            columnFooter.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("TOTAL", 136, y + 5, columnFooter);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subtotalfg), 157, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discret), 144, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalret), 157, y + 5, columnFooter);
            y = y + 5;


        }


        //footer
        Paint footer = new Paint(Paint.LINEAR_TEXT_FLAG);
        footer.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        footer.setTextSize(3.5f);

        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("SALES AMOUNT BEFORE DISCOUNT", 5, y + 10, footer);
        canvas.drawText(":", 65, y + 10, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("مبلغ المبيعات قبل الخصم", 157, y + 10, footer);
        canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subtotal), 120, y + 10, footer);

        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("SPECIAL DISCOUNT AMOUNT", 5, y + 14, footer);
        canvas.drawText(":", 65, y + 14, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("مبلغ الخصم الخاص", 157, y + 14, footer);
        canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc), 120, y + 14, footer);


        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("TODAY SALES", 5, y + 20, footer);
        canvas.drawText(":", 40, y + 20, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("مبيعات اليوم", 65, y + 20, footer);
        canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal), 85, y + 20, footer);


        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("RETURN SALES", 5, y + 24, footer);
        canvas.drawText(":", 40, y + 24, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("مرتجع مبيعات", 65, y + 24, footer);
        canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -linetotalret), 85, y + 24, footer);


        Paint footerValueUnderLine = new Paint();
        footerValueUnderLine.setStrokeWidth(0.2f);
        canvas.drawLine(5, y + 25, 85, y + 25, footerValueUnderLine);


        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("FINAL AMOUNT", 5, y + 29, footer);
        canvas.drawText(":", 40, y + 29, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("القيمة النهائية", 65, y + 29, footer);
        double finalAmt = subtotal - subtotalret;
        canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal-linetotalret), 85, y + 29, footer);

        if (cusModel.getCus_type().equals("TC")) {
            footer.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("CASH PAID", 5, y + 33, footer);
            canvas.drawText(":", 40, y + 33, footer);
            footer.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("النقدية المدفوعة", 65, y + 33, footer);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invHeaderDataModel.getTotalAmoutPaid()), 85, y + 33, footer);


            footer.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("PREVIOUS BALANCE", 5, y + 37, footer);
            canvas.drawText(":", 40, y + 37, footer);
            footer.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الرصيد السابق", 65, y + 37, footer);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt), 85, y + 37, footer);


            footer.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("CURRENT BALANCE", 5, y + 41, footer);
            canvas.drawText(":", 40, y + 41, footer);
            footer.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الرصيد الحالي", 65, y + 41, footer);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt + ((linetotal-linetotalret) - invHeaderDataModel.getTotalAmoutPaid())), 85, y + 41, footer);
            footer.setTextAlign(Paint.Align.LEFT);

        } else if (cusModel.getCus_type().equals("CR")) {
        } else {
            footer.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("CASH PAID", 5, y + 33, footer);
            canvas.drawText(":", 40, y + 33, footer);
            footer.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("النقدية المدفوعة", 65, y + 33, footer);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invHeaderDataModel.getTotalAmoutPaid()), 85, y + 33, footer);
        }


        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText(LoginSharedPref.getSupervisor(), 100, y + 37, footer);
        canvas.drawText(LoginSharedPref.getMobile(), 100, y + 41, footer);
        canvas.drawText("S.SUPERVISOR ", 100, y + 45, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("مشرف", 157, y + 45, footer);
        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("SALESMAN SIGN: ............. بودنملا عيقوت", 5, y + 54, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("CUSTOMER SIGN & STAMP: ............. ليمعلا متخو عيقوت", 157, y + 54, footer);

        footer.setTextAlign(Paint.Align.CENTER);
        if (printstatus.equals("N")) {
            canvas.drawText("ORIGINAL", 81, y + 62, footer);
        } else {
            canvas.drawText("DUPLICATE", 81, y + 62, footer);
        }


        // IS seperate FG
        if (FGSeperate.equals("Y")  && invFGDetails.size() > 0) {
            y = y + 75;

            //Header
            Paint headerTitle1 = new Paint(Paint.LINEAR_TEXT_FLAG);
            headerTitle1.setTextSize(3f);
            headerTitle1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("KUWAIT DAIRY COMPANY", 5, y + 10, headerTitle1);
            canvas.drawText("Salebyia block 1 building 68-69,", 5, y + 13f, headerTitle1);
            canvas.drawText("P.O.BOX 3240,Safat 13033 Kuwait", 5, y + 16f, headerTitle1);
            canvas.drawText("Tel:(+965)22257212", 5, y + 19f, headerTitle1);
            canvas.drawText("Fax:(+965)24676612", 5, y + 22f, headerTitle1);


            Bitmap bmp1 = getBitmapFromVectorDrawable(context, R.drawable.ic_kdcow_logo);
            bmp1.setDensity(DisplayMetrics.DENSITY_XXXHIGH);
            canvas.drawBitmap(bmp1, 60f, y + 0f, null);


            headerTitle1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("اشركة الكويتية الألبان", 157, y + 10, headerTitle1);
            canvas.drawText("الصليبية قطعة 1 بناية 69-68", 157, y + 13, headerTitle1);
            canvas.drawText(" صندوق بريد 3240 الصفاة 13033 الكويت", 157, y + 16, headerTitle1);
            canvas.drawText("هاتف:(+965)22257212", 157, y + 19, headerTitle1);
            canvas.drawText("فاكس:(+965)24676612", 157, y + 22, headerTitle1);

            //Invoice Header

            //Larger heading 1
            Paint generatedHeadTitle1 = new Paint(Paint.LINEAR_TEXT_FLAG);
            generatedHeadTitle1.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            generatedHeadTitle1.setTextAlign(Paint.Align.CENTER);
            generatedHeadTitle1.setTextSize(4.5f);
            if (invHeaderDataModel.getPayment_type().equals("CR")) {
                canvas.drawText("CREDIT INVOICE      الإئتمان فاتورة", 81, y + 37, generatedHeadTitle1);
            } else {
                canvas.drawText("CASH INVOICE    نقدية فاتورة", 81, y + 37, generatedHeadTitle1);
            }


            //Heading details
            Paint generatedTitle1 = new Paint(Paint.LINEAR_TEXT_FLAG);
            generatedTitle1.setTextAlign(Paint.Align.LEFT);
            generatedTitle1.setTextSize(3f);
//        canvas.drawText("CUSTOMER MAIN #", 5, 42, generatedTitle);
//        canvas.drawText(": " + cusModel.getGroupCode(), 32, 42, generatedTitle);
//        canvas.drawText("CUST. MAIN NAME", 5, 46, generatedTitle);
//        canvas.drawText(": " + setStringLength(cusModel.getGroupName(), 29), 32, 46, generatedTitle);
            canvas.drawText("CUSTOMER BRN #", 5, y + 42, generatedTitle1);
            canvas.drawText(": " + cusModel.getCus_Code(), 32, y + 42, generatedTitle1);
            canvas.drawText("CUST. BRN NAME", 5, y + 46, generatedTitle1);
            canvas.drawText(": " + setStringLength(cusModel.getCus_Name(), 29), 32, y + 46, generatedTitle1);
            canvas.drawText("ADDRESS", 5, y + 50, generatedTitle1);
            canvas.drawText(": " + setStringLength(cusModel.getCus_Address(), 29), 32, y + 50, generatedTitle1);
            canvas.drawText("INVOICE #", 5, y + 54, generatedTitle1);
            canvas.drawText(": " + invHeaderDataModel.getSaleNumber() + "F", 32, y + 54, generatedTitle1);
            canvas.drawText("INVOICE # (KFH)", 5, y + 58, generatedTitle1);
            canvas.drawText(": " + invHeaderDataModel.getAltinvnumber(), 32, y + 58, generatedTitle1);
            canvas.drawText("INVOICE DATE", 5, y + 62, generatedTitle1);
            canvas.drawText(": " + invHeaderDataModel.getCreatedDateTime(), 32, y + 62, generatedTitle1);
            canvas.drawText("CUST CATG", 5, y + 66, generatedTitle1);
            canvas.drawText(": " + setStringLength(cusModel.getCat_NAME(), 29), 32, y + 66, generatedTitle1);
            canvas.drawText("SM#  & NAME", 5, y + 70, generatedTitle1);
            canvas.drawText(": ", 32, y + 70, generatedTitle1);
            canvas.drawText("ROUTE# & NAME", 5, y + 74, generatedTitle1);
            canvas.drawText(": ", 32, y + 74, generatedTitle1);

            generatedTitle1.setTextAlign(Paint.Align.RIGHT);
//        canvas.drawText("كود العميل", 157, 42, generatedTitle);
//        canvas.drawText(cusModel.getGroupCode() + " :", 133, 42, generatedTitle);
//        canvas.drawText("اسم العميل", 157, 46, generatedTitle);
//        canvas.drawText(": " + setStringLength(cusModel.getCusNameArabic(), 29), 133, 46, generatedTitle);
            canvas.drawText("كود الفرع", 157, y + 42, generatedTitle1);
            canvas.drawText(cusModel.getCus_Code() + " :", 133, y + 42, generatedTitle1);
            canvas.drawText("اسم الفرع", 157, y + 46, generatedTitle1);
            canvas.drawText(": " + setStringLength(cusModel.getCusNameArabic(), 29), 133, y + 46, generatedTitle1);
            canvas.drawText("العنوان", 157, y + 50, generatedTitle1);
            canvas.drawText(setStringLength(cusModel.getCusAddressArabic(), 29) + " :", 133, y + 50, generatedTitle1);
            canvas.drawText("رقم الفاتورة", 157, y + 54, generatedTitle1);
            canvas.drawText(invHeaderDataModel.getSaleNumber() + "F" + " :", 133, y + 54, generatedTitle1);
            canvas.drawText("رقم الفاتورة (KFH)", 157, y + 58, generatedTitle1);
            canvas.drawText(invHeaderDataModel.getAltinvnumber() + " :", 133, y + 58, generatedTitle1);
            canvas.drawText("تاريخ الفاتورة", 157, y + 62, generatedTitle1);
            canvas.drawText(invHeaderDataModel.getCreatedDateTime() + " :", 133, y + 62, generatedTitle1);
            canvas.drawText("فئة العملاء", 157, y + 66, generatedTitle1);
            canvas.drawText(setStringLength(cusModel.getCat_NAME(), 29) + " :", 133, y + 66, generatedTitle1);
            canvas.drawText("كود - اسم المندوب", 157, y + 70, generatedTitle1);
            canvas.drawText(" :", 133, y + 70, generatedTitle1);
            generatedTitle1.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(LoginSharedPref.getUserCode() + " - " + LoginSharedPref.getUserName(), 81, y + 70, generatedTitle1);
            generatedTitle1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("كود - اسم خط السير", 157, y + 74, generatedTitle1);
            canvas.drawText(" :", 133, y + 74, generatedTitle1);
            generatedTitle1.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName(), 81, y + 74, generatedTitle1);


            //Larger heading 2
            Paint headingTitle1 = new Paint(Paint.LINEAR_TEXT_FLAG);
            headingTitle1.setTextAlign(Paint.Align.CENTER);
            headingTitle1.setTextSize(3.5f);
            canvas.drawText("START TIME : " + CustomerVisitStatusTableAdapter.getStartTime(invHeaderDataModel.getTransactionID()) +
                    "  END TIME : " + invHeaderDataModel.getTransactionTime(), 81, y + 81, headingTitle1);


            y = y + 81;

            //Invoice Details
            //Free Good
            if (invFGDetails.size() > 0) {

                Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
                detailTitle.setTextAlign(Paint.Align.CENTER);
                detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                detailTitle.setTextSize(4f);
                canvas.drawText("FREE GOODS  بضائع مجانية", 81, y + 7, detailTitle);


                //Line 1
                Paint columnNameUnderLine = new Paint();
                columnNameUnderLine.setStrokeWidth(0.5f);
                canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


                //Table column name
                Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
                columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                columnNameTitle.setTextSize(3.5f);
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                //5 - 16
                canvas.drawText("ITEM #", 5, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("رقم", 16, y + 22, columnNameTitle);
                canvas.drawText("الصنف", 16, y + 26, columnNameTitle);

//            //17- 28
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("CUST ", 17, y + 18, columnNameTitle);
//            canvas.drawText("ITEM #", 17, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("رقم صنف ", 28, y + 24, columnNameTitle);
//            canvas.drawText("العميل", 28, y + 27, columnNameTitle);

                //19-55
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("DESCRIPTION", 19, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("وصف", 55, y + 22, columnNameTitle);

                //59-68
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("UOM", 59, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("الشد", 68, y + 22, columnNameTitle);

                //72 - 84
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("H.QTY", 72, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أعلى /", 84, y + 22, columnNameTitle);
                canvas.drawText("الكمية", 84, y + 26, columnNameTitle);

                //88 - 100
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("L.QTY", 88, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أقل / ", 100, y + 22, columnNameTitle);
                canvas.drawText("الكمية", 100, y + 26, columnNameTitle);

                //104 - 120
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("H.PRICE", 104, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أعلى / ", 120, y + 22, columnNameTitle);
                canvas.drawText("سعر", 120, y + 26, columnNameTitle);

                //124 - 139
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("L.PRICE", 124, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("أقل / ", 139, y + 24, columnNameTitle);
                canvas.drawText("سعر", 139, y + 27, columnNameTitle);

                //143 - 157
                columnNameTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText("TOTAL", 143, y + 18, columnNameTitle);
                columnNameTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("المجموع", 157, y + 24, columnNameTitle);

//            //137 - 144
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("DISC", 137, y + 18, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الخصم", 144, y + 24, columnNameTitle);

//            //147 - 157
//            columnNameTitle.setTextAlign(Paint.Align.LEFT);
//            canvas.drawText("TOTAL", 147, y + 18, columnNameTitle);
//            canvas.drawText("AMT.", 147, y + 21, columnNameTitle);
//            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
//            canvas.drawText("الاجمالي", 157, y + 24, columnNameTitle);

                //Line 2
                columnNameUnderLine.setStrokeWidth(0.5f);
                canvas.drawLine(5, y + 28, 157, y + 28, columnNameUnderLine);


                //Table Coloum Value
                Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
                columnValueTitle.setTextSize(3.5f);

                y = y + 28;

                for (int inv = 0; inv < invFGDetails.size(); inv++) {
                    int y2 = y + 5;
                    columnValueTitle.setTextAlign(Paint.Align.LEFT);
                    canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(invFGDetails.get(inv).getCld_itm_id()), 4), 5, y2, columnValueTitle);
                    //  canvas.drawText(setStringLength(invFGDetails.get(inv).getCus_itm_code(), 6), 17, y2, columnValueTitle);
                    canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(invFGDetails.get(inv).getCld_itm_id()), 20), 19, y2, columnValueTitle);
                    columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                    canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(invFGDetails.get(inv).getCld_itm_id()), 20), 55, y2 + 4, columnValueTitle);
                    canvas.drawText(RouteItemsSelUOMTableAdapter.getHigherUom(invFGDetails.get(inv).getCld_itm_id()), 68, y2, columnValueTitle);
                    canvas.drawText(invFGDetails.get(inv).getCaseQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invFGDetails.get(inv).getCld_itm_id(), invFGDetails.get(inv).getH_uom_id()), 84, y2, columnValueTitle);
                    canvas.drawText(invFGDetails.get(inv).getPieceQty() + " " + RouteItemsSelUOMTableAdapter.getUomName(invFGDetails.get(inv).getCld_itm_id(), invFGDetails.get(inv).getL_uom_id()), 100, y2, columnValueTitle);
                    canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getCasePrice())), 120, y2, columnValueTitle);
                    canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getPiecePrice())), 139, y2, columnValueTitle);
                    canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -parseDouble(invFGDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 144, y2, columnValueTitle);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getLineTotal())), 157, y2, columnValueTitle);
                    y = y + 9;
                    subtotalfg = subtotalfg + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getLineTotal())));
//                linetotalret = linetotalret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(invFGDetails.get(inv).getLineTotal())));
//                discret = discret + Double.parseDouble(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                }


                //Line 3
                Paint columnValueUnderLine = new Paint();
                columnValueUnderLine.setStrokeWidth(0.5f);
                canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
                y = y + 2;

                //table footer 1
                Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
                columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                columnFooter.setTextSize(3.5f);
                columnFooter.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("TOTAL", 136, y + 5, columnFooter);
                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 157, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0), 144, y + 5, columnFooter);
//            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0), 157, y + 5, columnFooter);
                y = y + 5;


            }

            //footer
            Paint footer1 = new Paint(Paint.LINEAR_TEXT_FLAG);
            footer1.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            footer1.setTextSize(3.5f);

            footer1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("SALES AMOUNT BEFORE DISCOUNT", 5, y + 10, footer1);
            canvas.drawText(":", 65, y + 10, footer1);
            footer1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("مبلغ المبيعات قبل الخصم", 157, y + 10, footer1);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 120, y + 10, footer1);

            footer1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("SPECIAL DISCOUNT AMOUNT", 5, y + 14, footer1);
            canvas.drawText(":", 65, y + 14, footer1);
            footer1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("مبلغ الخصم الخاص", 157, y + 14, footer1);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 120, y + 14, footer1);


            footer1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("TODAY SALES", 5, y + 20, footer1);
            canvas.drawText(":", 40, y + 20, footer1);
            footer1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("مبيعات اليوم", 65, y + 20, footer1);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 85, y + 20, footer1);


            footer1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("RETURN SALES", 5, y + 24, footer1);
            canvas.drawText(":", 40, y + 24, footer1);
            footer1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("مرتجع مبيعات", 65, y + 24, footer1);
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -0.00), 85, y + 24, footer1);


            Paint footerValueUnderLine1 = new Paint();
            footerValueUnderLine1.setStrokeWidth(0.2f);
            canvas.drawLine(5, y + 25, 85, y + 25, footerValueUnderLine1);


            footer1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("FINAL AMOUNT", 5, y + 29, footer1);
            canvas.drawText(":", 40, y + 29, footer1);
            footer1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("القيمة النهائية", 65, y + 29, footer1);
            //double finalAmt = subtotal - subtotalret;
            canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00), 85, y + 29, footer1);

//            if (cusModel.getCus_type().equals("TC")) {
//                footer.setTextAlign(Paint.Align.LEFT);
//                canvas.drawText("CASH PAID", 5, y + 33, footer);
//                canvas.drawText(":", 40, y + 33, footer);
//                footer.setTextAlign(Paint.Align.RIGHT);
//                canvas.drawText("النقدية المدفوعة", 65, y + 33, footer);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invHeaderDataModel.getTotalAmoutPaid()), 85, y + 33, footer);
//
//
//                footer.setTextAlign(Paint.Align.LEFT);
//                canvas.drawText("PREVIOUS BALANCE", 5, y + 37, footer);
//                canvas.drawText(":", 40, y + 37, footer);
//                footer.setTextAlign(Paint.Align.RIGHT);
//                canvas.drawText("الرصيد السابق", 65, y + 37, footer);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt), 85, y + 37, footer);
//
//
//                footer.setTextAlign(Paint.Align.LEFT);
//                canvas.drawText("CURRENT BALANCE", 5, y + 41, footer);
//                canvas.drawText(":", 40, y + 41, footer);
//                footer.setTextAlign(Paint.Align.RIGHT);
//                canvas.drawText("الرصيد الحالي", 65, y + 41, footer);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceamt + ((subtotal - subtotalret) - invHeaderDataModel.getTotalAmoutPaid())), 85, y + 41, footer);
//                footer.setTextAlign(Paint.Align.LEFT);
//
//            } else if (cusModel.getCus_type().equals("CR")) {
//            } else {
//                footer.setTextAlign(Paint.Align.LEFT);
//                canvas.drawText("CASH PAID", 5, y + 33, footer);
//                canvas.drawText(":", 40, y + 33, footer);
//                footer.setTextAlign(Paint.Align.RIGHT);
//                canvas.drawText("النقدية المدفوعة", 65, y + 33, footer);
//                canvas.drawText(format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invHeaderDataModel.getTotalAmoutPaid()), 85, y + 33, footer);
//            }


            footer1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(LoginSharedPref.getSupervisor(), 100, y + 37, footer1);
            canvas.drawText(LoginSharedPref.getMobile(), 100, y + 41, footer1);
            canvas.drawText("S.SUPERVISOR ", 100, y + 45, footer1);
            footer1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("مشرف", 157, y + 45, footer1);
            footer1.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("SALESMAN SIGN: ............. بودنملا عيقوت", 5, y + 54, footer1);
            footer1.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("CUSTOMER SIGN & STAMP: ............. ليمعلا متخو عيقوت", 157, y + 54, footer1);

            footer1.setTextAlign(Paint.Align.CENTER);
            if (printstatus.equals("N")) {
                canvas.drawText("ORIGINAL", 81, y + 62, footer1);
            } else {
                canvas.drawText("DUPLICATE", 81, y + 62, footer1);
            }

        }


        pdfDocument.finishPage(myPage);
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/", "RP4.pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            // Toast.makeText(HomeActivity.this, "PDF file generated successfully.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("App Crash  invoice priniting RP4    Time: " + date);
            logFile.generateValueLog(e.getLocalizedMessage());
            e.printStackTrace();
        }
        pdfDocument.close();
    }

    public void createVanPdf() {
        StartDayTableAdapter.init(context);
        StockTableAdapter.init(context);
        BadStockTableAdapter.init(context);
        RouteItemsTableAdapter.init(context);


        //path creation if not exists
        createFolderForPrinting();

        //Data fetching
        String Date1 = StartDayTableAdapter.getstartdatetime();
        ArrayList<StockDataModel> vanStockGoodDataModel = new ArrayList<>();
        vanStockGoodDataModel.addAll(StockTableAdapter.getPDFAllItems());
        ArrayList<BadStockDataModel> vanStockBadDataModel = new ArrayList<>();
        vanStockBadDataModel.addAll(BadStockTableAdapter.getPDFAllItems());
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
        String currentDate = sdf.format(new Date());
        SimpleDateFormat sdfT = new SimpleDateFormat("hh:mm", Locale.US);
        String currentTime = sdfT.format(new Date());

        int pageHeight = 56;
        if (vanStockGoodDataModel.size() > 0) {
            pageHeight = pageHeight + (vanStockGoodDataModel.size() * 9) + 25;
        }

        if (vanStockBadDataModel.size() > 0) {
            pageHeight = pageHeight + (vanStockBadDataModel.size() * 9) + 25;
        }
        pageHeight = pageHeight + 33;


        //pdf init
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo mypageInfo = new PdfDocument.PageInfo.Builder(162, pageHeight, 1).create();
        PdfDocument.Page myPage = pdfDocument.startPage(mypageInfo);
        Canvas canvas = myPage.getCanvas();

        //Header
        Paint headerTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headerTitle.setTextSize(3f);
        headerTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("KUWAIT DAIRY COMPANY", 5, 10, headerTitle);
        canvas.drawText("Salebyia block 1 building 68-69,", 5, 13f, headerTitle);
        canvas.drawText("P.O.BOX 3240,Safat 13033 Kuwait", 5, 16f, headerTitle);
        canvas.drawText("Tel:(+965)22257212", 5, 19f, headerTitle);
        canvas.drawText("Fax:(+965)24676612", 5, 22f, headerTitle);


        Bitmap bmp = getBitmapFromVectorDrawable(context, R.drawable.ic_kdcow_logo);
        bmp.setDensity(DisplayMetrics.DENSITY_XXXHIGH);
        canvas.drawBitmap(bmp, 60f, 0f, null);


        headerTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("اشركة الكويتية الألبان", 157, 10, headerTitle);
        canvas.drawText("الصليبية قطعة 1 بناية 69-68", 157, 13, headerTitle);
        canvas.drawText(" صندوق بريد 3240 الصفاة 13033 الكويت", 157, 16, headerTitle);
        canvas.drawText("هاتف:(+965)22257212", 157, 19, headerTitle);
        canvas.drawText("فاكس:(+965)24676612", 157, 22, headerTitle);


        //vanStock Header

        //Larger heading 1

        //Larger heading 1
        Paint generatedHeadTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedHeadTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        generatedHeadTitle.setTextAlign(Paint.Align.CENTER);
        generatedHeadTitle.setTextSize(4.5f);
        canvas.drawText("VAN INVENTORY REPORT      تقرير المخزونات", 81, 37, generatedHeadTitle);


        //Heading details
        Paint generatedTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedTitle.setTextAlign(Paint.Align.LEFT);
        generatedTitle.setTextSize(3f);
        canvas.drawText("DATE", 5, 42, generatedTitle);
        canvas.drawText(": " + Date1, 32, 42, generatedTitle);
        canvas.drawText("SM#  & NAME", 5, 46, generatedTitle);
        canvas.drawText(": ", 32, 46, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(LoginSharedPref.getUserCode() + " - " + LoginSharedPref.getUserName(), 81, 46, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("ROUTE# & NAME", 5, 50, generatedTitle);
        canvas.drawText(": ", 32, 50, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName(), 81, 50, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("CREATED DATE", 5, 54, generatedTitle);
        canvas.drawText(": " + currentDate, 32, 54, generatedTitle);
        canvas.drawText("CREATED TIME", 5, 58, generatedTitle);
        canvas.drawText(": " + currentTime, 32, 58, generatedTitle);


        generatedTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("تاريخ", 157, 42, generatedTitle);
        canvas.drawText(Date1 + " :", 133, 42, generatedTitle);
        canvas.drawText("رمز واسم البائع", 157, 46, generatedTitle);
        canvas.drawText(" :", 133, 46, generatedTitle);
        canvas.drawText("رمز الطريق واسمه", 157, 50, generatedTitle);
        canvas.drawText(" :", 133, 50, generatedTitle);
        canvas.drawText("تاريخ الإنشاء", 157, 54, generatedTitle);
        canvas.drawText(currentDate + " :", 133, 54, generatedTitle);
        canvas.drawText("الوقت الذي تم إنشاؤه", 157, 58, generatedTitle);
        canvas.drawText(currentTime + " :", 133, 58, generatedTitle);

        int y = 58;
        //VanStock Details
        //Good return
        if (vanStockGoodDataModel.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTextAlign(Paint.Align.CENTER);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(4f);
            canvas.drawText(" GOOD STOCK    مخزون جيد", 81, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(3.5f);
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            //5 - 14
            canvas.drawText("ITEM #", 5, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("رقم", 14, y + 22, columnNameTitle);
            canvas.drawText("الصنف", 14, y + 26, columnNameTitle);

            //17-44
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("DESCRIPTION", 17, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("وصف", 44, y + 22, columnNameTitle);

            //47-62
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("NET LOAD", 47, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("صافي", 62, y + 24, columnNameTitle);
            canvas.drawText("التحميل", 62, y + 27, columnNameTitle);

            //65 - 80
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("NET RET", 65, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("العائد", 80, y + 24, columnNameTitle);
            canvas.drawText("الصافي", 80, y + 27, columnNameTitle);

            //83 - 98
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("TRANSFER", 83, y + 18, columnNameTitle);
            canvas.drawText("OUT", 83, y + 21, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("انقله", 98, y + 24, columnNameTitle);
            canvas.drawText("خارجا", 98, y + 27, columnNameTitle);

            //101 - 116
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("NET SALES", 101, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("صافي ", 116, y + 24, columnNameTitle);
            canvas.drawText("المبيعات", 116, y + 27, columnNameTitle);

            //119 - 134
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("FREE QTY", 119, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("كمية", 134, y + 24, columnNameTitle);
            canvas.drawText("مجانية", 134, y + 27, columnNameTitle);

            //137 - 152
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("AVAILABLE", 137, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("متاح", 152, y + 24, columnNameTitle);


            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 28, 157, y + 28, columnNameUnderLine);

            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(3f);

            y = y + 28;

            for (int inv = 0; inv < vanStockGoodDataModel.size(); inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(vanStockGoodDataModel.get(inv).getItem_id()), 4), 5, y2, columnValueTitle);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(vanStockGoodDataModel.get(inv).getItem_id()), 20), 17, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(vanStockGoodDataModel.get(inv).getItem_id()), 20), 44, y2 + 4, columnValueTitle);

                int TotLoadinQty = Integer.parseInt(vanStockGoodDataModel.get(inv).getLoadinqty());
                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                //distribution in H
                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(TotLoadinQty));
                int Loadinhigheruomqty = Integer.parseInt(returnArrayH[1]);
                String LoadinHigherUOMname = returnArrayH[3];
                if (LoadinHigherUOMname.equals("0")) {
                    LoadinHigherUOMname = "";
                }
                //distribution in L
                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int Loadinhloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LoadinLowerUOMname = returnArrayL[3];
                if (LoadinLowerUOMname.equals("0")) {
                    LoadinLowerUOMname = "";
                }
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(Loadinhloweruomqty) + " " + LoadinLowerUOMname, 62, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(Loadinhigheruomqty) + " " + LoadinHigherUOMname, 47, y2, columnValueTitle);

                int TotGrQty = Integer.parseInt(vanStockGoodDataModel.get(inv).getGrqty());


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH1 = getQtyDistribution(uomList1, String.valueOf(TotGrQty));
                int Grhigheruomqty = Integer.parseInt(returnArrayH1[1]);
                String GrHigherUOMname = returnArrayH1[3];
                if (GrHigherUOMname.equals("0")) {
                    GrHigherUOMname = "  ";
                }

                String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                int Grhloweruomqty = Integer.parseInt(returnArrayL1[1]);
                String GrLowerUOMname = returnArrayL1[3];
                if (GrLowerUOMname.equals("0")) {
                    GrLowerUOMname = "  ";
                }
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(Grhloweruomqty) + " " + GrLowerUOMname, 80, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(Grhigheruomqty) + " " + GrHigherUOMname, 65, y2, columnValueTitle);


                int TotOffloadQty = Integer.parseInt(vanStockGoodDataModel.get(inv).getOffloadqty());

                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH3 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
                int Offloadhigheruomqty = Integer.parseInt(returnArrayH3[1]);
                String OffloadHigherUOMname = returnArrayH3[3];
                if (OffloadHigherUOMname.equals("0")) {
                    OffloadHigherUOMname = "  ";
                }
                String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                int Offloadhloweruomqty = Integer.parseInt(returnArrayL3[1]);
                String OffloadLowerUOMname = returnArrayL3[3];
                if (OffloadLowerUOMname.equals("0")) {
                    OffloadLowerUOMname = "  ";
                }

                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(Offloadhloweruomqty) + " " + OffloadLowerUOMname, 98, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(Offloadhigheruomqty) + " " + OffloadHigherUOMname, 83, y2, columnValueTitle);


                int TotSlQty = Integer.parseInt(vanStockGoodDataModel.get(inv).getSlqty());

                ArrayList<SpinnerDataModelUOM> uomList2 = new ArrayList<>();
                uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH2 = getQtyDistribution(uomList2, String.valueOf(TotSlQty));
                int Slhigheruomqty = Integer.parseInt(returnArrayH2[1]);
                String SlHigherUOMname = returnArrayH2[3];
                if (SlHigherUOMname.equals("0")) {
                    SlHigherUOMname = "  ";
                }
                String[] returnArrayL2 = getLQtyDistribution(uomList2, returnArrayH2[2]);
                int Slhloweruomqty = Integer.parseInt(returnArrayL2[1]);
                String SlLowerUOMname = returnArrayL2[3];
                if (SlLowerUOMname.equals("0")) {
                    SlLowerUOMname = "  ";
                }

                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(Slhloweruomqty) + " " + SlLowerUOMname, 116, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(Slhigheruomqty) + " " + SlHigherUOMname, 101, y2, columnValueTitle);

                int TotfreeQty = Integer.parseInt(vanStockGoodDataModel.get(inv).getFreeqty());

                ArrayList<SpinnerDataModelUOM> uomList5 = new ArrayList<>();
                uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH5 = getQtyDistribution(uomList5, String.valueOf(TotfreeQty));
                int freehigheruomqty = Integer.parseInt(returnArrayH5[1]);
                String freeHigherUOMname = returnArrayH5[3];
                if (freeHigherUOMname.equals("0")) {
                    freeHigherUOMname = "  ";
                }
                String[] returnArrayL5 = getLQtyDistribution(uomList5, returnArrayH5[2]);
                int freehloweruomqty = Integer.parseInt(returnArrayL5[1]);
                String freeLowerUOMname = returnArrayL5[3];
                if (freeLowerUOMname.equals("0")) {
                    freeLowerUOMname = "  ";
                }
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(freehloweruomqty) + " " + freeLowerUOMname, 134, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(freehigheruomqty) + " " + freeHigherUOMname, 119, y2, columnValueTitle);


                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));

                String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockGoodDataModel.get(inv).getQuantity());
                int VanSthigheruomqty = Integer.parseInt(returnArrayH4[1]);
                String VanStkHigherUOMname = returnArrayH4[3];
                if (VanStkHigherUOMname.equals("0")) {
                    VanStkHigherUOMname = "  ";
                }
                String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                int VanSthloweruomqty = Integer.parseInt(returnArrayL4[1]);
                String VanStLowerUOMname = returnArrayL4[3];
                if (VanStLowerUOMname.equals("0")) {
                    VanStLowerUOMname = "  ";
                }
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(VanSthloweruomqty) + " " + VanStLowerUOMname, 152, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(VanSthigheruomqty) + " " + VanStkHigherUOMname, 137, y2, columnValueTitle);

                y = y + 9;

            }

            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;


        }

        //bad return

        if (vanStockBadDataModel.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTextAlign(Paint.Align.CENTER);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(4f);
            canvas.drawText("BAD STOCK    مخزون سيء", 81, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(3f);
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            //5 - 14
            canvas.drawText("ITEM #", 5, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("رقم", 14, y + 24, columnNameTitle);
            canvas.drawText("الصنف", 14, y + 27, columnNameTitle);

            //17-44
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("DESCRIPTION", 17, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("وصف", 44, y + 24, columnNameTitle);


            //47-62
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("NET RET", 47, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("العائد", 62, y + 24, columnNameTitle);
            canvas.drawText("الصافي", 62, y + 27, columnNameTitle);


            //65 - 80
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("TRANSFER", 65, y + 18, columnNameTitle);
            canvas.drawText("OUT", 65, y + 21, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("انقله", 80, y + 24, columnNameTitle);
            canvas.drawText("خارجا", 80, y + 27, columnNameTitle);

            //83 - 98
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("AVAILABLE", 83, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("متاح", 98, y + 24, columnNameTitle);


            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 28, 157, y + 28, columnNameUnderLine);

            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(3f);

            y = y + 28;

            for (int inv = 0; inv < vanStockBadDataModel.size(); inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(vanStockBadDataModel.get(inv).getItem_id()), 4), 5, y2, columnValueTitle);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(vanStockBadDataModel.get(inv).getItem_id()), 20), 17, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(vanStockBadDataModel.get(inv).getItem_id()), 20), 44, y2 + 4, columnValueTitle);

                int TotBrQty = Integer.parseInt(vanStockBadDataModel.get(inv).getBrqty());
                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));
                String[] returnArrayH1 = getQtyDistribution(uomList1, String.valueOf(TotBrQty));
                int Brhigheruomqty = Integer.parseInt(returnArrayH1[1]);
                String BrHigherUOMname = returnArrayH1[3];
                if (BrHigherUOMname.equals("0")) {
                    BrHigherUOMname = "";
                }
                String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                int Brhloweruomqty = Integer.parseInt(returnArrayL1[1]);
                String BrLowerUOMname = returnArrayL1[3];
                if (BrLowerUOMname.equals("0")) {
                    BrLowerUOMname = "";
                }

                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(Brhloweruomqty) + " " + BrLowerUOMname, 62, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(Brhigheruomqty) + " " + BrHigherUOMname, 47, y2, columnValueTitle);


                int TotOffloadQty = Integer.parseInt(vanStockBadDataModel.get(inv).getOffloadqty());
                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));
                String[] returnArrayH3 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
                int Offloadhigheruomqty = Integer.parseInt(returnArrayH3[1]);
                String OffloadHigherUOMname = returnArrayH3[3];
                if (OffloadHigherUOMname.equals("0")) {
                    OffloadHigherUOMname = "";
                }
                String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                int Offloadhloweruomqty = Integer.parseInt(returnArrayL3[1]);
                String OffloadLowerUOMname = returnArrayL3[3];
                if (OffloadLowerUOMname.equals("0")) {
                    OffloadLowerUOMname = "";
                }

                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(Offloadhloweruomqty) + " " + OffloadLowerUOMname, 80, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(Offloadhigheruomqty) + " " + OffloadHigherUOMname, 65, y2, columnValueTitle);

                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));

                String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockBadDataModel.get(inv).getQuantity());
                int VanSthigheruomqty = Integer.parseInt(returnArrayH4[1]);
                String VanStkHigherUOMname = returnArrayH4[3];
                if (VanStkHigherUOMname.equals("0")) {
                    VanStkHigherUOMname = "";
                }
                String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                int VanSthloweruomqty = Integer.parseInt(returnArrayL4[1]);
                String VanStLowerUOMname = returnArrayL4[3];
                if (VanStLowerUOMname.equals("0")) {
                    VanStLowerUOMname = "";
                }

                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.valueOf(VanSthloweruomqty) + " " + VanStLowerUOMname, 98, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(String.valueOf(VanSthigheruomqty) + " " + VanStkHigherUOMname, 83, y2, columnValueTitle);

                y = y + 9;

            }

            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;


        }

        // footer 1
//        Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
//        columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
//        columnFooter.setTextSize(2f);
//        columnFooter.setTextAlign(Paint.Align.RIGHT);
        // canvas.drawText("S.SUPERVISOR", 112, y + 20, columnFooter);

        pdfDocument.finishPage(myPage);
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/", "RP4.pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            // Toast.makeText(HomeActivity.this, "PDF file generated successfully.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {

            e.printStackTrace();
        }
        pdfDocument.close();
    }

    public void createArPdf() {
        double amountpaid = 0.0;
        double finalbalanceamount = 0.0;

        ARCollectionDetailTableAdapter.init(context);
        CustomerVisitStatusTableAdapter.init(context);


        //path creation if not exists
        createFolderForPrinting();

        //Data fetching
        CustomerDataModel cusModel = CustomerTableAdapter.getPDFRouteCustomers(cusId);
        ARCollectionHeaderDataModel arCollectionHeaderDataModel = new ARCollectionHeaderDataModel();
        arCollectionHeaderDataModel = ARCollectionHeaderTableAdapter.getPDFSingleArCollectionHeaderData(id);
        ArrayList<ARCollectionDetailDataModel> arCollectionDetailDataModels = new ArrayList<>();
        arCollectionDetailDataModels.addAll(ARCollectionDetailTableAdapter.getPDFAllArCollectionDetailData(id));


        int pageHeight = 66;
        if (arCollectionDetailDataModels.size() > 0) {
            pageHeight = pageHeight + (arCollectionDetailDataModels.size() * 5) + 25;
        }

        if (!arCollectionHeaderDataModel.getChequeNo().equals("")) {
            pageHeight = pageHeight + 35;
        } else {
            pageHeight = pageHeight + 25;
        }
        pageHeight = pageHeight + 80;


        //pdf init
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo mypageInfo = new PdfDocument.PageInfo.Builder(162, pageHeight, 1).create();
        PdfDocument.Page myPage = pdfDocument.startPage(mypageInfo);
        Canvas canvas = myPage.getCanvas();


        //Header
        Paint headerTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headerTitle.setTextSize(3f);
        headerTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("KUWAIT DAIRY COMPANY", 5, 10, headerTitle);
        canvas.drawText("Salebyia block 1 building 68-69,", 5, 13f, headerTitle);
        canvas.drawText("P.O.BOX 3240,Safat 13033 Kuwait", 5, 16f, headerTitle);
        canvas.drawText("Tel:(+965)22257212", 5, 19f, headerTitle);
        canvas.drawText("Fax:(+965)24676612", 5, 22f, headerTitle);


        Bitmap bmp = getBitmapFromVectorDrawable(context, R.drawable.ic_kdcow_logo);
        bmp.setDensity(DisplayMetrics.DENSITY_XXXHIGH);
        canvas.drawBitmap(bmp, 60f, 0f, null);


        headerTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("اشركة الكويتية الألبان", 157, 10, headerTitle);
        canvas.drawText("الصليبية قطعة 1 بناية 69-68", 157, 13, headerTitle);
        canvas.drawText(" صندوق بريد 3240 الصفاة 13033 الكويت", 157, 16, headerTitle);
        canvas.drawText("هاتف:(+965)22257212", 157, 19, headerTitle);
        canvas.drawText("فاكس:(+965)24676612", 157, 22, headerTitle);

        //Invoice Header

        //Larger heading 1
        Paint generatedHeadTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedHeadTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        generatedHeadTitle.setTextAlign(Paint.Align.CENTER);
        generatedHeadTitle.setTextSize(4.5f);
        canvas.drawText("AR COLLECTION      جمع ع", 81, 37, generatedHeadTitle);


        //Heading details
        Paint generatedTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedTitle.setTextAlign(Paint.Align.LEFT);
        generatedTitle.setTextSize(3f);
//        canvas.drawText("CUSTOMER MAIN #", 5, 42, generatedTitle);
//        canvas.drawText(": " + cusModel.getGroupCode(), 32, 42, generatedTitle);
//        canvas.drawText("CUST. MAIN NAME", 5, 46, generatedTitle);
//        canvas.drawText(": " + setStringLength(cusModel.getGroupName(), 29), 32, 46, generatedTitle);
        canvas.drawText("CUSTOMER BRN #", 5, 42, generatedTitle);
        canvas.drawText(": " + cusModel.getCus_Code(), 32, 42, generatedTitle);
        canvas.drawText("CUST. BRN NAME", 5, 46, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCus_Name(), 29), 32, 46, generatedTitle);
        canvas.drawText("ADDRESS", 5, 50, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCus_Address(), 29), 32, 50, generatedTitle);
        canvas.drawText("AR NO #", 5, 54, generatedTitle);
        canvas.drawText(": " + arCollectionHeaderDataModel.getArCollectionID(), 32, 54, generatedTitle);
        canvas.drawText("AR DATE", 5, 58, generatedTitle);
        canvas.drawText(": " + arCollectionHeaderDataModel.getCreatedDate(), 32, 58, generatedTitle);
        canvas.drawText("CUST CATG", 5, 62, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCat_NAME(), 29), 32, 62, generatedTitle);
        canvas.drawText("SM#  & NAME", 5, 66, generatedTitle);
        canvas.drawText(": ", 32, 66, generatedTitle);
        canvas.drawText("ROUTE# & NAME", 5, 70, generatedTitle);
        canvas.drawText(": ", 32, 70, generatedTitle);

        generatedTitle.setTextAlign(Paint.Align.RIGHT);
//        canvas.drawText("كود العميل", 157, 42, generatedTitle);
//        canvas.drawText(cusModel.getGroupCode() + " :", 133, 42, generatedTitle);
//        canvas.drawText("اسم العميل", 157, 46, generatedTitle);
//        canvas.drawText(": " + setStringLength(cusModel.getCusNameArabic(), 29), 133, 46, generatedTitle);
        canvas.drawText("كود الفرع", 157, 42, generatedTitle);
        canvas.drawText(cusModel.getCus_Code() + " :", 133, 42, generatedTitle);
        canvas.drawText("اسم الفرع", 157, 46, generatedTitle);
        canvas.drawText(": " + setStringLength(cusModel.getCusNameArabic(), 29), 133, 46, generatedTitle);
        canvas.drawText("العنوان", 157, 50, generatedTitle);
        canvas.drawText(setStringLength(cusModel.getCusAddressArabic(), 29) + " :", 133, 50, generatedTitle);
        canvas.drawText("رقم الحساب المدين به", 157, 54, generatedTitle);
        canvas.drawText(arCollectionHeaderDataModel.getArCollectionID() + " :", 133, 54, generatedTitle);
        canvas.drawText("تاريخ استلام الحساب", 157, 58, generatedTitle);
        canvas.drawText(arCollectionHeaderDataModel.getCreatedDate() + " :", 133, 58, generatedTitle);
        canvas.drawText("فئة العملاء", 157, 62, generatedTitle);
        canvas.drawText(setStringLength(cusModel.getCat_NAME(), 29) + " :", 133, 62, generatedTitle);
        canvas.drawText("كود - اسم المندوب", 157, 66, generatedTitle);
        canvas.drawText(" :", 133, 66, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(LoginSharedPref.getUserCode() + " - " + LoginSharedPref.getUserName(), 81, 66, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("كود - اسم خط السير", 157, 70, generatedTitle);
        canvas.drawText(" :", 133, 70, generatedTitle);
        generatedTitle.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName(), 81, 70, generatedTitle);


        //Larger heading 2
        Paint headingTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headingTitle.setTextAlign(Paint.Align.CENTER);
        headingTitle.setTextSize(3.5f);
        canvas.drawText("START TIME : " + CustomerVisitStatusTableAdapter.getStartTime(arCollectionHeaderDataModel.getTransactionID()) +
                "  END TIME : " + arCollectionHeaderDataModel.getTime(), 81, 77, headingTitle);


        int y = 77;
        //AR Details
        //outstanding balance
        if (arCollectionDetailDataModels.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(4f);
            detailTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("PREVIOUS OUTSTANDING BALANCE :      " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(arCollectionHeaderDataModel.getTotalBalanceAmount()) + Double.parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount())), 5, y + 7, detailTitle);
            detailTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("رصيد مميز سابق :", 157, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(3.5f);


            //5 - 38
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("INVOICE NO", 5, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الفاتورة رقم", 38, y + 26, columnNameTitle);
            //  canvas.drawText("الصنف", 16, y + 26, columnNameTitle);


            //42-60
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("INVOICE", 42, y + 18, columnNameTitle);
            canvas.drawText("DATE", 42, y + 22, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الفاتورة", 60, y + 26, columnNameTitle);
            canvas.drawText("تاريخ", 60, y + 30, columnNameTitle);

            //64-79
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("INVOICE", 64, y + 18, columnNameTitle);
            canvas.drawText("AMT", 64, y + 22, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الفاتورة", 79, y + 26, columnNameTitle);
            canvas.drawText("قيمة", 79, y + 30, columnNameTitle);

            //83 - 101
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("INVOICE", 83, y + 18, columnNameTitle);
            canvas.drawText("BALANCE", 83, y + 22, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("الفاتورة", 101, y + 26, columnNameTitle);
            canvas.drawText("رصيد", 101, y + 30, columnNameTitle);


            //105 - 123
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("AMOUNT", 105, y + 18, columnNameTitle);
            canvas.drawText("PAID", 105, y + 22, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("المبلغ", 123, y + 26, columnNameTitle);
            canvas.drawText("المدفوع", 123, y + 30, columnNameTitle);


            //127 - 157
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("FINAL INVOICE", 127, y + 18, columnNameTitle);
            canvas.drawText("BALANCE", 127, y + 22, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("رصيد الفاتورة", 157, y + 26, columnNameTitle);
            canvas.drawText("النهائية", 157, y + 30, columnNameTitle);


            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 33, 157, y + 33, columnNameUnderLine);


            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(3.5f);

            y = y + 33;

            for (int inv = 0; inv < arCollectionDetailDataModels.size(); inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(arCollectionDetailDataModels.get(inv).getInvNumber(), 5, y2, columnValueTitle);
                canvas.drawText(arCollectionDetailDataModels.get(inv).getInvDate(), 42, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getInvAmt())), 79, y2, columnValueTitle);
                canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt())), 101, y2, columnValueTitle);
                canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt())), 123, y2, columnValueTitle);
                canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt()) - parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt())), 157, y2, columnValueTitle);

                y = y + 9;
                amountpaid = amountpaid + parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt());
                finalbalanceamount = finalbalanceamount + (parseDouble(arCollectionDetailDataModels.get(inv).getBalanceAmt()) - parseDouble(arCollectionDetailDataModels.get(inv).getAllocatedAmt()));
            }


//          Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;

            //table footer 1
            Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnFooter.setTextSize(3.5f);
            columnFooter.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("TOTAL", 96, y + 5, columnFooter);
            canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amountpaid), 123, y + 5, columnFooter);
            canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", finalbalanceamount), 157, y + 5, columnFooter);
            y = y + 5;

        }

        //mode of payment
        String payment = "";

        Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        detailTitle.setTextSize(4f);
        detailTitle.setTextAlign(Paint.Align.LEFT);
        if (arCollectionHeaderDataModel.getCashSubType().equals("HC") || arCollectionHeaderDataModel.getCashSubType().equals("OP") || arCollectionHeaderDataModel.getCashSubType().equals("POS")) {
            payment = "CASH-" + arCollectionHeaderDataModel.getCashSubType();
        } else {
            payment = "CHEQUE";
        }
        canvas.drawText("MODE OF PAYMENT :      " + payment, 5, y + 7, detailTitle);
        detailTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("طريقة الدفع :", 157, y + 7, detailTitle);

        if (!arCollectionHeaderDataModel.getChequeNo().equals("")) {

            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);

            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(3.5f);

            //5 - 25
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("CHEQUE NO", 5, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("يفحص رقم", 25, y + 22, columnNameTitle);


            //29-59
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("CHEQUE DATE", 29, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("يفحص تاريخ", 59, y + 22, columnNameTitle);


            //63-89
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("BANK", 63, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("بنك", 89, y + 22, columnNameTitle);


            //93 - 123
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("CHEQUE AMT", 93, y + 18, columnNameTitle);

            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("يفحص كمية", 123, y + 22, columnNameTitle);

            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 24, 157, y + 24, columnNameUnderLine);

            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(3.5f);

            y = y + 24;

            for (int inv = 0; inv < 1; inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(arCollectionHeaderDataModel.getChequeNo(), 5, y2, columnValueTitle);
                canvas.drawText(arCollectionHeaderDataModel.getChequeDate(), 29, y2, columnValueTitle);
                canvas.drawText(arCollectionHeaderDataModel.getBankName(), 63, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount())), 123, y2, columnValueTitle);
                y = y + 5;

            }
            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;
        } else {
            y = y + 10;
        }


        //footer
        Paint footer = new Paint(Paint.LINEAR_TEXT_FLAG);
        footer.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        footer.setTextSize(3.5f);
        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("AR AMOUNT", 5, y + 10, footer);
        canvas.drawText("CURRENT OUTSTANDING BALANCE", 5, y + 14, footer);
        canvas.drawText(":", 75, y + 10, footer);
        canvas.drawText(":", 75, y + 14, footer);


        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("المبلغ المسترد من الحساب", 157, y + 10, footer);
        canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(arCollectionHeaderDataModel.getTotalCollectedAmount())), 120, y + 10, footer);
        canvas.drawText("الرصيد الحالي", 157, y + 14, footer);
        canvas.drawText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", ARCollectionTableMasterAdapter.GetCurrentOutstanding(cusId)), 120, y + 14, footer);


        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("S.SUPERVISOR ", 100, y + 25, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("مشرف", 157, y + 25, footer);
        footer.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("SALESMAN SIGN: ............. بودنملا عيقوت", 5, y + 35, footer);
        footer.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("CUSTOMER SIGN & STAMP: ............. ليمعلا متخو عيقوت", 157, y + 35, footer);

        footer.setTextAlign(Paint.Align.CENTER);
        if (printstatus.equals("N")) {
            canvas.drawText("ORIGINAL", 81, y + 45, footer);
        } else {
            canvas.drawText("DUPLICATE", 81, y + 45, footer);
        }


        pdfDocument.finishPage(myPage);
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/", "RP4.pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            // Toast.makeText(HomeActivity.this, "PDF file generated successfully.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {

            e.printStackTrace();
        }
        pdfDocument.close();
    }

    public String setStringLength(String str, int length) {
        if (str != null) {
            return str.length() < length ? str : str.substring(0, length);
        } else {
            return "";
        }
    }

    private ArrayList<SalesDetailDataModel> getInvFilterByType(ArrayList<SalesDetailDataModel> list, String type) {
        ArrayList<SalesDetailDataModel> filteredData = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getTransactionType().equals(type)) {
                filteredData.add(list.get(i));
            }
        }
        return filteredData;
    }

    private void createFolderForPrinting() {
        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print";
        File root = new File(path);
        if (!root.exists()) {
            root.mkdirs();
        }
    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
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

    public static Bitmap getBitmapFromVectorDrawable(Context context, int drawableId) {
        Drawable drawable = ContextCompat.getDrawable(context, drawableId);
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            drawable = (DrawableCompat.wrap(drawable)).mutate();
        }

        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(),
                drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);

        return bitmap;
    }
}


