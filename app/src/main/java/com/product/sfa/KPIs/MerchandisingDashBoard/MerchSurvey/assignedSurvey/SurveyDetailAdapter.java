package com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.FieldserviceKpi.AssetCheckBoxAdapter;
import com.product.sfa.KPIs.FieldserviceKpi.AssetRadioAdapter;
import com.product.sfa.R;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class SurveyDetailAdapter extends RecyclerView.Adapter<SurveyDetailAdapter.ViewHolderCustomer>{
    private Context context;
    private ArrayList<AssignedSurveyDatamodel> surveyList;
    private ArrayList<CheckBoxArrayList> optionList;
    private ArrayList<RadioButtonArrayList> radioList;
    String frompage;

    public SurveyDetailAdapter(Context cContext, ArrayList<AssignedSurveyDatamodel> surveyList, ArrayList<CheckBoxArrayList> optionList, ArrayList<RadioButtonArrayList> radioList) {
        this.context = cContext;
        this.surveyList = surveyList;
        this.optionList = optionList;
        this.radioList = radioList;
    }
    @NonNull
    @NotNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_detail, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final AssignedSurveyDatamodel model = surveyList.get(position);
        switch (model.getType()){
            case "TB": {
                holder.relTb.setVisibility(View.VISIBLE);
                holder.tvTb.setText(model.getQuestion());
                holder.etTb.setText(model.getAnswer());
            }
            break;
            case "NTB": {
                holder.relNtb.setVisibility(View.VISIBLE);
                holder.tvNtb.setText(model.getQuestion());
                holder.etNtb.setVisibility(View.VISIBLE);
                holder.etNtb.setText(model.getAnswer());
            }
            break;
            case "D": {
                holder.relDate.setVisibility(View.VISIBLE);
                holder.tvDate.setText(model.getQuestion());
                holder.etDate.setText(model.getAnswer());
            }
            break;
            case "MTB": {
                holder.relMtb.setVisibility(View.VISIBLE);
                holder.tvMtb.setText(model.getQuestion());
                holder.etMtb.setText(model.getAnswer());
            }
            break;
            case "CB": {
                holder.relCb.setVisibility(View.VISIBLE);
                holder.etCb.setVisibility(View.GONE);
                holder.tvCb.setText(model.getQuestion());
                LinearLayoutManager layoutManager = new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false);
                holder.rvCb.setLayoutManager(layoutManager);
                AssetCheckBoxAdapter assetCheckBoxAdapter = new AssetCheckBoxAdapter(context, model.getCheckList(),frompage);
                holder.rvCb.setAdapter(assetCheckBoxAdapter);
            }
            break;
            case "RB": {
                holder.relRb.setVisibility(View.VISIBLE);
                holder.tvRb.setText(model.getQuestion());
//                holder.etRb.setText(model.getAnswer());
                holder.etRb.setVisibility(View.GONE);
                LinearLayoutManager layoutManager = new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false);
                holder.rvRb.setLayoutManager(layoutManager);
                AssetRadioAdapter radioButtonAdapter = new AssetRadioAdapter(context, model.getRadioList(),frompage);
                holder.rvRb.setAdapter(radioButtonAdapter);
            }
            break;
            case "I": {
                holder.relImg.setVisibility(View.VISIBLE);
                holder.tvImg.setText(model.getQuestion());
                Picasso.get().load("http://sfa-muom.dev-ts.online/"+model.getAnswer()).into(holder.tvImgMand);
            }
            break;
            case "DD": {
                holder.relDd.setVisibility(View.VISIBLE);
                holder.tvDd.setText(model.getQuestion());
                holder.etDd.setText(model.getAnswer());
            }
            break;
            default:
                break;
        }
    }

    @Override
    public int getItemCount() {
        return surveyList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout relTb;
        TextView tvTb,etTb;

        RelativeLayout relNtb;
        TextView tvNtb,etNtb;

        RelativeLayout relDate;
        TextView tvDate, etDate;

        RelativeLayout relMtb;
        TextView tvMtb,etMtb;

        RelativeLayout relCb;
        TextView tvCb,etCb;
        RecyclerView rvCb;

        RelativeLayout relRb;
        TextView tvRb,etRb;
        RecyclerView rvRb;

        RelativeLayout relImg;
        TextView tvImg;
        ImageView tvImgMand;
        RecyclerView rvImg;

        RelativeLayout relDd;
        TextView tvDd,etDd;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            relTb = itemView.findViewById(R.id.rel_tb);
            etTb = itemView.findViewById(R.id.et_tb);
            tvTb = itemView.findViewById(R.id.tv_tb);

            relNtb = itemView.findViewById(R.id.rel_ntb);
            etNtb = itemView.findViewById(R.id.et_ntb);
            tvNtb = itemView.findViewById(R.id.tv_ntb);

            relDate = itemView.findViewById(R.id.rel_date);
            tvDate = itemView.findViewById(R.id.tv_date);
            etDate = itemView.findViewById(R.id.et_date);

            relMtb = itemView.findViewById(R.id.rel_mtb);
            etMtb = itemView.findViewById(R.id.et_mtb);
            tvMtb = itemView.findViewById(R.id.tv_mtb);

            relCb = itemView.findViewById(R.id.rel_cb);
            tvCb = itemView.findViewById(R.id.tv_cb);
            etCb = itemView.findViewById(R.id.et_cb);
            rvCb = itemView.findViewById(R.id.rv_cb);

            relRb = itemView.findViewById(R.id.rel_rb);
            tvRb = itemView.findViewById(R.id.tv_rb);
            etRb = itemView.findViewById(R.id.et_rb);
            rvRb = itemView.findViewById(R.id.rv_rb);

            relImg = itemView.findViewById(R.id.rel_img);
            tvImg = itemView.findViewById(R.id.tv_img);
            tvImgMand = itemView.findViewById(R.id.iv_img_back);

            relDd = itemView.findViewById(R.id.rel_dd);
            tvDd = itemView.findViewById(R.id.tv_dd);
            etDd = itemView.findViewById(R.id.et_dd);


        }
    }
    public void updateList(ArrayList<AssignedSurveyDatamodel> list){
        surveyList = list;
        notifyDataSetChanged();

    }
}
