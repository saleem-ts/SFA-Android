package com.product.sfa.settlement.payment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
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
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.PettyCashTableAdapter;


import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PettyCashActivity extends AppCompatActivity implements PrettyCashListener, CustomAlertDialog.OnAlertButtonClickListeners{

    EditText description,etAmount;
    View intentView;
    ProgressBar progressBar;
    RelativeLayout rlBack;
    TextView tvTitle,tvAmount,tv_Total;
    Button btnAdd,btnConfirm;
    ImageView ivAddReceipt;
    RecyclerView rvItems;
    PrettyCashAdapter pettyCashAdapter;
   // PettyCashDataModel pettyCashDataModel ;
    private ArrayList<PettyCashDataModel> pettyCashDataModel = new ArrayList<>();
    DecimalFormat df = new DecimalFormat("#.###");

    String currentPhotoPath = "";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    private Boolean isImageSet;
    Bitmap chequeImageBitmap;
    Double total =0.0;
    String totalCash;

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            PettyCashTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_petty_cash);
    //        setContentView(R.layout.activity_petty_casheg);

            getIntentValues();

            cast();
            initCustomerRecyclerView();
            getItems();
            listners();
            initValuesToView();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("totalCash")) {
            totalCash = getIntent().getStringExtra("totalCash");

        } else {
            throw new RuntimeException("No totalCash has been send via intent");
        }
    }

    private void initValuesToView() {
        tvTitle.setText("Petty Cash");

    }

    private void getItems() {
        try{
            ArrayList<PettyCashDataModel> list1 = new ArrayList<>();
            list1 = PettyCashTableAdapter.getAllList();
            for (int i =0;i<list1.size();i++){
                PettyCashDataModel list = new PettyCashDataModel();
                list.setDesc(list1.get(i).getDesc());
                list.setAmount(list1.get(i).getAmount());
                list.setItem_img(list1.get(i).getItem_img());

              //  list.setItemImg(list1.get(i).getItemImg());

                total = total  +Double.parseDouble(list1.get(i).getAmount());
                Bitmap bitmap = byteArrayToBitmap(list1.get(i).getItem_img());
                list.setItemImg(bitmap);
                pettyCashDataModel.add(list);
            }
            String formattedValue = df.format(total);

            // Convert the formatted string back to a double
            double newValue = Double.parseDouble(formattedValue);
            tv_Total.setText("AED "+String.valueOf(newValue));

            pettyCashAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    static Bitmap byteArrayToBitmap(byte[] byteArray) {
        ByteArrayInputStream arrayInputStream = new ByteArrayInputStream(byteArray);
        return BitmapFactory.decodeStream(arrayInputStream);
    }
    private void initCustomerRecyclerView() {

        rvItems = findViewById(R.id.rv_items_return);
        setCustomerLayoutManager();
        pettyCashAdapter = new PrettyCashAdapter(this, pettyCashDataModel);
        rvItems.setAdapter(pettyCashAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void listners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            ivAddReceipt.setOnClickListener(v -> {
                // showPictureDialog(isImageSet)
                AskPermission();
            });
            tvAmount.setOnClickListener(v -> {
                //if(!soldValue.equals("0")) {
                    etAmount.requestFocus();
                    showSoftKeyboard(etAmount);
               // }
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
                    //etPayableAmt.setSelection(etPayableAmt.getText().length());

                    if(StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        tvAmount.setText(addCurrencySign(s.toString()));
                    }
                    else {
                        tvAmount.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }
                    // amount.setText(addCurrencySign(s.toString()));
                    if (!(tvAmount.getText().toString().equals(""))) {
                        String test = tvAmount.toString();
                        char first = test.charAt(0);
                        if (tvAmount.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                etAmount.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                            } else {

                            }

                        }

                    }
                }

                @Override
                public void afterTextChanged(Editable s) {


    //

                }
            });
            btnConfirm.setOnClickListener(view -> {
                if (pettyCashDataModel.size() > 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                } else {
                    showAlertDialog(getResources().getString(R.string.alert), "You have not added any petty cash, Do you want to exit this page?", "Yes", "No", "exit");
                }
            });
            btnAdd.setOnClickListener(v -> {
    Log.d("tvAmt", tvAmount.getText().toString());
    Log.d("tvAmt", String.valueOf(etAmount.getText()));
                if (validating()) {

                    //if (!isExists(item_id, deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getId())) {
              if (String.valueOf(description.getText()).equals(""))
                {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_any_Description), getResources().getString(R.string.ok), "", "alert");
                }
              else if (tvAmount.getText().equals("0.00"))
                {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.enter_amount), getResources().getString(R.string.ok), "", "alert");
                }
                        //if (validating())
                      else  {
     {
                                PettyCashDataModel prvModel = new PettyCashDataModel();
                               // prvModel.setCld_itm_id(item_id);

                                if(!(chequeImageBitmap==null)){
                                    ByteArrayOutputStream stream= new ByteArrayOutputStream();
                                    chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                    byte[] byteArrayImg = stream.toByteArray();
    //                            chequeImageBitmap = null;
    //                            String encodedImg = Base64.encodeToString(byteArrayImg, Base64.DEFAULT);
                                    prvModel.setItem_img(byteArrayImg);
                                }
                                else {
                                    prvModel.setItem_img(null);
                                }
         prvModel.setItemImg(chequeImageBitmap);

         prvModel.setDesc(String.valueOf(description.getText()));
         prvModel.setAmount((tvAmount.getText().toString()));
         total = total + Double.parseDouble(tvAmount.getText().toString());
         if (prvModel.getAmount().equals("0.00")||prvModel.getAmount().equals("00.00")||prvModel.getAmount().equals("000.00")){
             showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.enter_amount), getResources().getString(R.string.ok), "", "alert");

         }else if(total>Double.parseDouble(LoginSharedPref.getPettyCashLimit())){
             showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Petty_Cash_total_must_be_less_than_or_equal_to_Petty_cash_limit), getResources().getString(R.string.ok), "", "alert");
         }
         else if(total>Double.parseDouble(totalCash)){
             showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Petty_Cash_total_must_be_less_than_total_Settlement_amount), getResources().getString(R.string.ok), "", "alert");
         }
         else{
    pettyCashDataModel.add(prvModel);
    pettyCashAdapter.notifyDataSetChanged();
         String formattedValue = df.format(total);

         // Convert the formatted string back to a double
         double newValue = Double.parseDouble(formattedValue);
         tv_Total.setText("AED "+String.valueOf(newValue));
         removeExistingImage();
         tvAmount.setText("0.00");
         etAmount.setText("");
         description.setText("");}
                        }



                }




            }

        });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public Boolean validating() {


                if (chequeImageBitmap == null) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.image_is_mandatory), getResources().getString(R.string.ok), "", "alert");
                    return false;
                }
                else
                {
                    return true;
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
                .isCancelable(false)
                .show();
    }
    private void AskPermission() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            takeCameraImage();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }
    private void takeCameraImage() {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }
    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        takePictureIntent.putExtra(MediaStore.EXTRA_SCREEN_ORIENTATION, ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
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
//                Uri photoURI = FileProvider.getUriForFile(this,
//                        "com.example.android.fileprovider",
//                        photoFile);
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.product.sfa.fileprovider",
                        photoFile);

                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);

                startActivityForResult(takePictureIntent, CAMERA);
            }
        }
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


    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }


    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_CANCELED) {
            return;
        }

        if (requestCode == GALLERY) {
            if (data != null) {
                Uri contentURI = data.getData();
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                    bitmap = getResizedBitmap(bitmap, 1024);
//                    bitmap = rotateImage(bitmap, 90);
                    // String path = saveImage(bitmap);
                    Toast.makeText(this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
//                    if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
                    ivAddReceipt.setImageBitmap(bitmap);
//                    }
//                    else {
//                        ivChequePic.setImageBitmap(bitmap);
//                    }
                    chequeImageBitmap = bitmap;
                    isImageSet = true;

                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(this, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
                }
            }
        } else if (requestCode == CAMERA) {
//            Bitmap thumbnail = (Bitmap) data.getExtras().get("data");
//            ivChequePic.setImageBitmap(thumbnail);
//            chequeImageBitmap = thumbnail;
//            isImageSet = true;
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
//                if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
                ivAddReceipt.setImageBitmap(rotatedBitmap);
//                }
//                else {
//                    ivChequePic.setImageBitmap(rotatedBitmap);
//                }
                chequeImageBitmap = rotatedBitmap;
                isImageSet = true;
            }
            // saveImage(thumbnail);
            Toast.makeText(this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
        }




    }
    @RequiresApi(api = Build.VERSION_CODES.M)
    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }

    private String addCurrencySign(String digits) {

        int minussign=0;
        String string = ""; // Your currency
        if(digits.toString().contains("-"))
        {
            digits= digits.toString().replace("-","");
            minussign=1;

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


        if( minussign==1)
        {
            string="-"+string;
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

    private void cast() {
        progressBar=new ProgressBar(this);
        intentView=findViewById(R.id.abl_customer_selection);
        tvTitle =intentView.findViewById(R.id.tv_activity_title);
        rlBack=intentView.findViewById(R.id.rl_back);
        description = findViewById(R.id.et_notes_capture);

        ivAddReceipt = findViewById(R.id.iv_add_receipt_ar_collection);
        etAmount = findViewById(R.id.et_payable_amt_ar_detail);
        tvAmount = findViewById(R.id.amount_ar_detail);
        btnAdd = findViewById(R.id.btn_add_item_return);
        btnConfirm = findViewById(R.id.btn_proceed_return);
        tv_Total = findViewById(R.id.tv_total_val_return_detail);

    }

    @Override
    public void cancel(int position) {
       total= total - Double.parseDouble(pettyCashDataModel.get(position).getAmount().trim());
        String formattedValue = df.format(total);

        // Convert the formatted string back to a double
        double newValue = Double.parseDouble(formattedValue);
        tv_Total.setText("AED "+String.valueOf(newValue));
        pettyCashDataModel.remove(position);
        pettyCashAdapter.notifyItemRemoved(position);
        pettyCashAdapter. notifyItemRangeChanged(position, pettyCashDataModel.size());
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("proceed")) {
            save();
        }else if (String.valueOf(tag).equals("exit")) {
            PettyCashTableAdapter.delete();
            finish();
        }
    }

    private void removeExistingImage() {
//        if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
        ivAddReceipt.setImageResource(R.drawable.addimage);
//        }
//        else {
//            ivChequePic.setImageResource(R.drawable.addimage);
//        }
        chequeImageBitmap = null;
        isImageSet = false;

    }

    private void save() {
        PettyCashTableAdapter.delete();
        if (pettyCashDataModel.size() > 0) {
            ArrayList<PettyCashDataModel> chmodel = new ArrayList<>();
            for (int i = 0; i < pettyCashDataModel.size(); i++) {
                PettyCashDataModel list = new PettyCashDataModel();
                list.setDesc(pettyCashDataModel.get(i).getDesc());
                list.setAmount(pettyCashDataModel.get(i).getAmount());
                list.setItem_img(pettyCashDataModel.get(i).getItem_img());
                list.setItemImg(pettyCashDataModel.get(i).getItemImg());
                chmodel.add(list);
                PettyCashTableAdapter.insertAllCaptureImage(list);
            }
        }
        Intent intent = new Intent();
        String formattedValue = df.format(total);

        // Convert the formatted string back to a double
        double newValue = Double.parseDouble(formattedValue);
        intent.putExtra("Total", String.valueOf(newValue));
        //intent.putExtra("Count", String.valueOf(selectedCount));
        setResult(RESULT_OK, intent);

        finish();
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}