package com.product.sfa;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentTransaction;

import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CashInvoiceCouponSummaryListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CashReceptListener;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static android.app.Activity.RESULT_OK;

public class CashCustomerCouponIssuingFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Button btnConfirm, btnCancel;
    private Boolean isImageSet,isImageSet2;
    private static final String IMAGE_DIRECTORY = "/demonuts";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    Bitmap chequeImageBitmap,chequeImageBitmap2;
    String imageFlag = "";
    TextView tvCustomer, tvTotal, tvTotalAmount, tvAmount, etBalAmount,etAmount, amount, tvPaymentType;
    RelativeLayout rlCashCustomer, rlReceipt,rlReceipt2;
    View view;
    String total, customer_id, paymentType,transaction_id;
    CustomerDataModel cusData;
    CardView cvReceipt,cvReceipt2;
    private FusedLocationProviderClient client;
    ImageView ivImageReciept,ivDelete,ivImageReciept2,ivDelete2;
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    LanguageManager languageManager;
    CashInvoiceCouponSummaryListener listener;
    CashReceptListener receptListener;
    Context mContext;
    Bitmap img;
    byte[] byteArray,byteArray2;
    String ImageReceipt1="N",ImageReceipt2="N";
    int flag;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
        listener = (CashInvoiceCouponSummaryListener) mContext;

    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_coupon_cash_customer_invoice, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_cash_customer_invoice));
        Bundle bundle = getArguments();
        total = bundle.getString("total", "");
        customer_id = bundle.getString("customer_id", "");
        transaction_id = bundle.getString("transaction_id", "");
        paymentType = bundle.getString("payment_type", paymentType);
        btnCancel = view.findViewById(R.id.btn_cancel_cash_customer);
        btnConfirm = view.findViewById(R.id.btn_confirm_cash_customer);
        tvCustomer = view.findViewById(R.id.tv_customer_cash_customer);
        tvTotalAmount = view.findViewById(R.id.tv_total_amount_cash_customer);
        rlCashCustomer = view.findViewById(R.id.rl_cash_customer_invoice);
        etAmount = view.findViewById(R.id.et_amount_paid_cash_invoice);
        amount = view.findViewById(R.id.tv_amount_paid_cash_invoice);
        tvPaymentType = view.findViewById(R.id.tv_payment_type_cash_customer);
        cvReceipt = view.findViewById(R.id.cv_receipt_cash_invoice_fragment);
        cvReceipt2 = view.findViewById(R.id.cv_receipt2_cash_invoice_fragment);
        ivImageReciept = view.findViewById(R.id.iv_add_receipt_Cash_customer_fragment);
        ivImageReciept2 = view.findViewById(R.id.iv_add_receipt2_Cash_customer_fragment);
        rlReceipt = view.findViewById(R.id.rl_receipt_Cash_Customer_invoice);
        rlReceipt2 = view.findViewById(R.id.rl_receipt_2_Cash_Customer_invoice);
        ivDelete = view.findViewById(R.id.iv_delete_cash_customer_invoice);
        ivDelete2 = view.findViewById(R.id.iv_delete2_cash_customer_invoice);
       // etBalAmount = view.findViewById(R.id.et_balance_amount_cash_customer);

        // getCustomerARDataFromDB(customer_id);

        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        tvPaymentType.setText(paymentType);
        if(paymentType.equals("CR"))
        {
            tvPaymentType.setText(paymentType);
           // etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(total) ));

        }
        else
        {
           // etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",0.00 ));
            tvPaymentType.setText(getString(R.string.CASH)+paymentType);
        }
        if ((cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR"))) {
            rlReceipt.setVisibility(View.GONE);
            rlReceipt2.setVisibility(View.GONE);
        } else {
            rlReceipt.setVisibility(View.VISIBLE);
            rlReceipt2.setVisibility(View.VISIBLE);
        }

        if (cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR")) {
            if (Double.parseDouble(total) < 0) {
                amount.setEnabled(false);
                etAmount.setEnabled(false);
            }
            amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
            tvCustomer.setText(getResources().getString(R.string.TC_Customer));
        } else {
            if (cusData.getRcs_CusType().equals("TC")) {
                tvCustomer.setText(getResources().getString(R.string.TC_Customer));
            }
            else {
                tvCustomer.setText(getResources().getString(R.string.cash_customer));
            }
            if (Double.parseDouble(total) < 0) {
                amount.setText("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
//            amount.setText("-0.00");
            } else {
                amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
            }
        }

//        etAmount.requestFocus();
//        showSoftKeyboard(etAmount);
        StartDayFunction();

        isImageSet = false;
        isImageSet2=false;
        return view;

    }


    private String addCurrencySign(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
        if (digits.toString().contains("-")) {
            digits = digits.toString().replace("-", "");
            minussign = 1;

        }


        if (digits.length() == 0) {
            string += "0.00";

        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 2) {
            String pound = digits.substring(0, digits.length() - 2); // Pound
            // part
            String pence = digits.substring(digits.length() - 2); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }


        if (minussign == 1) {
            string = "-" + string;
        }
        return string;
    }



    private String addCurrencySignfor3decimalplaces(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
        if (digits.toString().contains("-")) {
            digits = digits.toString().replace("-", "");
            minussign = 1;

        }


        if (digits.length() == 0) {
            string += "0.000";

        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 3) {
            String pound = digits.substring(0, digits.length() - 3); // Pound
            // part
            String pence = digits.substring(digits.length() - 3); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.00" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }
        else if (digits.length() == 3) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 3 " + string);
        }


        if (minussign == 1) {
            string = "-" + string;
        }
        return string;
    }





    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    mContext.getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }


    private int getInvoiceCount() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            int count = 0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total = 0.0;
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount());
                if (total != 0) {
                    count = count + 1;
                }

            }
            return count;
        } else {
            return 0;
        }
    }

    private void StartDayFunction() {
        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if (cusData.getRcs_CusType().equals("TC") &&  paymentType.equals("CR")) {
            etAmount.setEnabled(true);
            amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

        } else {
            amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));

            etAmount.setEnabled(false);
        }
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double invamt = Double.parseDouble(total);
                double entereramt =0.00;


                    byte[] byteArray = null;
                    byte[] byteArray2 = null;
                    if (isImageSet) {
                        try {
                            // Your image processing code
                            Bitmap imageBitmap = chequeImageBitmap;
                            int maxSize = 1024; // Set your desired max size
                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 70, stream);
                            byteArray = stream.toByteArray();
//                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            byteArray = stream.toByteArray();
                        } catch (OutOfMemoryError e) {
                            // Release resources or perform GC to free up memory
                            System.gc(); // Request garbage collection
                            // Optionally, reduce image size or use smaller images
                        }
                    } else {
                        byteArray = null;
                    }
                    if (isImageSet2) {
                        try {
                            // Your image processing code
                            Bitmap imageBitmap2 = chequeImageBitmap2;
                            int maxSize = 1024; // Set your desired max size
                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                            imageBitmap2.compress(Bitmap.CompressFormat.JPEG, 70, stream);
                            byteArray2 = stream.toByteArray();
//                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            byteArray = stream.toByteArray();
                        } catch (OutOfMemoryError e) {
                            // Release resources or perform GC to free up memory
                            System.gc(); // Request garbage collection
                            // Optionally, reduce image size or use smaller images
                        }
                    } else {
                        byteArray2 = null;
                    }
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

