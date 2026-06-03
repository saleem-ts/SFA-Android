package com.product.sfa.notification;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<NotificationArrayList> notificationList;
    NotificationListener listener;


    public NotificationAdapter(Context cContext, ArrayList<NotificationArrayList> notificationList) {
        this.cContext = cContext;
        this.notificationList = notificationList;
        this.listener = (NotificationListener) cContext;
    }
    @Override
    public NotificationAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;
       view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_adapter, parent, false);
        return new NotificationAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(NotificationAdapter.@NonNull ViewHolderCustomer holder, int position) {
    try{
        final NotificationArrayList model = notificationList.get(position);

        holder.tvDate.setText(model.getDate());
//        holder.tvTime.setText(model.getTime());
        holder.tvHeader.setText(model.getMsgHeader());
        holder.tvDescription.setText(model.getMsgDescription());

        if (!model.getRnt_ReplyUserID().equals("") && model.getRnt_ReplyUserID().length() != 0) {
            holder.etMessage.setText(model.getRplyMessage());
            holder.etMessage.setFocusable(false);
            holder.ivSendImage.setVisibility(View.INVISIBLE);
            holder.tvRplyMsg.setVisibility(View.VISIBLE);
        } else {
            holder.etMessage.setText("");
            holder.etMessage.setFocusable(true);
            holder.ivSendImage.setVisibility(View.VISIBLE);
            holder.tvRplyMsg.setVisibility(View.INVISIBLE);
        }

        if (model.getRnt_ReadFlag().equals("N")) {
            holder.ivNotification.setVisibility(View.VISIBLE);
        } else {
            holder.ivNotification.setVisibility(View.GONE);
        }

        if (model.getFlag().equals("Y")) {
            holder.expandableLayout.setExpanded(true);
            model.setFlag("N");
        }

        holder.liNotification.setOnClickListener(v -> {
            holder.expandableLayout.toggle();

            if (model.getRnt_ReadFlag().equals("N")) {
                listener.expand(position);
            }

        });

        holder.ivSendImage.setOnClickListener(v -> {
            if (holder.etMessage.getText().toString().trim().equals("")) {
                holder.etMessage.setError(String.valueOf(cContext.getResources().getString(R.string.blank_reply_cannot_send)));
            } else {
                listener.clickListener(position, holder.etMessage.getText().toString().trim());
            }

        });
    } catch (Exception ex) {
        ex.printStackTrace();

    }

    }

    @Override
    public int getItemCount() {
        return notificationList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDate, tvTime, tvHeader, tvDescription, tvRplyMsg;
        ImageView ivSendImage, ivNotification;
        CardView cvSend;
        EditText etMessage;
        LinearLayout liNotification, liSend;
        ExpandableLayout expandableLayout;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tv_date_notification_adapter);
//            tvTime = itemView.findViewById(R.id.tv_time_notification_adapter);
            tvHeader = itemView.findViewById(R.id.tv_header_msg_notification_adapter);
            etMessage = itemView.findViewById(R.id.et_type_message_notification_adapter);
            tvDescription = itemView.findViewById(R.id.tv_description_msg_notification_adapter);
            ivSendImage = itemView.findViewById(R.id.iv_send_notification_adapter);
            ivNotification = itemView.findViewById(R.id.iv_notification);
            expandableLayout = itemView.findViewById(R.id.expandable_layout);
            liNotification = itemView.findViewById(R.id.li_notification_adapter);
            tvRplyMsg = itemView.findViewById(R.id.tv_rply_notification_adapter);
            cvSend = itemView.findViewById(R.id.cv_message_notification_adapter);
            liSend = itemView.findViewById(R.id.li_send);

        }
    }
}