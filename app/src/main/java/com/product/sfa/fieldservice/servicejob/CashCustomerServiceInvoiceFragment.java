package com.product.sfa.fieldservice.servicejob;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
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

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;

import static android.app.Activity.RESULT_OK;


public class CashCustomerServiceInvoiceFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Button btnConfirm, btnCancel;
    private Boolean isImageSet;
    private static final String IMAGE_DIRECTORY = "/demonuts";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    Bitmap chequeImageBitmap;
    String imageFlag = "";
    TextView tvCustomer, tvTotal, tvTotalAmount, tvAmount, etBalAmount,etAmount, amount, tvPaymentType;
    RelativeLayout rlCashCustomer, rlReceipt;
    View view;
    String total, customer_id, paymentType;
    CustomerDataModel cusData;
    CardView cvReceipt;
    private FusedLocationProviderClient client;
    ImageView ivImageReciept,ivDelete;
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    LanguageManager languageManager;
    CashInvoiceSummaryServiceListener listener;
    Context mContext;
    Bitmap img;
    byte[] byteArray;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
        listener = (CashInvoiceSummaryServiceListener) mContext;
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

    private void clearDataAR() {
        item_list_AR.clear();
    }

    private void getCustomerDataAR() {
        clearDataAR();
        for (int i = 0; i < masterList.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceID(masterList.get(i).getInvId());
            model.setInvoiceNo(masterList.get(i).getInvNumber());
            model.setInvAmount(masterList.get(i).getInvTotalAmt());
            model.setBalAmount(masterList.get(i).getInvBalance());
            model.setAllocatedAmount("0");
            model.setDate(masterList.get(i).getDate());
            item_list_AR.add(model);
        }
    }

    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        getCustomerDataAR();
        if (masterList.isEmpty()) {
            //customAlertDialog("", "No Collection Data available for this customer", "OK", "", null, "Nodata");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_cash_customer_service_invoice, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_cash_customer_invoice));
        ARCollectionTableMasterAdapter.init(mContext);
        CustomerTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        total = bundle.getString("total", "");
        customer_id = bundle.getString("customer_id", "");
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
        ivImageReciept = view.findViewById(R.id.iv_add_receipt_Cash_customer_fragment);
        rlReceipt = view.findViewById(R.id.rl_receipt_Cash_Customer_invoice);
        ivDelete = view.findViewById(R.id.iv_delete_cash_customer_invoice);
        etBalAmount = view.findViewById(R.id.et_balance_amount_cash_customer);

        // getCustomerARDataFromDB(customer_id);

        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        tvPaymentType.setText(paymentType);
        if(paymentType.equals("CR"))
        {
            tvPaymentType.setText(paymentType);
            etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(total) ));

        }
        else
        {
            etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",0.00 ));
            tvPaymentType.setText(getResources().getString(R.string.cash_)+paymentType);
        }
        if (paymentType.equals("HC") || (cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR"))) {
            rlReceipt.setVisibility(View.GONE);
        } else {
            rlReceipt.setVisibility(View.VISIBLE);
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
        if (Double.parseDouble(total) == 0.0) {
           // if(cusData.getEnableSalesSign().equals("Y")) {
                ServiceJobSummaryCommentDialogFragment newDialogFragment = new ServiceJobSummaryCommentDialogFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("amount", "0");
                bundle1.putString("isImageSet", "N");
                bundle1.putString("payment_type", paymentType);
                newDialogFragment.setArguments(bundle1);
                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                newDialogFragment.show(transaction, "New_Dialog_Fragment");
                dismiss();
//            }
//            else
//            {
//                listener.SaveDataWithoutConfirmfromCashscreen("", "0.00", null, null,"","","");
//                dismiss();
//            }
        }
        isImageSet = false;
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
                if(paymentType.equals("CR")) {
                    entereramt = Double.parseDouble(amount.getText().toString());
                }
                if(paymentType.equals("CR") && invamt<=entereramt && invamt>0)
                {
                    String s=String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total));
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.you_have_selected_payment_type_as_credit_please_enter_the_amount_less_than)+s, getResources().getString(R.string.ok),
                            "", "exceeded", null);

                }
                else {
                    byte[] byteArray;
                    if (isImageSet) {
                        Bitmap imageBitmap = chequeImageBitmap;
                        ByteArrayOutputStream stream = new ByteArrayOutputStream();
                        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                        byteArray = stream.toByteArray();
                    } else {
                        byteArray = null;
                    }
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

//                double d1 = Double.parseDouble(amount.getText().toString().trim());
//                double d2 = Double.parseDouble(total);
                    if (cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR")) {
                      //  if(cusData.getEnableSalesSign().equals("Y")) {
                        ServiceJobSummaryCommentDialogFragment newDialogFragment = new ServiceJobSummaryCommentDialogFragment();
                            Bundle bundle = new Bundle();
                            String amt=String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amount.getText().toString()));

                            //bundle.putString("amount", total);
                            bundle.putString("amount", amt);
                        bundle.putString("payment_type", paymentType);
                            if (isImageSet) {
                                bundle.putString("isImageSet", "Y");
                                bundle.putByteArray("image", byteArray);
                            } else {
                                bundle.putString("isImageSet", "N");
                            }
                            newDialogFragment.setArguments(bundle);
                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");
                            dismiss();
