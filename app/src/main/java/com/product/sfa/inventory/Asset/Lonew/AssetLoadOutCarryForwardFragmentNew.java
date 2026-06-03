package com.product.sfa.inventory.Asset.Lonew;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardKeys;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardPHP;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardTag;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;


public class AssetLoadOutCarryForwardFragmentNew extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack ,CustomAlertDialog.OnAlertButtonClickListeners{


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    TextView tv_asset_code_label,tvDate,tv_asset_name,tv_requested_on_label;
    Button btn_load_now,btn_reject;
    View view;
    RelativeLayout iv_close;
    private String Ast_Code,Ast_Name,Cus_Code,Cus_Name,CreatedDate,adh_DispatchNo,adhID,aah_SerialNumber;
    private String mParam2;
    Context mContext;
    RelativeLayout cvDate;
    private AssetLoadOutCarryForwardFragmentNew.OnAssetLoadInActionListener mListener;

    public ProgressBar progressBar;
    public  LogFile logFile;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        if (context instanceof AssetLoadOutCarryForwardFragmentNew.OnAssetLoadInActionListener) {
            mListener = (AssetLoadOutCarryForwardFragmentNew.OnAssetLoadInActionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnAssetLoadInActionListener");
        }
    }

    public AssetLoadOutCarryForwardFragmentNew() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static AssetLoadOutCarryForwardFragmentNew newInstance(String param1, String param2) {
        AssetLoadOutCarryForwardFragmentNew fragment = new AssetLoadOutCarryForwardFragmentNew();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {

            Ast_Code  = bundle.getString("Ast_Code");
            Ast_Name  = bundle.getString("Ast_Name");
            Cus_Code  = bundle.getString("Cus_Code");
            Cus_Name  = bundle.getString("Cus_Name");
            CreatedDate  = bundle.getString("CreatedDate");
            adh_DispatchNo  = bundle.getString("adh_DispatchNo");
            adhID  = bundle.getString("adhID");
            aah_SerialNumber  = bundle.getString("aah_SerialNumber");


        }
    }
    @Override
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // 👇 bottom position
                window.setGravity(Gravity.BOTTOM);

                // 👇 slide animation
                window.setWindowAnimations(R.style.BottomDialogAnimation);

                // 👇 DULL EFFECT (Dimming)
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.7f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
            }
        }
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view =  inflater.inflate(R.layout.new_fragment_asset_load_out_carry_forward, container, false);


        tv_asset_code_label = view.findViewById(R.id.tv_asset_code);
        tv_asset_name = view.findViewById(R.id.tv_asset_title);
//        tv_reference_label = view.findViewById(R.id.tv_ref_code);
//        tv_reference_value = view.findViewById(R.id.tv_ref_name);
//        tv_requested_on_label = view.findViewById(R.id.tv_date_time);
//        btn_reject = view.findViewById(R.id.btn_reject);
        btn_load_now = view.findViewById(R.id.btn_load);
        iv_close = view.findViewById(R.id.rl_cancel);
        cvDate = view.findViewById(R.id.cv_start_date_new_cus);
        tvDate = view.findViewById(R.id.tv_startdate_trade_license);
        progressBar= new ProgressBar(mContext);
        logFile = new LogFile(mContext);


        tv_asset_code_label.setText(aah_SerialNumber);
        tv_asset_name.setText(Cus_Code + " - " + Cus_Name);
//        tv_reference_label.setText();
//        tv_reference_value.setText();
//        tv_requested_on_label.setText(CreatedDate);
        listeners();
        return view;
    }
    private void listeners() {
        try{
        iv_close.setOnClickListener(v -> {
            dismiss();
        });
        btn_load_now.setOnClickListener(v -> {

            insCarryForward();
        });
        cvDate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDatePickerDialog();

                }
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void insCarryForward() {
        String dateFromTextView = tvDate.getText().toString(); // e.g., "10 Jul 2025"
        String formattedDate ="";
        try {
            // Parse the date from TextView
            SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            Date parsedDate = inputFormat.parse(dateFromTextView);

            // Format to "yyyyMMdd"
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
            formattedDate = outputFormat.format(parsedDate); // Result: "20250710"

            // Now you can store/use formattedDate as needed
            Log.d("FormattedDate", formattedDate);

        } catch (ParseException e) {
            e.printStackTrace();
        }

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + InsLoadOutCarryForwardPHP)
                    .setTag(InsLoadOutCarryForwardTag)
                    .setKeys(InsLoadOutCarryForwardKeys)
                    .setValues(new String[]{formattedDate,adhID,LoginSharedPref.getUsrId(), LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", InsLoadOutCarryForwardPHP);
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        if (tag == Constants.InsLoadOutCarryForwardTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                Toast.makeText(requireContext(), mContext.getResources().getString(R.string.something_went_wrong_please_try_again), Toast.LENGTH_SHORT).show();
                if (progressBar != null && progressBar.isShowing() ) {
                    progressBar.dismiss();
                }            }
            else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsLoadOutCarryForwardJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {
                    if (res[0][0].contains("1")) {
                        if (progressBar != null && progressBar.isShowing() ) {
                            progressBar.dismiss();
                        }
                        Toast.makeText(requireContext(), getResources().getString(R.string.carryfwdmsg), Toast.LENGTH_SHORT).show();
                        if (mListener != null) {
                            mListener.onAssetLoadInActionCompleted();
                        }

                        dismiss();


                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                mContext.getResources().getString(R.string.ok), "", "");
                    }

                }
                if (progressBar != null && progressBar.isShowing() ) {
                    progressBar.dismiss();
                }
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case InsLoadOutCarryForwardTag: {
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsLoadOutCarryForwardTag);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
            break;
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void showDatePickerDialog() {
        // Initialize calendar to today
        Calendar calendar = Calendar.getInstance();

        calendar.add(Calendar.DAY_OF_MONTH, 1);


// Create a DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                getContext(), // use `this` if inside an Activity
                (view, year, month, dayOfMonth) -> {
                    // Format selected date
                    Calendar selectedDate = Calendar.getInstance();
                    selectedDate.set(year, month, dayOfMonth);
                    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

                    // Set selected date to tv_start_date
                    tvDate.setText(sdf.format(selectedDate.getTime()));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());




        datePickerDialog.setCancelable(false);
        datePickerDialog.show();

    }
    public interface OnAssetLoadInActionListener {
        void onAssetLoadInActionCompleted();
    }

}
