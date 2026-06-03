package com.product.sfa.settlement.payment;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.product.sfa.R;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;

import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.InsBankDetailsDataKeys;
import static com.product.sfa.utils.volley.Constants.InsBankDetailsPHP;
import static com.product.sfa.utils.volley.Constants.InsBankDetailsTag;


public class BankDetailsFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, DatePickerDialog.OnDateSetListener {
    private Button btnCancel, btnConfirm;
    Context mContext;
    private View view;
    CardView cvDate;
    private TextView tvTypeName,tvConfirm, tvBank, tvType, tvChequeNo, tvDateLabel, tvAmount, tvAmountRate, tvChequeDate;
    private EditText etChequeDetail;
    private Spinner spBank;
    LanguageManager languageManager;
    private ArCheckBoxClickListener listener;
    private String Bankid,id,chequeno,chequedate,type,amount, isPage,remarks;
    private FusedLocationProviderClient client;
    private ArrayList<SpinnerDataModel> bankNameList = new ArrayList<>();
    private SpinnerAdapter bankNameAdapter;
    private int selectedBankPosition = 0; // Default position
    ProgressBar progressBar;
    private LogFile logFile;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (ArCheckBoxClickListener) context;
    }

    @Override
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
    public void onDestroy() {
        listener = null;
        client = null;
        super.onDestroy();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_bank_details, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
        if (logFile == null)
            logFile = new LogFile(mContext);
        initializeViews();
        setListeners();
//        fontSizeAssign(screenTextSize);

        // Set spinner data
        setSpinnerCategory();

        tvTypeName.setText(type);
        etChequeDetail.setText(chequeno);
        tvAmountRate.setText(amount);
        setSpinnerValueById(Bankid);
        tvChequeDate.setText(chequedate);
        DateTimeModel dateModel = new DateTimeModel();
        String date = tvChequeDate.getText().toString();
        dateModel.setValue(date);
        dateModel.setFromFormat("dd MMM yy");
        dateModel.setToFormat("dd/MM/yy");
        //String s=DateTimeUtils.parseTwoDateFormats(dateModel);
        tvChequeDate.setText(DateTimeUtils.parseTwoDateFormats(dateModel));
        //tvChequeDate.setText(chequedate);
        return view;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerVisitStatusTableAdapter.init(mContext);
        BankListTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {

            Bankid = bundle.getString("bankid");
            id = bundle.getString("id");
            chequeno = bundle.getString("chequeno");
            chequedate = bundle.getString("chequedate");
            type = bundle.getString("type");
            amount = bundle.getString("amt");

        }
        progressBar = new ProgressBar(mContext);
        progressBar.setCancelable(false);
    }

    private void initializeViews() {
        btnCancel = view.findViewById(R.id.btn_cancel_confirm_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_confirm_fragment);
        tvConfirm = view.findViewById(R.id.tv_confirm);
        tvBank = view.findViewById(R.id.tv_bank);
        cvDate = view.findViewById(R.id.cv_reason_ar_detail);
        tvType = view.findViewById(R.id.tv_type);
        tvTypeName = view.findViewById(R.id.tv_type1);
        tvChequeNo = view.findViewById(R.id.tv_check_no_ar_detail);
        tvDateLabel = view.findViewById(R.id.tv_date_label);
        tvAmount = view.findViewById(R.id.tv_amount);
        tvAmountRate = view.findViewById(R.id.tv_amount_rate);
        tvChequeDate = view.findViewById(R.id.tv_cheque_date_ar_detail);
        etChequeDetail = view.findViewById(R.id.et_cheque_ar_Detail);
        spBank = view.findViewById(R.id.sp_bank);
        languageManager = new LanguageManager(mContext);

        // Initialize the default bank name
//        tvBank.setText(getResources().getString(R.string.Select_Bank));
    }



    private void sendBankDetails() {



        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if ( !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + InsBankDetailsPHP)
                    .setTag(InsBankDetailsTag)
                    .setKeys(InsBankDetailsDataKeys)
                    .setValues(new String[]{type, id,getChequeDate(),getBankID(),etChequeDetail.getText().toString(), LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(null)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", InsBankDetailsTag,"");
        }
    }

    private void setListeners() {
        btnConfirm.setOnClickListener(view -> {
           // listener.SaveData(etChequeDetail.getText().toString(), isPage);
           // dismiss();
            int pos = spBank.getSelectedItemPosition();
            if(pos==0){
//                Toast.makeText(getContext(), "Please select Bank", Toast.LENGTH_SHORT).show();
                showAlertDialog("", "Please select Bank",
                        getResources().getString(R.string.ok), "", "", "");

            }else {

                sendBankDetails();
            }
        });

        btnCancel.setOnClickListener(view -> dismiss());
        cvDate.setOnClickListener(v -> showDatePicker());

        spBank.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Update the UI with the selected bank name
                if (position > 0 && position < bankNameList.size()) {
                    String selectedBankName = bankNameList.get(position).getName();
//                    tvBank.setText(selectedBankName);
                    selectedBankPosition = position;
                } else {
//                    tvBank.setText(getResources().getString(R.string.Select_Bank));
                    selectedBankPosition = 0; // Reset to default
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
    }



//    private void showDatePicker() {
//        final Calendar calendar = Calendar.getInstance();
//        int year = calendar.get(Calendar.YEAR);
//        int month = calendar.get(Calendar.MONTH);
//        int day = calendar.get(Calendar.DAY_OF_MONTH);
//
//        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), (view, year1, month1, dayOfMonth) -> {
//            String selectedDate = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
//            tvChequeDate.setText(selectedDate);
//        }, year, month, day);
//
//        datePickerDialog.show();
//    }

    private void showDatePicker() {

        changeLanguage("en");

        Calendar gc = Calendar.getInstance();
        gc.add(Calendar.DATE, 1);
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                mContext,
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }

    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }


    private String getChequeDate() {
        DateTimeModel dateModel = new DateTimeModel();
        String date = tvChequeDate.getText().toString();
        dateModel.setValue(date);
        dateModel.setFromFormat("dd/MM/yy");
        dateModel.setToFormat("yyyyMMdd");
        return DateTimeUtils.parseTwoDateFormats(dateModel);
    }

    private void setSpinnerCategory() {
        bankNameList.clear(); // Clear previous data

        // Create a default option
        SpinnerDataModel defaultModel = new SpinnerDataModel();
        defaultModel.setName(getResources().getString(R.string.Select_Bank));
        defaultModel.setId("0");
        bankNameList.add(defaultModel);

        // Fetch bank list based on language
        String selectedLang = "en"; // Example: Replace with your logic to get selected language
        if (selectedLang.equals("en")) {
            bankNameList.addAll(BankListTableAdapter.getBankListMaster());
        } else if (selectedLang.equals("ar")) {
            bankNameList.addAll(BankListTableAdapter.getBankListMasterArabic());
        }

        // Create adapter and set it to the spinner
        if (getContext() != null) {
            bankNameAdapter = new SpinnerAdapter(getContext(), bankNameList);
            spBank.setAdapter(bankNameAdapter);
        }
    }


    private String getBankName() {
        int pos = spBank.getSelectedItemPosition();
        return bankNameList.get(pos).getName();
    }

    private String getBankID() {
        int pos = spBank.getSelectedItemPosition();
        return bankNameList.get(pos).getId();
    }

    private int getPositionById(String id) {
        for (int i = 0; i < bankNameList.size(); i++) {
            if (bankNameList.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1; // Return -1 if the ID is not found
    }

    private void setSpinnerValueById(String id) {
        int position = getPositionById(id);
        if (position != -1) {
            spBank.setSelection(position);
        }
    }

    private void fontSizeAssign(float i) {
        tvConfirm.setTextSize(i + 1);
        tvBank.setTextSize(i + 1);
        tvType.setTextSize(i + 1);
        tvChequeNo.setTextSize(i + 1);
        tvDateLabel.setTextSize(i + 1);
        tvAmount.setTextSize(i + 1);
        tvAmountRate.setTextSize(i + 1);
        tvChequeDate.setTextSize(i + 1);
        etChequeDetail.setTextSize(i + 2);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        // Handle positive button click in custom alert dialog (if any)
        if(tag=="updated")
        {
            listener.finish();
            dismiss();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        // Handle negative button click in custom alert dialog (if any)
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }
        String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                year, (month + 1), dayOfMonth);
        DateTimeModel model = new DateTimeModel();
        model.setValue(dateTime);
        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
        model.setToFormat("dd/MM/yy");
        String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
        tvChequeDate.setText(parsedDate);

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {

            case Constants.InsBankDetailsTag: {
                //int sup = (int) supplementary;
                try {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsAHVoidTag, null);
                    } else {

                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsBankDetailsJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            if (res[0][1].contains("1")) {
                                showAlertDialog("", res[0][2], getResources().getString(R.string.ok), "", "updated", null);

                            } else {
                                showAlertDialog("Alert", res[0][2], getResources().getString(R.string.ok), "", "", null);

                            }

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsBankDetailsPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
            break;


        }
    }


    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case InsBankDetailsTag:{
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsBankDetailsPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }


        }
    }
}
