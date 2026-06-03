package com.product.sfa.KPIs;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DocumentAdapter extends  RecyclerView.Adapter<DocumentAdapter.ViewHolderItem> {

    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<SalesHeaderDataModel> item_list;
    CustomerDataModel cusData;
    public DocumentAdapter(Context cContext, ArrayList<SalesHeaderDataModel> item_list){
        this.cContext = cContext;
        this.item_list = item_list;

    }
    public DocumentAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
//        DeliveryHeaderTableAdapter.init(cContext);
//        DepartmentTableAdapter.init(cContext);
//        CustomerTableAdapter.init(cContext);
//        ImageTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_stamped_copy_ah, parent, false);
        return new DocumentAdapter.ViewHolderItem(view);

    }


    public void onBindViewHolder(DocumentAdapter.@NonNull ViewHolderItem holder, int position) {

        final SalesHeaderDataModel model = item_list.get(position);

        holder.tvDelNumber.setText(model.getSaleNumber());
        holder.tvDate.setText(model.getCreatedDate());
        holder.tvTime.setText(model.getCreatedTime());
        holder.tvCus_code.setText(model.getCusCode() +"-");
        holder.tvCus_name.setText(model.getCusName());

        holder.liMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(cContext, v);
            menuObject.inflate(R.menu.fileupload);

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch (item.getItemId()) {
//                            case R.id.VoidMenu:
//                            if (model != null) {
//                                listener.deleteDelivery(position, model.getDeliveryNumber());
//                                return true;
//                            }
//                            break;
                        case R.id.document_upload:
                            Intent intent = new Intent(cContext, StampedDocumentImgCaptureActivity.class);
                            intent.putExtra("customer_id", model.getCusId());
                            intent.putExtra("transaction_id", "");
                            intent.putExtra("dln_id", model.getSaleNumber());
                            intent.putExtra("fromPage", "customerOperation");
                            intent.putExtra("intentFlag", "DL");
                            cContext.startActivity(intent);
                            break;

                    }
                    return true;
                }
            });
            menuObject.show();
        });


    }




    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvDelNumber,tvDate,tvLpoNumber,tvTime,tvStatus,tvType,tvRemarks,tvRemarksHead,tvDept,tvOrder,
                tvImgUpload, tvCus_code, tvCus_name, tv_outlet_code, tv_outlet_name;
        ImageView ivChecked, ivMenu;
        LinearLayout liMenu;
        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvDelNumber = itemView.findViewById(R.id.tv_delivery_id_del_note_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_del_note_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_del_note_adapter);
            tvOrder = itemView.findViewById(R.id.tv_Order_id_delivery_batch_adapter);
            liMenu = itemView.findViewById(R.id.li_edit_img_ar_collection);
            tvImgUpload = itemView.findViewById(R.id.tv_payment_type);
            tvCus_code = itemView.findViewById(R.id.tv_cus_code_note_adapter);
            tvCus_name = itemView.findViewById(R.id.tv_cus_name_note_adapter);
            tv_outlet_code = itemView.findViewById(R.id.tv_outlet_code_adapter);

        }


    }

    public void updateList(ArrayList<SalesHeaderDataModel> list){
        item_list = list;
        notifyDataSetChanged();

    }
}
