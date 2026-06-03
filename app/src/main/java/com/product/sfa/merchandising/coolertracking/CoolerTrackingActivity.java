package com.product.sfa.merchandising.coolertracking;

import android.Manifest;
import android.app.Activity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;

import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.fieldservice.assettracking.AssetRemoveActivity;

import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageCoolerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerSurveyDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageCoolerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolerSurveyDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static com.product.sfa.utils.MyApplication.URL;

public class CoolerTrackingActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, CaptureImageListener {

    public static final String TAG = "coolertrackingActivity";
    private ImageView ivBack;
    private TextView tvActivityTitle, tvScanCode, tvCoolerName, tvClmCapacity;
    String cooler_id, customer_id, transaction_id, fromPage, alreadyDone,clt_id,serialName;
    long isSaveToDB = -1;
    TextView tvSubmit;
    public ProgressBar progressBar;
    ImageView iv_planogram, iv_current_img, iv_img_capture;
    EditText etCoolerInfoRemark, etSpaceUtl, etSpaceAvlRemark;
    String isImageTaken = "N";
    Bitmap imageBitmap, planogramBitmap;
    ImageView iv_delete,iv_menu;
    private Target mTarget;
    LanguageManager languageManager;
    RelativeLayout rlBack, rl_menu_layout;
    private Boolean isImageSet;
    String currentPhotoPath = "",asc_ID,assetMasterId;
    ImageView ivMenu;
    float dbCount;
    private LogFile logFile;

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            View v = getCurrentFocus();
            if (v instanceof EditText) {
                Rect outRect = new Rect();
                v.getGlobalVisibleRect(outRect);
                if (!outRect.contains((int)event.getRawX(), (int)event.getRawY())) {
                    v.clearFocus();
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                }
            }
        }
        return super.dispatchTouchEvent( event );
    }

    //asset update
    RecyclerView rvAssetUpdate;
    private AssetUpdateAdapter assetUpdateAdapter;
    ArrayList<CustomerCoolerSurveyDataModel> customerCoolerSurveyList;
    RecyclerView.LayoutManager layoutManager;
    int parentPostion, childPostion;
    String  transaction_id_backup, customer_code, customer_name,transaction_count,customer_arabic ;



    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        cooler_id = savedInstanceState.getString("cooler_id");
        currentPhotoPath = savedInstanceState.getString("currentPhotoPath");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
        alreadyDone = savedInstanceState.getString("alreadyDone");
        clt_id = savedInstanceState.getString("clt_id");
        customer_code = getIntent().getStringExtra("customer_code");
        customer_name = getIntent().getStringExtra("customer_name");
        transaction_count = getIntent().getStringExtra("transaction_count");
        customer_arabic = getIntent().getStringExtra("customer_arabic");
        assetMasterId = getIntent().getStringExtra("asset_master_id");
       // asc_ID = savedInstanceState.getString("asc_ID");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("cooler_id", cooler_id);
        outState.putString("currentPhotoPath", currentPhotoPath);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
        outState.putString("alreadyDone", alreadyDone);
        outState.putString("clt_id", clt_id);
        outState.putString("customer_code", customer_code);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_count", transaction_count);
        outState.putString("customer_arabic", customer_arabic);
        outState.putString("asset_master_id", assetMasterId);
      //  outState.putString("asc_ID", asc_ID);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            cooler_id = getIntent().getStringExtra("cooler_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            alreadyDone = getIntent().getStringExtra("alreadyDone");
            clt_id = getIntent().getStringExtra("clt_id");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_name = getIntent().getStringExtra("customer_name");
            transaction_count = getIntent().getStringExtra("transaction_count");
            customer_arabic = getIntent().getStringExtra("customer_arabic");
            assetMasterId = getIntent().getStringExtra("asset_master_id");
          //  asc_ID = getIntent().getStringExtra("asc_ID");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerCoolersTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            CustomerCoolerSurveyTableAdapter.init(this);
            CustomerCoolerSurveyDetailsTableAdapter.init(this);
            CaptureImageCoolerSurveyTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_cooler_tracking);
            getIntentValues();
            cast();
            iv_planogram.setEnabled(false);
            action();
            initViews();
            if (fromPage.equals("ahHome")) {
                getAssetsUpdateDataForAhHome();
            } else {
                getAssetsUpdateData();
            }


            new DismissKeyboard(this, findViewById(R.id.rel_cooler_tracking_parent));

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void getAssetsUpdateData() {
        try {
            customerCoolerSurveyList.clear();
            customerCoolerSurveyList.addAll(CustomerCoolerSurveyTableAdapter.getSurveyQuestions(customer_id, clt_id));
            for (int i = 0; i < customerCoolerSurveyList.size(); i++) {

                switch (customerCoolerSurveyList.get(i).getQType()) {
                    case "TB":
                    case "NTB":
                    case "D":
                    case "MTB": {
                        if (alreadyDone.equals("Y")) {
                            if (CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0) {
                                customerCoolerSurveyList.get(i).setStrText(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getAnswervalue());
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "CB": {
                        ArrayList<CustomerCoolerSurveyDataModel> list = new ArrayList<>();
                        list.addAll(CustomerCoolerSurveyTableAdapter.getSurveyAnswer(customerCoolerSurveyList.get(i).getQID(), customer_id, clt_id));
                        ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
                        List<String> elementList = new ArrayList<>();
                        if (alreadyDone.equals("Y")) {
                            if (CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0) {
                                String csv = CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id,
                                        customerCoolerSurveyList.get(i).getQID(), cooler_id).get(0).getAnswer_ID();
                                elementList = Arrays.asList(csv.split(","));
                            }
                        }
                        for (int j = 0; j < list.size(); j++) {
                            CheckBoxArrayList model = new CheckBoxArrayList();
                            model.setId(list.get(j).getaID());
                            if (languageManager.getLang().equals("en")) {
                                model.setName(list.get(j).getAnswer());
                            } else {
                                model.setName(list.get(j).getAnswerArabic());
                            }
                            if (alreadyDone.equals("Y")) {
                                if (elementList.contains(list.get(j).getaID())) {
                                    model.setSelect(true);
                                } else {
                                    model.setSelect(false);
                                }
                            } else {
                                model.setSelect(false);
                            }
                            if (fromPage.equals("ah")) {
                                if (elementList.contains(list.get(j).getaID())) {
                                    checkBoxArrayLists.add(model);
                                }

                            } else {
                                checkBoxArrayLists.add(model);
                            }
                        }

                        customerCoolerSurveyList.get(i).setCheckBoxArrayLists(checkBoxArrayLists);

                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id).get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "RB": {
                        ArrayList<CustomerCoolerSurveyDataModel> list = new ArrayList<>();
                        list.addAll(CustomerCoolerSurveyTableAdapter.getSurveyAnswer(customerCoolerSurveyList.get(i).getQID(), customer_id, clt_id));
                        ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
                        for (int j = 0; j < list.size(); j++) {
                            RadioButtonArrayList model = new RadioButtonArrayList();
                            model.setId(list.get(j).getaID());
                            if (languageManager.getLang().equals("en")) {
                                model.setName(list.get(j).getAnswer());
                            } else {
                                model.setName(list.get(j).getAnswerArabic());
                            }
                            if (alreadyDone.equals("Y")) {
                                if (list.get(j).getaID().equals(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getAnswer_ID())) {
                                    model.setSelect(true);
                                } else {
                                    model.setSelect(false);
                                }
                            } else {
                                model.setSelect(false);
                            }

                            if (fromPage.equals("ah")) {
                                if (list.get(j).getaID().equals(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getAnswer_ID())) {
                                    radioButtonArrayLists.add(model);
                                }

                            } else {
                                radioButtonArrayLists.add(model);
                            }
                        }
                        customerCoolerSurveyList.get(i).setRadioButtonArrayLists(radioButtonArrayLists);

                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "I": {
                        ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
                        if (!fromPage.equals("ah")) {
                            Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                    R.drawable.addimage);
                            CaptureImageArrayList cmodel = new CaptureImageArrayList();
                            cmodel.setImage(icon);
                            captureImageArrayLists.add(cmodel);
                        }

                        if (alreadyDone.equals("Y")) {
                            for (int j = 0; j < CaptureImageCoolerSurveyTableAdapter.getImgData(transaction_id,
                                    customerCoolerSurveyList.get(i).getQID(), cooler_id).size(); j++) {
                                Bitmap bm = BitmapFactory.decodeByteArray(CaptureImageCoolerSurveyTableAdapter.getImgData(transaction_id,
                                        customerCoolerSurveyList.get(i).getQID(), cooler_id).get(j).getImage(), 0, CaptureImageCoolerSurveyTableAdapter.getImgData(transaction_id,
                                        customerCoolerSurveyList.get(i).getQID(), cooler_id).get(j).getImage().length);

                                CaptureImageArrayList cmodeldata = new CaptureImageArrayList();
                                cmodeldata.setImage(bm);
                                captureImageArrayLists.add(cmodeldata);

                            }
                        }
                        customerCoolerSurveyList.get(i).setCaptureImageArrayLists(captureImageArrayLists);

                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "DD": {
                        ArrayList<CustomerCoolerSurveyDataModel> list = new ArrayList<>();
                        list.addAll(CustomerCoolerSurveyTableAdapter.getSurveyAnswer(customerCoolerSurveyList.get(i).getQID(), customer_id, clt_id));

                        ArrayList<SpinnerArrayList> spinnerArrayLists = new ArrayList<>();
                        for (int j = -1; j < list.size(); j++) {
                            SpinnerArrayList model = new SpinnerArrayList();
                            if (j == -1) {
                                model.setId("0");
                                model.setName(getResources().getString(R.string.Select));
                                if (alreadyDone.equals("Y")) {
                                    if (CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                            .get(0).getAnswer_ID().length() == 0) {
                                        model.setSelected(true);
                                    } else {
                                        model.setSelected(false);
                                    }
                                } else {
                                    model.setSelected(true);
                                }
                            } else {
                                model.setId(list.get(j).getaID());
                                if (languageManager.getLang().equals("en")) {
                                    model.setName(list.get(j).getAnswer());
                                } else {
                                    model.setName(list.get(j).getAnswerArabic());
                                }
                                if (alreadyDone.equals("Y")) {

                                    if (list.get(j).getaID().equals(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                            .get(0).getAnswer_ID())) {
                                        model.setSelected(true);
                                    } else {
                                        model.setSelected(false);
                                    }
                                } else {
                                    model.setSelected(false);
                                }

                            }
                            spinnerArrayLists.add(model);
                        }
                        customerCoolerSurveyList.get(i).setSpinnerArrayLists(spinnerArrayLists);
                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    default:
                        break;

                }
            }

            assetUpdateAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void getAssetsUpdateDataForAhHome() {
        try {
            customerCoolerSurveyList.clear();
            customerCoolerSurveyList.addAll(CustomerCoolerSurveyTableAdapter.getSurveyQuestions(customer_id, clt_id));
            for (int i = 0; i < customerCoolerSurveyList.size(); i++) {

                switch (customerCoolerSurveyList.get(i).getQType()) {
                    case "TB":
                    case "NTB":
                    case "D":
                    case "MTB": {
                        if (alreadyDone.equals("Y")) {
                            if (CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0) {
                                customerCoolerSurveyList.get(i).setStrText(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getAnswervalue());
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "CB": {
                        ArrayList<CustomerCoolerSurveyDataModel> list = new ArrayList<>();
                        list.addAll(CustomerCoolerSurveyTableAdapter.getSurveyAnswer(customerCoolerSurveyList.get(i).getQID(), customer_id, clt_id));
                        ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
                        List<String> elementList = new ArrayList<>();
                        if (alreadyDone.equals("Y")) {
                            if (CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0) {
                                String csv = CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(
                                        customerCoolerSurveyList.get(i).getQID(), cooler_id).get(0).getAnswer_ID();
                                elementList = Arrays.asList(csv.split(","));
                            }
                        }
                        for (int j = 0; j < list.size(); j++) {
                            CheckBoxArrayList model = new CheckBoxArrayList();
                            model.setId(list.get(j).getaID());
                            if (languageManager.getLang().equals("en")) {
                                model.setName(list.get(j).getAnswer());
                            } else {
                                model.setName(list.get(j).getAnswerArabic());
                            }
                            if (alreadyDone.equals("Y")) {
                                if (elementList.contains(list.get(j).getaID())) {
                                    model.setSelect(true);
                                } else {
                                    model.setSelect(false);
                                }
                            } else {
                                model.setSelect(false);
                            }
                            if (fromPage.equals("ah") || fromPage.equals("ahHome") || dbCount > 0) {
                                if (elementList.contains(list.get(j).getaID())) {
                                    checkBoxArrayLists.add(model);
                                }

                            } else {
                                checkBoxArrayLists.add(model);
                            }
                        }

                        customerCoolerSurveyList.get(i).setCheckBoxArrayLists(checkBoxArrayLists);

                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "RB": {
                        ArrayList<CustomerCoolerSurveyDataModel> list = new ArrayList<>();
                        list.addAll(CustomerCoolerSurveyTableAdapter.getSurveyAnswer(customerCoolerSurveyList.get(i).getQID(), customer_id, clt_id));
                        ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
                        for (int j = 0; j < list.size(); j++) {
                            RadioButtonArrayList model = new RadioButtonArrayList();
                            model.setId(list.get(j).getaID());
                            if (languageManager.getLang().equals("en")) {
                                model.setName(list.get(j).getAnswer());
                            } else {
                                model.setName(list.get(j).getAnswerArabic());
                            }
                            if ("Y".equals(alreadyDone)) {
                                if (list.get(j).getaID().equals(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).get(0).getAnswer_ID())) {
                                    model.setSelect(true);
                                } else {
                                    model.setSelect(false);
                                }
                            } else {
                                model.setSelect(false);
                            }

                            if (fromPage.equals("ah") || fromPage.equals("ahHome") || dbCount > 0) {
                                if (list.get(j).getaID().equals(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getAnswer_ID())) {
                                    radioButtonArrayLists.add(model);
                                }

                            } else {
                                radioButtonArrayLists.add(model);
                            }
                        }
                        customerCoolerSurveyList.get(i).setRadioButtonArrayLists(radioButtonArrayLists);

                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "I": {
                        ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
                        if (fromPage.equals("customerOperation")) {
                            Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                    R.drawable.addimage);
                            CaptureImageArrayList cmodel = new CaptureImageArrayList();
                            cmodel.setImage(icon);
                            captureImageArrayLists.add(cmodel);
                        }

                        if (alreadyDone.equals("Y")) {
                            for (int j = 0; j < CaptureImageCoolerSurveyTableAdapter.getImgDataForAhHome(
                                    customerCoolerSurveyList.get(i).getQID(), cooler_id).size(); j++) {
                                Bitmap bm = BitmapFactory.decodeByteArray(CaptureImageCoolerSurveyTableAdapter.getImgDataForAhHome(
                                        customerCoolerSurveyList.get(i).getQID(), cooler_id).get(j).getImage(), 0, CaptureImageCoolerSurveyTableAdapter.getImgDataForAhHome(
                                        customerCoolerSurveyList.get(i).getQID(), cooler_id).get(j).getImage().length);

                                CaptureImageArrayList cmodeldata = new CaptureImageArrayList();
                                cmodeldata.setImage(bm);
                                captureImageArrayLists.add(cmodeldata);

                            }
                        }
                        customerCoolerSurveyList.get(i).setCaptureImageArrayLists(captureImageArrayLists);

                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "DD": {
                        ArrayList<CustomerCoolerSurveyDataModel> list = new ArrayList<>();
                        list.addAll(CustomerCoolerSurveyTableAdapter.getSurveyAnswer(customerCoolerSurveyList.get(i).getQID(), customer_id, clt_id));

                        ArrayList<SpinnerArrayList> spinnerArrayLists = new ArrayList<>();
                        for (int j = -1; j < list.size(); j++) {
                            SpinnerArrayList model = new SpinnerArrayList();
                            if (j == -1) {
                                model.setId("0");
                                model.setName(getResources().getString(R.string.Select));
                                if (alreadyDone.equals("Y")) {
                                    if (CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                            .get(0).getAnswer_ID().length() == 0) {
                                        model.setSelected(true);
                                    } else {
                                        model.setSelected(false);
                                    }
                                } else {
                                    model.setSelected(true);
                                }
                            } else {
                                model.setId(list.get(j).getaID());
                                if (languageManager.getLang().equals("en")) {
                                    model.setName(list.get(j).getAnswer());
                                } else {
                                    model.setName(list.get(j).getAnswerArabic());
                                }
                                if (alreadyDone.equals("Y")) {

                                    if (list.get(j).getaID().equals(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                            .get(0).getAnswer_ID())) {
                                        model.setSelected(true);
                                    } else {
                                        model.setSelected(false);
                                    }
                                } else {
                                    model.setSelected(false);
                                }

                            }
                            spinnerArrayLists.add(model);
                        }
                        customerCoolerSurveyList.get(i).setSpinnerArrayLists(spinnerArrayLists);
                        if (alreadyDone.equals("Y")) {
                            if ((CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id).size() > 0)) {
                                customerCoolerSurveyList.get(i).setStrComment(CustomerCoolerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerCoolerSurveyList.get(i).getQID(), cooler_id)
                                        .get(0).getRemark());
                            }
                        }
                    }
                    break;
                    default:
                        break;

                }
            }

            assetUpdateAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }






    @Override
    public void onBackPressed() {
        try {
            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                finish();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CoolerTrackingActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.do_u_want_to_exit))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .isCancelable(true)
                        .setListener(CoolerTrackingActivity.this)
                        .setTag("back")
                        .show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void cast() {
        try {

            View ablView = findViewById(R.id.abl_customer_selection);
            ivBack = ablView.findViewById(R.id.iv_back);
            rlBack = ablView.findViewById(R.id.rl_back);
            tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
            iv_planogram = (ImageView) findViewById(R.id.iv_image_planogram);
            iv_current_img = findViewById(R.id.iv_image_current);
            tvScanCode = findViewById(R.id.tv_cooler_asset_code);
            tvCoolerName = findViewById(R.id.tv_cooler_name_value);
            iv_img_capture = findViewById(R.id.iv_img_capture);
            tvClmCapacity = findViewById(R.id.tv_capacity_value);
            etCoolerInfoRemark = findViewById(R.id.et_remarks1);
            etSpaceUtl = findViewById(R.id.et_space_value);
            etSpaceAvlRemark = findViewById(R.id.et_remarks2);
            tvSubmit = findViewById(R.id.tv_Submit);
            iv_delete = findViewById(R.id.iv_delete_coolertracking);
            rl_menu_layout = findViewById(R.id.rl_menu_layout);
            rvAssetUpdate = findViewById(R.id.rv_asset_update);
            iv_menu = findViewById(R.id.iv_menu);
            progressBar = new ProgressBar(this);
            customerCoolerSurveyList = new ArrayList<>();
            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initViews() {
        try {

            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                tvActivityTitle.setText(getResources().getString(R.string.AH_Asset_Tracking));
                iv_delete.setVisibility(View.GONE);
                tvSubmit.setVisibility(View.GONE);
                rl_menu_layout.setVisibility(View.GONE);
            } else {
                tvActivityTitle.setText(getResources().getString(R.string.asset_tracking));
            }
            iv_menu.setVisibility(View.VISIBLE);


            fetchInitialDataFromDBToViews();
            if (alreadyDone.equals("Y")) {
                iv_current_img.setVisibility(View.VISIBLE);
                iv_img_capture.setVisibility(View.GONE);
                if (fromPage.equals("customerOperation")) {
                    iv_delete.setVisibility(View.VISIBLE);
                }

                tvSubmit.setText(getResources().getString(R.string.update));
                isImageTaken = "Y";
            } else {
                iv_current_img.setVisibility(View.GONE);
                iv_img_capture.setVisibility(View.VISIBLE);
                iv_delete.setVisibility(View.GONE);
                tvSubmit.setText(getResources().getString(R.string.submit));
            }

            initRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void action() {
        try {
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        finish();
                    } else {

                        new CustomAlertDialog.Builder()
                                .with(CoolerTrackingActivity.this)
                                .setTitle(getResources().getString(R.string.alert))
                                .setDescription(getResources().getString(R.string.do_u_want_to_exit))
                                .setPositiveButtonText(getResources().getString(R.string.yes))
                                .setNegativeButtonText(getResources().getString(R.string.no))
                                .isCancelable(true)
                                .setListener(CoolerTrackingActivity.this)
                                .setTag("back")
                                .show();

                    }
                }
            });

            rl_menu_layout.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);

                menuObject.inflate(R.menu.assetremove);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.asset:
                                if (CustomerCoolersTableAdapter.getRemoveStatus(cooler_id).equals("")) {
                                    Intent intent = new Intent(CoolerTrackingActivity.this, AssetRemoveActivity.class);
                                    intent.putExtra("customerId", customer_id);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("id", clt_id);
                                    intent.putExtra("cooler_id", cooler_id);
                                    intent.putExtra("customer_code", customer_code);
                                    intent.putExtra("customer_name", customer_name);
                                    intent.putExtra("transaction_count", transaction_count);
                                    intent.putExtra("customer_arabic", customer_arabic);
                                    intent.putExtra("serialName", serialName);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    showAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.asset_removel_already_requested),
                                            getResources().getString(R.string.ok), "", "");
                                }
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            });

//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (fromPage.equals("ah")) {
//                    finish();
//                } else {
//
//                        new CustomAlertDialog.Builder()
//                                .with(CoolerTrackingActivity.this)
//                                .setTitle(getResources().getString(R.string.alert))
//                                .setDescription(getResources().getString(R.string.do_u_want_to_exit))
//                                .setPositiveButtonText(getResources().getString(R.string.yes))
//                                .setNegativeButtonText(getResources().getString(R.string.no))
//                                .isCancelable(true)
//                                .setListener(CoolerTrackingActivity.this)
//                                .setTag("back")
//                                .show();
//
//                }
//            }
//        });
            iv_img_capture.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AskPermission();
                }
            });


            tvSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (isImageTaken.equals("N")) {
                        new CustomAlertDialog.Builder()
                                .with(CoolerTrackingActivity.this)
                                .setTitle(getResources().getString(R.string.alert))
                                .setDescription(getResources().getString(R.string.Capture_current_cooler))
                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                .isCancelable(true)
                                .setListener(CoolerTrackingActivity.this)
                                .setTag("mand")
                                .show();

                    } else if (validating()) {
                        new CustomAlertDialog.Builder()
                                .with(CoolerTrackingActivity.this)
                                .setTitle("")
                                .setDescription(getString(R.string.Do_you_want_to_save))
                                .setPositiveButtonText(getString(R.string.yes))
                                .setNegativeButtonText(getString(R.string.no))
                                .isCancelable(true)
                                .setListener(CoolerTrackingActivity.this)
                                .setTag("save")
                                .show();
                    }


                }
            });
            iv_delete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    iv_current_img.setVisibility(View.GONE);
                    iv_img_capture.setVisibility(View.VISIBLE);
                    iv_delete.setVisibility(View.GONE);
                    isImageTaken = "N";
                }
            });

            iv_current_img.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                    Bundle bundle = new Bundle();
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray = stream.toByteArray();
                    bundle.putByteArray("image", byteArray);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                }
            });
            iv_planogram.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

