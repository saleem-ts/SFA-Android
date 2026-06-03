
package com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.creditNoteRequest.creditNoteRequestComplete.CreditNoteRequestListener;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONException;

import java.util.ArrayList;

public class OpenReturnItemFilterAdapter extends RecyclerView.Adapter<OpenReturnItemFilterAdapter.ViewHolderItem> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<OpenReturnItemFilterDataModel> summaryList;
    OpenReturnItemFilterListener listener;
    LanguageManager languageManager;


    public OpenReturnItemFilterAdapter(Context cContext, ArrayList<OpenReturnItemFilterDataModel> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        listener = (OpenReturnItemFilterListener) cContext;
        languageManager = new LanguageManager(cContext);


    }
    

    public OpenReturnItemFilterAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.open_return_item_filter_adapter, parent, false);
        return new OpenReturnItemFilterAdapter.ViewHolderItem(view);

    }

    @Override
    public void onBindViewHolder(@NonNull  OpenReturnItemFilterAdapter.ViewHolderItem holder, int position) {
        final OpenReturnItemFilterDataModel model = summaryList.get(position);
        try {
            holder.tvInvoiceCode.setText(model.getItemcode());
            holder.tvItemName.setText(model.getItemName());
            if (model.getSpec().equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                if (languageManager.getLang().equals("en")) {
                    holder.tvBatch.setText(R.string.batch);
                } else if (languageManager.getLang().equals("ar")) {
                    holder.tvBatch.setText(R.string.batch);
                }
            } else if (model.getSpec().equals("S")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                if (languageManager.getLang().equals("en")) {
                    holder.tvBatch.setText(R.string.serial);
                } else if (languageManager.getLang().equals("ar")) {
                    holder.tvBatch.setText(R.string.serial);
                }
            } else {
                holder.tvBatch.setVisibility(View.GONE);
            }

//        holder.rlParent.setOnClickListener(view -> {
//            Intent intent = new Intent();
//            intent.putExtra("ItemCode", model.getItemcode());
//            intent.putExtra("ItemName", model.getItemName());
//            setResult(RESULT_OK, intent);
//            finish();
//        });
            holder.rlParent.setOnClickListener(v -> {

                listener.SelectItem(position, model.getDld_itm_ID(), model.getItemName(), model.getSpec(), model.getWeighingItem());
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }


    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public int getItemCount() {
        return summaryList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        RelativeLayout rlParent;
        TextView tvInvoiceCode,tvItemName,tvBatch;
        public ViewHolderItem(View view) {
            super(view);
            tvInvoiceCode=view.findViewById(R.id.tv_item_code_rework);
            rlParent=view.findViewById(R.id.rl_select_item_adapter);
            tvItemName=view.findViewById(R.id.tv_item_name_rework);
            tvBatch=view.findViewById(R.id.tv_batch);
            tvInvoiceCode.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));

        }
    }
    public void updateList(ArrayList<OpenReturnItemFilterDataModel> list) {
        summaryList = list;
        notifyDataSetChanged();

    }
}
