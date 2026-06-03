package com.product.sfa.fieldservice.servicejob.servicecharge;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalStatusServiceJobTableAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ServiceChargesTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Locale;


public class ServiceChargeAddAdapter extends RecyclerView.Adapter<ServiceChargeAddAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ServiceChargeArrayList> service_list;

    Boolean userSelectService=false;
    Boolean isEditing = false;
    String approvalStatus;
    LanguageManager languageManager;


    public ServiceChargeAddAdapter(Context cContext, ArrayList<ServiceChargeArrayList> service_list,String approvalStatus) {
        this.cContext = cContext;
        this.service_list = service_list;
        this.approvalStatus = approvalStatus;
        this.languageManager =new LanguageManager(cContext);
        ApprovalStatusServiceJobTableAdapter.init(cContext);
        ServiceChargeTempTableAdapter.init(cContext);


    }

    @Override
    public ServiceChargeAddAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.service_charge_add_adapter, parent, false);

        return new ServiceChargeAddAdapter.ViewHolderCustomer(view, new ServiceChargeAddAdapter.CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(ServiceChargeAddAdapter.ViewHolderCustomer holder, int position) {
        ServiceChargeArrayList model = service_list.get(position);
        if(model.getApprovalStatus().equals("0")){
            if(approvalStatus.equals("normal")){
                holder.spServiceCharge.setEnabled(true);
                holder.etPrice.setEnabled(true);
//
                holder.rlClear.setAlpha(1.0f);
                holder.rlClear.setEnabled(true);
            }
            else {
//            holder.spServiceCharge.setAlpha(0.5f);
                holder.spServiceCharge.setEnabled(false);
                holder.etPrice.setEnabled(false);
//            holder.etPrice.setAlpha(0.5f);
                holder.rlClear.setAlpha(0.5f);
                holder.rlClear.setEnabled(false);
            }
        }
        else if(model.getApprovalStatus().equals("A")){
                holder.spServiceCharge.setEnabled(false);
                holder.etPrice.setEnabled(false);
                holder.rlClear.setAlpha(0.5f);
                holder.rlClear.setEnabled(false);

        }
        else {
//            holder.spServiceCharge.setAlpha(1.0f);
            holder.spServiceCharge.setEnabled(true);
            holder.etPrice.setEnabled(true);
//            holder.etPrice.setAlpha(1.0f);
            holder.rlClear.setAlpha(1.0f);
            holder.rlClear.setEnabled(true);
        }
        holder.tvApprovalRemark.setText(model.getApprovalRemark());
        if(model.getApprovalStatus().equals("A")){
            holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
            holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
        }
        else if(model.getApprovalStatus().equals("R")){
            holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
            holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
        }
        else if(model.getApprovalStatus().equals("0")){
            holder.tvApprovalStatus.setText("");
            holder.tvApprovalRemark.setText("");
        }
        holder.spServiceList.clear();

        if(model.getSelectedService().equals("") || (model.getSelectedService() == null)) {
            SpinnerDataModelUOM dataModel = new SpinnerDataModelUOM();
            dataModel.setUomID("0");
            dataModel.setUomName(cContext.getResources().getString(R.string.select_service));
            holder.spServiceList.add(dataModel);
        }
        holder.spServiceList.addAll(model.getServiceList());
        int posHigher = -1;
        for (int i = 0; i < holder.spServiceList.size(); i++) {
            if (holder.spServiceList.get(i).getUomID().equals(model.getSelectedService())) {
                posHigher = i;
            }
        }
        holder.spServiceAdapter = new SpinnerAdapterUOM(cContext, holder.spServiceList);
        holder.spServiceCharge.setAdapter(holder.spServiceAdapter);
        if (posHigher != -1) {
            holder.spServiceCharge.setSelection(posHigher);
            model.setPrice(model.getPrice());

           // holder.etPrice.setText(model.getPrice());
            holder.etPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPrice())));
            model.setSelectedService(holder.spServiceList.get(posHigher).getUomID());
        } else {
           // model.setPrice(holder.spServiceList.get(0).getPrice());
//  A          holder.casePrice.setText(model.getCasePrice());
           // holder.etPrice.setText(model.getPrice());
            holder.etPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPrice())));
            model.setSelectedService(holder.spServiceList.get(0).getUomID());
        }
        holder.etPrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.etPrice.getText().clear();
            }
        });
        holder.etPrice.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    holder.textWatcher.updatePosition(position, holder.etPrice);
                    holder.etPrice.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                } else {
                    holder.etPrice.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });
        holder.rlClear.setOnClickListener(v -> {
//            try {
//                int k = service_list.size();
//                int a[];
//                String s1 = "";
//                for (int i = k - 1; i >= 0; i--) {
//                    try {
//                        if (service_list.get(i).getSelectedService().equals(holder.spServiceCharge.getText().toString())
//                                && !itemList.get(i).getPrm_id().equals("0")) {
//                            if (s1.equals("")) {
//                                s1 = String.valueOf(i);
//                            } else {
//                                s1 = s1 + "," + String.valueOf(i);
//                            }
//                            //sales_details.remove(i);
//                        }
//                    }
//                    catch (Exception ex) {
//
//                    }
//
//                }
//
//                if (s1.equals("")) {
            if(model.getApprovalStatus().equals("R")) {
                ServiceChargeTempTableAdapter.deleteServiceChargeRejectData(model.getServiceName());
                ApprovalStatusServiceJobTableAdapter.deleteServiceChargeRejectData(model.getServiceId());
            }
                service_list.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, service_list.size());


                   //
            // listener.cancel(position,holder.tvprntrnid.getText().toString(),1);

//                }
//                else
//                {
//                    String[] namesList = s1.split(",");
//                    for (String name : namesList) {
//                        itemList.remove(Integer.parseInt(name));
//                        notifyItemRemoved(Integer.parseInt(name));
//                        notifyItemRangeChanged(Integer.parseInt(name), itemList.size());
//                        listener.cancel(Integer.parseInt(name), holder.tvprntrnid.getText().toString(), 2);
//                    }
//                }
//            }
//
//            catch (Exception ex) {
//
//            }
        });

       // holder.etPrice.setText(model.getPrice());

    }

    @Override
    public int getItemCount() {
        return service_list.size();
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        Spinner spServiceCharge;
        EditText etPrice;
        SpinnerAdapterUOM spServiceAdapter;
        RelativeLayout rlClear;
        TextView tvApprovalStatus,tvApprovalRemark;
        ArrayList<SpinnerDataModelUOM> spServiceList = new ArrayList<>();

        public ServiceChargeAddAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, ServiceChargeAddAdapter.CustomTextWatcher watcher) {
            super(itemView);

            this.textWatcher = watcher;
            spServiceCharge= itemView.findViewById(R.id.sp_additem_brand);
            etPrice= itemView.findViewById(R.id.et_price);
            rlClear= itemView.findViewById(R.id.rel_clear_service_list);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status_service_adapter);
            tvApprovalRemark = itemView.findViewById(R.id.tv_approval_remark_service_adapter);
            spServiceCharge.setOnTouchListener((v, event) -> {
                userSelectService = true;
                if (languageManager.getLang().equals("ar")) {
                    for (SpinnerDataModelUOM item : spServiceList) {
                        item.setUomName(item.getName()); // Arabic name
                    }
                } else {
                    for (SpinnerDataModelUOM item : spServiceList) {
                        item.setUomName(item.getUomName()); // English name
                    }
                }

                // 🔹 Notify adapter to refresh the spinner list
                spServiceAdapter.notifyDataSetChanged();
                return false;
            });

            spServiceCharge.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
                    if(userSelectService) {
                        service_list.get(getAbsoluteAdapterPosition()).setService(spServiceList.get(spPosition).getUomID());
                        service_list.get(getAbsoluteAdapterPosition()).setServiceName(spServiceList.get(spPosition).getUomName());
                        service_list.get(getAbsoluteAdapterPosition()).setPrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                        service_list.get(getAbsoluteAdapterPosition()).setSelectedService(spServiceList.get(spPosition).getUomID());

                        spServiceCharge.clearFocus();

                        notifyItemChanged(getAbsoluteAdapterPosition());
                       // listner.AddNextData();
                        userSelectService=false;
                    }



                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        }
    }

    public void updateList(ArrayList<ServiceChargeArrayList> list) {
        service_list = list;
        notifyDataSetChanged();

    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        EditText etPrice;
        int etVal;

        public void updatePosition(int position,EditText etPrice) {
            this.position = position;
            this.listPosition = position;
            this.etPrice = etPrice;

        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void afterTextChanged(Editable editable) {
            if (isEditing) {
                strText = editable.toString().trim();
                // service_list.get(position).setPrice(strText);
                if (strText.equals("")) {
                    service_list.get(position).setPrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                } else {
                    service_list.get(position).setPrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(strText)));
                }
            }
                //notifyItemChanged(position);

        }
    }


    }

