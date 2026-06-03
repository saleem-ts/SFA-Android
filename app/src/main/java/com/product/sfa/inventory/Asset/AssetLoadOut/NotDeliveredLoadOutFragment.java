package com.product.sfa.inventory.Asset.AssetLoadOut;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.product.sfa.Asset.DeliverNewAsset.DeliverNewAssetUpdateFragment;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAsstLoadoutDataPHP;
import static com.product.sfa.utils.volley.Constants.InsAsstLoadoutDataTag;
import static com.product.sfa.utils.volley.Constants.InsAsstLoadoutDatakeys;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardKeys;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardPHP;
import static com.product.sfa.utils.volley.Constants.InsLoadOutCarryForwardTag;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusPHP;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusTag;

public class NotDeliveredLoadOutFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack ,CustomAlertDialog.OnAlertButtonClickListeners{


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    TextView tv_asset_code_label,tv_asset_name,tv_reference_label,tv_reference_value,tv_requested_on_label;
    Button btn_load_out,btn_carryfwd;
    View view;
    ImageView iv_close;
    private String Adh_id,Ast_id,Ast_Code,Ast_Name,Cus_Code,Cus_Name,CreatedDate,adh_DispatchNo,aah_SerialNumber,atm_ID,atm_SerialNo;
    private String mParam2;
    Context mContext;
    private NotDeliveredLoadOutFragment.OnAssetLoadInActionListener mListener;


    public ProgressBar progressBar;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }
    public void setOnAssetLoadInActionListener(NotDeliveredLoadOutFragment.OnAssetLoadInActionListener listener) {
        this.mListener = listener;
    }

    public NotDeliveredLoadOutFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static NotDeliveredLoadOutFragment newInstance(String param1, String param2) {
        NotDeliveredLoadOutFragment fragment = new NotDeliveredLoadOutFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {

            Ast_Code  = bundle.getString("asset_code");
            Ast_Name  = bundle.getString("asst_name");
            Cus_Code  = bundle.getString("cuscode");
            Cus_Name  = bundle.getString("cus_name");
            CreatedDate  = bundle.getString("CreatedDate");
            adh_DispatchNo  = bundle.getString("dispatchno");
            Ast_id  = bundle.getString("asst_id");
            Adh_id  = bundle.getString("adh_id");
            aah_SerialNumber  = bundle.getString("aah_SerialNumber");
            atm_ID  = bundle.getString("atm_ID");
            atm_SerialNo  = bundle.getString("atm_SerialNo");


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
        // Inflate the layout for this fragment
        view =  inflater.inflate(R.layout.fragment_loadout_not_delivered, container, false);


        tv_asset_code_label = view.findViewById(R.id.tv_asset_code);
        tv_asset_name = view.findViewById(R.id.tv_asset_name);
        tv_reference_label = view.findViewById(R.id.tv_ref_code);
        tv_reference_value = view.findViewById(R.id.tv_ref_name);
        tv_requested_on_label = view.findViewById(R.id.tv_date_time);
        btn_carryfwd = view.findViewById(R.id.btn_carry_forward);
        btn_load_out = view.findViewById(R.id.btn_load);
        iv_close = view.findViewById(R.id.iv_close);
        progressBar= new ProgressBar(mContext);

        tv_asset_code_label.setText(aah_SerialNumber);
        tv_asset_name.setText(Ast_Code +"-"+Ast_Name);
        tv_reference_label.setText(Cus_Code);
        tv_reference_value.setText(Cus_Name);
        tv_requested_on_label.setText(CreatedDate);
        listeners();
        return view;
    }
    private void listeners() {
        try{
        iv_close.setOnClickListener(v -> {
            dismiss();
        });
        btn_carryfwd.setOnClickListener(v -> {

            CarryForwardAssetLONDFragment newDialogFragment = new CarryForwardAssetLONDFragment();
            Bundle bundle1 = new Bundle();
            bundle1.putString("Ast_Code", Ast_Code);
            bundle1.putString("Ast_Name", Ast_Name);
            bundle1.putString("Cus_Code", Cus_Code);
            bundle1.putString("Cus_Name", Cus_Name);
            bundle1.putString("adh_DispatchNo", Adh_id);
            newDialogFragment.setArguments(bundle1);
            FragmentManager fragmentManager = getParentFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
//            newDialogFragment.show(transaction, "New_Dialog_Fragment");
            newDialogFragment.show(requireActivity().getSupportFragmentManager(), "ImageFragment");

            if (mListener != null) {
                mListener.onAssetLoadInActionCompleted();
            }
            dismiss();
        });

        btn_load_out.setOnClickListener(v -> {
            getApprovalStatus();
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void getApprovalStatus() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + InsAsstLoadoutDataPHP)
                    .setTag(InsAsstLoadoutDataTag)
                    .setKeys(InsAsstLoadoutDatakeys)
                    .setValues(new String[]{Ast_id,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"ND","","ND",adh_DispatchNo,LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode(),atm_ID, atm_SerialNo,""})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", UpdateAssetLoadInCompleteStatusTag);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
                    .setUrl(URLNEW + InsLoadOutCarryForwardPHP)
                    .setTag(InsLoadOutCarryForwardTag)
                    .setKeys(InsLoadOutCarryForwardKeys)
                    .setValues(new String[]{"0",LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),adh_DispatchNo,LoginSharedPref.getRotCompanyCode(),"R"})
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
        try
        {

        if (tag == Constants.InsAsstLoadoutDataTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                Toast.makeText(requireContext(), getResources().getString(R.string.something_went_wrong_please_try_again), Toast.LENGTH_SHORT).show();                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsAsstLoadoutDataJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {
                    if (res[0][0].contains("1")) {
                        if (progressBar != null && progressBar.isShowing() ) {
                            progressBar.dismiss();
                        }
                        Toast.makeText(requireContext(), getResources().getString(R.string.loadoutmsg), Toast.LENGTH_SHORT).show();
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
        else if (tag == Constants.InsLoadOutCarryForwardTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsLoadOutCarryForwardJson,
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

    public interface OnAssetLoadInActionListener {
        void onAssetLoadInActionCompleted();
    }
}