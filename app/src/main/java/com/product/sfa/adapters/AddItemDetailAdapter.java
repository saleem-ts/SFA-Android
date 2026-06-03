package com.product.sfa.adapters;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.product.sfa.Models.AddItemDetailDataModel;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class AddItemDetailAdapter extends RecyclerView.Adapter<AddItemDetailAdapter.ViewHolder> {

    private final Context mContext;
    private final ArrayList<AddItemDetailDataModel> list;
    Boolean isTextEdit = false;
    //    private final ArrayList<SpinnerDataModel> spinnerDataModel;
//    SpinnerAdapter spinnerAdapter;

    private final ArrayList<String> uomIDForItem;
    private final ArrayList<String> uomNamesForItem;
    boolean touchFlag = false;


    boolean higher = false;

    public final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();

    public AddItemDetailAdapter(Context mContext, ArrayList<AddItemDetailDataModel> list,
                                ArrayList<String> uomID) {
        this.mContext = mContext;
        this.list = list;
        // this.spinnerDataModel = spinnerDataModel;
        this.uomIDForItem = uomID;
        uomNamesForItem = new ArrayList<>();
    }

    @NonNull
    @Override
    public AddItemDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView;

        itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_add_item_detail, parent, false);
        return new AddItemDetailAdapter.ViewHolder(itemView, new CustomTextWatcher());
    }



    public void onBindViewHolder(@NonNull AddItemDetailAdapter.ViewHolder holder, int index) {
        final AddItemDetailDataModel data = list.get(holder.getPosition());
        // initSpinner(holder.tvUom, index);
//        holder.tvItemSellingPrice.setText(data.getSellingPrice());
//        Log.d("sell",data.getSellingPrice());

//        Double sellingprice = Double.parseDouble(data.getSellingPrice());
//        holder.tvItemSellingPrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",number));

        if (!data.getRetailPrice().isEmpty()) {
            if(Double.parseDouble(data.getRetailPrice()) > 0){
                holder.etRetailPrice.setText(data.getRetailPrice());
            }
            else {
                holder.etRetailPrice.setText("");
            }

        }
        holder.spHigherUomList.clear();
        holder.spHigherUomList.addAll(data.getUomList());
        int posHigher = -1;
        for (int i = 0; i < holder.spHigherUomList.size(); i++) {
            if (holder.spHigherUomList.get(i).getUomID().equals(data.getSelectedHigherUom())) {
                posHigher = i;
            }
        }
        holder.spHigherUomAdapter = new SpinnerAdapterUOM(mContext, holder.spHigherUomList);
        holder.ssUom.setAdapter(holder.spHigherUomAdapter);

        if (posHigher != -1) {
            holder.ssUom.setSelection(posHigher);
            data.setSellingPrice(holder.spHigherUomList.get(posHigher).getPrice());
//            holder.tvItemSellingPrice.setText(data.getSellingPrice());
            holder.tvItemSellingPrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(data.getSellingPrice())));
            data.setHigherUpc(holder.spHigherUomList.get(posHigher).getUpc());
            data.setSelectedHigherUom(holder.spHigherUomList.get(posHigher).getUomID());
            data.setSelectedUOMID(holder.spHigherUomList.get(posHigher).getUomID());
        } else {
            data.setSellingPrice(holder.spHigherUomList.get(0).getPrice());
//            holder.tvItemSellingPrice.setText(data.getSellingPrice());
            holder.tvItemSellingPrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(data.getSellingPrice())));
            data.setHigherUpc(holder.spHigherUomList.get(0).getUpc());
            data.setSelectedHigherUom(holder.spHigherUomList.get(0).getUomID());
            data.setSelectedUOMID(holder.spHigherUomList.get(0).getUomID());
        }
//            holder.watcher.updatePosition(index);
//            holder.etRetailPrice.addTextChangedListener(holder.watcher);
        holder.etRetailPrice.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
//                    holder.etCaseQty.getText().clear();
                    holder.watcher.updatePosition(index);
                    holder.etRetailPrice.addTextChangedListener(holder.watcher);
                    isTextEdit = true;
                } else {
                    holder.etRetailPrice.removeTextChangedListener(holder.watcher);
                    isTextEdit = false;
                }

            }
        });

        viewBinderHelper.bind(holder.swipeRevealLayout, String.valueOf(index));
        viewBinderHelper.closeLayout(String.valueOf(index));
        viewBinderHelper.setOpenOnlyOne(true);
        holder.uomDeleteLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                list.remove(index);
                holder.etRetailPrice.clearFocus();
                notifyDataSetChanged();
            }
        });

    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        SpinnerAdapterUOM spHigherUomAdapter;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();

        TextView tvItemSellingPrice;
        EditText etRetailPrice;
        Spinner ssUom;
        SwipeRevealLayout swipeRevealLayout;
        RelativeLayout uomDeleteLayout;
        public CustomTextWatcher watcher;

        public ViewHolder(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);



            tvItemSellingPrice = itemView.findViewById(R.id.tv_item_selling_price);
            etRetailPrice = itemView.findViewById(R.id.et_item_retail_price);
            ssUom = itemView.findViewById(R.id.ss_uom);
            swipeRevealLayout = itemView.findViewById(R.id.sl_swipe_layout);
            uomDeleteLayout = itemView.findViewById(R.id.rel_delete);
            ssUom.setFocusableInTouchMode(true);
            this.watcher = watcher;
            etRetailPrice.setFilters(new InputFilter[]{new DecimalDigitsInputFilter()});
            ssUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
                    if (higher) {
                        higher = false;
                        list.get(getAdapterPosition()).setSelectedHigherUom(spHigherUomList.get(spPosition).getUomID());
//                        list.get(getAbsoluteAdapterPosition()).setRetailPrice(etRetailPrice.getText().toString());
                        list.get(getAdapterPosition()).setSelectedUOMID(spHigherUomList.get(spPosition).getUomID());
                        list.get(getAbsoluteAdapterPosition()).setRetailPrice("0");
                        Log.d("uom",spHigherUomList.get(spPosition).getUomID());
                        ssUom.clearFocus();
                        notifyItemChanged(getAdapterPosition());
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            ssUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        higher = true;
                        ssUom.performClick();
                    } else {
                        higher = false;
                    }
                }
            });
        }
    }


    public void removeItem(int position) {
        list.remove(position);
        //notifyItemRemoved(position);
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return list.size();
    }


    public class CustomTextWatcher implements TextWatcher {

        private int position;
        String strText = "";
        long delay = 1000;
        long last_text_edit_time = 0;
        Handler handler = new Handler();


        public void updatePosition(int position) {
            this.position = position;


        }

        @Override
        public void afterTextChanged(Editable s) {
            if (isTextEdit) {
                strText = s.toString().trim();
                list.get(position).setRetailPrice(strText);
            }
            else {
                list.get(position).setRetailPrice("0");
            }

        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {

        }
        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isTextEdit = false;
                }
            }
        };

    }

    public class DecimalDigitsInputFilter implements InputFilter {

        Pattern mPattern;

        public DecimalDigitsInputFilter() {
            mPattern = Pattern.compile("[0-9]*+((\\.[0-9]?)?)||(\\.)?");
        }

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            Matcher matcher = mPattern.matcher(dest);
            if (!matcher.matches())
                return "";
            return null;
        }
    }
}
