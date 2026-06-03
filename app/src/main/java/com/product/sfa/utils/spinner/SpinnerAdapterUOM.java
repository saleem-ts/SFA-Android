package com.product.sfa.utils.spinner;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SpinnerAdapterUOM extends BaseAdapter {

    private final LayoutInflater mLayoutInflater;
    private ArrayList<SpinnerDataModelUOM> spinnerList;

    public SpinnerAdapterUOM(Context context, ArrayList<SpinnerDataModelUOM> list) {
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
        SpinnerAdapterUOM.SpinnerViewHolder spinnerView;
        if (view == null) {
            view = mLayoutInflater.inflate(R.layout.adapter_spinner_item_uom,viewGroup, false);
            spinnerView = new SpinnerAdapterUOM.SpinnerViewHolder();
            spinnerView.NameTv =view.findViewById(R.id.tv_title);

            view.setTag(spinnerView);
        } else {
            spinnerView = (SpinnerAdapterUOM.SpinnerViewHolder) view.getTag();
        }
        if (position >= 0 && position < spinnerList.size()) {
            spinnerView.NameTv.setText(spinnerList.get(position).getUomName());
        } else {
            spinnerView.NameTv.setText(""); // fallback to avoid crash
        }        return  view;
    }

    public static class SpinnerViewHolder {
        TextView NameTv;

    }

    @Override
    public boolean isEnabled(int position) {
        return true;
    }
}