//                if(isImageSet) {
                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                    Bundle bundle = new Bundle();
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    planogramBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray = stream.toByteArray();
                    bundle.putByteArray("image", byteArray);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
//                }
                }
            });
            mTarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    planogramBitmap = bitmap;
                    iv_planogram.setImageBitmap(bitmap);
                    iv_planogram.setEnabled(true);

                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {

                }
            };
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void initRecyclerView() {
        try {
            layoutManager = new LinearLayoutManager(this, RecyclerView.VERTICAL, false);
            rvAssetUpdate.setLayoutManager(layoutManager);
            assetUpdateAdapter = new AssetUpdateAdapter(customerCoolerSurveyList, this, fromPage);
            rvAssetUpdate.setAdapter(assetUpdateAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void fetchInitialDataFromDBToViews() {
        try {
            ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getCustomerCoolersByCoolerID(cooler_id);
            tvScanCode.setText(list.get(0).getClmCode());
            serialName = (list.get(0).getClmCode());
            if (languageManager.getLang().equals("en")) {
                tvCoolerName.setText(list.get(0).getClmName());
                tvClmCapacity.setText(list.get(0).getCltName());

            } else {
                tvCoolerName.setText(list.get(0).getClmNameArabic());
                tvClmCapacity.setText(list.get(0).getCltNameAr());

            }
            Picasso.get().load(list.get(0).getCltPlanogram()).into(mTarget);

            if (alreadyDone.equals("Y")) {
                if (fromPage.equals("ahHome")) {
                    fetchUpdatedDetailsForAhHome(cooler_id);
                } else {
                    fetchUpdatedDetails(transaction_id, cooler_id);
                }
                iv_delete.setVisibility(View.GONE);


            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void fetchUpdatedDetails(String transactionID, String coolerID) {
        try {

            ArrayList<CustomCoolerUpdateDataModel> list = CustomerCoolerUpdateTableAdapter.getUpdatedList(transactionID, coolerID);
            if (list.size() != 0) {
                ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(0).getImage());
                imageBitmap = BitmapFactory.decodeStream(imageStream);
                iv_current_img.setImageBitmap(imageBitmap);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void fetchUpdatedDetailsForAhHome( String coolerID) {
        try {
            ArrayList<CustomCoolerUpdateDataModel> list = CustomerCoolerUpdateTableAdapter.getUpdatedListForAhHome(coolerID);
            if (list.size() != 0) {
                ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(0).getImage());
                imageBitmap = BitmapFactory.decodeStream(imageStream);
                iv_current_img.setImageBitmap(imageBitmap);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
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

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }

    private void setResultCancelled() {
        Intent intent = new Intent();
        setResult(Activity.RESULT_CANCELED, intent);
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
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
                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }
    private void dispatchTakePictureIntent2() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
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

                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 103);
            }
        }
    }


    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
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
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            switch (requestCode) {
                case 101: {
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
//                        myBitmap = rotateImage(myBitmap, 90);
                            iv_current_img.setVisibility(View.VISIBLE);
                            iv_img_capture.setVisibility(View.GONE);
//                        iv_current_img.setImageBitmap(myBitmap);
                            iv_current_img.setImageBitmap(rotatedBitmap);
                            iv_delete.setVisibility(View.VISIBLE);
//                        imageBitmap = myBitmap;
                            imageBitmap = rotatedBitmap;
                            isImageTaken = "Y";
                        }
//                    Bundle extras = data.getExtras();
//                    if (extras != null) {
//                        imageBitmap = (Bitmap) extras.get("data");
//
//                        if (imageBitmap != null) {
//                            isImageTaken = "Y";
//                            iv_current_img.setVisibility(View.VISIBLE);
//                            iv_img_capture.setVisibility(View.GONE);
//                            iv_current_img.setImageBitmap(imageBitmap);
//                            iv_delete.setVisibility(View.VISIBLE);
//
//                            //    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            //     imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            //    byte[] byteArray = stream.toByteArray();
////                            if (isSaveToDB == -1) {
////                                long pKey = CustomerCoolerUpdateTableAdapter.insertCoolerUpdate(
////                                        StartEndProcessSharedPref.getDphId(),
////                                        customerID,
////                                        coolerID,
////                                        "",
////                                        "",
////                                        "",
////                                        byteArray
////                                );
////                                if (pKey != -1) {
////                                    isSaveToDB = pKey;
////                                    fetchUpdatedImageByPkey(isSaveToDB);
////                                }
////                            } else {
////                                long pKey = CustomerCoolerUpdateTableAdapter.updateImage(byteArray, isSaveToDB);
////                                if (pKey != -1) {
////                                    fetchUpdatedImageByPkey(isSaveToDB);
////                                }
////                            }
//                        } else {
//                            setResultCancelled();
//                        }
//                    } else {
//                        setResultCancelled();
//                    }
                    } else {
                        setResultCancelled();
                    }
                }
                break;
                case 103: {
                    if (resultCode == RESULT_OK) {
                        File imgFile = new File(currentPhotoPath);

                        if (imgFile.exists()) {
                            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                            myBitmap = getResizedBitmap(myBitmap, 1024);
//                        myBitmap = rotateImage(myBitmap, 90);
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
//
                            CaptureImageArrayList cmodel = new CaptureImageArrayList();
                            cmodel.setImage(rotatedBitmap);
                            (customerCoolerSurveyList.get(parentPostion).getCaptureImageArrayLists()).add(cmodel);
                            assetUpdateAdapter.notifyItemChanged(parentPostion);
                        }

//                    Bundle extras = data.getExtras();
//                    if (extras != null) {
//                        imageBitmap = (Bitmap) extras.get("data");
//
//                        if (imageBitmap != null) {
//
//                        //    iv_current_img.setImageBitmap(imageBitmap);
//                            CaptureImageArrayList cmodel = new CaptureImageArrayList();
//                            cmodel.setImage(imageBitmap);
//                            (customerCoolerSurveyList.get(parentPostion).getCaptureImageArrayLists()).add(cmodel);
//                            assetUpdateAdapter.notifyItemChanged(parentPostion);
//                            //    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            //     imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            //    byte[] byteArray = stream.toByteArray();
////                            if (isSaveToDB == -1) {
////                                long pKey = CustomerCoolerUpdateTableAdapter.insertCoolerUpdate(
////                                        StartEndProcessSharedPref.getDphId(),
////                                        customerID,
////                                        coolerID,
////                                        "",
////                                        "",
////                                        "",
////                                        byteArray
////                                );
////                                if (pKey != -1) {
////                                    isSaveToDB = pKey;
////                                    fetchUpdatedImageByPkey(isSaveToDB);
////                                }
////                            } else {
////                                long pKey = CustomerCoolerUpdateTableAdapter.updateImage(byteArray, isSaveToDB);
////                                if (pKey != -1) {
////                                    fetchUpdatedImageByPkey(isSaveToDB);
////                                }
////                            }
//                        } else {
//                            setResultCancelled();
//                        }
//                    } else {
//                        setResultCancelled();
//                    }
                    } else {
                        setResultCancelled();
                    }
                }
                break;
                case 102: {
                    if (resultCode == RESULT_OK) {
                        Uri imageUri = data.getData();
                        try {

                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                    imageUri);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);

                            CaptureImageArrayList cmodel = new CaptureImageArrayList();
                            cmodel.setImage(bitmap);
                            (customerCoolerSurveyList.get(parentPostion).getCaptureImageArrayLists()).add(cmodel);
                            assetUpdateAdapter.notifyItemChanged(parentPostion);

                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        setResultCancelled();
                    }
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void insertDataToDB() {
        try {

            if (alreadyDone.equals("Y")) {
                CaptureImageCoolerSurveyTableAdapter.deleteOneRecord(transaction_id, customer_id, cooler_id);
//                CustomerCoolerSurveyDetailsTableAdapter.deleteOneRecord(transaction_id,customer_id,cooler_id);
                CustomerCoolerUpdateTableAdapter.deleteOneRecord(cooler_id, transaction_id);
            }
            CustomCoolerUpdateDataModel model1 = new CustomCoolerUpdateDataModel();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            model1.setCustId(customer_id);
            model1.setTransId(transaction_id);
            model1.setImage(byteArray);
            model1.setClmID(cooler_id);
            model1.setAssetMasterId(assetMasterId);
            long k = CustomerCoolerUpdateTableAdapter.insertCoolerUpdate(model1);

            for (int i = 0; i < customerCoolerSurveyList.size(); i++) {
                CustomerCoolerSurveyDetailsDataModel model = new CustomerCoolerSurveyDetailsDataModel();
                switch (customerCoolerSurveyList.get(i).getQType()) {
                    case "TB":
                    case "NTB":
                    case "D":
                    case "MTB":
                        model.setCusId(customerCoolerSurveyList.get(i).getCus_ID());
                        model.setTransactionId(transaction_id);
                        model.setClmID(cooler_id);
                        model.setCltID(clt_id);
                        model.setQuestion_ID(customerCoolerSurveyList.get(i).getQID());
                        model.setQuestion(customerCoolerSurveyList.get(i).getQuestion());
                        model.setQorder(customerCoolerSurveyList.get(i).getQOrder());
                        model.setQtype(customerCoolerSurveyList.get(i).getQType());
                        model.setAnswervalue(customerCoolerSurveyList.get(i).getStrText());  //TB Value
                        model.setRemark(customerCoolerSurveyList.get(i).getStrComment()); //TB Comment
                        CustomerCoolerSurveyDetailsTableAdapter.insertAllSurvey(model);

                        break;
                    case "CB":

                        model.setCusId(customerCoolerSurveyList.get(i).getCus_ID());
                        model.setTransactionId(transaction_id);
                        model.setClmID(cooler_id);
                        model.setCltID(clt_id);
                        model.setQuestion_ID(customerCoolerSurveyList.get(i).getQID());
                        model.setQuestion(customerCoolerSurveyList.get(i).getQuestion());
                        model.setQorder(customerCoolerSurveyList.get(i).getQOrder());
                        model.setQtype(customerCoolerSurveyList.get(i).getQType());
                        model.setAnswer_ID(GetAnswerValueCBID(customerCoolerSurveyList.get(i).getCheckBoxArrayLists()));
                        model.setAnswervalue(GetAnswerValueCB(customerCoolerSurveyList.get(i).getCheckBoxArrayLists()));  //
                        model.setRemark(customerCoolerSurveyList.get(i).getStrComment()); //TB Comment
                        CustomerCoolerSurveyDetailsTableAdapter.insertAllSurvey(model);

                        break;
                    case "RB":
                        model.setCusId(customerCoolerSurveyList.get(i).getCus_ID());
                        model.setTransactionId(transaction_id);
                        model.setClmID(cooler_id);
                        model.setCltID(clt_id);
                        model.setQuestion_ID(customerCoolerSurveyList.get(i).getQID());
                        model.setQuestion(customerCoolerSurveyList.get(i).getQuestion());
                        model.setQorder(customerCoolerSurveyList.get(i).getQOrder());
                        model.setQtype(customerCoolerSurveyList.get(i).getQType());
                        model.setAnswer_ID(GetAnswerValueRBID(customerCoolerSurveyList.get(i).getRadioButtonArrayLists()));
                        model.setAnswervalue(GetAnswerValueRB(customerCoolerSurveyList.get(i).getRadioButtonArrayLists()));  //
                        model.setRemark(customerCoolerSurveyList.get(i).getStrComment()); //TB Comment
                        CustomerCoolerSurveyDetailsTableAdapter.insertAllSurvey(model);
                        break;

                    case "I":
                        model.setCusId(customerCoolerSurveyList.get(i).getCus_ID());
                        model.setTransactionId(transaction_id);
                        model.setClmID(cooler_id);
                        model.setCltID(clt_id);
                        model.setQuestion_ID(customerCoolerSurveyList.get(i).getQID());
                        model.setQuestion(customerCoolerSurveyList.get(i).getQuestion());
                        model.setQorder(customerCoolerSurveyList.get(i).getQOrder());
                        model.setQtype(customerCoolerSurveyList.get(i).getQType());
                        model.setRemark(customerCoolerSurveyList.get(i).getStrComment());
                        CustomerCoolerSurveyDetailsTableAdapter.insertAllSurvey(model);

                        for (int j = 0; j < customerCoolerSurveyList.get(i).getCaptureImageArrayLists().size(); j++) {
                            if (j != 0) {
                                CaptureImageCoolerSurveyDataModel modelimg = new CaptureImageCoolerSurveyDataModel();
                                modelimg.setTransactionId(transaction_id);
                                modelimg.setClmID(cooler_id);
                                modelimg.setCustId(customer_id);
                                modelimg.setQid(customerCoolerSurveyList.get(i).getQID());
                                ByteArrayOutputStream streams = new ByteArrayOutputStream();
                                customerCoolerSurveyList.get(i).getCaptureImageArrayLists().get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, streams);
                                byte[] byteArrays = streams.toByteArray();
                                modelimg.setImage(byteArrays);
                                CaptureImageCoolerSurveyTableAdapter.insertAllCaptureImage(modelimg);
                            }
                        }
                        break;


                    case "DD":
                        model.setCusId(customerCoolerSurveyList.get(i).getCus_ID());
                        model.setTransactionId(transaction_id);
                        model.setClmID(cooler_id);
                        model.setCltID(clt_id);
                        model.setQuestion_ID(customerCoolerSurveyList.get(i).getQID());
                        model.setQuestion(customerCoolerSurveyList.get(i).getQuestion());
                        model.setQorder(customerCoolerSurveyList.get(i).getQOrder());
                        model.setQtype(customerCoolerSurveyList.get(i).getQType());
                        model.setAnswer_ID(GetAnswerValueDDID(customerCoolerSurveyList.get(i).getSpinnerArrayLists()));
                        model.setAnswervalue(GetAnswerValueDD(customerCoolerSurveyList.get(i).getSpinnerArrayLists()));  //
                        model.setRemark(customerCoolerSurveyList.get(i).getStrComment()); //TB Comment
                        CustomerCoolerSurveyDetailsTableAdapter.insertAllSurvey(model);
                        break;

                }
            }
            Toast.makeText(this, getResources().getString(R.string.Saved_successfully), Toast.LENGTH_SHORT).show();
//        Intent intent = new Intent(CoolerTrackingActivity.this, AssetTrackingHeaderActivity.class);
//        intent.putExtra("customer_id",customer_id);
//        intent.putExtra("transaction_id",transaction_id);
//        intent.putExtra("id","");
////        intent.putExtra("fromPage","ah");
//        intent.putExtra("alreadyDone","Y");
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        intent.putExtra("fromPage", fromPage);
//        startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void UpdateCoolerTrackingPHP() {
        ArrayList<CustomCoolerUpdateDataModel> list = CustomerCoolerUpdateTableAdapter.getUpdatedList(transaction_id, cooler_id);
        String clnID = " ";
        String imgBase64 = " ";

        if (list.get(0).getImage() != null) {
            imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
        }
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.updateAssetTrackingPHP)
                .setKeys(Constants.updateAssetTrackingRequestKeys)
                .setValues(new String[]{list.get(0).getCustId(), list.get(0).getUserId(), list.get(0).getDphId(), cooler_id, imgBase64, " ", " ", clnID, getString(R.string.datakey)})
                .setTag(Constants.updateAssetTrackingTag)
                .setListener(this)
                .setSupplementary((long) list.get(0).getId())
                .setExcludePrinting("image")
                .start();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == Constants.updateAssetTrackingTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    new CustomToast.Builder()
                            .with(this)
                            .setDescription(getResources().getString(R.string.Submission_Failed))
                            .isError(true)
                            .setDuration(Toast.LENGTH_LONG)
                            .setGravity(Gravity.CENTER)
                            .show();
                    progressBar.dismiss();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.updateAssetTrackingJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("Success")) {
                            long id = (long) supplementary;
                            //        long ids = CustomerCoolerUpdateTableAdapter.updateStatus(transaction_id, cooler_id);
//                    if (ids != -1) {
//                        isSaveToDB = -1;
//                    }
                            progressBar.dismiss();

                            new CustomAlertDialog.Builder()
                                    .with(CoolerTrackingActivity.this)
                                    .setTitle("")
                                    .setDescription(getResources().getString(R.string.Updated_Sucessfully))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .isCancelable(false)
                                    .setListener(CoolerTrackingActivity.this)
                                    .setTag("finish")
                                    .show();
                        } else {
                            new CustomToast.Builder()
                                    .with(this)
                                    .setDescription(getResources().getString(R.string.Submission_Failed))
                                    .isError(true)
                                    .setDuration(Toast.LENGTH_LONG)
                                    .setGravity(Gravity.CENTER)
                                    .show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.updateAssetTrackingPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.updateAssetTrackingTag) {
            Loggable.d(TAG, "onVolleyErrorEventListener: " + errorMessage);
            progressBar.dismiss();
            new CustomAlertDialog.Builder()
                    .with(CoolerTrackingActivity.this)
                    .setTitle("")
                    .setDescription(getResources().getString(R.string.Updated_Sucessfully))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .isCancelable(false)
                    .setListener(CoolerTrackingActivity.this)
                    .setTag("finish")
                    .show();
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                finish();
            } else if (String.valueOf(tag).equals("save")) {

                insertDataToDB();
            } else if (String.valueOf(tag).equals("finish")) {
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {

        }
    }

    @Override
    public void captureImage(int parentPos, int childPos) {
        try {
            AskPermission(parentPos, childPos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void showImage(int parentPos, int childPos) {
        try {
            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
            Bundle bundle = new Bundle();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            (customerCoolerSurveyList.get(parentPos).getCaptureImageArrayLists()).get(childPos).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            bundle.putByteArray("image", byteArray);
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void showVideo(int parentPos, int childPos) {

    }

    @Override
    public void showAudio(int parentPos, int childPos) {

    }

    @Override
    public void deleteImage(int parentPos, int childPos) {
        try {
            (customerCoolerSurveyList.get(parentPostion).getCaptureImageArrayLists()).remove(childPos);
            assetUpdateAdapter.notifyItemChanged(parentPos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void deleteVideo(int parentPos, int childPos) {

    }

    @Override
    public void deleteAudio(int parentPos, int childPos) {

    }

    @Override
    public void captureVideo(int parentPos, int position) {

    }

    @Override
    public void captureAudio(int parentPos, int position) {

    }

    private void AskPermission(int parentPos, int childPos) {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions(parentPos, childPos);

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

    private void showImagePickerOptions(int parentPos, int childPos) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.Choose));
        String[] options = {getResources().getString(R.string.Camera), getResources().getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage(parentPos, childPos);
                    break;
                case 1:
                    chooseImageFromGallery(parentPos, childPos);
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void chooseImageFromGallery(int parentPos, int childPos) {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            parentPostion = parentPos;
                            childPostion = childPos;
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
    private void takeCameraImage(int parentPos, int childPos) {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            parentPostion = parentPos;
                            childPostion = childPos;
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 103);
//                            }
                            dispatchTakePictureIntent2();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }


    public Boolean validating() {

        for (int i = 0; i < customerCoolerSurveyList.size(); i++) {

            switch (customerCoolerSurveyList.get(i).getQType()) {
                case "TB":
                case "NTB":
                case "D":
                case "MTB":
                    if (customerCoolerSurveyList.get(i).getIsMandatory().equals("Y") && customerCoolerSurveyList.get(i).getStrText() == null) {
                         if(languageManager.getLang().equals("en")) {
                             showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Enter_Value_in )  +  customerCoolerSurveyList.get(i).getQuestion() , getResources().getString(R.string.ok), "", "alert");
                         }else {
                             showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Enter_Value_in )  +  customerCoolerSurveyList.get(i).getQuestionArabic() , getResources().getString(R.string.ok), "", "alert");
                         }
                        return false;

                    } else {
                        if(customerCoolerSurveyList.get(i).getStrText().length()==0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Enter_Value_in )  +  customerCoolerSurveyList.get(i).getQuestion(), getResources().getString(R.string.ok), "", "alert");
                            return false;
                        }
                        //return true;
                    }
                    break;
                case "CB":
                    if ( customerCoolerSurveyList.get(i).getIsMandatory().equals("Y") && GetAnswerValueCB(customerCoolerSurveyList.get(i).getCheckBoxArrayLists()).length() == 0) {
                        if(languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Value_in )  +  customerCoolerSurveyList.get(i).getQuestion(), getResources().getString(R.string.ok), "", "alert");
                        }else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Value_in )  +  customerCoolerSurveyList.get(i).getQuestionArabic(), getResources().getString(R.string.ok), "", "alert");
                        }
                        return false;
                    } else {
                        //return true;
                    }
                    break;
                case "RB":
                    if (customerCoolerSurveyList.get(i).getIsMandatory().equals("Y") && GetAnswerValueRB(customerCoolerSurveyList.get(i).getRadioButtonArrayLists()).length() == 0) {
                        if(languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Value_in ) + customerCoolerSurveyList.get(i).getQuestion(), getResources().getString(R.string.ok), "", "alert");
                        }else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Value_in )  +  customerCoolerSurveyList.get(i).getQuestionArabic() , getResources().getString(R.string.ok), "", "alert");
                        }
                        return false;
                    } else {
                        //return true;
                    }
                    break;

                case "I":
                    if (customerCoolerSurveyList.get(i).getIsMandatory().equals("Y") && customerCoolerSurveyList.get(i).getCaptureImageArrayLists().size() <= 1) {
                        if(languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Image_in ) + customerCoolerSurveyList.get(i).getQuestion(), getResources().getString(R.string.ok), "", "alert");
                        }else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Image_in ) + customerCoolerSurveyList.get(i).getQuestionArabic(), getResources().getString(R.string.ok), "", "alert");
                        }
                        return false;
                    } else {
                        //return true;
                    }
                    break;
                case "DD":
                    if (customerCoolerSurveyList.get(i).getIsMandatory().equals("Y") && GetAnswerValueDD(customerCoolerSurveyList.get(i).getSpinnerArrayLists()).length() == 0) {
                        if(languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Value_in ) + customerCoolerSurveyList.get(i).getQuestion(), getResources().getString(R.string.ok), "", "alert");
                        }else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_Value_in )   +   customerCoolerSurveyList.get(i).getQuestionArabic() , getResources().getString(R.string.ok), "", "alert");
                        }
                        return false;
                    } else {
                        //return true;
                    }
                    break;

                default:
                    return true;

            }
        }

        return  true;
    }

    private String GetAnswerValueCB(ArrayList<CheckBoxArrayList> checkBoxArrayLists)
    {
        String strvalue="";
        for(int i=0; i<checkBoxArrayLists.size();i++)
        {
            if(checkBoxArrayLists.get(i).getSelect()) {
                if(strvalue.length()==0)
                {
                    strvalue=strvalue+checkBoxArrayLists.get(i).getName();
                }
                else
                {
                    strvalue=strvalue+","+checkBoxArrayLists.get(i).getName();
                }
            }
        }

        return strvalue;
    }

    private String GetAnswerValueCBID(ArrayList<CheckBoxArrayList> checkBoxArrayLists)
    {
        String strvalue="";
        for(int i=0; i<checkBoxArrayLists.size();i++)
        {
            if(checkBoxArrayLists.get(i).getSelect()) {
                if(strvalue.length()==0)
                {
                    strvalue=strvalue+checkBoxArrayLists.get(i).getId();
                }
                else
                {
                    strvalue=strvalue+","+checkBoxArrayLists.get(i).getId();
                }
            }
        }

        return strvalue;
    }
    private String GetAnswerValueRB(ArrayList<RadioButtonArrayList> radioButtonArrayLists)
    {
        //String strvalue="";
        for(int i=0; i<radioButtonArrayLists.size();i++)
        {
            if(radioButtonArrayLists.get(i).getSelect()) {
                return  radioButtonArrayLists.get(i).getName();
            }
        }

        return "";
    }

    private String GetAnswerValueRBID(ArrayList<RadioButtonArrayList> radioButtonArrayLists)
    {
        //String strvalue="";
        for(int i=0; i<radioButtonArrayLists.size();i++)
        {
            if(radioButtonArrayLists.get(i).getSelect()) {
                return  radioButtonArrayLists.get(i).getId();
            }
        }

        return "";
    }

    private String GetAnswerValueDD(ArrayList<SpinnerArrayList> spinnerArrayLists)
    {
        //String strvalue="";
        for(int i=0; i<spinnerArrayLists.size();i++)
        {

            if(spinnerArrayLists.get(i).getSelected()) {
                return  spinnerArrayLists.get(i).getName();
            }
        }

        return "";
    }

    private String GetAnswerValueDDID(ArrayList<SpinnerArrayList> spinnerArrayLists)
    {
        //String strvalue="";
        for(int i=0; i<spinnerArrayLists.size();i++)
        {

            if(spinnerArrayLists.get(i).getSelected()) {
                return  spinnerArrayLists.get(i).getId();
            }
        }

        return "";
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
                .isCancelable(true)
                .show();
    }
}