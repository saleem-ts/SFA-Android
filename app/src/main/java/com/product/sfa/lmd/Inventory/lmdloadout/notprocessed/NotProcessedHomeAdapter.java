package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotProcessedHomeAdapter extends RecyclerView.Adapter<NotProcessedHomeAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<LoadOutNPArrayList> customer_list;
    LanguageManager languageManager;



    public NotProcessedHomeAdapter(Context cContext, ArrayList<LoadOutNPArrayList> customer_list){
        this.cContext = cContext;
        this.customer_list = customer_list;
        languageManager = new LanguageManager(cContext);

    }


    @Override
    public NotProcessedHomeAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.loadin_home_recyclerview, parent, false);
        return new NotProcessedHomeAdapter.ViewHolderCustomer(view);

    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(NotProcessedHomeAdapter.ViewHolderCustomer holder, int position) {
        try{
        final LoadOutNPArrayList model = customer_list.get(position);
        holder.customer_id.setText(model.getDispatchNumber());
        if(languageManager.getLang().equals("en")) {
            holder.customer_name.setText(model.getCus_Code() + " - " + model.getCus_Name());
        }
        else{
            holder.customer_name.setText(model.getCus_Code() + " - " + model.getCus_NameArabic());
        }
        holder.customer_date.setText(model.getDate());
                holder.rl_customer_detail.setOnClickListener(view -> {
            LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
//            parcelable.setCustomerId(model.getCustomerId());
//            parcelable.setCustomerName(model.getCustomerName());
//            parcelable.setCusShortName(model.getCusShortName());
//            parcelable.setDispatchID(model.getDispatchID());
//            parcelable.setDispatchRefId(model.getDisPatchRefId());
//            parcelable.setOrd_ID(model.getOrd_ID());
//            parcelable.setOtyName(model.getOtyName());
//            parcelable.setDate(model.getDate());
//            parcelable.setStatus(model.getStatus());
//            parcelable.setNeedDownload(model.getNeedDownload());
//            parcelable.setDsp_DeliveryType(model.getDsp_DeliveryType());
//            parcelable.setDeliveyType(model.getDeliveyType());
//            parcelable.setPayMode(model.getPayMode());
//            parcelable.setTotalamount(model.getTotalamount());
//            parcelable.setTime(model.getTime());
//            parcelable.setDsp_id(model.getDsp_id());
//            parcelable.setReadyToLoadOut(model.getReadyToLoadOut());
//            parcelable.setEmpID(model.getEmpID());
////            parcelable.setIsCashPaid(model.getIsCashPaid());
//            parcelable.setLoadStatusUpdate(model.getLoadStatusManualUpdateFlag());

            Intent intent = new Intent(cContext, NotProcessedDetailActivity.class);
            intent.putExtra("dspID", model.getDsp_ID());
            intent.putExtra("customerId", model.getCus_ID());
            intent.putExtra("Cus_Code", model.getCus_Code());
            intent.putExtra("customerName", model.getCus_Name());
            intent.putExtra("shortCusName", model.getCus_Name());
            intent.putExtra("date", model.getDate());
            intent.putExtra("orderId", model.getOrd_ID());
            intent.putExtra("Dsp_ord_ID", model.getDsp_ord_ID());
            intent.putExtra("dispatchRefNo", model.getDispatchNumber());
            intent.putExtra("empID", model.getEmpID());
            intent.putExtra("status", model.getDsp_ID());
            intent.putExtra("dsp_DeliveryType", model.getDeliveryType());
            intent.putExtra("loadOutType", model.getReadyToLoadOut());
            intent.putExtra("Arcusname", model.getCus_NameArabic());
            cContext.startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
       return customer_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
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


    public static class ViewHolderCustomer extends RecyclerView.ViewHolder{

        Button customer_alphabet;
        TextView customer_name;
        TextView customer_id;
        TextView customer_number;
        TextView customer_date;
        TextView customer_time;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

//            customer_alphabet = itemView.findViewById(R.id.btn_customer_icon);
            customer_id = itemView.findViewById(R.id.tv_customer_id);
            customer_name = itemView.findViewById(R.id.tv_customer_name);
            customer_number = itemView.findViewById(R.id.tv_customer_id_Load_in_adapter);
            customer_date = itemView.findViewById(R.id.tv_order_date);
            customer_time = itemView.findViewById(R.id.tv_customer_time);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);

        }
    }

    public void updateList(ArrayList<LoadOutNPArrayList> list){
        customer_list = list;
        notifyDataSetChanged();

    }
}
