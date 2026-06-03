package com.product.sfa.inventory.V2VTRANSFER;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.V2VTRANSFER.TransferIn.TransferInCompleteActivity;
import com.product.sfa.inventory.V2VTRANSFER.TransferIn.TransferInDetailActivity;
import com.product.sfa.inventory.V2VTRANSFER.TransferOut.TransferOutDetailActivity;
import com.product.sfa.inventory.V2VTRANSFER.TransferOut.TransferOutReconfirmActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TempTrIntBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutActivity;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferOutHeaderAdapter extends RecyclerView.Adapter<TransferOutHeaderAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<VanTransferDataModel> TransferInList;

    public TransferOutHeaderAdapter(Context cContext, ArrayList<VanTransferDataModel> TransferInList) {
        this.cContext = cContext;
        this.TransferInList = TransferInList;
        TempTrIntBatchTableAdapter.init(cContext);
    }

    @Override
    public ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.van_transfer_adapter_new, parent, false);
        return new ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransferOutHeaderAdapter.ViewHolderItem holder, int position) {
        try{

            final VanTransferDataModel model = TransferInList.get(position);
            holder.tvTransferCode.setText(model.getTransferCode());
            holder.tvDate.setText(model.getDate());
            holder.tvRoute.setText( model.getRoute() );
            if (model.getInOrOut().equals("OUT")) {

                holder.tvRoute.setTextColor(Color.parseColor("#10AD4F"));
                holder.image.setColorFilter(Color.parseColor("#10AD4F")); // Green tint
                holder.image1.setColorFilter(Color.parseColor("#10AD4F")); // Green tint
            }
            else{

                holder.tvRoute.setTextColor(Color.parseColor("#EF2D2D"));
                holder.image.setColorFilter(Color.parseColor("#EF2D2D")); // Green tint
                holder.image1.setColorFilter(Color.parseColor("#EF2D2D")); // Green tint
                holder.image.setImageResource(R.drawable.tr_in_arrow); // Green tint
            }
            if (model.getStatus().equals("IN")) {

                holder.tvVanInitiated.setVisibility(View.VISIBLE);
                holder.tvStatus.setVisibility(View.GONE);
            } else if (model.getStatus().equals("SC")) {

                holder.tvVanInitiated.setVisibility(View.GONE);
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("Canceled");
                holder.tvStatus.setTextColor(Color.parseColor("#B23E3E"));
                holder.tvStatus.setBackgroundResource(R.drawable.vancancel);
            } else if (model.getStatus().equals("RC")) {

                holder.tvVanInitiated.setVisibility(View.GONE);
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("Receipient Confirmed");
                holder.tvStatus.setTextColor(Color.parseColor("#3E5BB2"));
                holder.tvStatus.setBackgroundResource(R.drawable.receipientconfirmed);
            } else if (model.getStatus().equals("RR")) {

                holder.tvVanInitiated.setVisibility(View.GONE);
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("Rejected");
                holder.tvStatus.setBackgroundResource(R.drawable.vancancel);
                holder.tvStatus.setTextColor(Color.parseColor("#B23E3E"));
            } else if (model.getStatus().equals("SR")) {

                holder.tvVanInitiated.setVisibility(View.GONE);
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("Sender Reconfirmed");
                holder.tvStatus.setBackgroundResource(R.drawable.receipientconfirmed);
                holder.tvStatus.setTextColor(Color.parseColor("#3E5BB2"));
            } else if (model.getStatus().equals("SJ")) {

                holder.tvVanInitiated.setVisibility(View.GONE);
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("Rejected");
                holder.tvStatus.setBackgroundResource(R.drawable.vancancel);
                holder.tvStatus.setTextColor(Color.parseColor("#B23E3E"));
            } else if (model.getStatus().equals("RM")) {

                holder.tvVanInitiated.setVisibility(View.GONE);
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("Completed");
                holder.tvStatus.setBackgroundResource(R.drawable.completevan);
                holder.tvStatus.setTextColor(Color.parseColor("#4A8933"));
            }
            //if (model.getStatus().equals("IN") || model.getStatus().equals("SC") || model.getStatus().equals("RR")) {






            holder.layout.setOnClickListener(view -> {
                if (model.getStatus().equals("RC") || model.getStatus().equals("RM") || model.getStatus().equals("SR")) {
                    if (model.getInOrOut().equals("IN")) {
                        TempTrIntBatchTableAdapter.delete();

                        Intent intent = new Intent(cContext, TransferInCompleteActivity.class);
                        intent.putExtra("route", (model.getRoute()));
                        intent.putExtra("TransferCode", String.valueOf(model.getTransferCode()));
                        intent.putExtra("date", (model.getDate()));
                        intent.putExtra("routeName", (model.getRouteName()));
                        //intent.putExtra("HeadID",String.valueOf(model.getHeaderID()));
                        intent.putExtra("Status", (model.getStatus()));

                        cContext.startActivity(intent);
                    } else {

                        Intent intent = new Intent(cContext, TransferOutReconfirmActivity.class);
                        intent.putExtra("page", "headerPage");
                        intent.putExtra("transferID", model.getTransferCode());
                        intent.putExtra("transDate", model.getDate());
                        intent.putExtra("transStatus", model.getStatus());
                        intent.putExtra("route", model.getRoute());
                        intent.putExtra("routeName", model.getRouteName());
                        cContext.startActivity(intent);

                    }
                }
                else if (model.getStatus().equals("IN")) {
                    if (model.getInOrOut().equals("OUT")) {

                        Intent intent = new Intent(cContext, TransferOutDetailActivity.class);
                        intent.putExtra("page", "headerPage");
                        intent.putExtra("transferID", model.getTransferCode());
                        intent.putExtra("transDate", model.getDate());
                        intent.putExtra("transStatus", model.getStatus());
                        intent.putExtra("routeName", model.getRouteName());
                        intent.putExtra("route", model.getRoute());
                        intent.putExtra("route_id", model.getRouteId());
                        cContext.startActivity(intent);

                    }
                    else {


                        TempTrIntBatchTableAdapter.delete();

                        holder.tvTransferCode.setText(model.getTransferCode());
                        holder.tvDate.setText(model.getDate());
                        //holder.tvTime.setText(model.getTransferCode());
                        holder.tvRoute.setText( model.getRoute() );

                        Intent intent = new Intent(cContext, TransferInDetailActivity.class);
                        intent.putExtra("route", (model.getRoute()));
                        intent.putExtra("date", (model.getDate()));
                        intent.putExtra("routeName", (model.getRouteName()));
                        intent.putExtra("TransferCode", String.valueOf(model.getTransferCode()));
                        //intent.putExtra("HeadID",String.valueOf(model.getHeaderID()));
                        intent.putExtra("Status", (model.getStatus()));

                        cContext.startActivity(intent);

                    }
                } else if (model.getStatus().equals("SC") || model.getStatus().equals("RR") || model.getStatus().equals("SJ")) {

                } else {

                }
            });


        } catch (Exception ex) {
            ex.printStackTrace();

        }

    }

    @Override
    public int getItemCount() {

        return TransferInList.size();
    }

    public void updateList(ArrayList<VanTransferDataModel> list) {
        TransferInList = list;
        notifyDataSetChanged();


    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvTransferCode, tvDate, tvTime, tvRoute,tvStatus;
        RelativeLayout layout;
        LinearLayout tvVanInitiated;
        ImageView ivInitiated, ivConfirmed, ivReConfirmed, ivCompleted, ivRejected,image,image1;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            layout = itemView.findViewById(R.id.layout);
            layout = itemView.findViewById(R.id.layout);
            tvTransferCode = itemView.findViewById(R.id.tv_code);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvTime = itemView.findViewById(R.id.tv_time);
            tvRoute = itemView.findViewById(R.id.tvRoute);
            image = itemView.findViewById(R.id.ivArrow);
            image1 = itemView.findViewById(R.id.image1);
            tvStatus = itemView.findViewById(R.id.tv_status);
            tvVanInitiated = itemView.findViewById(R.id.tvVanInitiated);

//            ivInitiated = itemView.findViewById(R.id.iv_Initiated_Header_adapter);
//            ivConfirmed = itemView.findViewById(R.id.iv_Confirmed_Header_adapter);
//            ivReConfirmed = itemView.findViewById(R.id.iv_ReConfirmed_Header_adapter);
//            ivCompleted = itemView.findViewById(R.id.iv_Completed_Header_adapter);
//            ivRejected = itemView.findViewById(R.id.iv_Rejected_Header_adapter);


        }
    }
}
