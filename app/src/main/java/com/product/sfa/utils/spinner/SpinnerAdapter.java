package com.product.sfa.utils.spinner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Objects;

public class SpinnerAdapter extends BaseAdapter {

    private final LayoutInflater mLayoutInflater;
    private ArrayList<SpinnerDataModel> spinnerList;


    public SpinnerAdapter(Context context, ArrayList<SpinnerDataModel> list) {
        mLayoutInflater = LayoutInflater.from(context);
        this.spinnerList = list;


    }

    @Override
    public int getCount() {
        return spinnerList.size();
    }

    @Override
    public Object getItem(int position) {
        return spinnerList.get(position);
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(final int position, View view, @NonNull ViewGroup viewGroup) {
        SpinnerViewHolder spinnerView;
        if (view == null) {
            view = mLayoutInflater.inflate(R.layout.adapter_spinner_item_layout,viewGroup, false);
            spinnerView = new SpinnerViewHolder();
            spinnerView.NameTv =view.findViewById(R.id.tv_title);

            view.setTag(spinnerView);
        } else {
            spinnerView = (SpinnerViewHolder) view.getTag();
        }
        spinnerView.NameTv.setText(spinnerList.get(position).getName());
        return  view;
    }

    public static class SpinnerViewHolder {
        TextView NameTv;

    }

    @Override
    public boolean isEnabled(int position) {
        return true;
    }

    public void updateList(ArrayList<SpinnerDataModel> list) {
        spinnerList = list;
        notifyDataSetChanged();

    }

}
