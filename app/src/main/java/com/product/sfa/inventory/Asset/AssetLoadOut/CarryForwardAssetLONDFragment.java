
package com.product.sfa.inventory.Asset.AssetLoadOut;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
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

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardKeys;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardPHP;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardTag;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusPHP;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusTag;

public class CarryForwardAssetLONDFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack ,CustomAlertDialog.OnAlertButtonClickListeners{


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    TextView tv_asset_code_label,tvDate,tv_asset_name,tv_reference_label,tv_reference_value,tv_requested_on_label;
    Button btn_load_now,btn_reject;
    View view;
    ImageView iv_close;
    private String Ast_Code,Ast_Name,Cus_Code,Cus_Name,CreatedDate,adh_DispatchNo;
    private String mParam2;
    Context mContext;
    CardView cvDate;
    public ProgressBar progressBar;
    private CarryForwardAssetLONDFragment.OnAssetLoadInActionListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        try{
        super.onAttach(context);
        this.mContext = context;
        if (context instanceof CarryForwardAssetLONDFragment.OnAssetLoadInActionListener) {
            mListener = (CarryForwardAssetLONDFragment.OnAssetLoadInActionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnAssetLoadInActionListener");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public CarryForwardAssetLONDFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static CarryForwardAssetLONDFragment newInstance(String param1, String param2) {
        CarryForwardAssetLONDFragment fragment = new CarryForwardAssetLONDFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {

            Ast_Code  = bundle.getString("Ast_Code");
            Ast_Name  = bundle.getString("Ast_Name");
            Cus_Code  = bundle.getString("Cus_Code");
            Cus_Name  = bundle.getString("Cus_Name");
            CreatedDate  = bundle.getString("CreatedDate");
            adh_DispatchNo  = bundle.getString("adh_DispatchNo");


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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        try{
        // Inflate the layout for this fragment
        view =  inflater.inflate(R.layout.fragment_asset_load_out_carry_forward, container, false);


        tv_asset_code_label = view.findViewById(R.id.tv_asset_code);
        tv_asset_name = view.findViewById(R.id.tv_asset_title);
        tv_reference_label = view.findViewById(R.id.tv_ref_code);
        tv_reference_value = view.findViewById(R.id.tv_ref_name);
        tv_requested_on_label = view.findViewById(R.id.tv_date_time);
        btn_reject = view.findViewById(R.id.btn_reject);
        btn_load_now = view.findViewById(R.id.btn_load);
        iv_close = view.findViewById(R.id.iv_close);
        cvDate = view.findViewById(R.id.cv_start_date_new_cus);
        tvDate = view.findViewById(R.id.tv_startdate_trade_license);
        progressBar= new ProgressBar(mContext);

      //  tv_asset_code_label.setText(Ast_Name);
        tv_asset_name.setText(Ast_Code);
        tv_reference_label.setText(Cus_Code);
        tv_reference_value.setText(Cus_Name);
        tv_requested_on_label.setText(CreatedDate);
        listeners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        return view;
    }
    private void listeners() {
        try{
        iv_close.setOnClickListener(v -> {
            dismiss();
        });
        btn_load_now.setOnClickListener(v -> {

            getRejectStatus();
        });
    //    btn_load_now.setOnClickListener(v -> {
        cvDate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
               //     fromdate = true;
                    showDatePickerDialog();
//                showDatePicker(tv_start_date, "start");
//                StartDate = String.valueOf(tv_start_date.getText());

                }
            });

      //  });

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + UpdateAssetLoadInCompleteStatusPHP)
                    .setTag(UpdateAssetLoadInCompleteStatusTag)
                    .setKeys(UpdateAssetLoadInCompleteStatusDataKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),adh_DispatchNo,LoginSharedPref.getRotCompanyCode(),"C"})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", UpdateAssetLoadInCompleteStatusTag);
        }
    }
    private void getRejectStatus() {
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
                    .setValues(new String[]{formattedDate,adh_DispatchNo,LoginSharedPref.getUsrId(), LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", UpdateAssetLoadInCompleteStatusTag);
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
                Toast.makeText(requireContext(), "Something went wrong. Please try again", Toast.LENGTH_SHORT).show();                progressBar.dismiss();
            } else {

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
                                "OK", "", "");
                    }

                }

                progressBar.dismiss();

            }
        }
        else if (tag == Constants.UpdateAssetLoadInStatusTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateAssetLoadInStatusJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {
                    if (res[0][0].contains("1")) {
                        if (progressBar != null && progressBar.isShowing() ) {
                            progressBar.dismiss();
                        }

                        dismiss();


                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                "OK", "", "");
                    }

                }

                progressBar.dismiss();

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

// Set min date to today (no past dates)
        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());

// Optional: max date can be set if needed
// Calendar maxCalendar = Calendar.getInstance();
// maxCalendar.add(Calendar.MONTH, 2);
// datePickerDialog.getDatePicker().setMaxDate(maxCalendar.getTimeInMillis());

// Optional: cancel listener to handle language reset


        datePickerDialog.setCancelable(false);
        datePickerDialog.show();

    }
    public interface OnAssetLoadInActionListener {
        void onAssetLoadInActionCompleted();
    }
}
