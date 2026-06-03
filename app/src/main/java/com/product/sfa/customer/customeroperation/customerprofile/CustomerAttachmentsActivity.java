package com.product.sfa.customer.customeroperation.customerprofile;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.provider.Settings;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.single.PermissionListener;
import com.product.sfa.R;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.retrofit2.UploadFileCustomer;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import javax.annotation.Nullable;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.DocumentsPHP;
import static com.product.sfa.utils.volley.Constants.DocumentsTag;
import static com.product.sfa.utils.volley.Constants.GetInsSalesInvoiceTag;

public class CustomerAttachmentsActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, DatePickerDialog.OnDateSetListener, CustomAlertDialog.OnAlertButtonClickListeners  {
   TextView tvActivityTitle,tvVatCertLabel,tvTradeLicenceLabel,tvStartDateTradeLicense,tvExpDateTradeLicense,tvOtherLabel,tvAttachedDocType,tvDocType,tvAttachVatCert,tvAttachTradeLicense,tvUpdateTradeLicense,tvStartDateTradeLicence,tvExpDate,tvAttachOthers;
   CardView cvVatCertAttachment,cvTradeLicenseAttach,cvTradeLicenseUpdate,cvStartDateNewCus,cvExpDateNewCus,cvOtherAttach,cvDocTypeHere;
   ImageView ivAttach1,ivAttach2,ivAttach3,ivAttach4,ivCalender1,ivCalender2,ivBack;
    RelativeLayout rlTitle,rlBack;
    View albView;
    EditText etDocType;
    Button btnSave;
    Uri uriVatCertificate,uriTradeLicense,uriOther,uriOthers;
    String dateFlag="",vatCertificateName = "",tradeLicenseName = "",otherFileName = "",customer_id,page,Trade_License="",Vat_certificate="",others="",othersFileName="",StartDate,EndDate,DocTypeHere;
    private ArrayList<AttachmentDataModel> del_list = new ArrayList<>();
    private LogFile logFile;
    public ProgressBar progressBar;
    private Date startDate; // To store the selected start date
    private Date endDate;   // Optional: To store the selected end date (if needed)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_customer_attachments);
            getIntentValues();
            cast();
            initValuesToViews();
            getItemData();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void OpenPdf(String val) {
        if (URLUtil.isValidUrl(val)) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(val));
                intent.setPackage("com.google.android.apps.docs");
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, getResources().getString(R.string.invalid_format), Toast.LENGTH_SHORT).show();
            }

        } else {
            Toast.makeText(this, getResources().getString(R.string.invalid_format), Toast.LENGTH_SHORT).show();
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            page = getIntent().getStringExtra("page");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rlTitle = albView.findViewById(R.id.rl_title);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            btnSave = findViewById(R.id.btn_save);
            tvVatCertLabel = findViewById(R.id.tv_vat_cert_label);
            tvTradeLicenceLabel = findViewById(R.id.tv_trade_License_label);
            tvStartDateTradeLicense = findViewById(R.id.tv_startdate_trade_license);
            tvExpDateTradeLicense = findViewById(R.id.tv_exp_date_trade_license);
            tvOtherLabel = findViewById(R.id.tv_other_label);
            tvAttachedDocType = findViewById(R.id.tv_attached_doc_type);
            tvDocType = findViewById(R.id.tv_doc_type);
            tvAttachVatCert = findViewById(R.id.tv_attach_vat_cert);
            tvAttachTradeLicense = findViewById(R.id.tv_attach_trade_License);
            tvUpdateTradeLicense = findViewById(R.id.tv_update_trade_License);
            tvExpDate = findViewById(R.id.tv_exp_date_trade_license);
            tvAttachOthers = findViewById(R.id.tv_attach_other);
            ivAttach1 = findViewById(R.id.iv_attach1);
            ivAttach2 = findViewById(R.id.iv_attach2);
            ivAttach3 = findViewById(R.id.iv_attach3);
            ivAttach4 = findViewById(R.id.iv_attach4);
            ivCalender1 = findViewById(R.id.iv_calender1);
            ivCalender2 = findViewById(R.id.iv_calender2);
            cvVatCertAttachment = findViewById(R.id.cv_vat_cert_attach);
            cvTradeLicenseAttach = findViewById(R.id.cv_trade_License_attach);
            cvTradeLicenseUpdate = findViewById(R.id.cv_trade_License_update);
            cvStartDateNewCus = findViewById(R.id.cv_start_date_new_cus);
            cvExpDateNewCus = findViewById(R.id.cv_exp_date_new_cus);
            cvOtherAttach = findViewById(R.id.cv_other_attach);
            cvDocTypeHere = findViewById(R.id.cv_doc_type_here);
            etDocType = findViewById(R.id.et_doc_type_here);
            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void SetData() {
        try {
            tvExpDateTradeLicense.setText(EndDate);
            tvStartDateTradeLicense.setText(StartDate);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.customer_attachments));
            cvStartDateNewCus.setEnabled(false);
            cvExpDateNewCus.setEnabled(false);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    //FileShare with retrofit
    private void uploadPDFUsingRetrofit(final String pdfname, Uri pdffile, String newCusId, String flag) {
        try {

            String fromDate = "";
            String toDate = "";
            if (flag.equals("V")) {
                fromDate = "";
                toDate = "";
            } else if (flag.equals("O")) {
                fromDate = "";
                toDate = "";
            } else if (flag.equals("T")) {
                DateTimeModel model1 = new DateTimeModel();
                DateTimeModel model2 = new DateTimeModel();
                model1.setValue(tvStartDateTradeLicense.getText().toString());
                model2.setValue(tvExpDateTradeLicense.getText().toString());
                model1.setFromFormat("dd MMM yyyy");
                model2.setFromFormat("dd MMM yyyy");
                model1.setToFormat(DateTimeModel.YYYYMMDD);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                fromDate = DateTimeUtils.parseTwoDateFormats(model1);
                toDate = DateTimeUtils.parseTwoDateFormats(model2);
            }


            Retrofit.Builder builder = new Retrofit.Builder()
                    .baseUrl(URL)
                    .addConverterFactory(GsonConverterFactory.create());
            Retrofit retrofit = builder.build();
            UploadFileCustomer uploadFile = retrofit.create(UploadFileCustomer.class);
            Call<ResponseBody> call = uploadFile.uploadFile(
                    createPartFromString(newCusId),
                    createPartFromString(pdfname),
                    createPartFromString(fromDate),
                    createPartFromString(toDate),
                    createPartFromString(getString(R.string.datakey)),
                    createFilePart("pdf", pdffile, flag)

            );
            call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, retrofit2.Response<ResponseBody> response) {
                    JSONObject jsonObject = null;
                    try {
                        String strBody = response.body().string();
                        jsonObject = new JSONObject(strBody);
                        jsonObject.toString().replace("\\\\", "");
                        JSONArray dataArray = jsonObject.getJSONArray("result");
                        JSONObject dataobj = dataArray.getJSONObject(0);
                        if (Integer.valueOf(dataobj.optString("Res")) > 0) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            if (flag.equals("V")) {
                                if (!tradeLicenseName.equals("")) {
                                    uploadPDFUsingRetrofit("Trade License", uriTradeLicense, newCusId, "T");
                                } else if (!otherFileName.equals("")) {
                                    uploadPDFUsingRetrofit(etDocType.getText().toString(), uriOther, newCusId, "O");
                                } else {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    btnSave.setEnabled(true);
                                    Toast.makeText(CustomerAttachmentsActivity.this, getResources().getString(R.string.New_document_successfully_added), Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            } else if (flag.equals("T")) {
                                if (!otherFileName.equals("")) {
                                    uploadPDFUsingRetrofit(etDocType.getText().toString(), uriOther, newCusId, "O");
                                } else {
                                    btnSave.setEnabled(true);
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    Toast.makeText(CustomerAttachmentsActivity.this, getResources().getString(R.string.New_document_successfully_added), Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            } else if (flag.equals("O")) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                btnSave.setEnabled(true);
                                Toast.makeText(CustomerAttachmentsActivity.this, getResources().getString(R.string.New_document_successfully_added), Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            btnSave.setEnabled(true);
                            showAlertDialog(dataobj.optString("Title"), dataobj.optString("Descr"), getResources().getString(R.string.ok), "", "");

                        }

                    } catch (IOException | JSONException e) {
                        btnSave.setEnabled(true);
                        e.printStackTrace();
                    }

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    btnSave.setEnabled(true);

                    showAlertDialog( getResources().getString(R.string.alert), t.getMessage(), getResources().getString(R.string.ok), "", "");

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    @NonNull
    private RequestBody createPartFromString(String desc) {
        return RequestBody.create(MultipartBody.FORM, desc);
    }

    private MultipartBody.Part createFilePart(String partName, Uri fileUri, String flag) {
        String fileName = "";

        if (flag.equals("V")) {
            fileName = vatCertificateName;
        } else if (flag.equals("O")) {
            fileName = otherFileName;
        } else if (flag.equals("T")) {
            fileName = tradeLicenseName;
        }
        fileName = fileName.replaceAll("[^a-zA-Z0-9\\s.-]", "");

        fileName = fileName.replaceAll(" ", "");
        InputStream iStream = null;
        try {
            iStream = getContentResolver().openInputStream(fileUri);
            final byte[] inputData = getBytes(iStream);
            RequestBody requestFile = RequestBody.create(MediaType.parse(getContentResolver().getType(fileUri)), inputData);
            return MultipartBody.Part.createFormData(partName, fileName, requestFile);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
//        String uriString = fileUri.toString();
//      //  File file = new File(getRealPathFromURI(fileUri));
//        File file = new File(fileUri.getPath());
//        RequestBody requestFile = RequestBody.create(MediaType.parse(getContentResolver().getType(fileUri)), file);
        // RequestBody requestFile = RequestBody.create(MediaType.parse("multipart/form-data"), file);
        //  return MultipartBody.Part.createFormData(partName, fileName, requestFile);
    }

    public byte[] getBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];

        int len = 0;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        return byteBuffer.toByteArray();
    }
    private void showDatePickerDialog() {
        try {
            Calendar gc = Calendar.getInstance();

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    this,
                    gc.get(Calendar.YEAR),
                    gc.get(Calendar.MONTH),
                    gc.get(Calendar.DAY_OF_MONTH)
            );

            if (dateFlag.equals("E") && startDate != null) {
                // Ensure the end date cannot be earlier than the start date
                gc.setTime(startDate);
                datePickerDialog.getDatePicker().setMinDate(gc.getTimeInMillis());
            }

            datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialog) {
                    // Handle cancellation if needed
                }
            });

            datePickerDialog.setCancelable(false);
            datePickerDialog.show();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void listeners() {
        try {

            cvStartDateNewCus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    dateFlag = "S";
                    showDatePickerDialog();
                }
            });

            cvExpDateNewCus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dateFlag = "E";
                    showDatePickerDialog();
                }
            });

            btnSave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Disable the button to prevent multiple clicks
                    if (!progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
                    btnSave.setEnabled(false);
                    if (!vatCertificateName.equals("")) {
                        //  uploadPDF("Vat certificate", uriVatCertificate, res[0][0], "V");
                        uploadPDFUsingRetrofit("Vat certificate", uriVatCertificate, customer_id, "V");
                    } else if (!tradeLicenseName.equals("")) {
                        //   uploadPDF("Trade License", uriVatCertificate, newCustomerID, "T");
                        uploadPDFUsingRetrofit("Trade License", uriTradeLicense, customer_id, "T");
                    } else if (!otherFileName.equals("")) {
                        //   uploadPDF(etDocType.getText().toString(), uriOther, newCustomerID, "O");
                        uploadPDFUsingRetrofit(etDocType.getText().toString(), uriOther, customer_id, "O");
                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        finish();
                    }

                }
            });

            rlBack.setOnClickListener(view -> {
                finish();
            });
            cvTradeLicenseUpdate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    askPermission(1002);
                }
            });
            cvVatCertAttachment.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (Vat_certificate.equals("")) {
                        askPermission(1001);
                    } else {
                        OpenPdf(Vat_certificate);
                    }
                }
            });
            cvTradeLicenseAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                if (Trade_License.equals("")) {
//                    askPermission(1002);
//                } else {
                    OpenPdf(Trade_License);
                    //}
                }
            });
            cvOtherAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (others.equals("")) {
                        askPermission(1003);
                    } else {
                        OpenPdf(others);
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

//        cvTradeLicenseAttach.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String fileName = getFileNameFromUri(uriVatCertificate);
//                Uri fileUri = getUriForFileName(fileName);
//                Intent driveIntent = new Intent(Intent.ACTION_VIEW);
//        driveIntent.setDataAndType(fileUri, "application/pdf"); // Set the appropriate MIME type
//        driveIntent.setPackage("com.google.android.apps.docs"); // Use the Google Drive app
//        startActivity(driveIntent);
//            }
//
//                                                    private String getFileNameFromUri(Uri uri) {
//                                                        String result = null;
//                                                        if (uri.getScheme().equals("content")) {
//                                                            CursorLoader cursorLoader = new CursorLoader(CustomerAttachmentsActivity.this, uri, null, null, null, null);
//                                                            Cursor cursor = cursorLoader.loadInBackground();
//                                                            if (cursor != null) {
//                                                                int nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
//                                                                cursor.moveToFirst();
//                                                                result = cursor.getString(nameIndex);
//                                                                cursor.close();
//                                                            }
//                                                        }
//                                                        return result;
//                                                    }
//
//            private Uri getUriForFileName(String fileName) {
//                File file = new File(getFilesDir(), fileName); // Replace getFilesDir() with your file's actual directory
//                return FileProvider.getUriForFile(CustomerAttachmentsActivity.this, getApplicationContext().getPackageName() + ".provider", file);
//            }
//
//
//
//
//
//
//    });
//        Intent driveIntent = new Intent(Intent.ACTION_VIEW);
//        driveIntent.setDataAndType(listeners, "application/pdf"); // Set the appropriate MIME type
//        driveIntent.setPackage("com.google.android.apps.docs"); // Use the Google Drive app
//        startActivity(driveIntent);


    }

    private void askPermission(int reqCode) {
        Dexter.withContext(this)
                .withPermission(Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new PermissionListener() {
                    @Override
                    public void onPermissionGranted(PermissionGrantedResponse permissionGrantedResponse) {
                        showFileChooser(reqCode);
                    }

                    @Override
                    public void onPermissionDenied(PermissionDeniedResponse permissionDeniedResponse) {
                        showSettingsDialog();
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(PermissionRequest permissionRequest, PermissionToken permissionToken) {
                        permissionToken.continuePermissionRequest();
                    }
                }).withErrorListener(new PermissionRequestErrorListener() {
            @Override
            public void onError(DexterError dexterError) {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
            }
        }).onSameThread().check();

    }
    private void showFileChooser(int reqCode) {
        String[] mimetypes = {"image/*", "application/pdf"};
        Intent intent = new Intent();
        // intent.putExtra(Intent.EXTRA_MIME_TYPES, mimetypes);
        intent.setType("application/pdf");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, getResources().getString(R.string.Select_Pdf)), reqCode);
    }
    private void showSettingsDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.Need_Permissions));
        builder.setMessage(getResources().getString(R.string.This_app_needs_permission_to_use_this_feature_You_can_grant_them_in_app_settings));
        builder.setPositiveButton(getResources().getString(R.string.GOTO_SETTINGS), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
                openSettings();
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        builder.show();

    }
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivity(intent);
    }
    @SuppressLint("Range")
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        try {
            super.onActivityResult(requestCode, resultCode, data);
            if (requestCode == 1001 && resultCode == RESULT_OK && data != null && data.getData() != null) {
                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriVatCertificate = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriVatCertificate, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                vatCertificateName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        vatCertificateName = myFile.getName();
                    }
                    if (vatCertificateName.equals("")) {
                        tvAttachVatCert.setText(uriVatCertificate.getLastPathSegment());
                    } else {
                        tvAttachVatCert.setText(vatCertificateName);
                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Pick_file_size_less_than_2mb), Toast.LENGTH_SHORT).show();
                }


            } else if (requestCode == 1002 && resultCode == RESULT_OK && data != null && data.getData() != null) {

                String uriString = data.getData().toString();
                File myFile = new File(uriString);

                if (getFileSize(data.getData()) <= 2.0) {
                    uriTradeLicense = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriTradeLicense, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                tradeLicenseName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        tradeLicenseName = myFile.getName();
                    }
                    if (tradeLicenseName.equals("")) {
                        tvUpdateTradeLicense.setText(uriTradeLicense.getLastPathSegment());
                        cvStartDateNewCus.setEnabled(true);
                        cvExpDateNewCus.setEnabled(true);


                    } else {
                        tvUpdateTradeLicense.setText(tradeLicenseName);
                        cvStartDateNewCus.setEnabled(true);
                        cvExpDateNewCus.setEnabled(true);

                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Pick_file_size_less_than_2mb), Toast.LENGTH_SHORT).show();
                }

            } else if (requestCode == 1003 && resultCode == RESULT_OK && data != null && data.getData() != null) {

                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriOther = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriOther, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                otherFileName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        otherFileName = myFile.getName();
                    }
                    if (otherFileName.equals("")) {
                        tvAttachOthers.setText(uriOther.getLastPathSegment());
                    } else {
                        tvAttachOthers.setText(otherFileName);
                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Pick_file_size_less_than_2mb), Toast.LENGTH_SHORT).show();
                }
            } else if (requestCode == 1004 && resultCode == RESULT_OK && data != null && data.getData() != null) {

                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriOthers = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriOthers, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                othersFileName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        otherFileName = myFile.getName();
                    }

                } else {
                    Toast.makeText(this, getResources().getString(R.string.Pick_file_size_less_than_2mb), Toast.LENGTH_SHORT).show();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private double getFileSize(Uri uri) {
        if (uri.getScheme().equals("file")) {
            File file = new File(uri.toString());
            double fileSizeInBytes = file.length();
            double fileSizeInKB = fileSizeInBytes / 1024;
            double fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        } else if (uri.getScheme().equals("content")) {
            Cursor returnCursor = this.getContentResolver().query(uri, null, null, null, null);
            assert returnCursor != null;
            int sizeIndex = returnCursor.getColumnIndex(OpenableColumns.SIZE);
            returnCursor.moveToFirst();
            double fileSizeInBytes = Long.parseLong(returnCursor.getString(sizeIndex));
            double fileSizeInKB = fileSizeInBytes / 1024;
            double fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        }else{
            return 0;
        }

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case DocumentsTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
//                tvNodata.setVisibility(View.VISIBLE);
//
//                del_Adapter.notifyDataSetChanged();
                        tvAttachOthers.setText(getResources().getString(R.string.select_file));
                        tvAttachVatCert.setText(getResources().getString(R.string.select_file));

                        cvTradeLicenseAttach.setVisibility(View.GONE);
                        tvUpdateTradeLicense.setText(getResources().getString(R.string.select_file));
                        tvExpDateTradeLicense.setText(getResources().getString(R.string.Select_Date));
                        tvStartDateTradeLicense.setText(getResources().getString(R.string.Select_Date));
                    } else {

//                tvNodata.setVisibility(View.GONE);
//                del_list.clear();
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.DocumentsJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                AttachmentDataModel model = new AttachmentDataModel();
                                if (res[i][0].equals("Vat certificate")) {
                                    Vat_certificate = res[i][1];
                                } else if (res[i][0].equals("Trade License")) {
                                    Trade_License = res[i][1];
                                    StartDate = res[i][2];
                                    EndDate = res[i][3];
                                } else {
                                    DocTypeHere = res[i][0];
                                    others = res[i][1];
                                }
                                model.setDocName(res[i][0]);
                                model.setDocUrl(res[i][1]);
                                model.setFromDate(res[i][2]);
                                model.setEndDate(res[i][3]);

                                del_list.add(model);
                            }

                            if (others.equals("")) {
                                tvAttachOthers.setText(getResources().getString(R.string.select_file));
                                cvDocTypeHere.setVisibility(View.VISIBLE);
                                tvDocType.setVisibility(View.GONE);


                            } else {
                                tvDocType.setText(DocTypeHere);
                                cvDocTypeHere.setVisibility(View.GONE);

                            }
                            if (Vat_certificate.equals("")) {
                                tvAttachVatCert.setText(getResources().getString(R.string.select_file));
                            }

                            if (Trade_License.equals("")) {
                                cvTradeLicenseAttach.setVisibility(View.GONE);
                                tvUpdateTradeLicense.setText(getResources().getString(R.string.select_file));
                                tvExpDateTradeLicense.setText(getResources().getString(R.string.Select_Date));
                                tvStartDateTradeLicense.setText(getResources().getString(R.string.Select_Date));
                            } else {
                                SetData();
                            }
                            //del_Adapter.notifyDataSetChanged();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.DocumentsPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case DocumentsTag:
                showAlertDialog( getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", "");
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.DocumentsPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                break;
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    private void getItemData() {


        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + DocumentsPHP)
                    .setTag(DocumentsTag)
                    .setListener(this)
                    .setKeys(Constants.DocumentsKeys)
                    .setValues(new String[]{customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


    }

    @Override
  public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        Calendar selectedDate = Calendar.getInstance();
        selectedDate.set(year, month, dayOfMonth);

        if (dateFlag.equals("S")) {
            startDate = selectedDate.getTime();
            // Update Start Date UI
            tvStartDateTradeLicense.setText(new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(startDate));
        } else if (dateFlag.equals("E")) {
            endDate = selectedDate.getTime();
            // Update End Date UI
            tvExpDateTradeLicense.setText(new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(endDate));
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}