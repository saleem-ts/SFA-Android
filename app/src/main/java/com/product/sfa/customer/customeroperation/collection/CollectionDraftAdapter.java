package com.product.sfa.customer.customeroperation.collection;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailDraftActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CollectionDraftAdapter extends RecyclerView.Adapter<CollectionDraftAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<CollectionHeaderDataModel> item_list;
    String isAdapter,payment_type,customer_id, transaction_id;
    CollectionListener listener;
    Animation fadeInAnimation;

    public CollectionDraftAdapter(Context cContext, ArrayList<CollectionHeaderDataModel> item_list, String isAdapter,String payment_type,String customer_id, String transaction_id) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isAdapter = isAdapter;
        this.payment_type = payment_type;
        this.customer_id = customer_id;
        this.transaction_id = transaction_id;
        listener = (CollectionListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
        SalesOrderDetailTableAdapter.init(cContext);
        SalesOrderHeaderTableAdapter.init(cContext);
        CollectionHeaderTableAdapter.init(cContext);
        CustomerTableAdapter.init(cContext);
        RouteTableAdapter.init(cContext);

    }
    @Override
    public CollectionDraftAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        CollectionHeaderTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_collection, parent, false);
        return new CollectionDraftAdapter.ViewHolderItem(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(CollectionDraftAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            CollectionHeaderDataModel model = item_list.get(position);
            if (isAdapter.equals("newCollection")) {
            } else {


                holder.tv_delete.setVisibility(View.GONE);
            }

            holder.tvRequestCode.setText(model.getClr_collection_number());
            holder.tvDate.setText(model.getCollection_date());
            holder.tvTime.setText(model.getCollection_time() + " | " + model.getPayment_type());
            if (model.getVoidFlag().equals("0")) {
                holder.liEditImg.setVisibility(View.VISIBLE);
                holder.tvVoidFlag.setText(R.string.Active);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));

            } else {
                holder.liEditImg.setVisibility(View.GONE);
                holder.tvVoidFlag.setText(R.string.Void);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            }

            Log.d("pkey", String.valueOf(model.getpKey()));

            holder.rlCollection.setOnClickListener(view -> {
                holder.rlCollection.startAnimation(fadeInAnimation);
                if (isAdapter.equals("newCollection")) {
//                Intent intent = new Intent(cContext, CollectionDetailActivity.class);
//                intent.putExtra("customer_id", model.getCus_id());
//                intent.putExtra("transaction_id", model.getTransaction_id());
//                intent.putExtra("isPage", "newCollection");
//                intent.putExtra("clrID", String.valueOf(model.getpKey()));
//                intent.putExtra("collectionNumber", model.getClr_collection_number());
//                intent.putExtra("comments", model.getOrd_coll_remarks());
//
//                cContext.startActivity(intent);
                } else if (isAdapter.equals("draft")) {
                    if (model.getVoidFlag().equals("0")) {
                        deleteSalesTable();
                        Intent intent = new Intent(cContext, CollectionDetailDraftActivity.class);
//                Intent intent = new Intent(cContext, CollectionDetailActivity.class);
                        intent.putExtra("customer_id", model.getCus_id());
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", "draft");
                        intent.putExtra("clrID", String.valueOf(model.getClr_id()));
                        intent.putExtra("pKey", String.valueOf(model.getpKey()));
                        intent.putExtra("collectionNumber", model.getClr_collection_number());
                        intent.putExtra("comments", model.getOrd_coll_remarks());
                        intent.putExtra("typee", "");
                        intent.putExtra("payment_type", model.getPayment_type());
                        if (model.getDraft_php().equals("N")) {
                            String toDate = "";
                            try {


                                DateTimeModel modeldt = new DateTimeModel();
                                modeldt.setValue(String.valueOf(model.getExpectedDate()));
                                modeldt.setFromFormat(DateTimeModel.DD_MM_YYYY3);
                                modeldt.setToFormat(DateTimeModel.DDMMMYYYY);
                                toDate = DateTimeUtils.parseTwoDateFormats(modeldt);
                            } catch (Exception ex) {
                                toDate = model.getExpectedDate();
                            }
                            intent.putExtra("expecteddate", toDate);
                        } else {
                            intent.putExtra("expecteddate", model.getExpectedDate());
                        }
                        cContext.startActivity(intent);
                    }
                } else {
                    Intent intent = new Intent(cContext, CollectionDetailActivity.class);
                    intent.putExtra("customer_id", model.getCus_id());
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("isPage", "collection");
                    intent.putExtra("clrID", String.valueOf(model.getClr_id()));
                    intent.putExtra("pKey", String.valueOf(model.getpKey()));
                    intent.putExtra("collectionNumber", model.getClr_collection_number());
                    intent.putExtra("comments", model.getOrd_coll_remarks());
                    intent.putExtra("typee", "");
                    intent.putExtra("payment_type", model.getPayment_type());
                    cContext.startActivity(intent);
                }

            });
            holder.liEditImg.setOnClickListener(v -> {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCus_id());
                PopupMenu menuObject = new PopupMenu(cContext, v);
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {
                        if (model.getVoidFlag().equals("0")) {
                            menuObject.inflate(R.menu.my_options_void_pdf);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                        }
                    } else {
                        menuObject.inflate(R.menu.my_options_void_menu);
                    }
                } else {
                    if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {
                        if (model.getVoidFlag().equals("0")) {
                            menuObject.inflate(R.menu.my_options_menu_print_sales);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                        }
                    } else {
                        menuObject.inflate(R.menu.print_menu);
                        MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.Download_Opening);
                        if (documentUploadItem != null) {
                            documentUploadItem.setVisible(false);

                        }
                    }
                }

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.delete:
                                listener.edit(position, model.getpKey(), model.getClr_collection_number(), "D");
                                return true;
                            case R.id.pdf:
                                listener.viewPdf(position, "D");
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }



