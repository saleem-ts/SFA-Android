package com.product.sfa.inventory.Asset.AssetLoadOut;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.product.sfa.Asset.Return.ReturnAssetUpdateFragment;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.InsAsstLoadoutDataPHP;
import static com.product.sfa.utils.volley.Constants.InsAsstLoadoutDataTag;
import static com.product.sfa.utils.volley.Constants.InsAsstLoadoutDatakeys;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusPHP;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInCompleteStatusTag;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusPHP;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusTag;

public class AssetLoadOutFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack ,CustomAlertDialog.OnAlertButtonClickListeners{


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    TextView tv_asset_code_label,tv_asset_name,tv_reference_label,tv_reference_value,tv_requested_on_label;
    Button btn_load_now,btn_carry_forward;
    View view;
    ImageView iv_close;
    private String Ast_Code,Ast_Name,Cus_Code,Cus_Name,CreatedDate,adh_DispatchNo,asst_id,aah_SerialNumber,atm_ID,atm_SerialNo,adh_id;
    private String mParam2;
    Context mContext;

    private AssetLoadOutFragment.OnAssetLoadInActionListener mListener;

    public void setOnAssetLoadInActionListener(AssetLoadOutFragment.OnAssetLoadInActionListener listener) {
        this.mListener = listener;
    }

    public ProgressBar progressBar;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    public AssetLoadOutFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static AssetLoadOutFragment newInstance(String param1, String param2) {
        AssetLoadOutFragment fragment = new AssetLoadOutFragment();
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
            asst_id  = bundle.getString("asst_id");
            aah_SerialNumber  = bundle.getString("aah_SerialNumber");
            atm_ID  = bundle.getString("atm_ID");
            atm_SerialNo  = bundle.getString("atm_SerialNo");
            adh_id  = bundle.getString("adh_id");


        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view =  inflater.inflate(R.layout.fragment_asset_load_out, container, false);


        tv_asset_code_label = view.findViewById(R.id.tv_asset_code);
        tv_asset_name = view.findViewById(R.id.tv_asset_title);
        tv_reference_label = view.findViewById(R.id.tv_ref_code);
        tv_reference_value = view.findViewById(R.id.tv_ref_name);
        tv_requested_on_label = view.findViewById(R.id.tv_date_time);
     //   btn_carry_forward = view.findViewById(R.id.btn_carry_forward);
        btn_load_now = view.findViewById(R.id.btn_load);
        iv_close = view.findViewById(R.id.iv_close);
        progressBar= new ProgressBar(mContext);

        tv_asset_code_label.setText(atm_SerialNo);
        tv_asset_name.setText(Ast_Code+ " | "+Ast_Name);
        tv_reference_label.setText(Cus_Code);
        tv_reference_value.setText(Cus_Name);
        tv_requested_on_label.setText(CreatedDate);
        listeners();
        return view;
    }
    private void listeners() {
        iv_close.setOnClickListener(v -> {
            dismiss();
        });
//        btn_carry_forward.setOnClickListener(v -> {
//            AssetLoadOutCarryForwardFragment assetLoadoutFragment = new AssetLoadOutCarryForwardFragment();
//            Bundle bundle = new Bundle();
//            bundle.putString("Ast_Code", Ast_Code);
//            bundle.putString("Ast_Name", Ast_Name);
//            bundle.putString("Cus_Code", Cus_Code);
//            bundle.putString("Cus_Name", Cus_Name);
//            bundle.putString("adh_DispatchNo", adh_DispatchNo);
//            assetLoadoutFragment.setArguments(bundle);
//            assetLoadoutFragment.show(getParentFragmentManager(), "ImageFragment");
//        });
        btn_load_now.setOnClickListener(v -> {
            getApprovalStatus();
        });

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

    private void getApprovalStatus() {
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
                 //   .setValues(new String[]{asst_id,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"RTN","","RTN",adh_DispatchNo,LoginSharedPref.getUsrId()})
                    .setValues(new String[]{asst_id,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"RTN","","RTN",adh_DispatchNo,"",LoginSharedPref.getRotCompanyCode(),atm_ID, atm_SerialNo,adh_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", UpdateAssetLoadInCompleteStatusTag);
        }
    }


    //    private void insLoadOut() {
//        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
//        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
//            new CustomVolleyRequest.Builder()
//                    .with(mContext)
//                    .setUrl(URLNEW + InsAsstLoadoutDataPHP)
//                    .setTag(InsAsstLoadoutDataTag)
//                    .setKeys(InsAsstLoadoutDatakeys)
//                    .setValues(new String[]{adh_ast_ID,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"NP","","",adh_DispatchNo,""})
//                    .setListener(this)
//                    .setLogfile(true)
//                    .start();
//        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok), "", InsAsstLoadoutDataTag);
//        }
//    }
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

        if (tag == Constants.InsAsstLoadoutDataTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                Toast.makeText(requireContext(), getResources().getString(R.string.something_went_wrong_please_try_again), Toast.LENGTH_SHORT).show();
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsAsstLoadoutDataJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {
                    if (res[0][0].contains("1")) {
                        if (progressBar != null && progressBar.isShowing() ) {
                            progressBar.dismiss();
                        }
                        if (mListener != null) {
                            mListener.onAssetLoadInActionCompleted();
                        }
                        Toast.makeText(requireContext(), getResources().getString(R.string.loadoutmsgretrn), Toast.LENGTH_SHORT).show();
                        dismiss();

                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                "OK", "", "");
                    }

                }
                if (progressBar != null && progressBar.isShowing() ) {
                    progressBar.dismiss();
                }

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