//                double d1 = Double.parseDouble(amount.getText().toString().trim());
//                double d2 = Double.parseDouble(total);

                        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                        if (amount.getText().toString().equals("")) {
                            amount.setError(getResources().getString(R.string.enter_amount));
                        }
//                        } else if (!(Double.parseDouble(amount.getText().toString().trim()) == (Double.parseDouble(total)))) {
//                            amount.setError(getResources().getString(R.string.enter_correct_amount));
//                        }
//                        else if (Double.parseDouble(amount.getText().toString()) < 0 && (paymentType.equals("POS") || paymentType.equals("OP"))) {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
//                                        "", "amountZero", null);
//                            }
                        if(paymentType.equals("HC")){
                            if(cusData.getINV_HCRcpt_img_Mand().equals("0")){
                                flag=1;
                            }
                            else if(cusData.getINV_HCRcpt_img_Mand().equals("1")){
                                if (!isImageSet) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                    flag=0;
                                }
                                else{
                                    flag=1;
                                }
                            }
                            else if(cusData.getINV_HCRcpt_img_Mand().equals("2")){
                                if (!isImageSet || !isImageSet2) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_2), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                flag=0;
                                }
                                else
                                    flag=1;
                            }
                        }
                        else if(paymentType.equals("POS")){
                            if(cusData.getINV_POSRcpt_img_Mand().equals("0")){
                                flag=1;
                            }
                            else if(cusData.getINV_POSRcpt_img_Mand().equals("1")){
                                if (!isImageSet) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                flag=0;
                                }
                                else
                                    flag=1;
                            }
                            else if(cusData.getINV_POSRcpt_img_Mand().equals("2")){
                                if (!isImageSet || !isImageSet2) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_2), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                flag=0;
                                }
                                else
                                    flag=1;
                            }
                        }
                        else if(paymentType.equals("OP")){
                            if(cusData.getINV_OPRcpt_img_Mand().equals("0")){
                                flag=1;
                            }
                            else if(cusData.getINV_OPRcpt_img_Mand().equals("1")){
                                if (!isImageSet) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                flag=0;
                                }
                                else
                                    flag=1;
                            }
                            else if(cusData.getINV_OPRcpt_img_Mand().equals("2")){
                                if (!isImageSet || !isImageSet2) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_2), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                flag=0;
                                }
                                else
                                    flag=1;
                            }
                        }

                        if(flag==1) {
                            try {
                                CustomerDataModel cusData1= CustomerTableAdapter.getInvoiceData(customer_id);

//                                    Intent intent = new Intent(getContext(), InvoiceConfirmationActivity.class);
//                                    if (isImageSet) {
//                                        intent.putExtra("isImageSet", "Y");
//                                        if (byteArray != null) {
//                                            // Convert byteArray to Base64 String
//                                            String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);
//                                            intent.putExtra("imageAsBase64", encodedImage);
//                                        }
//                                    } else {
//                                        intent.putExtra("isImageSet", "N");
//                                    }
//                                    if (isImageSet2) {
//                                        intent.putExtra("isImageSet2", "Y");
//                                        if (byteArray2 != null) {
//                                            // Convert byteArray to Base64 String
//                                            String encodedImage2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
//                                            intent.putExtra("imageAsBase64_2", encodedImage2);
//                                        }
//                                    } else {
//                                        intent.putExtra("isImageSet2", "N");
//                                    }
//                                    intent.putExtra("amount", total);
//                                    intent.putExtra("transaction_id", transaction_id);
//                                    intent.putExtra("customer_id", customer_id);
//                                    startActivity(intent);
                                String imgReceipt="";
                                String imgReceipt2="";
                                if (byteArray != null) {
                                    imgReceipt = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                }
                                if (byteArray2 != null) {
                                    // Convert byteArray to Base64 String
                                    imgReceipt2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                }

                                    listener.SaveData(total,transaction_id,customer_id,imgReceipt,imgReceipt2);
                                         dismiss();
                            } catch (NullPointerException | IllegalArgumentException ex) {
                                ex.printStackTrace();
                                Log.e("IntentCreation", "Error creating intent or starting activity: " + ex.getMessage());
                                // Handle specific exceptions as needed
                            } catch (Exception ex) {
                                ex.printStackTrace();
                                Log.e("IntentCreation", "Unknown error: " + ex.getMessage());
                            }


                        }


            }
        });

        btnCancel.setOnClickListener(v -> {
            dismiss();
        });

        amount.setOnClickListener(v -> {
            etAmount.requestFocus();
            showSoftKeyboard(etAmount);
            //amount.setVisibility(View.GONE);
            //amount.setEnabled(false);
            //etPayableAmt.setSelection(etPayableAmt.getText().length());

        });
        etAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                //amount.setVisibility(View.VISIBLE);
                //etPayableAmt.setSelection(etPayableAmt.getText().length());
                //amount.setText(addCurrencySign(s.toString()));
                // Toast.makeText(getApplicationContext(),"0", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
               // amount.setText(addCurrencySign(s.toString()));
                if(StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                    amount.setText(addCurrencySign(s.toString()));
                }
                else {
                    amount.setText(addCurrencySignfor3decimalplaces(s.toString()));
                }

            }

            @Override
            public void afterTextChanged(Editable s) {
                try {


                    double invamt = Double.parseDouble(total);
                    double entereramt = Double.parseDouble(amount.getText().toString());
                  //  etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invamt - entereramt));
                }
                catch (Exception ex)
                {

                }
            }
        });
        cvReceipt.setOnClickListener(v -> {
            ImageReceipt1="Y";
            ImageReceipt2="N";
            AskPermission();
        });
        cvReceipt2.setOnClickListener(v -> {
           if(isImageSet) {
               ImageReceipt2 = "Y";
               ImageReceipt1 = "N";
               AskPermission();
           }
           else {
               showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_1), getResources().getString(R.string.ok),
                       "", "receipt", null);
           }
        });
        ivImageReciept.setOnClickListener(v -> {
            ShowImage();

        });
        ivImageReciept2.setOnClickListener(v -> {
            ShowImage2();

        });
        ivDelete.setOnClickListener(v -> {
            ivImageReciept.setImageResource(R.drawable.addimage);
            chequeImageBitmap = null;
            isImageSet = false;
            ivImageReciept.setVisibility(View.GONE);
            ivDelete.setVisibility(View.GONE);
            cvReceipt.setVisibility(View.VISIBLE);
        });
        ivDelete2.setOnClickListener(v -> {
            ivImageReciept2.setImageResource(R.drawable.addimage);
            chequeImageBitmap2 = null;
            isImageSet2 = false;
            ivImageReciept2.setVisibility(View.GONE);
            ivDelete2.setVisibility(View.GONE);
            cvReceipt2.setVisibility(View.VISIBLE);
        });
    }

    private void ShowImage() {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        Bitmap imageBitmap = chequeImageBitmap;
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getActivity().getSupportFragmentManager(), "showImage");
    }
    private void ShowImage2() {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        Bitmap imageBitmap = chequeImageBitmap2;
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getActivity().getSupportFragmentManager(), "showImage");
    }

    //image picker related function
    private void AskPermission() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            //  showSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void showImagePickerOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setTitle(getResources().getString(R.string.Choose));
        String[] options = {getResources().getString(R.string.Camera),getResources().getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage();
                    break;
                case 1:
                    chooseImageFromGallery();
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void takeCameraImage() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            //  fileName = System.currentTimeMillis() + ".jpg";
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            //  takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, getCacheImagePath(fileName));
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void chooseImageFromGallery() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            startActivityForResult(pickPhoto, 102);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();

    }

    private void setResultCancelled() {
        Intent intent = new Intent();
        getActivity().setResult(Activity.RESULT_CANCELED, intent);
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }


    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(mContext.getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                Loggable.d("Image Capture exception:", "" + ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(mContext,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }

    String currentPhotoPath = "";
    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
        File storageDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }
    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 101:
                if (resultCode == RESULT_OK) {
                    File imgFile = new File(currentPhotoPath);
                    if (imgFile.exists()) {
                        Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                        myBitmap = getResizedBitmap(myBitmap, 1024);
                        ExifInterface ei = null;
                        try {
                            ei = new ExifInterface(imgFile.getAbsolutePath());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                                ExifInterface.ORIENTATION_UNDEFINED);

                        Bitmap rotatedBitmap = null;
                        switch(orientation) {

                            case ExifInterface.ORIENTATION_ROTATE_90:
                                rotatedBitmap = rotateImage(myBitmap, 90);
                                break;

                            case ExifInterface.ORIENTATION_ROTATE_180:
                                rotatedBitmap = rotateImage(myBitmap, 180);
                                break;

                            case ExifInterface.ORIENTATION_ROTATE_270:
                                rotatedBitmap = rotateImage(myBitmap, 270);
                                break;

                            case ExifInterface.ORIENTATION_NORMAL:
                            default:
                                rotatedBitmap = myBitmap;
                        }
//                myBitmap = rotateImage(myBitmap, 90);
//                ivChequePic.setImageBitmap(myBitmap);
//                chequeImageBitmap = myBitmap;
                        if(ImageReceipt1.equals("Y")) {
                            ivImageReciept.setImageBitmap(rotatedBitmap);
                            ivImageReciept.setVisibility(View.VISIBLE);
                            ivDelete.setVisibility(View.VISIBLE);
                            cvReceipt.setVisibility(View.GONE);
                            chequeImageBitmap = rotatedBitmap;
                            isImageSet = true;
                        }
                        else if(ImageReceipt2.equals("Y")){
                            ivImageReciept2.setImageBitmap(rotatedBitmap);
                            ivImageReciept2.setVisibility(View.VISIBLE);
                            ivDelete2.setVisibility(View.VISIBLE);
                            cvReceipt2.setVisibility(View.GONE);
                            chequeImageBitmap2 = rotatedBitmap;
                            isImageSet2 = true;
                        }

                        }
                    Toast.makeText(mContext, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                } else {
                    setResultCancelled();
                }
                break;
            case 102:
                if (resultCode == RESULT_OK) {
                    if (data != null) {
                        Uri contentURI = data.getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(mContext.getContentResolver(), contentURI);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                    bitmap = rotateImage(bitmap, 90);
                            // String path = saveImage(bitmap);
                            Toast.makeText(mContext, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                            if(ImageReceipt1.equals("Y")) {
                                ivImageReciept.setImageBitmap(bitmap);
                                ivImageReciept.setVisibility(View.VISIBLE);
                                cvReceipt.setVisibility(View.GONE);
                                ivDelete.setVisibility(View.VISIBLE);
                                chequeImageBitmap = bitmap;
                                isImageSet = true;
                            }
                            else if(ImageReceipt2.equals("Y")) {
                                ivImageReciept2.setImageBitmap(bitmap);
                                ivImageReciept2.setVisibility(View.VISIBLE);
                                cvReceipt2.setVisibility(View.GONE);
                                ivDelete2.setVisibility(View.VISIBLE);
                                chequeImageBitmap2 = bitmap;
                                isImageSet2 = true;
                            }

                            } catch (IOException e) {
                            e.printStackTrace();
                            Toast.makeText(mContext, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {
                    setResultCancelled();
                }
                break;
            default:
                setResultCancelled();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}