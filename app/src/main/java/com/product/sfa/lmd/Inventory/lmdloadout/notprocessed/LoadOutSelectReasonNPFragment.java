package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadOutSelectReasonNPFragment extends DialogFragment {

    LoadOutSelectReasonNPFragmentListener listener;
    ImageView ivClose, ivItem;
    View view;
    TextView tvItemCode, tvItemName, tvItemUom, tvItemPrice;
    Context mContext;
    String reasonId, itemCode, pos;
    private ArrayList<SpinnerDataModel> schList;
    SpinnerAdapter schAdapter;
    ArrayList<SpinnerDataModel> sectionList;
    private Spinner reasonSpinner;
    Button btnCancel, btnconfirm;
    TextView tvOldReason;
    String sPos;
    int spPos;
    LanguageManager languageManager;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        ReasonTableAdapter.init(context);

        listener = (LoadOutSelectReasonNPFragmentListener) context;
        languageManager = new LanguageManager(mContext);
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

        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_load_out_select_reason_np, container, false);
        // return inflater.inflate(R.layout.fragment_load_out_select_reason, container, false);
        Bundle bundle = getArguments();
        if (bundle != null) {
            // image = bundle.getString("image")
            pos = bundle.getString("pos");
            sPos = bundle.getString("reasonIdNew");
        }
        cast(view);
        initView();
        listeners();
        return view;

    }

    private void cast(View view) {
        reasonSpinner = view.findViewById(R.id.sp_schedule);
        btnCancel = view.findViewById(R.id.btn_cancel);
        btnconfirm = view.findViewById(R.id.btn_confirm);
        sectionList = new ArrayList<SpinnerDataModel>();
    }

    private void initView() {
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
            if (languageManager.getLang().equals("en")) {
                data.setName(location.get(i).getReason());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(location.get(i).getArabicReason());
            }

            if (sPos.equals(location.get(i).getId())) {
                spPos = i + 1;
            }
            sectionList.add(data);
        }

        schAdapter = new SpinnerAdapter(mContext, sectionList);
        reasonSpinner.setAdapter(schAdapter);

        reasonSpinner.setSelection((spPos));
    }

    private void listeners() {
        btnconfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                listener.Confirm(sectionList.get(reasonSpinner.getSelectedItemPosition()).getId(), pos);
                dismiss();


//                showAlertDialog("", "Do you want to carry forward", getString(R.string.yes), getString(R.string.no), "Confirm", null);
            }
        });
        btnCancel.setOnClickListener(v -> {
            dismiss();
        });
    }


    public interface LoadOutSelectReasonNPFragmentListener {

        void Confirm(String Reason, String Pos);

    }

}