package com.product.sfa.customer.customeroperation.inventory.selectitem;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class AddItemAdapter extends  RecyclerView.Adapter<AddItemAdapter.ViewHolderItem> {

    final Calendar myCalendar = Calendar.getInstance();
    private Context cContext;
    private ArrayList<AddItemArrayList> orderList;


    public AddItemAdapter(Context cContext, ArrayList<AddItemArrayList> orderList) {
        this.cContext = cContext;
        this.orderList = orderList;
    }
    @Override
    public AddItemAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.add_item_adapter, parent, false);
        return new AddItemAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AddItemAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            AddItemArrayList model = orderList.get(position);

            holder.tvDate.setText(model.getDate());
            holder.etCase.setText(model.getCaseQty());
            holder.etPiece.setText(model.getPieceQty());
            holder.etBatch.setText(model.getBatchCode());

            DatePickerDialog.OnDateSetListener date = (view, year, monthOfYear, dayOfMonth) -> {

                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd/MM/yy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

                holder.tvDate.setText(sdf.format(myCalendar.getTime()));
            };
            holder.tvDate.setOnClickListener(v -> new DatePickerDialog(cContext, date, myCalendar
                    .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                    myCalendar.get(Calendar.DAY_OF_MONTH)).show());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }


    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvDate;
        EditText etBatch,etCase,etPiece;
        ImageView ivCsPlus,ivPcPlus,ivCsMinus,ivPcMinus;
        CardView cvExpCode,cvBatchCode,cvCsQty,cvPcQty;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvDate = itemView.findViewById(R.id.exp_date);
            etBatch = itemView.findViewById(R.id.batchcode);
            etCase = itemView.findViewById(R.id.cs_qty);
            etPiece = itemView.findViewById(R.id.pc_qty);
            ivCsPlus = itemView.findViewById(R.id.cs_plus);
            ivPcPlus = itemView.findViewById(R.id.pc_plus);
            ivCsMinus = itemView.findViewById(R.id.cs_minus);
            ivPcMinus = itemView.findViewById(R.id.pc_minus);

        }
    }
}