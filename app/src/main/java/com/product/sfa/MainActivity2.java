package com.product.sfa;


import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {

    // variables for our buttons.
    Button generatePDFbtn;

    // declaring width and height
    // for our PDF file.
   // int pageHeight = 1120;
    int pageHeight = 216;//216;  //3*72
    //int pagewidth = 792;
    int pagewidth = 162;  //2.25x72

    CustomerDataModel cusModel;
    String cusID, pKey;
    // creating a bitmap variable
    // for storing our images
    Bitmap bmp, scaledbmp;


    SalesHeaderDataModel invHeaderDataModel;
    ArrayList<SalesDetailDataModel> invDetailDataModels;


    // constant code for runtime permissions
    private static final int PERMISSION_REQUEST_CODE = 200;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InvoiceHeaderTableAdapter.init(this);
        InvoiceDetailTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_main2);
        getIntentValues();
        cusModel = CustomerTableAdapter.getPDFRouteCustomers(cusID);
        // initializing our variables.
        generatePDFbtn = findViewById(R.id.idBtnGeneratePDF);
        bmp = BitmapFactory.decodeResource(getResources(), R.drawable.kdcow20new); //gfgimage
       // scaledbmp = Bitmap.createScaledBitmap(bmp, 140, 140, false);
       // scaledbmp = Bitmap.createScaledBitmap(bmp, 162, 18, false);
        scaledbmp =bmp;// Bitmap.createScaledBitmap(bmp, 40, 40, false);
        // below code is used for
        // checking our permissions.
        if (checkPermission()) {
            //Toast.makeText(this, "Permission Granted", Toast.LENGTH_SHORT).show();
        } else {
            requestPermission();
        }

        generatePDFbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // calling method to
                // generate our PDF file.
                generatePDF();
            }
        });
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cusID")) {
            cusID = getIntent().getStringExtra("cusID");
            pKey = getIntent().getStringExtra("pKey");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    public static String fixedLengthString(String string, int length) {
        return String.format("%1$"+length+ "s", string);
    }

    private void generatePDF() {
        // creating an object variable
        // for our PDF document.
        PdfDocument pdfDocument = new PdfDocument();

        // two variables for paint "paint" is used
        // for drawing shapes and we will use "title"
        // for adding text in our PDF file.
        Paint paint = new Paint();
        Paint title = new Paint();

        Paint normal = new Paint();
        Paint doublebold = new Paint();
        Paint doublenormal = new Paint();
        Paint invoice_detail = new Paint();
        Paint column_header = new Paint();
        Paint item_detail = new Paint();
        Paint righttoleft = new Paint();


        invHeaderDataModel = new SalesHeaderDataModel();
        invHeaderDataModel = InvoiceHeaderTableAdapter.getPDFSingleSalesHeaderData(pKey);
        invDetailDataModels = new ArrayList<>();
        invDetailDataModels.addAll(InvoiceDetailTableAdapter.getPDFAllSalesDetails(pKey));
        ArrayList<SalesDetailDataModel> invSaleDetails = new ArrayList<>();


        // we are adding page info to our PDF file
        // in which we will be passing our pageWidth,
        // pageHeight and number of pages and after that
        // we are calling it to create our PDF.
        pageHeight=150;
        pageHeight=pageHeight+20;
        PdfDocument.PageInfo mypageInfo = new PdfDocument.PageInfo.Builder(pagewidth, pageHeight, 1).create();

        // below line is used for setting
        // start page for our PDF file.
        PdfDocument.Page myPage = pdfDocument.startPage(mypageInfo);

        // creating a variable for canvas
        // from our page of PDF.
        Canvas canvas = myPage.getCanvas();

        // below line is used to draw our image on our PDF file.
        // the first parameter of our drawbitmap method is
        // our bitmap
        // second parameter is position from left
        // third parameter is position from top and last
        // one is our variable for paint.
        //canvas.drawBitmap(scaledbmp, 56, 40, paint);
        canvas.drawBitmap(scaledbmp, 2, 5, paint);

        normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        normal.setTextSize(3);
        normal.setColor(ContextCompat.getColor(this, R.color.black));
        canvas.drawText("ROUTE # PS4-RT2  SALESMAN CODE# 1362  NAME MUHAMMED                DOC DATE 19/01/23 17.35", 5, 30, normal);
        canvas.drawText("تأكيد الفاتورة", 5, 34, normal);

        doublebold.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        doublebold.setTextSize(6);
        doublebold.setColor(ContextCompat.getColor(this, R.color.black));
        doublebold.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("INVOICE NO: INV_PSR_00001", 80, 45, doublebold);

        normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        normal.setTextSize(3);
        normal.setColor(ContextCompat.getColor(this, R.color.black));
        canvas.drawText("EXCISE NO. OM1000000132", 5, 55, normal);
        canvas.drawText("BILL TO PARTY                                               SHIP TO PARTY", 5, 59, normal);
        canvas.drawText("CUST#  50023           LULU HYPER MARKET", 5, 63, normal);


        invSaleDetails.addAll(getInvFilterByType("SL"));
        if (invSaleDetails.size() > 0) {
            doublebold.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            doublebold.setTextSize(6);
            doublebold.setColor(ContextCompat.getColor(this, R.color.black));
            doublebold.setTextAlign(Paint.Align.CENTER);
            canvas.drawText("SALES مبيعات", 80, 70, doublebold);
            normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            normal.setTextSize(3);
            normal.setColor(ContextCompat.getColor(this, R.color.black));
            canvas.drawText("ITEM     DESCRIPTION                                   CASE/UNIT   CASE PRICE  DISCOUNT  EXC TAX  AMOUNT", 5, 75, normal);
            canvas.drawText("---------------------------------------------------------------------------------------------------------------------------------------------------------", 5, 79, normal);


            normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
            for (int inv = 0; inv < invSaleDetails.size(); inv++) {
                canvas.drawText(fixedLengthString(RouteItemsTableAdapter.getSingleItemCode(invSaleDetails.get(inv).getCld_itm_id()),-8),5,83+(inv*4*2),normal);
                canvas.drawText(fixedLengthString(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()).substring(0, Math.min(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()).length(), 22)),-22),20,83+(inv*4*2),normal);
                righttoleft.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
                righttoleft.setTextSize(3);
                righttoleft.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id()),0,13,42,87+(inv*4*2),righttoleft);

                //canvas.drawText(fixedLengthString(RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id()).substring(0, Math.min(RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id()).length(), 22)),22),42,87+(inv*4*2),righttoleft);
                // normal.setTextAlign(Paint.Align.LEFT);
                //canvas.drawText(fixedLengthString(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()).substring(0, Math.min(RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id()).length(), 22)),-22)).getBytes());
                //outStream.write(ArabicConversion(RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(inv).getCld_itm_id())));
                // outStream.write(ArabicConversion("طلب المبيعات"));
                //outStream.write((" "+RouteItemsTableAdapter.getSingleItemDesc(invSaleDetails.get(inv).getCld_itm_id())).getBytes());
                //outStream.write((" "+ invSaleDetails.get(inv).getOdd_TotalQty()).getBytes());
                ///outStream.write((" "+fixedLengthString(invSaleDetails.get(inv).getOdd_TotalQty(),3)).getBytes());


            }
        }

        //canvas.drawText("abcdefghijklmnopqr12345678",0,22,5,120,normal);
        canvas.drawText(RouteItemsTableAdapter.getSingleArabicItemName(invSaleDetails.get(0).getCld_itm_id()),0,10,5,120,normal);

        /*
            normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        normal.setTextSize(3);
        normal.setColor(ContextCompat.getColor(this, R.color.black));
        canvas.drawText("11010  ", 5, 83, normal);
        canvas.drawText("PEPSI CAN 330ML", 20, 83, normal);

        righttoleft.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        righttoleft.setTextSize(3);
        righttoleft.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("بيبسي كانز 330 مل", 70, 87, righttoleft);

        normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        normal.setTextSize(3);
        normal.setColor(ContextCompat.getColor(this, R.color.black));
        canvas.drawText("1/   0  ", 80, 87, normal);
        canvas.drawText("1.125", 100,87, normal);
        canvas.drawText("0.000", 115, 87, normal);
        canvas.drawText("0.000", 130, 87, normal);
        canvas.drawText("1.125", 145, 87, normal);


        normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        normal.setTextSize(3);
        normal.setColor(ContextCompat.getColor(this, R.color.black));
        canvas.drawText("11011  ", 5, 91, normal);
        canvas.drawText("PEPSI DEW 330ML", 20, 91, normal);

        normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        normal.setTextSize(3);
        normal.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("بيبسي ديو 330 مل", 70, 95, normal);

        normal.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        normal.setTextSize(3);
        normal.setColor(ContextCompat.getColor(this, R.color.black));
        canvas.drawText("2/   0  ", 80, 95, normal);
        canvas.drawText("1.110", 100,95, normal);
        canvas.drawText("0.000", 115, 95, normal);
        canvas.drawText("0.000", 130, 95, normal);
        canvas.drawText("2.220", 145, 95, normal);


        /*
        // below line is used for adding typeface for
        // our text which we will be adding in our PDF file.
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));

        // below line is used for setting text size
        // which we will be displaying in our PDF file.
        title.setTextSize(15);

        // below line is sued for setting color
        // of our text inside our PDF file.
        title.setColor(ContextCompat.getColor(this, R.color.black));

        // below line is used to draw text in our PDF file.
        // the first parameter is our text, second parameter
        // is position from start, third parameter is position from top
        // and then we are passing our variable of paint which is title.
        //canvas.drawText("A portal for IT professionals.", 209, 100, title);
        canvas.drawText("A portal for IT professionals.", 5, 90, title);
        //canvas.drawText("Geeks for Geeks", 209, 80, title);
       // canvas.drawText("Geeks for Geeks", 5, 80, title);
        canvas.drawText("تأكيد الفاتورة", 5, 120, title);


        // similarly we are creating another text and in this
        // we are aligning this text to center of our PDF file.
        title.setTypeface(Typeface.defaultFromStyle(Typeface.NORMAL));
        title.setColor(ContextCompat.getColor(this, R.color.black));
        title.setTextSize(15);

        // below line is used for setting
        // our text to center of PDF.
        title.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("تأكيد الفاتورة", 160, 140, title);


         */
        // after adding all attributes to our
        // PDF file we will be finishing our page.
        pdfDocument.finishPage(myPage);

        // below line is used to set the name of
        // our PDF file and its path.
        //File file = new File(Environment.getExternalStorageDirectory(), "GFG.pdf");
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "GFGNEW.pdf");

        try {
            // after creating a file name we will
            // write our PDF file to that location.
            pdfDocument.writeTo(new FileOutputStream(file));

            // below line is to print toast message
            // on completion of PDF generation.
            Toast.makeText(MainActivity2.this, "PDF file generated successfully.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            // below line is used
            // to handle error
            e.printStackTrace();
        }
        // after storing our pdf to that
        // location we are closing our PDF file.
        pdfDocument.close();
    }

    private boolean checkPermission() {
        // checking of permissions.
        int permission1 = ContextCompat.checkSelfPermission(getApplicationContext(), WRITE_EXTERNAL_STORAGE);
        int permission2 = ContextCompat.checkSelfPermission(getApplicationContext(), READ_EXTERNAL_STORAGE);
        return permission1 == PackageManager.PERMISSION_GRANTED && permission2 == PackageManager.PERMISSION_GRANTED;
    }

        private ArrayList<SalesDetailDataModel> getInvFilterByType(String type) {
            ArrayList<SalesDetailDataModel> filteredData = new ArrayList<>();
            for (int i = 0; i < invDetailDataModels.size(); i++) {
                if (invDetailDataModels.get(i).getTransactionType().equals(type)) {
                    filteredData.add(invDetailDataModels.get(i));
                }
            }
            return filteredData;
        }
        private void requestPermission() {
        // requesting permissions if not provided.
        ActivityCompat.requestPermissions(this, new String[]{WRITE_EXTERNAL_STORAGE, READ_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0) {

                // after requesting permissions we are showing
                // users a toast message of permission granted.
                boolean writeStorage = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                boolean readStorage = grantResults[1] == PackageManager.PERMISSION_GRANTED;

                if (writeStorage && readStorage) {
                    Toast.makeText(this, "Permission Granted..", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Permission Denied.", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        }
    }


}