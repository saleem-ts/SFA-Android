package com.product.sfa.sequence;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

public class SequenceActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rlBack,rlInvoice,rlOrder,rlReturn,rlAr,rlAdavance,rlRetDivider;
    TextView tvTitle,tvInvSeq,tvRetSeq,tvArSeq,tvAdvanceSeq,tvOrderSeq;
    Button btnSync;
    ProgressBar seqProgressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sequence);
        RouteTableAdapter.init(this);
        Cast();
        initValuesToViews();
        listners();
    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.sequence_numbers));
        if(LoginSharedPref.getRouteType().equals("OA")){
            rlOrder.setVisibility(View.VISIBLE);
            rlAr.setVisibility(View.VISIBLE);
            rlAdavance.setVisibility(View.VISIBLE);
            rlInvoice.setVisibility(View.INVISIBLE);
            rlReturn.setVisibility(View.GONE);
            rlRetDivider.setVisibility(View.GONE);
        }else if(LoginSharedPref.getRouteType().equals("OR")){
            rlOrder.setVisibility(View.VISIBLE);
            rlAr.setVisibility(View.VISIBLE);
            rlAdavance.setVisibility(View.VISIBLE);
            rlInvoice.setVisibility(View.INVISIBLE);
            rlReturn.setVisibility(View.GONE);
            rlRetDivider.setVisibility(View.GONE);
        } else if(LoginSharedPref.getRouteType().equals("SL")){
            rlOrder.setVisibility(View.INVISIBLE);
            rlAr.setVisibility(View.VISIBLE);
            rlAdavance.setVisibility(View.VISIBLE);
            rlInvoice.setVisibility(View.VISIBLE);
            rlReturn.setVisibility(View.VISIBLE);
        }
        int InvSeq = RouteTableAdapter.getInvSeq1();
        int retSeq = RouteTableAdapter.getReturnSeq1();
        int arSeq = RouteTableAdapter.getArSeq1();
        int advanceSeq = RouteTableAdapter.getAdvanceSeq1();
        int ordSeq = RouteTableAdapter.getOrderSeq1();
        tvInvSeq.setText(String.valueOf(InvSeq));
        tvRetSeq.setText(String.valueOf(retSeq));
        tvArSeq.setText(String.valueOf(arSeq));
        tvAdvanceSeq.setText(String.valueOf(advanceSeq));
        tvOrderSeq.setText(String.valueOf(ordSeq));
    }
    private void Cast() {
        inventView = findViewById(R.id.appbar);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvInvSeq = findViewById(R.id.tv_inv_seqNo);
        tvRetSeq = findViewById(R.id.tv_ret_seqNo);
        btnSync = findViewById(R.id.btn_sync);
        tvArSeq = findViewById(R.id.tv_ar_seqNo);
        tvAdvanceSeq = findViewById(R.id.tv_advance_seqNo);
        tvOrderSeq = findViewById(R.id.tv_order_seqNo);
        rlInvoice = findViewById(R.id.rl_sequence_inv);
        rlOrder = findViewById(R.id.rl_order_inv);
        rlReturn = findViewById(R.id.rl_retSeq);
        rlAr = findViewById(R.id.rl_ar_Seq);
        rlAdavance = findViewById(R.id.rl_advance_Seq);
        rlRetDivider = findViewById(R.id.divider1_activity);
        seqProgressBar = new ProgressBar(this);
    }
    private void listners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}