//        if(model.getVoidFlag().equals("1")){
//            holder.liEditImg.setVisibility(View.GONE);
//        }
//        else {
//            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
//                holder.liEditImg.setOnClickListener(v -> {
//
//                    if (model.getVoidFlag().equals("0")) {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_void_pdf);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
////                            case R.id.edit:
////                                Intent intent = new Intent(cContext, CollectionDetailActivity.class);
////                                intent.putExtra("customer_id", model.getCus_id());
////                                intent.putExtra("transaction_id", model.getTransaction_id());
////                                intent.putExtra("isPage", "edit");
////                                intent.putExtra("comments", model.getOrd_coll_remarks());
////                                intent.putExtra("pkey", String.valueOf(model.getpKey()));
////                                cContext.startActivity(intent);
////                                return true;
//                                    case R.id.delete:
//                                        listener.edit(position, model.getpKey(), model.getClr_collection_number());
//                                        return true;
//                                    case R.id.pdf:
//                                        listener.viewPdf(position);
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    } else {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_print_menu);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.pdf:
//                                        listener.viewPdf(position);
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    }
//                });
//            }
//            else{
//                holder.liEditImg.setOnClickListener(v -> {
//
//                    if (model.getVoidFlag().equals("0")) {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_menu_print_sales);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
////                            case R.id.edit:
////                                Intent intent = new Intent(cContext, CollectionDetailActivity.class);
////                                intent.putExtra("customer_id", model.getCus_id());
////                                intent.putExtra("transaction_id", model.getTransaction_id());
////                                intent.putExtra("isPage", "edit");
////                                intent.putExtra("comments", model.getOrd_coll_remarks());
////                                intent.putExtra("pkey", String.valueOf(model.getpKey()));
////                                cContext.startActivity(intent);
////                                return true;
//                                    case R.id.delete:
//                                        listener.edit(position, model.getpKey(), model.getClr_collection_number());
//                                        return true;
//                                    case R.id.pdf:
//                                        listener.viewPdf(position);
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    } else {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_print_menu);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.pdf:
//                                        listener.viewPdf(position);
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    }
//                });
//            }
//        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    private void deleteSalesTable() {
        try {
            SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
//        chmodel.setTransactionID(transactionId);
//        chmodel.setCusId(cusId);
//        chmodel.setUsrId(LoginSharedPref.getUsrId());
//        if ((isPage.equals("edit"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headId));
//        }
//        if ((isPage.equals("recent"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//        }
            SalesOrderHeaderTableAdapter.deletetrxnhdr();
            SalesOrderDetailTableAdapter.deletetrxndetail();

//        SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
            SalesHeaderEntry();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }


    }

    private void SalesHeaderEntry() {
        try {
            long pKey = 0;
            SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
            chmodel.setTransaction_id(transaction_id);
            chmodel.setCus_id(customer_id);
            String ordseq = RouteTableAdapter.GetNextOrdSequence();
            String orderNumber = "ORD_" + LoginSharedPref.getRouteCode() + "_" + ordseq;

//        if ((isPage.equals("edit"))){

//        }
            pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            SalesOrderHeaderTableAdapter.updateCollectionNumber(pKey, orderNumber);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
        //        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
        //SalesOrderHeaderTableAdapter.updateSalesNumber(pKey, orderNumber);

//
    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        //  public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvRequestCode, tvDate, tvTime, tvCount,tvVoidFlag;
        ImageView ivOptions;
        RelativeLayout rlCollection;
        TextView tv_delete;
        LinearLayout liEditImg;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvRequestCode = itemView.findViewById(R.id.tv_request_code);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvTime = itemView.findViewById(R.id.tv_time);
            ivOptions = itemView.findViewById(R.id.iv_options_collection_adapter);
            tvCount = itemView.findViewById(R.id.tv_number);
            rlCollection = itemView.findViewById(R.id.rl_collection_details);
            tv_delete = itemView.findViewById(R.id.tv_delete_collection_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_flag);
            liEditImg = itemView.findViewById(R.id.li_edit_img);

        }
    }

}
//  listener.edit(position,model.getpKey());

//        public boolean onCreateOptionsMenu(Menu menu) {
//            MenuInflater inflater = getMenuInflater();
//            inflater.inflate(R.menu.my_options_menu, menu);
////            return true;
////        }
//        public boolean onOptionsItemSelected(MenuItem item) {
//            switch (item.getItemId()) {
//                case R.id.edit:
//                    Intent intent = new Intent(CollectionActivity.this, CollectionDetailActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("isPage", "edit");
//                    intent.putExtra("comments", newCollection_list.get(pos).getOrd_coll_remarks());
//                    intent.putExtra("pkey", String.valueOf(pkey));
//                    startActivity(intent);
//                    return true;
//                case R.id.delete:
////                    showAlertDialog("Alert","Do you want to continue","Yes","No","delete",pos);
//                    return true;
//                default:
//                    return super.onOptionsItemSelected(item);
//            }
//        }
