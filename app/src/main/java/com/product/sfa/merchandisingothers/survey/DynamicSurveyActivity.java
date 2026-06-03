package com.product.sfa.merchandisingothers.survey;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BuildConfig;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.coolertracking.CaptureAudioArrayList;
import com.product.sfa.merchandising.coolertracking.CaptureVideoArrayList;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandising.coolertracking.CaptureImageArrayList;
import com.product.sfa.merchandising.coolertracking.CaptureImageListener;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.product.sfa.merchandising.coolertracking.SpinnerArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerSurveyViewListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureAudioSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureVideoSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CaptureAudioSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CaptureVideoSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class DynamicSurveyActivity extends AppCompact implements Serializable,CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, CaptureImageListener {

    private static final int PERMISSION_REQUEST_CODE = 100;
    //private ArrayList<CollectionHeaderDataModel> collection_list = new ArrayList<>();
    ArrayList survey_list = new ArrayList<>();
    ImageView ivBack;
    TextView tvActivityTitle;
    private LogFile logFile;
    public ProgressBar progressBar;
    String customerID, transaction_id, fromPage, alreadyDone,srm_id;
    private RecyclerView rvAddSurvey;
    private DynamicSuveyAdapter dynamicsurvey_adapter;
    EditText etCoolerInfoRemark, etSpaceUtl, etSpaceAvlRemark;
    String isImageTaken = "N",SurveyNumber,SurveyNumberNew;
    Button btnSubmit;
    String AEflag = "";
    int HeaderID = 0;
    LanguageManager languageManager;
    RelativeLayout rlBack;
    String currentPhotoPath = "";



    private MediaRecorder mediaRecorder;
    private MediaPlayer mediaPlayer;
    private String audioOutputFilePath;
    private String videoOutputFilePath;
    private boolean isRecording = false;

    private VideoView videoView;
    private Button playPauseButton;
    private RelativeLayout videoContainer;
    private boolean isVideoPlaying = false;

    private Handler timerHandler;
    private Runnable timerRunnable;
    private long startTime;
    private AlertDialog audioRecordDialog;
    private TextView timerTextView;
    private ImageView audioWaveImageView;
    private Uri recordedVideoUri;
    private Button uploadAudioButton;

    private long pauseTime;
    private boolean isPaused = false;

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            View v = getCurrentFocus();
            if (v instanceof EditText) {
                Rect outRect = new Rect();
                v.getGlobalVisibleRect(outRect);
                if (!outRect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    v.clearFocus();
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    //
    RecyclerView rvAssetUpdate;
    private  SurveyUpdateAdapter surveyUpdateAdapter;
    ArrayList<CustomerSurveyDataModel> customerSurveyList;
    ArrayList<CustomerSurveyDataModel> customerSurveyListnew;
    ArrayList<CustomerSurveyDetailsDataModel> SurveyDataDetails;
    RecyclerView.LayoutManager layoutManager;
    int parentPostion, childPostion;
    Bitmap imageBitmap;
    ImageView iv_current_img, iv_img_capture;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerSurveyTableAdapter.init(this);
        CaptureImageSurveyTableAdapter.init(this);
        CaptureVideoSurveyTableAdapter.init(this);
        CaptureAudioSurveyTableAdapter.init(this);
        CustomerSurveyDetailsTableAdapter.init(this);
        CustomerSurveyViewListTableAdapter.init(this);
        RouteTableAdapter.init(this);
        CustomerSurveyHeaderTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dynamic_survey);
        getIntentValues();
        cast();
        action();
        String arseq = RouteTableAdapter.GetNextSurveySequence();
        SurveyNumberNew = "SUR" + LoginSharedPref.getAltRotCode()+ arseq;
        if(fromPage.equals("ahHome") || fromPage.equals("kpi")) {
            if (CustomerSurveyHeaderTableAdapter.IsSurveyDataForAhHome(srm_id)) {
                AEflag = "edit";
                HeaderID = CustomerSurveyHeaderTableAdapter.getSurveyHeaderIDForAhHome( srm_id,transaction_id);
            } else {
                AEflag = "add";
            }
        }
        else{
            if (CustomerSurveyHeaderTableAdapter.IsSurveyData(transaction_id,customerID,srm_id)) {
                AEflag = "edit";
                HeaderID = CustomerSurveyHeaderTableAdapter.getSurveyHeaderID(transaction_id,srm_id);
            } else {
                AEflag = "add"; }
        }
        initValuesToViews();
        if (fromPage.equals("ahHome") || fromPage.equals("kpi")){
            getSurveyUpdateDataForAhHome();
        }
        else {
            getSurveyUpdateData();
        }
        new DismissKeyboard(this, findViewById(R.id.rel_dynamic_survey_parent));
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }


    @Override
    protected void onResume() {

        super.onResume();
        LoginSharedPref.setDropdownopen("Y");
    }

    @Override
    protected void onPause() {
        try {
            super.onPause();
            /*if(!LoginSharedPref.getDropdownopen().equals("N"))
            {
                finish();
            }*/

        }
        catch (Exception ex)
        {

        }
        // Handle actions when the activity is paused
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Handle actions when the activity is stopped
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Handle actions when the activity is destroyed
    }


    private void getSurveyUpdateData() {

        customerSurveyList.clear();
        customerSurveyList.addAll(CustomerSurveyTableAdapter.getSurveyQuestions(customerID,srm_id));
        for (int i = 0; i < customerSurveyList.size(); i++) {

            switch (customerSurveyList.get(i).getTypeID()) {
                case "TB":
                case "NTB":
                case "D":
                case "MTB": {
                    if (AEflag.equals("edit")) {
                        ArrayList<CustomerSurveyDetailsDataModel> ansModel = new ArrayList<>();
                        ansModel.addAll(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id));
                        if(ansModel.size() > 0){
                            customerSurveyList.get(i).setStrText(ansModel.get(0).getAnswervalue());
                            customerSurveyList.get(i).setStrComment(ansModel.get(0).getRemark());
                        }
                    }
                }
                break;
                case "CB": {
                    ArrayList<CustomerSurveyDataModel> list = new ArrayList<>();
                    list.addAll(CustomerSurveyTableAdapter.getSurveyAnswer(customerSurveyList.get(i).getQsm_ID(),srm_id,customerID));


//                    Collections.sort(list, new Comparator<CustomerSurveyDataModel>() {
//                        @Override
//                        public int compare(CustomerSurveyDataModel lhs, CustomerSurveyDataModel rhs) {
//                            return Integer.valueOf(lhs.getAnswerOrder()).compareTo(Integer.valueOf(rhs.getAnswerOrder()));
//                        }
//                    });
                    ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
                    List<String> elementList = new ArrayList<String>();
                    if (AEflag.equals("edit")) {
                        String csv = CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id,
                                customerSurveyList.get(i).getQsm_ID(),srm_id).get(0).getAnswer_ID();
                        elementList = Arrays.asList(csv.split(","));
                    }

                    for (int j = 0; j < list.size(); j++) {
                        CheckBoxArrayList model = new CheckBoxArrayList();
                        model.setId(list.get(j).getaID());
                        if(languageManager.getLang().equals("en")){
                            model.setName(list.get(j).getAnswer());}
                        else{
                            model.setName(list.get(j).getAnswer_Arabic());
                        }
                        model.setSelect(false);

                        if (AEflag.equals("edit")) {
                            if (elementList.contains(list.get(j).getaID())) {
                                model.setSelect(true);
                            } else {
                                model.setSelect(false);
                            }
                        } else {
                            model.setSelect(false);
                        }
                        if(fromPage.equals("ah") || fromPage.equals("surveyKpi")){
                            if(elementList.contains(list.get(j).getaID())){
                                checkBoxArrayLists.add(model);
                            }

                        }else{
                            checkBoxArrayLists.add(model);
                        }
                        // checkBoxArrayLists.add(model);
                    }

                    customerSurveyList.get(i).setCheckBoxArrayLists(checkBoxArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;
                case "RB": {
                    ArrayList<CustomerSurveyDataModel> list = new ArrayList<>();
                    list.addAll(CustomerSurveyTableAdapter.getSurveyAnswer(customerSurveyList.get(i).getQsm_ID(),srm_id,customerID));

//                    Collections.sort(list, new Comparator<CustomerSurveyDataModel>() {
//                        @Override
//                        public int compare(CustomerSurveyDataModel lhs, CustomerSurveyDataModel rhs) {
//                            return Integer.valueOf(lhs.getAnswerOrder()).compareTo(Integer.valueOf(rhs.getAnswerOrder()));
//                        }
//                    });
                    ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
                    for (int j = 0; j < list.size(); j++) {
                        RadioButtonArrayList model = new RadioButtonArrayList();
                        model.setId(list.get(j).getaID());
                        if(languageManager.getLang().equals("en")){
                            model.setName(list.get(j).getAnswer());}
                        else{
                            model.setName(list.get(j).getAnswer_Arabic());
                        }
                        if (AEflag.equals("edit")) {

                            if (list.get(j).getaID().equals(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                    .get(0).getAnswer_ID())) {
                                model.setSelect(true);
                            } else {
                                model.setSelect(false);
                            }
                        } else {
                            model.setSelect(false);
                        }
                        if(fromPage.equals("ah")){
                            if(list.get(j).getaID().equals(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                    .get(0).getAnswer_ID())){
                                radioButtonArrayLists.add(model);
                            }

                        }else{
                            radioButtonArrayLists.add(model);
                        }
                        //  radioButtonArrayLists.add(model);

                    }
                    customerSurveyList.get(i).setRadioButtonArrayLists(radioButtonArrayLists);

                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }
                }
                break;
                case "I": {

                    ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
                    if(fromPage.equals("customerOperation")) {
                        Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                R.drawable.addimage);
                        CaptureImageArrayList cmodel = new CaptureImageArrayList();
                        cmodel.setImage(icon);
                        captureImageArrayLists.add(cmodel);
                    }

                    if (AEflag.equals("edit")) {
                        //CaptureImageSurveyTableAdapter.getImgData(transaction_id,  customerSurveyList.get(i).getQsm_ID());
                        for (int j = 0; j < CaptureImageSurveyTableAdapter.getImgData(transaction_id,
                                customerSurveyList.get(i).getQsm_ID(),srm_id).size(); j++) {
                            Bitmap bm = BitmapFactory.decodeByteArray(CaptureImageSurveyTableAdapter.getImgData(transaction_id,
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage(), 0, CaptureImageSurveyTableAdapter.getImgData(transaction_id,
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage().length);

                            CaptureImageArrayList cmodeldata = new CaptureImageArrayList();
                            cmodeldata.setImage(bm);
                            captureImageArrayLists.add(cmodeldata);

                        }

                    }
                    customerSurveyList.get(i).setCaptureImageArrayLists(captureImageArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;
                case "V": {
                    ArrayList<CaptureVideoArrayList> captureVideoArrayLists = new ArrayList<>();
                    if(fromPage.equals("customerOperation")) {
                        Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                R.drawable.addvideo);
                        CaptureVideoArrayList cmodel = new CaptureVideoArrayList();
                        cmodel.setVideoPath("");
                        captureVideoArrayLists.add(cmodel);
                    }

                    if (AEflag.equals("edit")) {
                        //CaptureImageSurveyTableAdapter.getImgData(transaction_id,  customerSurveyList.get(i).getQsm_ID());
                        for (int j = 0; j < CaptureVideoSurveyTableAdapter.getImgData(transaction_id,
                                customerSurveyList.get(i).getQsm_ID(),srm_id).size(); j++) {
//                            Bitmap bm = BitmapFactory.decodeByteArray(
//                                    CaptureVideoSurveyTableAdapter.getImgData(transaction_id,
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage(), 0,
//                                    CaptureVideoSurveyTableAdapter.getImgData(transaction_id,
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage().length);

                            CaptureVideoArrayList cmodeldata = new CaptureVideoArrayList();
                            cmodeldata.setVideoPath(CaptureVideoSurveyTableAdapter.getImgData(transaction_id,
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getVideoPath());
                            captureVideoArrayLists.add(cmodeldata);

                        }

                    }
                    customerSurveyList.get(i).setCaptureVideoArrayLists(captureVideoArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;

                case "A": {
                    ArrayList<CaptureAudioArrayList> captureAudioArrayLists = new ArrayList<>();
                    if(fromPage.equals("customerOperation")) {
                        Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                R.drawable.addaudio);
                        CaptureAudioArrayList cmodel = new CaptureAudioArrayList();
                        cmodel.setAudioPath("");
                        captureAudioArrayLists.add(cmodel);
                    }

                    if (AEflag.equals("edit")) {
                        //CaptureImageSurveyTableAdapter.getImgData(transaction_id,  customerSurveyList.get(i).getQsm_ID());
                        for (int j = 0; j < CaptureAudioSurveyTableAdapter.getImgData(transaction_id,
                                customerSurveyList.get(i).getQsm_ID(),srm_id).size(); j++) {
//                            Bitmap bm = BitmapFactory.decodeByteArray(
//                                    CaptureAudioSurveyTableAdapter.getImgData(transaction_id,
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage(), 0,
//                                    CaptureAudioSurveyTableAdapter.getImgData(transaction_id,
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage().length);

                            CaptureAudioArrayList cmodeldata = new CaptureAudioArrayList();
                            cmodeldata.setAudioPath(CaptureAudioSurveyTableAdapter.getImgData(transaction_id,
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getAudioPath());
                            captureAudioArrayLists.add(cmodeldata);

                        }

                    }
                    customerSurveyList.get(i).setCaptureAudioArrayLists(captureAudioArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;
                case "DD": {
                    ArrayList<CustomerSurveyDataModel> list = new ArrayList<>();
                    list.addAll(CustomerSurveyTableAdapter.getSurveyAnswer(customerSurveyList.get(i).getQsm_ID(),srm_id,customerID));

                    ArrayList<SpinnerArrayList> spinnerArrayLists = new ArrayList<>();
                    for (int j = -1; j < list.size(); j++) {
                        SpinnerArrayList model = new SpinnerArrayList();
                        if (j == -1) {
                            model.setId("0");
                            model.setName(getString(R.string.Select));
                            if (AEflag.equals("edit")) {
                                if (CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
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
                            if(languageManager.getLang().equals("en")){
                                model.setName(list.get(j).getAnswer());}
                            else{
                                model.setName(list.get(j).getAnswer_Arabic());
                            }
                            //model.setSelected(false);
                            if (AEflag.equals("edit")) {

                                if (list.get(j).getaID().equals(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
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
                    customerSurveyList.get(i).setSpinnerArrayLists(spinnerArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }
                }
                break;
                default:
                    break;

            }
        }

//        Collections.sort(customerSurveyList, new Comparator<CustomerSurveyDataModel>() {
//            @Overrideaorder = null
//            public int compare(CustomerSurveyDataModel lhs, CustomerSurveyDataModel rhs) {
//                return Integer.valueOf(lhs.getQuestionOrder()).compareTo(Integer.valueOf(rhs.getQuestionOrder()));
//            }
//        });
        surveyUpdateAdapter.notifyDataSetChanged();
    }

    private void getSurveyUpdateDataForAhHome() {

        customerSurveyList.clear();
        customerSurveyList.addAll(CustomerSurveyTableAdapter.getSurveyQuestions(customerID,srm_id));
        for (int i = 0; i < customerSurveyList.size(); i++) {

            switch (customerSurveyList.get(i).getTypeID()) {
                case "TB":
                case "NTB":
                case "D":
                case "MTB": {
                    if (AEflag.equals("edit")) {
                        ArrayList<CustomerSurveyDetailsDataModel> ansModel = new ArrayList<>();
                        ansModel.addAll(CustomerSurveyDetailsTableAdapter.getSurveyDetailForAhHome( customerSurveyList.get(i).getQsm_ID(),srm_id,String.valueOf(HeaderID)));
                        if(ansModel.size() > 0){
                            customerSurveyList.get(i).setStrText(ansModel.get(0).getAnswervalue());
                            customerSurveyList.get(i).setStrComment(ansModel.get(0).getRemark());
                        }
                    }
                }
                break;
                case "CB": {
                    ArrayList<CustomerSurveyDataModel> list = new ArrayList<>();
                    list.addAll(CustomerSurveyTableAdapter.getSurveyAnswer(customerSurveyList.get(i).getQsm_ID(),srm_id,customerID));


//                    Collections.sort(list, new Comparator<CustomerSurveyDataModel>() {
//                        @Override
//                        public int compare(CustomerSurveyDataModel lhs, CustomerSurveyDataModel rhs) {
//                            return Integer.valueOf(lhs.getAnswerOrder()).compareTo(Integer.valueOf(rhs.getAnswerOrder()));
//                        }
//                    });
                    ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
                    List<String> elementList = new ArrayList<String>();
                    if (AEflag.equals("edit")) {
                        String csv = CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(
                                customerSurveyList.get(i).getQsm_ID(),srm_id).get(0).getAnswer_ID();
                        elementList = Arrays.asList(csv.split(","));
                    }

                    for (int j = 0; j < list.size(); j++) {
                        CheckBoxArrayList model = new CheckBoxArrayList();
                        model.setId(list.get(j).getaID());
                        if(languageManager.getLang().equals("en")){
                            model.setName(list.get(j).getAnswer());}
                        else{
                            model.setName(list.get(j).getAnswer_Arabic());
                        }
                        model.setSelect(false);

                        if (AEflag.equals("edit")) {
                            if (elementList.contains(list.get(j).getaID())) {
                                model.setSelect(true);
                            } else {
                                model.setSelect(false);
                            }
                        } else {
                            model.setSelect(false);
                        }
                        if(fromPage.equals("ah") || fromPage.equals("surveyKpi") || fromPage.equals("ahHome") || fromPage.equals("kpi")){
                            if(elementList.contains(list.get(j).getaID())){
                                checkBoxArrayLists.add(model);
                            }

                        }else{
                            checkBoxArrayLists.add(model);
                        }
                        // checkBoxArrayLists.add(model);
                    }

                    customerSurveyList.get(i).setCheckBoxArrayLists(checkBoxArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;
                case "RB": {
                    ArrayList<CustomerSurveyDataModel> list = new ArrayList<>();
                    list.addAll(CustomerSurveyTableAdapter.getSurveyAnswer(customerSurveyList.get(i).getQsm_ID(),srm_id,customerID));

//                    Collections.sort(list, new Comparator<CustomerSurveyDataModel>() {
//                        @Override
//                        public int compare(CustomerSurveyDataModel lhs, CustomerSurveyDataModel rhs) {
//                            return Integer.valueOf(lhs.getAnswerOrder()).compareTo(Integer.valueOf(rhs.getAnswerOrder()));
//                        }
//                    });
                    ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
                    for (int j = 0; j < list.size(); j++) {
                        RadioButtonArrayList model = new RadioButtonArrayList();
                        model.setId(list.get(j).getaID());
                        if(languageManager.getLang().equals("en")){
                            model.setName(list.get(j).getAnswer());}
                        else{
                            model.setName(list.get(j).getAnswer_Arabic());
                        }
                        if (AEflag.equals("edit")) {

                            if (list.get(j).getaID().equals(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerSurveyList.get(i).getQsm_ID(),srm_id)
                                    .get(0).getAnswer_ID())) {
                                model.setSelect(true);
                            } else {
                                model.setSelect(false);
                            }
                        } else {
                            model.setSelect(false);
                        }
                        if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")){
                            if(list.get(j).getaID().equals(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerSurveyList.get(i).getQsm_ID(),srm_id)
                                    .get(0).getAnswer_ID())){
                                radioButtonArrayLists.add(model);
                            }

                        }else{
                            radioButtonArrayLists.add(model);
                        }
                        //  radioButtonArrayLists.add(model);

                    }
                    customerSurveyList.get(i).setRadioButtonArrayLists(radioButtonArrayLists);

                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }
                }
                break;
                case "I": {
                    ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
                    if(fromPage.equals("customerOperation")) {
                        Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                R.drawable.addimage);
                        CaptureImageArrayList cmodel = new CaptureImageArrayList();
                        cmodel.setImage(icon);
                        captureImageArrayLists.add(cmodel);
                    }

                    if (AEflag.equals("edit")) {
                        //CaptureImageSurveyTableAdapter.getImgData(transaction_id,  customerSurveyList.get(i).getQsm_ID());
                        for (int j = 0; j < CaptureImageSurveyTableAdapter.getImgDataForAhHome(
                                customerSurveyList.get(i).getQsm_ID(),srm_id).size(); j++) {
                            Bitmap bm = BitmapFactory.decodeByteArray(CaptureImageSurveyTableAdapter.getImgDataForAhHome(
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage(), 0, CaptureImageSurveyTableAdapter.getImgDataForAhHome(
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage().length);

                            CaptureImageArrayList cmodeldata = new CaptureImageArrayList();
                            cmodeldata.setImage(bm);
                            captureImageArrayLists.add(cmodeldata);

                        }

                    }
                    customerSurveyList.get(i).setCaptureImageArrayLists(captureImageArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome( customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;
                case "V": {
                    ArrayList<CaptureVideoArrayList> captureImageArrayLists = new ArrayList<>();
                    if(fromPage.equals("customerOperation")) {
                        Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                R.drawable.addimage);
                        CaptureVideoArrayList cmodel = new CaptureVideoArrayList();
                        cmodel.setVideoPath("");
                        captureImageArrayLists.add(cmodel);
                    }

                    if (AEflag.equals("edit")) {
                        //CaptureImageSurveyTableAdapter.getImgData(transaction_id,  customerSurveyList.get(i).getQsm_ID());
                        for (int j = 0; j < CaptureVideoSurveyTableAdapter.getImgDataForAhHome(
                                customerSurveyList.get(i).getQsm_ID(),srm_id).size(); j++) {
//                            Bitmap bm = BitmapFactory.decodeByteArray(CaptureImageSurveyTableAdapter.getImgDataForAhHome(
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage(), 0, CaptureImageSurveyTableAdapter.getImgDataForAhHome(
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage().length);

                            CaptureVideoArrayList cmodeldata = new CaptureVideoArrayList();
                            cmodeldata.setVideoPath(CaptureVideoSurveyTableAdapter.getImgDataForAhHome(
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getVideoPath());
                            captureImageArrayLists.add(cmodeldata);

                        }

                    }
                    customerSurveyList.get(i).setCaptureVideoArrayLists(captureImageArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome( customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;

                case "A": {
                    if (checkPermissions())
                        requestPermissions();
                    ArrayList<CaptureAudioArrayList> captureAudioArrayLists = new ArrayList<>();
                    if(fromPage.equals("customerOperation")) {
                        Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                R.drawable.addimage);
                        CaptureAudioArrayList cmodel = new CaptureAudioArrayList();
                        cmodel.setAudioPath("");
                        captureAudioArrayLists.add(cmodel);
                    }

                    if (AEflag.equals("edit")) {
                        //CaptureImageSurveyTableAdapter.getImgData(transaction_id,  customerSurveyList.get(i).getQsm_ID());
                        for (int j = 0; j < CaptureAudioSurveyTableAdapter.getImgDataForAhHome(
                                customerSurveyList.get(i).getQsm_ID(),srm_id).size(); j++) {
//                            Bitmap bm = BitmapFactory.decodeByteArray(CaptureImageSurveyTableAdapter.getImgDataForAhHome(
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage(), 0, CaptureImageSurveyTableAdapter.getImgDataForAhHome(
//                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getImage().length);

                            CaptureAudioArrayList cmodeldata = new CaptureAudioArrayList();
                            cmodeldata.setAudioPath(CaptureAudioSurveyTableAdapter.getImgDataForAhHome(
                                    customerSurveyList.get(i).getQsm_ID(),srm_id).get(j).getAudioPath());
                            captureAudioArrayLists.add(cmodeldata);

                        }

                    }
                    customerSurveyList.get(i).setCaptureAudioArrayLists(captureAudioArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome( customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }

                }
                break;
                case "DD": {
                    ArrayList<CustomerSurveyDataModel> list = new ArrayList<>();
                    list.addAll(CustomerSurveyTableAdapter.getSurveyAnswer(customerSurveyList.get(i).getQsm_ID(),srm_id,customerID));
                    //Collections.sort(list, new Comparator<CustomerCoolerSurveyDataModel>() {
                    //    @Override
                    //    public int compare(CustomerCoolerSurveyDataModel lhs, CustomerCoolerSurveyDataModel rhs) {
                    //        return Integer.valueOf(lhs.getAOrder()).compareTo(Integer.valueOf(rhs.getAOrder()));
                    //    }
                    //});
                    ArrayList<SpinnerArrayList> spinnerArrayLists = new ArrayList<>();
                    for (int j = -1; j < list.size(); j++) {
                        SpinnerArrayList model = new SpinnerArrayList();
                        if (j == -1) {
                            model.setId("0");
                            model.setName(getString(R.string.Select));
                            if (AEflag.equals("edit")) {
                                if (CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome( customerSurveyList.get(i).getQsm_ID(),srm_id)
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
                            if(languageManager.getLang().equals("en")){
                                model.setName(list.get(j).getAnswer());}
                            else{
                                model.setName(list.get(j).getAnswer_Arabic());
                            }
                            //model.setSelected(false);
                            if (AEflag.equals("edit")) {

                                if (list.get(j).getaID().equals(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome( customerSurveyList.get(i).getQsm_ID(),srm_id)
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
                    customerSurveyList.get(i).setSpinnerArrayLists(spinnerArrayLists);
                    if (AEflag.equals("edit")) {
                        customerSurveyList.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsDataForAhHome(customerSurveyList.get(i).getQsm_ID(),srm_id)
                                .get(0).getRemark());
                    }
                }
                break;
                default:
                    break;

            }
        }

//        Collections.sort(customerSurveyList, new Comparator<CustomerSurveyDataModel>() {
//            @Override
//            public int compare(CustomerSurveyDataModel lhs, CustomerSurveyDataModel rhs) {
//                return Integer.valueOf(lhs.getQuestionOrder()).compareTo(Integer.valueOf(rhs.getQuestionOrder()));
//            }
//        });
        surveyUpdateAdapter.notifyDataSetChanged();
    }


    private void initValuesToViews() {
        if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
            tvActivityTitle.setText(getString(R.string.AH_Survey));
            btnSubmit.setVisibility(View.GONE);
        }else if (fromPage.equals("kpi")) {
            tvActivityTitle.setText(getString(R.string.kpi_survey));
            btnSubmit.setVisibility(View.GONE);
        }
        else if(fromPage.equals("surveyKpi")){
            tvActivityTitle.setText(getString(R.string.kpi_survey));
            btnSubmit.setVisibility(View.GONE);
        }
        else{
            tvActivityTitle.setText(getString(R.string.Survey));
        }

        initCustomerSurveyRecyclerView();

        if (AEflag.equals("edit")) {
            btnSubmit.setText(getString(R.string.Update));
        } else {
            btnSubmit.setText(getString(R.string.submit));
        }
    }

    private void initCustomerSurveyRecyclerView() {
        //rvAddSurvey = findViewById(R.id.rv_survey_update);
        //rvAddSurvey.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        //dynamicsurvey_adapter = new DynamicSuveyAdapter(this, survey_list);
        //rvAddSurvey.setAdapter(dynamicsurvey_adapter);

        layoutManager = new LinearLayoutManager(this, RecyclerView.VERTICAL, false);
        rvAddSurvey.setLayoutManager(layoutManager);
        surveyUpdateAdapter = new SurveyUpdateAdapter(customerSurveyList, AEflag, SurveyDataDetails, this,fromPage);
        rvAddSurvey.setAdapter(surveyUpdateAdapter);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            srm_id = getIntent().getStringExtra("srm_id");
            SurveyNumber = getIntent().getStringExtra("SurveyNumber");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        currentPhotoPath = savedInstanceState.getString("currentPhotoPath");
        currentVideoPath = savedInstanceState.getString("currentVideoPath");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
        srm_id = savedInstanceState.getString("srm_id");
        parentPostion = savedInstanceState.getInt("parentPostion");
        childPostion = savedInstanceState.getInt("childPostion");
        HeaderID = savedInstanceState.getInt("HeaderID");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        outState.putString("currentPhotoPath", currentPhotoPath);
        outState.putString("currentVideoPath", currentVideoPath);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
        outState.putString("srm_id", srm_id);
        outState.putInt("parentPostion", parentPostion);
        outState.putInt("childPostion", childPostion);
        outState.putInt("HeaderID", HeaderID);

    }

    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (fromPage.equals("ah") ||fromPage.equals("surveyKpi")|| fromPage.equals("ahHome")) {
                    finish();
                } else {
                    new CustomAlertDialog.Builder()
                            .with(DynamicSurveyActivity.this)
                            .setTitle(getString(R.string.alert))
                            .setDescription(getString(R.string.do_u_want_to_exit))
                            .setPositiveButtonText(getString(R.string.yes))
                            .setNegativeButtonText(getString(R.string.no))
                            .isCancelable(true)
                            .setListener(DynamicSurveyActivity.this)
                            .setTag("back")
                            .show();

                }
            }
        });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (fromPage.equals("ah")) {
//                    finish();
//                } else {
//
//                    new CustomAlertDialog.Builder()
//                            .with(DynamicSurveyActivity.this)
//                            .setTitle(getString(R.string.alert))
//                            .setDescription(getString(R.string.do_u_want_to_exit))
//                            .setPositiveButtonText(getString(R.string.yes))
//                            .setNegativeButtonText(getString(R.string.no))
//                            .isCancelable(true)
//                            .setListener(DynamicSurveyActivity.this)
//                            .setTag("back")
//                            .show();
//
//                }
//            }
//        });
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                new CustomAlertDialog.Builder()
                        .with(DynamicSurveyActivity.this)
                        .setTitle("")
                        .setDescription(getString(R.string.Do_you_want_to_save))
                        .setPositiveButtonText(getString(R.string.yes))
                        .setNegativeButtonText(getString(R.string.no))
                        .isCancelable(true)
                        .setListener(DynamicSurveyActivity.this)
                        .setTag("save")
                        .show();

            }
        });


    }

    @Override
    public void onBackPressed() {
        if (fromPage.equals("ah") || fromPage.equals("surveyKpi")|| fromPage.equals("ahHome")) {
            finish();
        } else {
            new CustomAlertDialog.Builder()
                    .with(DynamicSurveyActivity.this)
                    .setTitle(getString(R.string.alert))
                    .setDescription(getString(R.string.do_u_want_to_exit))
                    .setPositiveButtonText(getString(R.string.yes))
                    .setNegativeButtonText(getString(R.string.no))
                    .isCancelable(true)
                    .setListener(DynamicSurveyActivity.this)
                    .setTag("back")
                    .show();

        }

    }

    private void cast() {
        View albView = findViewById(R.id.abl_survey);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        // iv_current_img = findViewById(R.id.iv_image_current);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rvAddSurvey = findViewById(R.id.rv_survey_update);
        btnSubmit = findViewById(R.id.btn_submit);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        customerSurveyList = new ArrayList<>();
        SurveyDataDetails = new ArrayList<>();
        if (logFile == null)
            logFile = new LogFile(this);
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


    public Boolean validating() {

        for (int i = 0; i < customerSurveyList.size(); i++) {
            switch (customerSurveyList.get(i).getTypeID()) {
                case "TB":
                case "NTB":
                case "D":
                case "MTB":
                    if (customerSurveyList.get(i).getMandQuestion().equals("Y") && customerSurveyList.get(i).getStrText() == null) {
                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");
                        }else{
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");

                        }

                        return false;

                    } else {

//                        if (customerSurveyList.get(i).getStrText().length() == 0) {
//                            if (languageManager.getLang().equals("en")) {
//                                showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");
//                            }else{
//                                showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");
//                            }
//                            return false;
//
//                        }
                        //return true;
                    }
                    break;
                case "CB":
                    if (customerSurveyList.get(i).getMandQuestion().equals("Y") && GetAnswerValueCB(customerSurveyList.get(i).getCheckBoxArrayLists()).length() == 0) {
                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");
                        }else{
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");
                        }
                        return false;
                    } else {
                        //return true;
                    }
                    break;
                case "RB":
                    if (customerSurveyList.get(i).getMandQuestion().equals("Y") && GetAnswerValueRB(customerSurveyList.get(i).getRadioButtonArrayLists()).length() == 0) {
                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");
                        }else{
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");
                        }
                        return false;
                    } else {
                        //return true;
                    }
                    break;

                case "I": {
                boolean hasImage = false;
                for (CaptureImageArrayList img : customerSurveyList.get(i).getCaptureImageArrayLists()) {
                    if (img.getImage() != null && img.getImage().getWidth() > 100) { // Simple check to skip placeholder
                        hasImage = true;
                        break;
                    }
                }
                if (customerSurveyList.get(i).getMandQuestion().equals("Y") && !hasImage) {
                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Select_Image_in) + " " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");

                    } else {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Select_Image_in) + " " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");
                    }
                    return false;
                }
                break;
            }
            case "V": {
                boolean hasVideo = false;
                for (CaptureVideoArrayList vid : customerSurveyList.get(i).getCaptureVideoArrayLists()) {
                    if (vid.getVideoPath() != null && !vid.getVideoPath().isEmpty()) {
                        hasVideo = true;
                        break;
                    }
                }
                if (customerSurveyList.get(i).getMandQuestion().equals("Y") && !hasVideo) {
                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Select_Video_in) + " " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");

                    } else {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Select_Video_in) + " " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");
                    }
                    return false;
                }
                break;
            }
                case "A": {
                boolean hasAudio = false;
                for (CaptureAudioArrayList aud : customerSurveyList.get(i).getCaptureAudioArrayLists()) {
                    if (aud.getAudioPath() != null && !aud.getAudioPath().isEmpty()) {
                        hasAudio = true;
                        break;
                    }
                }
                if (customerSurveyList.get(i).getMandQuestion().equals("Y") && !hasAudio) {
                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Record_Audio_in) + " " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");

                    } else {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Record_Audio_in) + " " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");
                    }
                    return false;
                }
                break;
            }
                case "DD":
                    if (customerSurveyList.get(i).getMandQuestion().equals("Y") && GetAnswerValueDD(customerSurveyList.get(i).getSpinnerArrayLists()).length() == 0) {
                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in)+" " + customerSurveyList.get(i).getQuestion(), getString(R.string.ok), "", "alert");
                        }else{
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) +" " + customerSurveyList.get(i).getQuestion_Arabic(), getString(R.string.ok), "", "alert");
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

        return true;
    }


    private String GetAnswerValueCB(ArrayList<CheckBoxArrayList> checkBoxArrayLists) {
        String strvalue = "";
        for (int i = 0; i < checkBoxArrayLists.size(); i++) {
            if (checkBoxArrayLists.get(i).getSelect()) {
                if (strvalue.length() == 0) {
                    strvalue = strvalue + checkBoxArrayLists.get(i).getName();
                } else {
                    strvalue = strvalue + "," + checkBoxArrayLists.get(i).getName();
                }
            }
        }

        return strvalue;
    }

    private String GetAnswerValueCBID(ArrayList<CheckBoxArrayList> checkBoxArrayLists) {
        String strvalue = "";
        for (int i = 0; i < checkBoxArrayLists.size(); i++) {
            if (checkBoxArrayLists.get(i).getSelect()) {
                if (strvalue.length() == 0) {
                    strvalue = strvalue + checkBoxArrayLists.get(i).getId();
                } else {
                    strvalue = strvalue + "," + checkBoxArrayLists.get(i).getId();
                }
            }
        }

        return strvalue;
    }

    private String GetAnswerValueRB(ArrayList<RadioButtonArrayList> radioButtonArrayLists) {
        //String strvalue="";
        for (int i = 0; i < radioButtonArrayLists.size(); i++) {
            if (radioButtonArrayLists.get(i).getSelect()) {
                return radioButtonArrayLists.get(i).getName();
            }
        }

        return "";
    }

    private String GetAnswerValueRBID(ArrayList<RadioButtonArrayList> radioButtonArrayLists) {
        //String strvalue="";
        for (int i = 0; i < radioButtonArrayLists.size(); i++) {
            if (radioButtonArrayLists.get(i).getSelect()) {
                return radioButtonArrayLists.get(i).getId();
            }
        }

        return "";
    }

    private String GetAnswerValueDD(ArrayList<SpinnerArrayList> spinnerArrayLists) {
        //String strvalue="";
        //for default value -restrict
        // for (int i = 0; i < spinnerArrayLists.size(); i++) {
        for (int i = 1; i < spinnerArrayLists.size(); i++) {

            if (spinnerArrayLists.get(i).getSelected()) {
                return spinnerArrayLists.get(i).getName();
            }
        }

        return "";
    }

    private String GetAnswerValueDDID(ArrayList<SpinnerArrayList> spinnerArrayLists) {
        //String strvalue="";
        for (int i = 0; i < spinnerArrayLists.size(); i++) {

            if (spinnerArrayLists.get(i).getSelected()) {
                return spinnerArrayLists.get(i).getId();
            }
        }

        return "";
    }


    private void insertDataToDB() {

        if (validating()) {
            if (AEflag.equals("edit")) {
                CaptureImageSurveyTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
                CaptureVideoSurveyTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
                CaptureAudioSurveyTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
                CustomerSurveyHeaderTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
                CustomerSurveyDetailsTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
            }

            CustomerSurveyHeaderDataModel modelHeader = new CustomerSurveyHeaderDataModel();
            modelHeader.setCusId(customerID);
            modelHeader.setTransactionId(transaction_id);
            modelHeader.setSrm_ID(customerSurveyList.get(0).getSrm_ID());
            if (SurveyNumber.equals(""))
                modelHeader.setSurveyNumber(SurveyNumberNew);
            else
                modelHeader.setSurveyNumber(SurveyNumber);
            int pkey = CustomerSurveyHeaderTableAdapter.insertAllSurveyHeader(modelHeader);
            CustomerSurveyViewListTableAdapter.insertOrUpdateSurveyList(modelHeader);
            if (pkey > 0) {
                for (int i = 0; i < customerSurveyList.size(); i++) {
                    CustomerSurveyDetailsDataModel model = new CustomerSurveyDetailsDataModel();
                    switch (customerSurveyList.get(i).getTypeID()) {
                        case "TB":
                        case "NTB":
                        case "D":
                        case "MTB":

                            model.setHeaderID(pkey);
                            model.setCusId(customerSurveyList.get(i).getCus_ID());
                            model.setTransactionId(transaction_id);
                            model.setQuestion_ID(customerSurveyList.get(i).getQsm_ID());
                            // if(languageManager.getLang().equals("en")){;
                            model.setQuestion(customerSurveyList.get(i).getQuestion());
                            //}
                            if(languageManager.getLang().equals("en")){
                                model.setQuestion(customerSurveyList.get(i).getQuestion());}
                            else{
                                model.setQuestion(customerSurveyList.get(i).getQuestion_Arabic());
                            }
                            model.setQorder(customerSurveyList.get(i).getQuestionOrder());
                            model.setQtype(customerSurveyList.get(i).getTypeID());
                            model.setSrm_ID(customerSurveyList.get(i).getSrm_ID());
                            model.setAnswervalue(customerSurveyList.get(i).getStrText());  //TB Value
                            model.setRemark(customerSurveyList.get(i).getStrComment()); //TB Comment
                            if (SurveyNumber.equals(""))
                                model.setSurveyNumber(SurveyNumberNew);
                            else
                                model.setSurveyNumber(SurveyNumber);
                            CustomerSurveyDetailsTableAdapter.insertAllSurvey(model);

                            break;
                        case "CB":
                            model.setHeaderID(pkey);
                            model.setCusId(customerSurveyList.get(i).getCus_ID());
                            model.setTransactionId(transaction_id);
                            model.setQuestion_ID(customerSurveyList.get(i).getQsm_ID());
                            if(languageManager.getLang().equals("en")){
                                model.setQuestion(customerSurveyList.get(i).getQuestion());}
                            else{
                                model.setQuestion(customerSurveyList.get(i).getQuestion_Arabic());
                            }
                            model.setQorder(customerSurveyList.get(i).getQuestionOrder());
                            model.setQtype(customerSurveyList.get(i).getTypeID());
                            model.setSrm_ID(customerSurveyList.get(i).getSrm_ID());
                            model.setAnswer_ID(GetAnswerValueCBID(customerSurveyList.get(i).getCheckBoxArrayLists()));
                            model.setAnswervalue(GetAnswerValueCB(customerSurveyList.get(i).getCheckBoxArrayLists()));  //
                            model.setRemark(customerSurveyList.get(i).getStrComment()); //TB Comment
                            if (SurveyNumber.equals(""))
                                model.setSurveyNumber(SurveyNumberNew);
                            else
                                model.setSurveyNumber(SurveyNumber);
                            CustomerSurveyDetailsTableAdapter.insertAllSurvey(model);

                            break;
                        case "RB":
                            model.setHeaderID(pkey);
                            model.setCusId(customerSurveyList.get(i).getCus_ID());
                            model.setTransactionId(transaction_id);
                            model.setQuestion_ID(customerSurveyList.get(i).getQsm_ID());
                            if(languageManager.getLang().equals("en")){
                                model.setQuestion(customerSurveyList.get(i).getQuestion());}
                            else{
                                model.setQuestion(customerSurveyList.get(i).getQuestion_Arabic());
                            }
                            model.setQorder(customerSurveyList.get(i).getQuestionOrder());
                            model.setQtype(customerSurveyList.get(i).getTypeID());
                            model.setSrm_ID(customerSurveyList.get(i).getSrm_ID());
                            model.setAnswer_ID(GetAnswerValueRBID(customerSurveyList.get(i).getRadioButtonArrayLists()));
                            model.setAnswervalue(GetAnswerValueRB(customerSurveyList.get(i).getRadioButtonArrayLists()));  //
                            model.setRemark(customerSurveyList.get(i).getStrComment()); //TB Comment
                            if (SurveyNumber.equals(""))
                                model.setSurveyNumber(SurveyNumberNew);
                            else
                                model.setSurveyNumber(SurveyNumber);
                            CustomerSurveyDetailsTableAdapter.insertAllSurvey(model);
                            break;

                        case "I":
                            model.setHeaderID(pkey);
                            model.setCusId(customerSurveyList.get(i).getCus_ID());
                            model.setTransactionId(transaction_id);
                            model.setQuestion_ID(customerSurveyList.get(i).getQsm_ID());
                            if(languageManager.getLang().equals("en")){
                                model.setQuestion(customerSurveyList.get(i).getQuestion());}
                            else{
                                model.setQuestion(customerSurveyList.get(i).getQuestion_Arabic());
                            }
                            model.setQorder(customerSurveyList.get(i).getQuestionOrder());
                            model.setQtype(customerSurveyList.get(i).getTypeID());
                            model.setSrm_ID(customerSurveyList.get(i).getSrm_ID());
                            model.setRemark(customerSurveyList.get(i).getStrComment()); //TB Comment
                            if (SurveyNumber.equals(""))
                                model.setSurveyNumber(SurveyNumberNew);
                            else
                                model.setSurveyNumber(SurveyNumber);
                            CustomerSurveyDetailsTableAdapter.insertAllSurvey(model);

                            for (int j = 0; j < customerSurveyList.get(i).getCaptureImageArrayLists().size(); j++) {
                                if (customerSurveyList.get(i).getCaptureImageArrayLists().get(j).getImage() != null &&
                                        customerSurveyList.get(i).getCaptureImageArrayLists().get(j).getImage().getWidth() > 100) {
                                    CaptureImageSurveyDataModel modelimg = new CaptureImageSurveyDataModel();
                                    modelimg.setHeaderid(pkey);
                                    modelimg.setTransactionId(transaction_id);
                                    modelimg.setSrmId(customerSurveyList.get(i).getSrm_ID());
                                    modelimg.setCustId(customerID);
                                    modelimg.setQid(customerSurveyList.get(i).getQsm_ID());
                                    ByteArrayOutputStream streams = new ByteArrayOutputStream();
                                    customerSurveyList.get(i).getCaptureImageArrayLists().get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, streams);
                                    byte[] byteArrays = streams.toByteArray();
                                    modelimg.setImage(byteArrays);
                                    if (SurveyNumber.equals(""))
                                        modelimg.setSurveyNumber(SurveyNumberNew);
                                    else
                                        modelimg.setSurveyNumber(SurveyNumber);
                                    CaptureImageSurveyTableAdapter.insertAllCaptureImage(modelimg);
                                }
                            }
                            break;

                        case "V":
                            model.setHeaderID(pkey);
                            model.setCusId(customerSurveyList.get(i).getCus_ID());
                            model.setTransactionId(transaction_id);
                            model.setQuestion_ID(customerSurveyList.get(i).getQsm_ID());
                            if(languageManager.getLang().equals("en")){
                                model.setQuestion(customerSurveyList.get(i).getQuestion());}
                            else{
                                model.setQuestion(customerSurveyList.get(i).getQuestion_Arabic());
                            }
                            model.setQorder(customerSurveyList.get(i).getQuestionOrder());
                            model.setQtype(customerSurveyList.get(i).getTypeID());
                            model.setSrm_ID(customerSurveyList.get(i).getSrm_ID());
                            model.setRemark(customerSurveyList.get(i).getStrComment()); //TB Comment
                            if (SurveyNumber.equals(""))
                                model.setSurveyNumber(SurveyNumberNew);
                            else
                                model.setSurveyNumber(SurveyNumber);
                            CustomerSurveyDetailsTableAdapter.insertAllSurvey(model);

                            for (int j = 0; j < customerSurveyList.get(i).getCaptureVideoArrayLists().size(); j++) {
                                String videoPath = customerSurveyList.get(i).getCaptureVideoArrayLists().get(j).getVideoPath();
                                if (videoPath != null && !videoPath.isEmpty()) {
                                    CaptureVideoSurveyDataModel modelimg = new CaptureVideoSurveyDataModel();
                                    modelimg.setHeaderid(pkey);
                                    modelimg.setTransactionId(transaction_id);
                                    modelimg.setSrmId(customerSurveyList.get(i).getSrm_ID());
                                    modelimg.setCustId(customerID);
                                    modelimg.setQid(customerSurveyList.get(i).getQsm_ID());
                                    modelimg.setVideoPath(videoPath);
                                    if (SurveyNumber.equals(""))
                                        modelimg.setSurveyNumber(SurveyNumberNew);
                                    else
                                        modelimg.setSurveyNumber(SurveyNumber);
                                    CaptureVideoSurveyTableAdapter.insertAllCaptureImage(modelimg);
                                }
                            }
                            break;

                        case "A":
                            model.setHeaderID(pkey);
                            model.setCusId(customerSurveyList.get(i).getCus_ID());
                            model.setTransactionId(transaction_id);
                            model.setQuestion_ID(customerSurveyList.get(i).getQsm_ID());
                            if(languageManager.getLang().equals("en")){
                                model.setQuestion(customerSurveyList.get(i).getQuestion());}
                            else{
                                model.setQuestion(customerSurveyList.get(i).getQuestion_Arabic());
                            }
                            model.setQorder(customerSurveyList.get(i).getQuestionOrder());
                            model.setQtype(customerSurveyList.get(i).getTypeID());
                            model.setSrm_ID(customerSurveyList.get(i).getSrm_ID());
                            model.setRemark(customerSurveyList.get(i).getStrComment()); //TB Comment
                            if (SurveyNumber.equals(""))
                                model.setSurveyNumber(SurveyNumberNew);
                            else
                                model.setSurveyNumber(SurveyNumber);
                            CustomerSurveyDetailsTableAdapter.insertAllSurvey(model);

                            for (int j = 0; j < customerSurveyList.get(i).getCaptureAudioArrayLists().size(); j++) {
                                String audioPath = customerSurveyList.get(i).getCaptureAudioArrayLists().get(j).getAudioPath();
                                if (audioPath != null && !audioPath.isEmpty()) {
                                    CaptureAudioSurveyDataModel modelimg = new CaptureAudioSurveyDataModel();
                                    modelimg.setHeaderid(pkey);
                                    modelimg.setTransactionId(transaction_id);
                                    modelimg.setSrmId(customerSurveyList.get(i).getSrm_ID());
                                    modelimg.setCustId(customerID);
                                    modelimg.setQid(customerSurveyList.get(i).getQsm_ID());
                                    modelimg.setAudioPath(audioPath);
                                    if (SurveyNumber.equals(""))
                                        modelimg.setSurveyNumber(SurveyNumberNew);
                                    else
                                        modelimg.setSurveyNumber(SurveyNumber);
                                    CaptureAudioSurveyTableAdapter.insertAllCaptureImage(modelimg);
                                }
                            }
                            break;


                        case "DD":
                            model.setHeaderID(pkey);
                            model.setCusId(customerSurveyList.get(i).getCus_ID());
                            model.setTransactionId(transaction_id);
                            model.setQuestion_ID(customerSurveyList.get(i).getQsm_ID());
                            if(languageManager.getLang().equals("en")){
                                model.setQuestion(customerSurveyList.get(i).getQuestion());}
                            else{
                                model.setQuestion(customerSurveyList.get(i).getQuestion_Arabic());
                            }
                            model.setQorder(customerSurveyList.get(i).getQuestionOrder());
                            model.setQtype(customerSurveyList.get(i).getTypeID());
                            model.setSrm_ID(customerSurveyList.get(i).getSrm_ID());
                            model.setAnswer_ID(GetAnswerValueDDID(customerSurveyList.get(i).getSpinnerArrayLists()));
                            model.setAnswervalue(GetAnswerValueDD(customerSurveyList.get(i).getSpinnerArrayLists()));  //
                            model.setRemark(customerSurveyList.get(i).getStrComment()); //TB Comment
                            if (SurveyNumber.equals(""))
                                model.setSurveyNumber(SurveyNumberNew);
                            else
                                model.setSurveyNumber(SurveyNumber);
                            CustomerSurveyDetailsTableAdapter.insertAllSurvey(model);
                            break;

                    }
                }
                if (SurveyNumber.equals(""))
                    RouteTableAdapter.UpdateSurveySequence();

                Toast.makeText(this, getString(R.string.Saved_Successfully), Toast.LENGTH_SHORT).show();
                finish();
            }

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
                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                                startActivityForResult(takePictureIntent, 101);
                            }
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


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        LoginSharedPref.setDropdownopen("N");
        super.onActivityResult(requestCode, resultCode, data);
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
//                        myBitmap = rotateImage(myBitmap, 90);
                        CaptureImageArrayList cmodel = new CaptureImageArrayList();
//                        cmodel.setImage(myBitmap);
                        cmodel.setImage(rotatedBitmap);
                        (customerSurveyList.get(parentPostion).getCaptureImageArrayLists()).add(cmodel);
//                        checkDuplicateData();
//                        surveyUpdateAdapter.updateList(customerSurveyList);
                        surveyUpdateAdapter.notifyItemChanged(parentPostion);

                    }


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
//
                        CaptureImageArrayList model = new CaptureImageArrayList();;
                        model.setImage(bitmap);
                        (customerSurveyList.get(parentPostion).getCaptureImageArrayLists()).add(model);
                        //  checkDuplicateData();
//                        surveyUpdateAdapter.updateList(customerSurveyList);

                        surveyUpdateAdapter.notifyItemChanged(parentPostion);
                        // surveyUpdateAdapter.notifyItemChanged(parentPostion);
//
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                else {
                    setResultCancelled();
                }
            }
            break;

//            case 103:{
//                {
//                    if (resultCode == RESULT_OK) {
//
//                        File videoFile = new File(currentVideoPath);
//                        if (videoFile.exists()) {
//                            String videoPath = videoFile.getAbsolutePath();
//                            CaptureVideoArrayList videoModel = new CaptureVideoArrayList();
//                            videoModel.setVideoPath(videoPath);
//                            customerSurveyList.get(parentPostion).getCaptureVideoArrayLists().add(videoModel);
//                        //    surveyUpdateAdapter.notifyItemChanged(parentPostion);
//                          // checkDuplicateData();
////                            surveyUpdateAdapter.updateList(customerSurveyList);
//
//                            surveyUpdateAdapter.notifyItemChanged(parentPostion);
//                          //  surveyUpdateAdapter.notifyDataSetChanged();
//                        } else {
//                            Log.e("Video Capture", "Video file not found.");
//                        }
//
//
//                        // Since we specified EXTRA_OUTPUT, data.getData() might be null
////                       Uri videoUri = data != null ? data.getData() : null;
////
////                       // In case data.getData() is null, use the videoUri provided in the intent
////                       if (videoUri != null) {
////                           String videoPath = getVideoPathFromUri(videoUri);
////                           // Handle the video path here, e.g., display or save it
////                       } else {
////                           // If data is still null, handle it by using the saved file path from EXTRA_OUTPUT
////                           File videoFile = new File(currentVideoPath);  // You can save the path during dispatch
////                           if (videoFile.exists()) {
////                               String videoPath = videoFile.getAbsolutePath();
////                               CaptureVideoArrayList videoModel = new CaptureVideoArrayList();
////                            videoModel.setVideoPath(videoPath);  // Save the video path (or URI)
////                            customerSurveyList.get(parentPostion).getCaptureVideoArrayLists().add(videoModel);
////                           // surveyUpdateAdapter.notifyItemChanged(parentPostion);
////                            surveyUpdateAdapter.notifyDataSetChanged();
////                               // Handle the video path here
////                           } else {
////                               Log.e("Video Capture", "Video file not found.");
////                           }
////                       }
//                    } else {
//                        // Video capture failed or user cancelled
//                        Log.e("Video Capture", "Failed to capture video.");
//                    }
//                    break;
//                }
//            }



            case 103: {
                if (resultCode == RESULT_OK) {
                    Log.d("VideoCapture", "Video capture successful");
                    
                    // IMPORTANT: Check currentVideoPath FIRST because some Android devices
                    // return a data URI even when we specify EXTRA_OUTPUT for camera capture
                    if (currentVideoPath != null && !currentVideoPath.isEmpty()) {
                        // Video from camera - use currentVideoPath
                        Log.d("VideoCapture", "Processing video from camera, currentVideoPath: " + currentVideoPath);
                        
                        File videoFile = new File(currentVideoPath);
                        if (videoFile.exists()) {
                            String videoPath = videoFile.getAbsolutePath();
                            CaptureVideoArrayList videoModel = new CaptureVideoArrayList();
                            videoModel.setVideoPath(videoPath);
                            if (customerSurveyList != null && parentPostion >= 0 && parentPostion < customerSurveyList.size()) {
                                customerSurveyList.get(parentPostion).getCaptureVideoArrayLists().add(videoModel);
                                surveyUpdateAdapter.notifyItemChanged(parentPostion);
                                Toast.makeText(this, "Video recorded successfully", Toast.LENGTH_SHORT).show();
                                Log.d("VideoCapture", "Video added from camera: " + videoPath);
                            } else {
                                Toast.makeText(this, "Error: Invalid survey position", Toast.LENGTH_SHORT).show();
                                Log.e("VideoCapture", "Invalid position or survey list");
                            }
                        } else {
                            Toast.makeText(this, "Video file not found: " + currentVideoPath, Toast.LENGTH_LONG).show();
                            Log.e("Video Capture", "Video file not found: " + currentVideoPath);
                        }
                        // Clear currentVideoPath after processing
                        currentVideoPath = null;
                    } else if (data != null && data.getData() != null) {
                        // Video from gallery (only if currentVideoPath is null)
                        Log.d("VideoCapture", "Processing video from gallery");
                        Uri selectedVideoUri = data.getData();
                        String videoPath = getRealPathFromUri(selectedVideoUri);
                        
                        if (videoPath != null && !videoPath.isEmpty()) {
                            File videoFile = new File(videoPath);
                            if (videoFile.exists()) {
                                CaptureVideoArrayList videoModel = new CaptureVideoArrayList();
                                videoModel.setVideoPath(videoPath);
                                if (customerSurveyList != null && parentPostion >= 0 && parentPostion < customerSurveyList.size()) {
                                    customerSurveyList.get(parentPostion).getCaptureVideoArrayLists().add(videoModel);
                                    surveyUpdateAdapter.notifyItemChanged(parentPostion);
                                    Toast.makeText(this, "Video added from gallery", Toast.LENGTH_SHORT).show();
                                    Log.d("VideoCapture", "Video added from gallery: " + videoPath);
                                }
                            } else {
                                Toast.makeText(this, "Video file not found", Toast.LENGTH_SHORT).show();
                                Log.e("Video Gallery", "Selected video file not found: " + videoPath);
                            }
                        } else {
                            // On Android 10+, we might need to copy the file
                            Toast.makeText(this, "Unable to access video path", Toast.LENGTH_SHORT).show();
                            Log.e("Video Gallery", "Unable to get video path from URI: " + selectedVideoUri);
                        }
                    } else {
                        Toast.makeText(this, "Error: No video data received", Toast.LENGTH_SHORT).show();
                        Log.e("Video Capture", "No currentVideoPath and no data URI");
                    }
                } else {
                    Toast.makeText(this, "Video capture cancelled", Toast.LENGTH_SHORT).show();
                    Log.e("Video Capture", "Video capture or selection cancelled. Result code: " + resultCode);
                }
                break;
            }



            default:
                setResultCancelled();
        }

    }

    private String getRealPathFromUri(Uri uri) {
        String[] projection = { MediaStore.Video.Media.DATA };
        Cursor cursor = null;
        try {
            cursor = getContentResolver().query(uri, projection, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int columnIndex = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DATA);
                return cursor.getString(columnIndex);
            }
        } catch (Exception e) {
            Log.e("getRealPathFromUri", "Error: " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return null;
    }



    private void checkDuplicateData() {
//        Set<String> typeIdSet = new HashSet<>();
//        boolean hasDuplicate = false;
//
//        for (CustomerSurveyDataModel model : customerSurveyList) {
//            String typeId = model.getTypeID();
//            if (!typeIdSet.add(typeId)) {
//                hasDuplicate = true;
//                Log.d("DuplicateCheck", "Duplicate typeId found: " + typeId);
//                break;
//            }
//        }
//
//        if (hasDuplicate) {
//            Log.d("SurveyCheck", "Duplicate typeId exists");
//        } else {
//            Log.d("SurveyCheck", "All typeIds are unique");
//        }
        Set<String> seenTypeIds = new HashSet<>();
        List<CustomerSurveyDataModel> uniqueList = new ArrayList<>();

        for (CustomerSurveyDataModel model : customerSurveyList) {
            String typeId = model.getTypeID();
            if(typeId.equals("NTB")){
                seenTypeIds.add(typeId);
                uniqueList.add(model);
            }
            else {
                if (!seenTypeIds.contains(typeId)) {
                    seenTypeIds.add(typeId);
                    uniqueList.add(model); // Keep only first occurrence
                }
            }
        }

// Replace the original list with the filtered one
        customerSurveyList.clear();
        customerSurveyList.addAll(uniqueList);
        surveyUpdateAdapter.notifyItemChanged(parentPostion);

        surveyUpdateAdapter.notifyDataSetChanged();


    }


    public String getVideoPathFromUri(Uri videoUri) {
        String videoPath = null;

        // Check if the URI is of type "content"
        if (videoUri.getScheme().equals("content")) {
            String[] projection = { MediaStore.Video.Media.DATA };
            Cursor cursor = getContentResolver().query(videoUri, projection, null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                int columnIndex = cursor.getColumnIndex(MediaStore.Video.Media.DATA);
                videoPath = cursor.getString(columnIndex);
                cursor.close();
            }
        }
        // For file URIs (direct file paths), we can simply return the path directly
        else if (videoUri.getScheme().equals("file")) {
            videoPath = videoUri.getPath();
        }

        return videoPath;
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

        if (String.valueOf(tag).equals("back")) {
            finish();
        } else if (String.valueOf(tag).equals("save")) {

            insertDataToDB();
        } else if (String.valueOf(tag).equals("finish")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {

        }
    }

    @Override
    public void captureImage(int parentPos, int childPos) {
        LoginSharedPref.setDropdownopen("N");
        AskPermission(parentPos, childPos,"P");
    }
    @Override
    public void captureVideo(int parentPos, int childPos) {
        LoginSharedPref.setDropdownopen("N");
        AskPermission(parentPos, childPos,"V");
    }
    @Override
    public void captureAudio(int parentPos, int childPos) {
        LoginSharedPref.setDropdownopen("N");
        AskPermission(parentPos, childPos,"A");
    }


    @Override
    public void showImage(int parentPos, int childPos) {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        (customerSurveyList.get(parentPos).getCaptureImageArrayLists()).get(childPos).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
    }


    @Override
    public void showVideo(int parentPos, int childPos) {
        ShowVideoDialogFragment showVideoDialogFragment = new ShowVideoDialogFragment();
        Bundle bundle = new Bundle();

        // Get the video path from the customerSurveyList
        String videoPath = customerSurveyList.get(parentPos)
                .getCaptureVideoArrayLists()
                .get(childPos)
                .getVideoPath();  // Get the video path

        bundle.putString("videoPath", videoPath);  // Pass the video path to the fragment
        showVideoDialogFragment.setArguments(bundle);  // Set arguments
        showVideoDialogFragment.show(getSupportFragmentManager(), "showVideo");

    }

    @Override
    public void showAudio(int parentPos, int childPos) {
        ShowAudioDialogFragment showVideoDialogFragment = new ShowAudioDialogFragment();
        Bundle bundle = new Bundle();

        // Get the video path from the customerSurveyList
        String videoPath = customerSurveyList.get(parentPos)
                .getCaptureAudioArrayLists()
                .get(childPos)
                .getAudioPath();  // Get the video path

        bundle.putString("videoPath", videoPath);  // Pass the video path to the fragment
        showVideoDialogFragment.setArguments(bundle);  // Set arguments
        showVideoDialogFragment.show(getSupportFragmentManager(), "showVideo");
    }

    @Override
    public void deleteImage(int parentPos, int childPos) {
        (customerSurveyList.get(parentPos).getCaptureImageArrayLists()).remove(childPos);
        surveyUpdateAdapter.notifyItemChanged(parentPos);
//        (customerSurveyList.get(parentPos).getCaptureVideoArrayLists()).remove(childPos);
//        surveyUpdateAdapter.notifyItemChanged(parentPos);
    }

    @Override
    public void deleteVideo(int parentPos, int childPos) {
        (customerSurveyList.get(parentPos).getCaptureVideoArrayLists()).remove(childPos);
        surveyUpdateAdapter.notifyItemChanged(parentPos);
    }

    @Override
    public void deleteAudio(int parentPos, int childPos) {
        (customerSurveyList.get(parentPos).getCaptureAudioArrayLists()).remove(childPos);
        surveyUpdateAdapter.notifyItemChanged(parentPos);
    }


    private void AskPermission(int parentPos, int childPos, String ch) {
        List<String> permissions = new ArrayList<>();
        permissions.add(Manifest.permission.CAMERA);
        permissions.add(Manifest.permission.RECORD_AUDIO);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions.add(Manifest.permission.READ_MEDIA_IMAGES);
            permissions.add(Manifest.permission.READ_MEDIA_VIDEO);
            permissions.add(Manifest.permission.READ_MEDIA_AUDIO);
        } else {
            permissions.add(Manifest.permission.READ_EXTERNAL_STORAGE);
            permissions.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }

        Dexter.withContext(this)
                .withPermissions(permissions)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            parentPostion = parentPos;
                            childPostion = childPos;
                            if (ch.equals("P"))
                                showImagePickerOptions(parentPos, childPos);
                            else if (ch.equals("V"))
                                showImagePickerOptionsVideo(parentPos, childPos);
                            else if (ch.equals("A"))
                                showAudioRecordDialog(parentPos, childPos);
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

    private void takeCameraImage(int parentPos, int childPos) {
        dispatchTakePictureIntent2();
    }
    private void takeVideo(int parentPos, int childPos) {
        dispatchTakeVideoIntent();
    }


    private void showImagePickerOptions(int parentPos, int childPos) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.Choose));
        String[] options = {getString(R.string.Camera), getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage(parentPos, childPos);
                    break;
                case 1:
                    chooseImageFromGallery(parentPos, childPos);
                    break;
                case 2:
                    chooseImageFromGallery(parentPos, childPos);
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }


    private android.widget.ProgressBar audioProgressBar;

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void showAudioRecordDialog(int parentPos, int childPos) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        parentPostion = parentPos;
        childPostion = childPos;
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_audio_record, null);
        builder.setView(dialogView);

        timerTextView = dialogView.findViewById(R.id.timerTextView);
        audioProgressBar = dialogView.findViewById(R.id.audioProgressBar); // Initialize the ProgressBar
        Button stopRecordingButton = dialogView.findViewById(R.id.stopRecordingButton);
        Button playAudioButtonInDialog = dialogView.findViewById(R.id.playAudioButtonInDialog);
        Button saveAudioButtonInDialog = dialogView.findViewById(R.id.SaveAudioButtonInDialog);
        audioProgressBar.setVisibility(View.GONE);
        audioRecordDialog = builder.create();
        audioRecordDialog.show();

        // Initialize state
        isRecording = true; // Assume recording starts when dialog is shown
        stopRecordingButton.setText("Stop Recording");
        if (checkPermissions())
            requestPermissions();

        playAudioButtonInDialog.setVisibility(View.GONE);
        saveAudioButtonInDialog.setVisibility(View.GONE);
        startAudioRecording();
        startTimer(); // Start the timer when recording starts

        saveAudioButtonInDialog.setOnClickListener(v -> {
            if (audioOutputFilePath != null && !audioOutputFilePath.isEmpty()) {
                // Save the audio file location in SharedPreferences
                CaptureAudioArrayList videoModel = new CaptureAudioArrayList();
                videoModel.setAudioPath(audioOutputFilePath);  // Save the video path (or URI)
                customerSurveyList.get(parentPostion).getCaptureAudioArrayLists().add(videoModel);
//                checkDuplicateData();
//                surveyUpdateAdapter.updateList(customerSurveyList);


                surveyUpdateAdapter.notifyItemChanged(parentPostion);
//                surveyUpdateAdapter.notifyDataSetChanged();

                // Optionally, show a toast or a message to indicate the file has been saved
                Toast.makeText(this, "Audio file location saved:\n" + audioOutputFilePath, Toast.LENGTH_LONG).show();
                audioRecordDialog.dismiss();
            } else {
                Toast.makeText(this, "No audio file found to save", Toast.LENGTH_SHORT).show();
            }



        });




        stopRecordingButton.setOnClickListener(v -> {
            if (isRecording) {
                stopAudioRecording();
                pauseTimer();
                stopRecordingButton.setText("Cancel");
                playAudioButtonInDialog.setVisibility(View.VISIBLE);
                saveAudioButtonInDialog.setVisibility(View.VISIBLE);
                isRecording = false;
            } else {
                audioRecordDialog.dismiss();
                // 💡 Null and state check before stopping
                if (mediaPlayer != null) {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.stop();
                    }
                    mediaPlayer.release();
                    mediaPlayer = null;
                }

                playAudioButtonInDialog.setVisibility(View.GONE);
            }


        });

        playAudioButtonInDialog.setOnClickListener(v -> playAudio());
    }
    private boolean checkPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_VIDEO) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_AUDIO) == PackageManager.PERMISSION_GRANTED;
        } else {
            return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
        }
    }

    private void requestPermissions() {
        // First request the normal runtime permissions
        ActivityCompat.requestPermissions(this, new String[]{
                Manifest.permission.CAMERA,
                Manifest.permission.RECORD_AUDIO,
                Manifest.permission.READ_MEDIA_IMAGES
        }, PERMISSION_REQUEST_CODE);

        // For Android 11 and above, handle MANAGE_EXTERNAL_STORAGE separately
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Check if the MANAGE_EXTERNAL_STORAGE permission is granted
            if (!Environment.isExternalStorageManager()) {
                // Direct the user to the settings page to manually enable the permission
                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
            }
        }
    }
    @TargetApi(Build.VERSION_CODES.N)
    @RequiresApi(api = Build.VERSION_CODES.N)
    private void startAudioRecording() {
        Log.d("AudioRecording", "startAudioRecording called");
        
        // Use app-specific storage for Android 10+ (no special permissions needed)
        // This will save to: /storage/emulated/0/Android/data/com.product.sfa/files/Music/
        File audioFolder = getExternalFilesDir(Environment.DIRECTORY_MUSIC);
        
        if (audioFolder == null) {
            Toast.makeText(this, "Failed to access storage", Toast.LENGTH_SHORT).show();
            Log.e("AudioRecording", "getExternalFilesDir returned null");
            return;
        }

        // Ensure the directory exists
        if (!audioFolder.exists()) {
            if (!audioFolder.mkdirs()) {
                Toast.makeText(this, "Failed to create audio folder", Toast.LENGTH_SHORT).show();
                Log.e("AudioRecording", "Failed to create directory: " + audioFolder.getAbsolutePath());
                return;
            }
        }

        // Generate a unique filename based on the current timestamp
        String timeStamp = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            timeStamp = new android.icu.text.SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        }
        String fileName = "audiofile_" + timeStamp + ".3gp";

        // Define the full file path for the audio file
        audioOutputFilePath = new File(audioFolder, fileName).getAbsolutePath();
        Log.d("AudioRecording", "Audio will be saved to: " + audioOutputFilePath);

        // Set up the MediaRecorder
        mediaRecorder = new MediaRecorder();
        mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
        mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
        mediaRecorder.setOutputFile(audioOutputFilePath);

        try {
            mediaRecorder.prepare();
            mediaRecorder.start();
            Toast.makeText(this, "Recording started", Toast.LENGTH_SHORT).show();
            Log.d("AudioRecording", "Recording started successfully");
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Recording failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("AudioRecording", "Recording failed: " + e.getMessage());
        } catch (IllegalStateException e) {
            e.printStackTrace();
            Toast.makeText(this, "MediaRecorder error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("AudioRecording", "IllegalStateException: " + e.getMessage());
        }
    }

    private void stopAudioRecording() {
        Log.d("AudioRecording", "stopAudioRecording called");
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
                mediaRecorder.release();
                mediaRecorder = null;
                Log.d("AudioRecording", "Recording stopped successfully. File saved to: " + audioOutputFilePath);
                Toast.makeText(this, "Recording stopped", Toast.LENGTH_SHORT).show();
            } catch (IllegalStateException e) {
                e.printStackTrace();
                Log.e("AudioRecording", "Error stopping recording: " + e.getMessage());
                Toast.makeText(this, "Error stopping recording", Toast.LENGTH_SHORT).show();
            }
        } else {
            Log.w("AudioRecording", "mediaRecorder is null, nothing to stop");
        }
    }

    private void playAudio() {
        if (audioOutputFilePath != null && !audioOutputFilePath.isEmpty()) {
            try {
                if (mediaPlayer == null) {
                    mediaPlayer = new MediaPlayer();
                } else {
                    mediaPlayer.reset();
                }

                mediaPlayer.setDataSource(audioOutputFilePath);
                mediaPlayer.prepare();
                mediaPlayer.start();
                audioProgressBar.setVisibility(View.VISIBLE);
                // Set the ProgressBar max to the duration of the audio
                audioProgressBar.setMax(mediaPlayer.getDuration());

                // Create a handler to update the ProgressBar
                final Handler progressHandler = new Handler();
                Runnable updateProgressRunnable = new Runnable() {
                    @Override
                    public void run() {
                        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                            audioProgressBar.setProgress(mediaPlayer.getCurrentPosition());
                            progressHandler.postDelayed(this, 100);
                        }
                    }
                };

                progressHandler.post(updateProgressRunnable);

                Toast.makeText(this, "Playing audio", Toast.LENGTH_SHORT).show();

                // Handle completion of audio playback
                mediaPlayer.setOnCompletionListener(mp -> {
                    progressHandler.removeCallbacks(updateProgressRunnable);
                    audioProgressBar.setProgress(0); // Reset progress bar after playback
                    Toast.makeText(this, "Playback finished", Toast.LENGTH_SHORT).show();
                });

            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Playback failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "No audio file found", Toast.LENGTH_SHORT).show();
        }
    }


    private void startTimer() {
        timerHandler = new Handler();
        startTime = System.currentTimeMillis();

        timerRunnable = new Runnable() {
            @Override
            public void run() {
                long elapsedMillis = System.currentTimeMillis() - startTime;
                int seconds = (int) (elapsedMillis / 1000);
                int minutes = seconds / 60;
                seconds = seconds % 60;

                // Update the timer TextView
                timerTextView.setText(String.format("%02d:%02d", minutes, seconds));

                // Calculate progress and update the ProgressBar
                int progress = (int) (elapsedMillis / (float) 10 * 100);
                audioProgressBar.setProgress(progress);

                timerHandler.postDelayed(this, 1000);
            }
        };
        timerHandler.post(timerRunnable);
    }


    private void pauseTimer() {
        if (timerHandler != null && timerRunnable != null) {
            timerHandler.removeCallbacks(timerRunnable);
        }
        audioProgressBar.setProgress(0); // Reset progress if needed
    }


    private void showImagePickerOptionsVideo(int parentPos, int childPos) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.Choose));
        String[] options = {getString(R.string.Take_Video), getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:


                    takeVideo(parentPos, childPos);
                    break;
                case 1:
                    chooseVideoFromGallery(parentPos, childPos);
                    break;

            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void chooseImageFromGallery(int parentPos, int childPos) {
        Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(pickPhoto, 102);
    }

    private void chooseVideoFromGallery(int parentPos, int childPos) {
        Intent pickVideo = new Intent(Intent.ACTION_PICK,
                MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
        pickVideo.setType("video/*");
        startActivityForResult(pickVideo, 103); // use a unique request code
    }


    //    private void dispatchTakeVideoIntent() {
//        Intent takeVideoIntent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
//
//        // Optional: Set maximum video duration (in seconds)
//        takeVideoIntent.putExtra(MediaStore.EXTRA_DURATION_LIMIT, 30); // 30 seconds max
//
//        // Optional: Set video quality (1 for high, 0 for low)
//        takeVideoIntent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1); // High quality
//
//        // Ensure there's a camera activity to handle the video capture intent
//        if (takeVideoIntent.resolveActivity(getPackageManager()) != null) {
//            // Create the File where the video should go
//            File videoFile = null;
//            try {
//                videoFile = createVideoFile();  // You need to implement createVideoFile()
//            } catch (IOException ex) {
//                Log.d("Video Capture", "Error occurred while creating the File: " + ex);
//            }
//
//            // Continue only if the File was successfully created
//            if (videoFile != null) {
//                Uri videoURI = FileProvider.getUriForFile(this,
//                        BuildConfig.APPLICATION_ID + ".fileprovider", videoFile);
//                takeVideoIntent.putExtra(MediaStore.EXTRA_OUTPUT, videoURI);
//                startActivityForResult(takeVideoIntent, 103);  // Request code for video capture
//            }
//        }
//    }
    private String currentVideoPath;  // Global variable to store the video file path

    private void dispatchTakeVideoIntent() {
        Log.d("VideoCapture", "dispatchTakeVideoIntent called");
        Intent takeVideoIntent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
        // Ensure there's an activity to handle the intent
        if (takeVideoIntent.resolveActivity(getPackageManager()) != null) {
            // Create a file to store the video
            File videoFile = null;
            try {
                videoFile = createVideoFile();  // Method to create a video file
                currentVideoPath = videoFile.getAbsolutePath();  // Store the file path
                Log.d("VideoCapture", "Video file created at: " + currentVideoPath);
            } catch (IOException e) {
                e.printStackTrace();
                Log.e("VideoCapture", "Error creating video file: " + e.getMessage());
                Toast.makeText(this, "Error creating video file", Toast.LENGTH_SHORT).show();
            }

            if (videoFile != null) {
                try {
                    Uri videoUri = FileProvider.getUriForFile(this, BuildConfig.APPLICATION_ID + ".fileprovider", videoFile);
                    takeVideoIntent.putExtra(MediaStore.EXTRA_OUTPUT, videoUri); // Save video to the provided URI
                    Log.d("VideoCapture", "Starting video capture with URI: " + videoUri);
                    startActivityForResult(takeVideoIntent, 103);  // Request code for video capture
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("VideoCapture", "Error with FileProvider: " + e.getMessage());
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            } else {
                Toast.makeText(this, "Failed to create video file", Toast.LENGTH_SHORT).show();
                Log.e("VideoCapture", "videoFile is null");
            }
        } else {
            Toast.makeText(this, "No camera app found", Toast.LENGTH_SHORT).show();
            Log.e("VideoCapture", "No app can handle video capture intent");
        }
    }

    private File createVideoFile() throws IOException {
        // Get the video file path, and use FileProvider to share the file with the camera app
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String videoFileName = "VIDEO_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        return File.createTempFile(videoFileName, ".mp4", storageDir);
    }



    // You need to create the video file just like you created the image file
//    private File createVideoFile() throws IOException {
//        // You can use a different directory or filename for video files
//        String videoFileName = "video_" + System.currentTimeMillis();
//        File storageDir = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
//        File videoFile = File.createTempFile(
//                videoFileName,  /* prefix */
//                ".mp4",         /* suffix */
//                storageDir      /* directory */
//        );
//        return videoFile;
//    }
//    private File createVideoFile() throws IOException {
//        // Get the video file path, and use FileProvider to share the file with the camera app
//        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//        String videoFileName = "VIDEO_" + timeStamp + "_";
//        File storageDir = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
//        return File.createTempFile(videoFileName, ".mp4", storageDir);
//    }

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
                startActivityForResult(takePictureIntent, 101);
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
}