//                        }
//                        else
//                        {
//                            String amt=String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amount.getText().toString()));
//                            if(isImageSet) {
//                                //byteArray = bundle.getByteArray("image");
//                                ByteArrayInputStream imageStream = new ByteArrayInputStream(byteArray);
//                                img = BitmapFactory.decodeStream(imageStream);
//                            }
//                            else {
//                                img = null;
//                            }
//                            listener.SaveDataWithoutConfirmfromCashscreen("", amt, null, img,"","","");
//                            dismiss();
//                        }


                    } else {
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
                        else if ((!isImageSet) && (paymentType.equals("POS") || paymentType.equals("OP"))) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
                                    "", "receipt", null);
                        } else {
                           // if(cusData.getEnableSalesSign().equals("Y")) {
                            ServiceJobSummaryCommentDialogFragment newDialogFragment = new ServiceJobSummaryCommentDialogFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("amount", total);
                            bundle.putString("payment_type", paymentType);
                                if (isImageSet) {
                                    bundle.putString("isImageSet", "Y");
                                    bundle.putByteArray("image", byteArray);
                                } else {
                                    bundle.putString("isImageSet", "N");
                                }
                                newDialogFragment.setArguments(bundle);
                                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");
                                dismiss();
//                            }
//                            else
//                            {
//
//                                if(isImageSet) {
//                                    //byteArray = bundle.getByteArray("image");
//                                    ByteArrayInputStream imageStream = new ByteArrayInputStream(byteArray);
//                                    img = BitmapFactory.decodeStream(imageStream);
//                                }
//                                else {
//                                    img = null;
//                                }
//                                listener.SaveDataWithoutConfirmfromCashscreen("", total, null, img,"","","");
//                                dismiss();
//                            }

                        }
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
                    etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invamt - entereramt));
                }
                catch (Exception ex)
                {

                }
            }
        });
        cvReceipt.setOnClickListener(v -> {
            AskPermission();
        });
        ivImageReciept.setOnClickListener(v -> {
            ShowImage();

        });
        ivDelete.setOnClickListener(v -> {
            ivImageReciept.setImageResource(R.drawable.addimage);
            chequeImageBitmap = null;
            isImageSet = false;
            ivImageReciept.setVisibility(View.GONE);
            ivDelete.setVisibility(View.GONE);
            cvReceipt.setVisibility(View.VISIBLE);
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
                        ivImageReciept.setImageBitmap(rotatedBitmap);
                        ivImageReciept.setVisibility(View.VISIBLE);
                        ivDelete.setVisibility(View.VISIBLE);
                        cvReceipt.setVisibility(View.GONE);
                        chequeImageBitmap = rotatedBitmap;
                        isImageSet = true;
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
                            ivImageReciept.setImageBitmap(bitmap);
                            ivImageReciept.setVisibility(View.VISIBLE);
                            cvReceipt.setVisibility(View.GONE);
                            ivDelete.setVisibility(View.VISIBLE);
                            chequeImageBitmap = bitmap;
                            isImageSet = true;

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
