package com.product.sfa.inventory.Asset;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.vanstock.VanstockRequestApprovalFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.AssetLoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusPHP;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusTag;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusPHP;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusTag;

public class AssetLoadInFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack ,CustomAlertDialog.OnAlertButtonClickListeners{


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    TextView tv_asset_code_label,tv_asset_name,tv_reference_label,tv_reference_value,tv_requested_on_label,tv_asset_SerialNo;
    Button btn_load_now,btn_reject;
    View view;
    ImageView iv_close;
    private String Ast_Code,Ast_Name,Cus_Code,Cus_Name,CreatedDate,adh_DispatchNo,pos,aah_SerialNumber;
    private String mParam2;
    Context mContext;
    AssetLoadInArrayList model;
    public ProgressBar progressBar;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    private OnAssetLoadInActionListener mListener;
   String reasonId= "";
    private boolean isFirstSelection = true;

    public void setOnAssetLoadInActionListener(OnAssetLoadInActionListener listener) {
        this.mListener = listener;
    }
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    public AssetLoadInFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static AssetLoadInFragment newInstance(String param1, String param2) {
        AssetLoadInFragment fragment = new AssetLoadInFragment();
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
        AssetLoadHeaderTableAdapter.init(mContext);

        if (bundle != null) {

            Ast_Code  = bundle.getString("Ast_Code");
            Ast_Name  = bundle.getString("Ast_Name");
            Cus_Code  = bundle.getString("Cus_Code");
            Cus_Name  = bundle.getString("Cus_Name");
            CreatedDate  = bundle.getString("CreatedDate");
            adh_DispatchNo  = bundle.getString("adh_DispatchNo");
            aah_SerialNumber  = bundle.getString("aah_SerialNumber");
            pos  = bundle.getString("pos");
            model = getArguments().getParcelable("model_data");

        }
    }
    @Override
    public void onStart() {
        super.onStart();

        if (getDialog() != null && getDialog().getWindow() != null) {
            Window window = getDialog().getWindow();

            // 🔥 THIS LINE IS CRITICAL
            window.getDecorView().setPadding(0, 0, 0, 0);

            DisplayMetrics metrics = new DisplayMetrics();
            requireActivity().getWindowManager()
                    .getDefaultDisplay().getMetrics(metrics);

            int width = (int) (metrics.widthPixels * 0.9);

            window.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
            window.setGravity(Gravity.CENTER);
        }
    }
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(
                    new ColorDrawable(Color.TRANSPARENT)
            );
        }

        return dialog;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view =  inflater.inflate(R.layout.fragment_asset_load_in, container, false);


        tv_asset_code_label = view.findViewById(R.id.tv_asset_code);
        tv_asset_name = view.findViewById(R.id.tv_asset_title);
        tv_reference_label = view.findViewById(R.id.tv_ref_code);
        tv_reference_value = view.findViewById(R.id.tv_ref_name);
        tv_requested_on_label = view.findViewById(R.id.tv_date_time);
        tv_asset_SerialNo = view.findViewById(R.id.tv_asset_serial_no);
        btn_reject = view.findViewById(R.id.btn_reject);
        btn_load_now = view.findViewById(R.id.btn_load);
        iv_close = view.findViewById(R.id.iv_close);
        sp_Reason = view.findViewById(R.id.sp_Reason);

        progressBar= new ProgressBar(mContext);

      //  tv_asset_code_label.setText(Ast_Name);
        tv_asset_name.setText(Ast_Code+" | "+Ast_Name);
        tv_reference_label.setText(Cus_Code);
        tv_reference_value.setText(Cus_Name);
        tv_requested_on_label.setText(CreatedDate);
        tv_asset_SerialNo.setText(aah_SerialNumber);
        reasonId = "0";
        btn_reject.setEnabled(false);
        btn_reject.setAlpha(0.4f);

        setSpinnerReason();
        listeners();
        return view;
    }
    private void listeners() {
        iv_close.setOnClickListener(v -> {
            dismiss();
        });
        btn_reject.setOnClickListener(v -> {

            getRejectStatus();
        });
        btn_load_now.setOnClickListener(v -> {
            getApprovalStatus();
        });
        sp_Reason.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Skip the first automatic callback
                if (isFirstSelection) {
                    isFirstSelection = false;
                    btn_reject.setEnabled(false);  // force disable
                    reasonId = "0";
                    return;
                }

                String selectedId = spReasonList.get(position).getId();

                if (!selectedId.equals("0")) {
                    // Valid item selected
                    btn_reject.setEnabled(true);
                    btn_reject.setAlpha(1f);     // Normal color

                    reasonId = selectedId;  // store the selected reason id
                } else {
                    // "Select reason" selected
                    btn_reject.setEnabled(false);
                    btn_reject.setAlpha(0.4f);
                    reasonId = "0";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                btn_reject.setEnabled(false);
                btn_reject.setAlpha(0.4f);
            }
        });

    }
    private void setSpinnerReason() {
        try {
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("ALD");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.rsn_rejection));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                data.setName(location.get(i).getReason());
                spReasonList.add(data);
            }
            spReasonAdapter = new SpinnerAdapter(mContext, spReasonList);
            sp_Reason.setAdapter(spReasonAdapter);
            sp_Reason.setSelection(0);

        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }


    }
    private int getIndex(Spinner spinner, String myString){
        for (int i=0;i<spinner.getCount();i++){
            //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
            if(spReasonList.get(i).getId().equals(myString)){
                return i;
            }
        }
        return 0;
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
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + UpdateAssetLoadInStatusPHP)
                    .setTag(UpdateAssetLoadInStatusTag)
                    .setKeys(UpdateAssetLoadInStatusDataKeys)
                    .setValues(new String[]{reasonId,LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),adh_DispatchNo,LoginSharedPref.getRotCompanyCode(),"R"})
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

        if (tag == Constants.UpdateAssetLoadInCompleteStatusTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateAssetLoadInCompleteStatusJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {
                    if (res[0][0].contains("1")) {
                        AssetLoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
                        if (progressBar != null && progressBar.isShowing() ) {
                            progressBar.dismiss();
                        }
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
                        if ( mListener!= null) {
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

    public interface OnAssetLoadInActionListener {
        void onAssetLoadInActionCompleted();
    }

}