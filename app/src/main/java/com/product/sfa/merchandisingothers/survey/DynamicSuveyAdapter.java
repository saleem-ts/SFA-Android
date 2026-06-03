package com.product.sfa.merchandisingothers.survey;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import org.checkerframework.checker.nullness.qual.NonNull;

//import com.freshexpress.merchandiser.utils.sqlite.adapters.master.CustomerSurveyTableAdapter;


public class DynamicSuveyAdapter extends RecyclerView.Adapter<DynamicSuveyAdapter.ViewHolderItem> {

    private Context cContext;
//    private ArrayList<CustomerSurveyTableAdapter> customer_list;

//    public DynamicSuveyAdapter(Context cContext, ArrayList<CustomerSurveyTableAdapter> customer_list) {
//        this.cContext = cContext;
//        this.customer_list = customer_list;
//    }


    @NonNull
    @Override
    public DynamicSuveyAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull DynamicSuveyAdapter.ViewHolderItem holder, int position) {

    }



    @Override
    public int getItemCount() {
        return 0;
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        public ViewHolderItem(@NonNull  View itemView) {
            super(itemView);
        }
    }
}
