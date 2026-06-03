package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static android.app.Activity.RESULT_OK;

public class AddImageFragment extends DialogFragmentChild implements  CustomAlertDialog.OnAlertButtonClickListeners{

    LanguageManager languageManager;
    Context mContext;
    View view;

    CardView cvAlert,cvSpinner,cvSpinner2,cvImage;
    RelativeLayout rlParent,rlHeaderPopup,rlReason,rlImgCapture,rlButton;
    TextView tvHeader,tvContent,tvReason,tvSelectReason,tvAttachImg,tvReasonName,tvReason1;
    ImageView ivAttachImage,ivCancel;
    Button btDone;
    private ArrayList<ItemListDataModel> itemList1 = new ArrayList<>();
    private MultipleInvoiceAdapter multipleInvoiceAdapter;
    RequestListener listener;

    private ArrayList<SpinnerDataModel> spReasonList;
    SpinnerAdapter spReasonAdapter;
    String prd_Code,Prd_Name,Prd_Spec,Huom,Luom,HQty,LQty,invoice_Id,invNo,flag,CasePrice,PiecePrice,type;
    String pos,itemId,reasonId="0",reasonCode;
    Spinner spReason;
    String Amount;


    Bitmap chequeImageBitmap;
    private Boolean isImageSet=false;
    byte[] byteArray;
    byte[] itemImg;




    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public AddImageFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CreditNoteAddImageFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static AddImageFragment newInstance(String param1, String param2) {
        AddImageFragment fragment = new AddImageFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (RequestListener) context;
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
    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_credit_note_add_image, container, false);
        try {
            ReasonTableAdapter.init(mContext);
            getIntentData();
            cast(view);
            initData();
            action();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

        return view;

    }

