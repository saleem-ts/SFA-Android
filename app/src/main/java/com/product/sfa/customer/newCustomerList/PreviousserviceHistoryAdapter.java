package com.product.sfa.customer.newCustomerList;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreviousserviceHistoryAdapter extends RecyclerView.Adapter<PreviousserviceHistoryAdapter.ViewHolderCustomer>
        implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<PreviousServiceHistoryDataModel> prev_list;
    String cus_id, transcation_id, cus_name;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    String address;

    public PreviousserviceHistoryAdapter(Context cContext, ArrayList<PreviousServiceHistoryDataModel> prev_list) {
        this.cContext = cContext;
        this.prev_list = prev_list;
        this.cus_id = cus_id;
//        this.transcation_id = transaction_id;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }
    @Override
    public PreviousserviceHistoryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_previous_service_history, parent, false);
        return new PreviousserviceHistoryAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        PreviousServiceHistoryDataModel list = prev_list.get(position);
        holder.tvHeader.setText(list.getCreatedDate() +" . " +list.getServiceJobNumber());
        String detailsText = cContext.getResources().getString(R.string.complaint_title)+" : " + list.getComplaintTitle()
                + " ."+ cContext.getResources().getString(R.string.complaint_type)+":" + list.getComplaintType()
                + " . "+ cContext.getResources().getString(R.string.Asset)+": " + list.getAssetName();

        SpannableString spannableDetails = new SpannableString(detailsText);

// Loop through the string to find all dots
        for (int i = 0; i < detailsText.length(); i++) {
            if (detailsText.charAt(i) == '.') {
                // Increase dot size 1.5x
                spannableDetails.setSpan(
                        new android.text.style.RelativeSizeSpan(2.0f),
                        i,
                        i + 1,
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            }
        }

        holder.tvDetails.setText(spannableDetails);
//        holder.tvDetails.setText("Complaint Title :" +list.getComplaintTitle() +" .  Complaint Type :" +list.getComplaintType()+" .  Asset :" +list.getAssetName());
        holder.tvStatus.setText(cContext.getResources().getString(R.string.Statusn) +list.getStatus());

    }

    @Override
    public int getItemCount() {

        return prev_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvHeader,tvStatus,tvDetails;
        public ViewHolderCustomer(View view) {

            super(view);
            tvHeader = itemView.findViewById(R.id.tvHeader);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvDetails = itemView.findViewById(R.id.tvDetails);

        }
    }
}
