package com.product.sfa.customer.customerlist;

//import androidx.annotation.NonNull;
//import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.customerprofile.NewCustomerProfileActivity;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class CustomerListAdapterforJP extends RecyclerView.Adapter<CustomerListAdapterforJP.ViewHolderCustomer>
        implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<CustomerDataModel> customer_list;
    String cus_id, transcation_id, cus_name;
    CustomerListListener listener;
    LanguageManager languageManager;

    public CustomerListAdapterforJP(Context cContext, ArrayList<CustomerDataModel> customer_list,
                                    String cus_id, String transaction_id) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.cus_id = cus_id;
        this.transcation_id = transaction_id;
        languageManager = new LanguageManager(cContext);
    }


   // @NonNull
    @Override
    public CustomerListAdapterforJP.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_list_adapter_jp, parent, false);
        return new ViewHolderCustomer(view);

    }

   // @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder( CustomerListAdapterforJP.ViewHolderCustomer holder, int position) {

        final CustomerDataModel model = customer_list.get(position);
        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        if(languageManager.getLang().equals("en")) {
            holder.customer_name.setText(model.getCus_Name());
            if (model.getCus_Name().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCus_Name().charAt(0)).toUpperCase());
            }
        }
        else {
            holder.customer_name.setText(model.getCusNameArabic());
            if (model.getCusNameArabic().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCusNameArabic().charAt(0)).toUpperCase());
            }
        }
        holder.customer_id.setText(model.getCus_Code());
//        String flag = CustomerVisitStatusTableAdapter.getSingleExitStatus(model.getCus_ID());
//        if (flag.equals("Y")) {
//            holder.ivDone.setVisibility(View.VISIBLE);
//        }
//        else {
//            holder.ivDone.setVisibility(View.GONE);
//        }
        holder.customer_alphabet.setOnClickListener(v -> {
//            Intent intent = new Intent(cContext, CustomerProfileActivity.class);
            Intent intent = new Intent(cContext, NewCustomerProfileActivity.class);
            intent.putExtra("customer_id", model.getCus_ID());
            cContext.startActivity(intent);
        });
        holder.cv_customer_detail.setOnClickListener(view -> {
/*
            if (cus_id.equals("0")) {
                Intent intent = new Intent(cContext, CustomerOperationActivity.class);
                intent.putExtra("customer_id", model.getCus_ID());
                intent.putExtra("customer_code", model.getCus_Code());
                intent.putExtra("customer_name", model.getCus_Name());
                intent.putExtra("transaction_count", model.getTransaction_count());
                intent.putExtra("transaction_id", transcation_id);
                cContext.startActivity(intent);
            } else {
                if (cus_id.equals(model.getCus_ID())) {

                    //    if (isCreditOk(position)) {
                    Intent intent = new Intent(cContext, CustomerOperationActivity.class);
                    intent.putExtra("customer_id", model.getCus_ID());
                    intent.putExtra("customer_code", model.getCus_Code());
                    intent.putExtra("customer_name", model.getCus_Name());
                    intent.putExtra("transaction_count", model.getTransaction_count());
                    intent.putExtra("transaction_id", transcation_id);
                    cContext.startActivity(intent);
                    //      }else{

                    //       }

                } else {
                    new CustomAlertDialog.Builder()
                            .with(cContext)
                            .setTitle("Alert")
                            .setDescription("Already " + cus_name + " is in progress")
                            .setPositiveButtonText("Ok")
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                }
            }
*/
        });
        if (cus_id.equals(model.getCus_ID())) {
            cus_name = model.getCus_Name();
            holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.customer_list));
        } else {
            holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.white_one));
        }
        if(model.getVisit_seqNo().length() > 0) {
            holder.tv_seq_no.setVisibility(View.VISIBLE);
            holder.tv_seq_no.setText(model.getVisit_seqNo());
        }else{
            holder.tv_seq_no.setVisibility(View.GONE);
        }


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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView customer_alphabet;
        TextView customer_name;
        TextView customer_id,tv_seq_no;
        ImageView ivDone;
        CardView cv_seqNo,cv_customer_detail;
        RelativeLayout rl_inner;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.tv_customer_alaphabet);
            customer_id = itemView.findViewById(R.id.tv_customer_id_profile);
            customer_name = itemView.findViewById(R.id.tv_customer_name_profile);
            cv_customer_detail = itemView.findViewById(R.id.cv_customer_detail_customer_list);
            rl_inner = itemView.findViewById(R.id.rel_innerparent);
            ivDone = itemView.findViewById(R.id.iv_done_customer_list_adapter);
            tv_seq_no = itemView.findViewById(R.id.tv_seq_no);
//            cv_seqNo = itemView.findViewById(R.id.cv_seqNo);

        }
    }

    public void updateList(ArrayList<CustomerDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
    /*
        public Boolean isCreditOk(int pos) {
            if (customer_list.get(pos).getCus_Type().equals("CR")) {
                if (customer_list.get(pos).getCus_AvailableCreditLimit().length() > 0) {
                    if (Double.parseDouble(customer_list.get(pos).getCus_AvailableCreditLimit()) > 0) {
                        if (compareDate(lastCreditDate(customer_list.get(pos).getMinDate(), Integer.parseInt(customer_list.get(pos).getCus_CreditDays())))) {
                            return true;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
                return false;
            } else {
                return true;
            }
        }
    */
    public Date lastCreditDate(Date date, int noOfDate) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.set(Calendar.DAY_OF_YEAR, c.get(Calendar.DAY_OF_YEAR) + noOfDate);
        Date newDate = c.getTime();
        return newDate;
    }

    public Boolean compareDate(Date lastCreditDate) {
        Calendar c = Calendar.getInstance();
        Date today = c.getTime();
        if (today.compareTo(lastCreditDate) < 0) {
            return true;
        } else {
            return false;
        }
    }
}
