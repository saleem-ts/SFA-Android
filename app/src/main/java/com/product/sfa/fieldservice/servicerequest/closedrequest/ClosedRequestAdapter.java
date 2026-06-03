package com.product.sfa.fieldservice.servicerequest.closedrequest;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.closedrequest.resolvedrequestdetail.ResolvedRequestHeaderActivity;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ClosedRequestAdapter extends RecyclerView.Adapter<ClosedRequestAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ClosedRequestModel> itemList;

    public ClosedRequestAdapter(Context cContext, ArrayList<ClosedRequestModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }

    @Override
    public ClosedRequestAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_closed_request, parent, false);
        return new ClosedRequestAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ClosedRequestAdapter.ViewHolderCustomer holder, int position) {
        final ClosedRequestModel model = itemList.get(position);


      //  holder.tv_item_id.setText(model.getSerialNum()+" - "  +model.getAsset_typeName());

        DateTimeModel model4 = new DateTimeModel();
        model4.setValue(model.getCreatedTime());
        model4.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        model4.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        String ActualStartTime = DateTimeUtils.parseTwoDateFormats(model4);
        holder.tv_item_id.setText(cContext.getResources().getString(R.string.Created_on) + model.getCreatedDate() +" | " + model.getCreatedTime());
        holder.tv_serviceClosed.setText(cContext.getResources().getString(R.string.completed_on) + model.getClosedDate() +" | " + model.getCloseTime());
        holder.tv_service_req.setText(model.getReqCode());
        holder.rlParent.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, ResolvedRequestHeaderActivity.class);
                intent.putExtra("req_id",model.getRequestId());
                intent.putExtra("req_Code",model.getReqCode());
                intent.putExtra("Created_on" ,  model.getCreatedDate() +" | " + model.getCreatedTime());
                intent.putExtra("Closed_on" ,  model.getClosedDate() +" | " + model.getCloseTime());
                cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_item_name, tv_item_id, tv_service_req,tv_serviceClosed;
        RelativeLayout rlParent;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tv_item_name = itemView.findViewById(R.id.tv_service_date);
            tv_item_id = itemView.findViewById(R.id.tv_service_item);
            tv_service_req = itemView.findViewById(R.id.tv_service_req);
            tv_serviceClosed = itemView.findViewById(R.id.tv_service_item_ClosedDate);
            rlParent = itemView.findViewById(R.id.rl_parent);
        }
    }

    public void updateList(ArrayList<ClosedRequestModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }
    }