    private void action() {
        try {
            ivAttachImage.setOnClickListener(v -> {
                if (flag.equals("addNew")) {
                    AskPermission();
                }
            });
            ivCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }
            });
            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (flag.equals("addNew")) {

                        if (isImageSet) {
                            Bitmap imageBitmap = chequeImageBitmap;
                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                            byteArray = stream.toByteArray();
                        } else {
                            byteArray = null;
                        }
                        if (byteArray == null) {
                            if (itemImg != null) {
                                byteArray = itemImg;
                            }
                        }
                        listener.confirm1(byteArray, spReasonList.get(spReason.getSelectedItemPosition()).getId(), itemId, invoice_Id, invNo, prd_Code, Prd_Name, Prd_Spec, type, Huom, Luom, HQty, LQty, CasePrice, PiecePrice, Amount);
                        dismiss();
                    } else if (flag.equals("showConfirm")) {
                        dismiss();

                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initData() {
        try {
            tvHeader.setText(prd_Code);
            tvContent.setText(Prd_Name);

            if (flag.equals("showConfirm")) {
                tvAttachImg.setText(getResources().getString(R.string.Attached_Image));
                rlButton.setVisibility(View.GONE);
                if (reasonId.equals("0")) {
                    rlReason.setVisibility(View.GONE);
                } else {
                    cvSpinner.setVisibility(View.GONE);
                    cvSpinner2.setVisibility(View.VISIBLE);
                    tvReason1.setText(ReasonTableAdapter.getSingleReasonName(reasonId));
                }
                if (itemImg == null) {
                    rlImgCapture.setVisibility(View.GONE);

                }

            } else if (flag.equals("addNew")) {
                setSpinnerReason();

            }

            if (itemImg != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(itemImg, 0, itemImg.length);
                ivAttachImage.setImageBitmap(bitmap);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getIntentData() {

        flag = getArguments().getString("flag");
        if(flag.equals("addNew")) {
            invoice_Id = getArguments().getString("inv_id");
            invNo = getArguments().getString("inv_number");
            itemId = getArguments().getString("product_id");
            prd_Code = getArguments().getString("product_code");
            Prd_Name = getArguments().getString("product_name");
            Prd_Spec = getArguments().getString("product_spec");
            type = getArguments().getString("r_type");
            Huom = getArguments().getString("h_uom");
            Luom = getArguments().getString("l_uom");
            HQty = getArguments().getString("h_qty");
            LQty = getArguments().getString("l_qty");
            CasePrice = getArguments().getString("caseprice");
            PiecePrice = getArguments().getString("pieceprice");
            Amount = getArguments().getString("Amount");
        }
        else if(flag.equals("showConfirm")) {
            invoice_Id = getArguments().getString("invoiceId");
            invNo = getArguments().getString("invoiceNo");
            itemId = getArguments().getString("product_id");
            prd_Code = getArguments().getString("product_code");
            Prd_Name = getArguments().getString("product_name");
            type = getArguments().getString("r_type");
            Huom = getArguments().getString("h_uom");
            Luom = getArguments().getString("l_uom");
            HQty = getArguments().getString("h_qty");
            LQty = getArguments().getString("l_qty");
            CasePrice = getArguments().getString("caseprice");
            PiecePrice = getArguments().getString("pieceprice");
            Amount = getArguments().getString("amount");
            reasonId = getArguments().getString("reasonCode");
            itemImg = getArguments().getByteArray("itemImg");
            reasonCode = getArguments().getString("reasonCode");
            pos = getArguments().getString("pos");
        }
    }

    private void cast(View view) {
        try {
            cvAlert = view.findViewById(R.id.cv_alert);
            cvSpinner = view.findViewById(R.id.cv_spinner);
            cvSpinner2 = view.findViewById(R.id.cv_spinner2);
            cvImage = view.findViewById(R.id.cv_image);
            rlParent = view.findViewById(R.id.rl_parent);
            rlHeaderPopup = view.findViewById(R.id.rl_header_popup);
            rlReason = view.findViewById(R.id.rl_reason);
            rlImgCapture = view.findViewById(R.id.rl_img_capture);
            rlButton = view.findViewById(R.id.rl_Button);
            tvHeader = view.findViewById(R.id.tv_header);
            tvContent = view.findViewById(R.id.tv_content);
            tvReason = view.findViewById(R.id.tv_select_reason);
            tvReason1 = view.findViewById(R.id.tv_reason1);
            tvAttachImg = view.findViewById(R.id.tv_image);
            btDone = view.findViewById(R.id.bt_done);
            ivAttachImage = view.findViewById(R.id.iv_add_receipt_ar_collection);
            ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
            tvReasonName = view.findViewById(R.id.tv_reason);
            spReason = view.findViewById(R.id.sp_reason);
            spReasonList = new ArrayList<>();
            languageManager = new LanguageManager(mContext);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }
    private void setSpinnerReason() {
        try {
            int spPos = 0;
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("CNR");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reason));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if (languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getReason());
                else
                    data.setName(location.get(i).getArabicReason());

//            if(reasonId.equals(location.get(i).getId())){
//                spPos = i + 1;
//            }
                spReasonList.add(data);
            }
            spReasonAdapter = new SpinnerAdapter(getContext(), spReasonList);
            spReason.setAdapter(spReasonAdapter);
            spReason.setSelection(spPos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }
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
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
            builder.setTitle(getResources().getString(R.string.Choose));
            String[] options = {getResources().getString(R.string.Camera), getResources().getString(R.string.Gallery)};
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void takeCameraImage() {
        try {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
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
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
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
                            switch (orientation) {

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
                            ivAttachImage.setImageBitmap(rotatedBitmap);
                            ivAttachImage.setVisibility(View.VISIBLE);
//                        ivDelete.setVisibility(View.VISIBLE);
//                        cvReceipt.setVisibility(View.GONE);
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
                                ivAttachImage.setImageBitmap(bitmap);
                                ivAttachImage.setVisibility(View.VISIBLE);
//                            cvReceipt.setVisibility(View.GONE);
//                            ivDelete.setVisibility(View.VISIBLE);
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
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
    private void setResultCancelled() {
        Intent intent = new Intent();
        getActivity().setResult(Activity.RESULT_CANCELED, intent);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}
