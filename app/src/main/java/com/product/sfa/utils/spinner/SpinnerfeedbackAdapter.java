package com.product.sfa.utils.spinner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SpinnerfeedbackAdapter extends ArrayAdapter<SpinnerFeedbackDataModel> {
    private Context mContext;
    private List<SpinnerFeedbackDataModel> spinnerDataList;

    public SpinnerfeedbackAdapter(@NonNull Context context, ArrayList<SpinnerFeedbackDataModel> dataList) {
        super(context, R.layout.spinner_item, dataList);  // Ensure this matches your layout file
        mContext = context;
        spinnerDataList = dataList;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(R.layout.spinner_item, parent, false);
        }

        SpinnerFeedbackDataModel data = spinnerDataList.get(position);
        TextView textView = convertView.findViewById(R.id.spinner_item_text);
        textView.setText(data.getName());

        return convertView;
    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(R.layout.spinner_item, parent, false);
        }

        SpinnerFeedbackDataModel data = spinnerDataList.get(position);
        TextView textView = convertView.findViewById(R.id.spinner_item_text);
        textView.setText(data.getName());

        return convertView;
    }

}
