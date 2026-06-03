package com.product.sfa.customer.newCustomerList;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;

import java.util.ArrayList;
import java.util.List;

public class AssignedSurveyListAdapter extends RecyclerView.Adapter<AssignedSurveyListAdapter.ViewHolderItem>
        implements CustomAlertDialog.OnAlertButtonClickListeners{
    private List<CustomerSurveyDataModel> surveyArrayLists;
    private Context cContext;
    DynamicListener listener;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    public AssignedSurveyListAdapter(Context cContext, List<CustomerSurveyDataModel> surveyArrayLists) {
        this.surveyArrayLists = surveyArrayLists;
        this.cContext = cContext;
        listener = (DynamicListener) cContext;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        languageManager = new LanguageManager(cContext);

    }

    @Override
    public AssignedSurveyListAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.survey_design_adapter, parent, false);
        return new AssignedSurveyListAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(AssignedSurveyListAdapter.ViewHolderItem holder, int position) {
        CustomerSurveyDataModel list = surveyArrayLists.get(position);
        try {
            holder.tvsurveyName.setText(list.getSrm_Name());
            holder.tvSurveyCode.setText(list.getSurveynumber());
            if ("Y".equals(list.getStatus())) {
                holder.tvDone.setVisibility(View.VISIBLE);
                holder.tvPending.setVisibility(View.GONE);
                DateTimeModel dateTimeModel = new DateTimeModel();
//            dateTimeModel.setValue(list.getDate());
//            dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
//            dateTimeModel.setToFormat("dd MMM yyyy");
//            DateTimeModel dateTimeModel2 = new DateTimeModel();
//            dateTimeModel2.setValue(list.getTime());
//            dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
//            dateTimeModel2.setToFormat("HH.mm");
//            holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
//            holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
//
//            holder.tvSurveyTime.setText(list.getSurveynumber());
            } else {
                holder.tvPending.setVisibility(View.VISIBLE);
                holder.tvDone.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    @Override
    public int getItemCount() {
        return surveyArrayLists.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public class ViewHolderItem extends RecyclerView.ViewHolder {
        ImageView iv_img;
        RelativeLayout rlParent;
        ImageView ivDoneImg;
        TextView tvsurveyName,tvSurveyTime,tvPending,tvDone,tvSurveyCode;
        public ViewHolderItem(View view) {

            super(view);
            tvsurveyName = itemView.findViewById(R.id.tv_surveytitle);
            tvSurveyTime = itemView.findViewById(R.id.tv_surveytime);
            tvDone = itemView.findViewById(R.id.tv_done);
            tvPending = itemView.findViewById(R.id.tv_pending);
            rlParent = itemView.findViewById(R.id.rlparent);
            tvSurveyCode = itemView.findViewById(R.id.tv_survey_code);
        }
    }
    public void updateList(ArrayList<CustomerSurveyDataModel> list) {
        surveyArrayLists = list;
        notifyDataSetChanged();

    }
}
