package com.product.sfa.lmd.action_history.AHLoadIn;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadInHomeAHAdapter extends RecyclerView.Adapter<LoadInHomeAHAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<LoadInHomeArrayList> customer_list;
    LanguageManager languageManager;

    public LoadInHomeAHAdapter(Context cContext, ArrayList<LoadInHomeArrayList> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        languageManager = new LanguageManager(cContext);

    }

    @Override
    public LoadInHomeAHAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_ah_adapter, parent, false);
        return new LoadInHomeAHAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(LoadInHomeAHAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final LoadInHomeArrayList model = customer_list.get(position);

        if(languageManager.getLang().equals("en")) {
            if (model.getCusName().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCusName().charAt(0)).toUpperCase());
            }
            holder.customer_name.setText(model.getCusCode() + " - " + model.getCusName());

        }else{
            if (model.getCusNameAr().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCusNameAr().charAt(0)).toUpperCase());
            }
            holder.customer_name.setText(model.getCusCode() + " - " + model.getCusNameAr());

        }

        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        holder.customer_id.setText(model.getOrdId());
        holder.customer_number.setText(model.getDate());
        holder.customer_date.setText(model.getTime());
        holder.llMenu.setVisibility(View.GONE);
        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, LoadInDetailAHActivity.class);
            if(languageManager.getLang().equals("en"))
                intent.putExtra("cs_name", String.valueOf(model.getCusName()));
            else
                intent.putExtra("cs_name", String.valueOf(model.getCusNameAr()));

            intent.putExtra("date", String.valueOf(model.getDate()));
            intent.putExtra("time", String.valueOf(model.getTime()));
            intent.putExtra("cusCode", String.valueOf(model.getCusCode()));
            intent.putExtra("customerID", String.valueOf(model.getCusId()));
            intent.putExtra("orderId", String.valueOf(model.getOrdId()));
            intent.putExtra("dsp_id", String.valueOf(model.getDispatchID()));
            intent.putExtra("status", String.valueOf(model.getStatus()));
            cContext.startActivity(intent);
        });

//        if(LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
//            holder.llMenu.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    menuObject.inflate(R.menu.pdf_menu);
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPdf(model.getDate(), model.getDspId(), model.getOrderId());
//
//                                    return true;
//                            }
//                            return true;
//                        }
//                    });
//                    menuObject.show();
//                }
//            });
//        }
//        else{
//            holder.llMenu.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    menuObject.inflate(R.menu.menu_print);
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPdf(model.getDate(), model.getDspId(), model.getOrderId());
//
//                                    return true;
//                            }
//                            return true;
//                        }
//                    });
//                    menuObject.show();
//                }
//            });
//        }
    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }

    public void updateList(ArrayList<LoadInHomeArrayList> list) {
        customer_list = list;
        notifyDataSetChanged();

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        Button customer_alphabet;
        TextView customer_name;
        TextView customer_id;
        TextView customer_number;
        TextView customer_date;
        TextView customer_time;
        RelativeLayout rl_customer_detail;
        LinearLayout llMenu;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.btn_customer_icon);
            customer_id = itemView.findViewById(R.id.tv_customer_id);
            customer_name = itemView.findViewById(R.id.tv_customer_name);
            customer_date = itemView.findViewById(R.id.tv_customer_time);
            customer_number = itemView.findViewById(R.id.tv_order_date);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            llMenu = itemView.findViewById(R.id.li_menu_loadin_home);
            llMenu.setVisibility(View.VISIBLE);

        }

    }

}