package com.product.sfa.customer.customeroperation.collection;

import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;

import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CollectionAdapter extends RecyclerView.Adapter<CollectionAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<CollectionHeaderDataModel> item_list;
    String isAdapter;
    CollectionListener listener;
    Animation fadeInAnimation;

    public CollectionAdapter(Context cContext, ArrayList<CollectionHeaderDataModel> item_list, String isAdapter) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isAdapter = isAdapter;
        listener = (CollectionListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
        CollectionHeaderTableAdapter.init(cContext);
        CustomerTableAdapter.init(cContext);

    }
    @Override
    public CollectionAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_collection, parent, false);
        return new CollectionAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(CollectionAdapter.@NonNull ViewHolderItem holder, int position) {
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
                    Intent intent = new Intent(cContext, OrderRequestDetailItemListActivity.class);
                    intent.putExtra("pKey", String.valueOf(model.getpKey()));
                    intent.putExtra("oty_id", String.valueOf(model.getOty_id()));
                    intent.putExtra("customer_id", String.valueOf(model.getCus_id()));
                    intent.putExtra("clr_id", String.valueOf(model.getClr_id()));
                    intent.putExtra("clr_number", String.valueOf(model.getClr_collection_number()));
                    intent.putExtra("paytype", String.valueOf(model.getPayment_type()));
                    intent.putExtra("vat", String.valueOf(model.getVat()));
                    intent.putExtra("subTotal", String.valueOf(model.getSubTotal()));
                    intent.putExtra("totalAmount", String.valueOf(model.getTotalAmount()));
                    intent.putExtra("voidFlag", String.valueOf(model.getVoidFlag()));
                    intent.putExtra("uploadStatus", String.valueOf(model.getUpdate_status()));
                    intent.putExtra("createdDate", String.valueOf(model.getCreate_date()));
                    intent.putExtra("collectiondate", String.valueOf(model.getCollection_date()));
                    intent.putExtra("collectiontime", String.valueOf(model.getCollection_time()));
                    intent.putExtra("isPage", "freeSample");
                    intent.putExtra("pos", String.valueOf(position));
                    cContext.startActivity(intent);
                } else if (isAdapter.equals("draft")) {

                } else {
                    Intent intent = new Intent(cContext, CollectionDetailActivity.class);
                    intent.putExtra("customer_id", model.getCus_id());
                    intent.putExtra("transaction_id", model.getTransaction_id());
                    intent.putExtra("isPage", "collection");
                    intent.putExtra("clrID", String.valueOf(model.getClr_id()));
                    intent.putExtra("pKey", String.valueOf(model.getpKey()));
                    intent.putExtra("collectionNumber", model.getClr_collection_number());
                    intent.putExtra("comments", model.getOrd_coll_remarks());
                    intent.putExtra("typee", "");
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
                            MenuItem pdfItem = menuObject.getMenu().findItem(R.id.pdf);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                        }
                    } else {
                        menuObject.inflate(R.menu.my_options_void_menu);
                        MenuItem pdfItem = menuObject.getMenu().findItem(R.id.pdf);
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
                                listener.edit(position, model.getpKey(), model.getClr_collection_number(), "O");
                                return true;
                            case R.id.pdf:
                                listener.viewPdf(position, "O");
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            });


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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }


    @Override
    public int getItemCount() {
        return item_list.size();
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