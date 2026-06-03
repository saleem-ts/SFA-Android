package com.product.sfa.lmd.Inventory.lmdloadout;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class LoadOutSelectReasonFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners {

    LoadOutSelectReasonFragmentListener listener;
    ImageView ivClose, ivItem;
    View view;
    TextView tvItemCode, tvItemName, tvItemUom, tvItemPrice;
    Context mContext;
    String  reasonId,itemCode,pos;
    private ArrayList<SpinnerDataModel> schList;
    SpinnerAdapter schAdapter;
    ArrayList<SpinnerDataModel> sectionList;
    private Spinner reasonSpinner;
    Button cancel , btnconfirm;
    TextView tvOldReason;
    String sPos;
    int spPos;



    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        ReasonTableAdapter.init(context);

        listener = (LoadOutSelectReasonFragmentListener) context;
        //listener = (DetailsFragmentListener) context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.CENTER | Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }
    // TODO: Rename and change types and number of parameters

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        try{
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_load_out_select_reason2, container, false);
        // return inflater.inflate(R.layout.fragment_load_out_select_reason, container, false);
        Bundle bundle = getArguments();
        if (bundle != null) {
            // image = bundle.getString("image")
            reasonId = bundle.getString("reasonId");
            pos = bundle.getString("pos");
            sPos = bundle.getString("reasonIdNew");
        }
        cast(view);
        initView();
        listeners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

        return view;

    }

    private void cast(View view) {
        try{
        reasonSpinner = view.findViewById(R.id.sp_schedule);
        //  progressBar = new ProgressBar(mContext);
        //  ivClose = view.findViewById(R.id.iv_close);
        cancel = view.findViewById(R.id.btn_cancel);
        btnconfirm = view.findViewById(R.id.btn_confirm);
        tvOldReason = view.findViewById(R.id.tv_old_reason);
        sectionList = new ArrayList<SpinnerDataModel>();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initView() {
try{
        tvOldReason.setText(ReasonTableAdapter.getSingleReasonName(reasonId));
        sectionList.clear();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("RTN");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_reasons));
        sectionList.add(dataModel);
        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            data.setName(location.get(i).getReason());
            if(sPos.equals(location.get(i).getId())){
                spPos = i + 1;
            }
            sectionList.add(data);
        }

        schAdapter = new SpinnerAdapter(mContext, sectionList);
        reasonSpinner.setAdapter(schAdapter);

        reasonSpinner.setSelection((spPos));
} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
}

    }

    private void listeners() {
        try{
        btnconfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                listener.Confirm(sectionList.get(reasonSpinner.getSelectedItemPosition()).getId(),pos);
                dismiss();


//                showAlertDialog("", "Do you want to carry forward", getString(R.string.yes), getString(R.string.no), "Confirm", null);
            }
        });
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dismiss();


//                showAlertDialog("", "Do you want to carry forward", getString(R.string.yes), getString(R.string.no), "Confirm", null);
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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



    public interface LoadOutSelectReasonFragmentListener {

        void Confirm (String Reason,String Pos);

    }

}