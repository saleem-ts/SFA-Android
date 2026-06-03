package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;

import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.batch.ReturnRequestBatchActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.serial.ReturnRequestSerialActivity;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnRequestDetailAdapter extends RecyclerView.Adapter<ReturnRequestDetailAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ReturnRequestDetailDataModel> List;
    Boolean isEditing = false;
    CollectionDetailsListener listener;
    ReturnRequestImageListener ivListener;
    String cusID;
    ProgressBar progressBar;

    public ReturnRequestDetailAdapter(Context cContext, ArrayList<ReturnRequestDetailDataModel> List,String cusID) {
        this.cContext = cContext;
        this.List = List;
        this.cusID = cusID;
        this.listener = (CollectionDetailsListener) cContext;
        this.ivListener = (ReturnRequestImageListener) cContext;
        progressBar=new ProgressBar(cContext);
        ItemsUOMTableAdapter.init(cContext);
    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType ) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_request_detail_adapter, parent, false);

        return new ViewHolderCustomer(view,new CustomTextWatcher());

    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final ReturnRequestDetailDataModel model = List.get(position);
        try {
            String value = CustomerTableAdapter.getReturnRequestBatch(cusID);

            holder.tvItemCode.setText(model.getItemCode());
            holder.tvItemName.setText(model.getItemName());
            holder.tvTransType.setText(model.getTransType());
            holder.tvHigherQty.setText(model.getHQty());
            holder.tvLowerQty.setText(model.getLQty());
            holder.etHQty.setText(model.getCaseQty());
            holder.etLQty.setText(model.getPieceQty());
            if (model.getWeighingItem().equals("Y")) {
                holder.ivLPlus.setVisibility(View.GONE);
                holder.ivLminus.setVisibility(View.GONE);
                holder.etLQty.setVisibility(View.GONE);
                holder.tvLowerQty.setVisibility(View.GONE);
            } else {
                holder.ivLPlus.setVisibility(View.VISIBLE);
                holder.ivLminus.setVisibility(View.VISIBLE);
                holder.etLQty.setVisibility(View.VISIBLE);
                holder.tvLowerQty.setVisibility(View.VISIBLE);
            }
            if (model.getWeighingItem().equals("Y")) {
                holder.etHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etHQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
            } else {
                holder.etHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            if (model.getHQty().equals("0")) {
                holder.tvHUom.setText("-");
            } else {
                holder.tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getHuom()));
            }
            if (model.getLQty().equals("0")) {
                holder.tvLUom.setText("-");
            } else {
                holder.tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLuom()));
            }


            byte[] Array = (model.getItem_img());
            if (Array != null && Array.length > 0) {
                holder.tv_seperator_reason_image.setVisibility(View.VISIBLE);
                holder.tv_val_perc_txt.setVisibility(View.VISIBLE);

            } else {
                holder.tv_seperator_reason_image.setVisibility(View.GONE);
                holder.tv_val_perc_txt.setVisibility(View.GONE);
            }


            if (!model.getReasonId().equals("0")) {
                holder.tv_reason_added.setVisibility(View.VISIBLE);
            } else {
                holder.tv_reason_added.setVisibility(View.GONE);
            }


//        if (!model.getReasonId().equals("0")){
//            holder.tv_reason_added.setText("Image added | Reason Added");
//            holder.tv_reason_added.setVisibility(View.VISIBLE);
//        }
//        else{
//            holder.tv_reason_added.setVisibility(View.GONE);
//        }

//        holder.rl_layout.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, LoadinDetailActivity.class);
//            intent.putExtra("page",page);
//            cContext.startActivity(intent);
//        });
            if (model.getSpec().equals("Y") && value.equals("Y")) {

                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Batch.setText(R.string.batch);
                holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

            } else if (model.getSpec().equals("S") && value.equals("Y")) {
                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Batch.setText(R.string.serial);
                holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            } else {

                holder.tv_Batch.setVisibility(View.GONE);

            }
            if ((model.getSpec().equals("Y") || model.getSpec().equals("S")) && value.equals("Y")) {
                holder.etHQty.setFocusable(false);
                holder.etHQty.setClickable(true);
                holder.etHQty.setCursorVisible(false);
            } else {
                holder.etHQty.setFocusable(true);
                holder.etHQty.setFocusableInTouchMode(true);
                holder.etHQty.setClickable(true);
                holder.etHQty.setCursorVisible(true);
            }

            holder.rl_item.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ivListener.callPopup(position);


                }
            });


//        holder.ivHplus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//                    if (!progressBar.isShowing()) {
//                        progressBar.show();
//                    }
//                    new Handler().postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//
//                            if (model.getSpec().equals("Y") && value.equals("Y")) {
//                                Intent intent;
//                                intent = new Intent(cContext, ReturnRequestBatchActivity.class);
//                                intent.putExtra("ItemId", model.getPrd_id());
//                                intent.putExtra("ItemCode", model.getItemCode());
//                                intent.putExtra("ItemName", model.getItemName());
//                                intent.putExtra("Hqty", holder.etHQty.getText().toString());
//                                intent.putExtra("Lqty", holder.etLQty.getText().toString());
//                                intent.putExtra("sysHQty", model.getHQty());
//                                intent.putExtra("sysLQty", model.getLQty());
//                                intent.putExtra("Huom", model.getHuom());
//                                intent.putExtra("Luom", model.getLuom());
//                                intent.putExtra("Index", String.valueOf(model.getIndex()));
//                                if (progressBar.isShowing()) {
//                                    progressBar.dismiss();
//                                }
//                                ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
//                            } else if (model.getSpec().equals("S") && value.equals("Y")) {
//                                Intent intent;
//                                intent = new Intent(cContext, ReturnRequestSerialActivity.class);
//                                intent.putExtra("ItemId", model.getPrd_id());
//                                intent.putExtra("ItemCode", model.getItemCode());
//                                intent.putExtra("ItemName", model.getItemName());
//                                intent.putExtra("Hqty", holder.etHQty.getText().toString());
//                                intent.putExtra("Lqty", holder.etLQty.getText().toString());
//                                intent.putExtra("sysHQty", model.getHQty());
//                                intent.putExtra("sysLQty", model.getLQty());
//                                intent.putExtra("Huom", model.getHuom());
//                                intent.putExtra("Luom", model.getLuom());
//                                intent.putExtra("Index", String.valueOf(model.getIndex()));
//                                if (progressBar.isShowing()) {
//                                    progressBar.dismiss();
//                                }
//                                ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
//                            } else {
//                                holder.ivHplus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                                holder.etHQty.clearFocus();
//                                int x = holder.etHQty.getText().length();
//                                if (holder.etHQty.getText().length() > 0) {
//                                    if (Integer.parseInt(model.getHQty()) > Integer.parseInt(holder.etHQty.getText().toString())) {
//
//                                        int val = Integer.parseInt(holder.etHQty.getText().toString());
//                                        val = val + 1;
//                                        holder.etHQty.setText(String.valueOf(val));
//                                        model.setCaseQty(String.valueOf(val));
//                                        listener.PlusPressed(position);
//                                        //
//                                        isEditing = false;
//                                        //int adjQty = Integer.parseInt(model.getHQty()) - val;
//                                        //TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
////                            TransferInDetailTableAdapter.updateCHQTY(TransferCode,model.getItemID(),String.valueOf(val));
//                                        //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
//                                    } else {
//                                        holder.etHQty.setText(model.getHQty());
//                                        model.setCaseQty(model.getHQty());
//                                        //
//                                    }
//                                } else {
//                                    holder.etHQty.setText(model.getHQty());
//                                    model.setCaseQty(model.getHQty());
//                                    //
//                                }
//
//                                listener.PlusPressed(position);
//                            }
//                            if (progressBar.isShowing()) {
//                                progressBar.dismiss();
//                            }
//                        }
//                    }, 1000); // Delay to show progress bar effect
//                }
//            }
//        });


            holder.ivHplus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
                    new Handler().postDelayed(() -> {
                        Intent intent = null;
                        boolean isBatch = model.getSpec().equals("Y") && value.equals("Y");
                        boolean isSerial = model.getSpec().equals("S") && value.equals("Y");

                        if (isBatch) {
                            intent = new Intent(cContext, ReturnRequestBatchActivity.class);
                        } else if (isSerial) {
                            intent = new Intent(cContext, ReturnRequestSerialActivity.class);
                        }

                        if (intent != null) {
                            intent.putExtra("ItemId", model.getPrd_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getHQty());
                            intent.putExtra("sysLQty", model.getLQty());
                            intent.putExtra("Huom", model.getHuom());
                            intent.putExtra("Luom", model.getLuom());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            progressBar.dismiss();
                            ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            holder.ivHplus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etHQty.clearFocus();
                            if (model.getWeighingItem().equals("Y")) {
                                double currentQty = 0.0;
                                try {
                                    String txt = holder.etHQty.getText().toString().trim();
                                    currentQty = (txt.isEmpty() || txt.equals(".")) ? 0.0 : Double.parseDouble(txt);
                                } catch (Exception ignored) {}

//                                double currentQty = holder.etHQty.getText().length() > 0 ? Double.parseDouble(holder.etHQty.getText().toString()) : 0;
                                double maxQty = Double.parseDouble(model.getHQty());

                                if (currentQty < maxQty) {
                                    holder.etHQty.setText(String.valueOf(currentQty + 1));
                                    model.setCaseQty(String.valueOf(currentQty + 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etHQty.setText(model.getHQty());
                                    model.setCaseQty(model.getHQty());
                                }
                            } else {
                                int currentQty = holder.etHQty.getText().length() > 0 ? Integer.parseInt(holder.etHQty.getText().toString()) : 0;
                                int maxQty = Integer.parseInt(model.getHQty());

                                if (currentQty < maxQty) {
                                    holder.etHQty.setText(String.valueOf(currentQty + 1));
                                    model.setCaseQty(String.valueOf(currentQty + 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etHQty.setText(model.getHQty());
                                    model.setCaseQty(model.getHQty());
                                }
                            }

                        }
                        progressBar.dismiss();
                    }, 1000); // Reduced delay for a smoother effect
                }
            });

            holder.ivLPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (model.getSpec().equals("Y") && value.equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, ReturnRequestBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getHQty());
                            intent.putExtra("sysLQty", model.getLQty());
                            intent.putExtra("Huom", model.getHuom());
                            intent.putExtra("Luom", model.getLuom());
                            intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                        } else if (model.getSpec().equals("S") && value.equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, ReturnRequestSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getHQty());
                            intent.putExtra("sysLQty", model.getLQty());
                            intent.putExtra("Huom", model.getHuom());
                            intent.putExtra("Luom", model.getLuom());
                            intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            holder.ivLPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etLQty.clearFocus();
                            int x = holder.etLQty.getText().length();
                            if (holder.etLQty.getText().length() > 0) {
                                if (Integer.parseInt(model.getLQty()) > Integer.parseInt(holder.etLQty.getText().toString())) {

                                    int val = Integer.parseInt(holder.etLQty.getText().toString());
                                    val = val + 1;
                                    holder.etLQty.setText(String.valueOf(val));
                                    model.setPieceQty(String.valueOf(val));
                                    //
                                    isEditing = false;
                                    listener.PlusPressed(position);
                                    //int adjQty = Integer.parseInt(model.getHQty()) - val;
                                    //TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
//                            TransferInDetailTableAdapter.updateCHQTY(TransferCode,model.getItemID(),String.valueOf(val));
                                    //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
                                } else {
                                    holder.etLQty.setText(model.getLQty());
                                    model.setPieceQty(model.getLQty());

                                }
                            } else {
                                holder.etLQty.setText(model.getLQty());
                                model.setPieceQty(model.getLQty());

                            }
                        }


                    }
                }
            });
            holder.ivLminus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (model.getSpec().equals("Y") && value.equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, ReturnRequestBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getHQty());
                            intent.putExtra("sysLQty", model.getLQty());
                            intent.putExtra("Huom", model.getHuom());
                            intent.putExtra("Luom", model.getLuom());
                            intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                        } else if (model.getSpec().equals("S") && value.equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, ReturnRequestSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getHQty());
                            intent.putExtra("sysLQty", model.getLQty());
                            intent.putExtra("Huom", model.getHuom());
                            intent.putExtra("Luom", model.getLuom());
                            intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            holder.ivLminus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etLQty.clearFocus();

                            if (holder.etLQty.getText().length() > 0) {
                                if (0 < Integer.parseInt(holder.etLQty.getText().toString())) {

                                    int val = Integer.parseInt(holder.etLQty.getText().toString());
                                    val = val - 1;
                                    holder.etLQty.setText(String.valueOf(val));
                                    model.setPieceQty(String.valueOf(val));
                                    listener.PlusPressed(position);

                                    isEditing = false;
                                    //int adjQty = Integer.parseInt(model.getHQty()) - val;
                                    //TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
//                            TransferInDetailTableAdapter.updateCHQTY(TransferCode,model.getItemID(),String.valueOf(val));
                                    //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
                                } else {
                                    holder.etLQty.setText("0");
                                    model.setPieceQty("0");

                                }
                            } else {
                                holder.etLQty.setText("0");
                                model.setPieceQty("0");

                            }
                        }
                    }

                }
            });

            holder.ivHMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (model.getSpec().equals("Y") && value.equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, ReturnRequestBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getHQty());
                            intent.putExtra("sysLQty", model.getLQty());
                            intent.putExtra("Huom", model.getHuom());
                            intent.putExtra("Luom", model.getLuom());
                            intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);

                        } else if (model.getSpec().equals("S") && value.equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, ReturnRequestSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getHQty());
                            intent.putExtra("sysLQty", model.getLQty());
                            intent.putExtra("Huom", model.getHuom());
                            intent.putExtra("Luom", model.getLuom());
                            intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            holder.ivHMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etLQty.clearFocus();

                            if (holder.etHQty.getText().length() > 0) {
                                if (model.getWeighingItem().equals("Y")) {
                                    double maxQty = Double.parseDouble(model.getHQty());

                                    String txt = holder.etHQty.getText().toString().trim();
                                    if (txt.isEmpty() || txt.equals(".")) txt = "0";

                                    double currentVal;
                                    try {
                                        currentVal = Double.parseDouble(txt);
                                    } catch (Exception e) {
                                        currentVal = 0.0;
                                    }
                                    if (currentVal > maxQty) currentVal = maxQty;
                                    if (currentVal < 0) currentVal = 0;
                                    if (currentVal > 0) {
                                        currentVal -= 1;
                                    }

                                    holder.etHQty.setText(String.valueOf(currentVal));
                                    model.setCaseQty(String.valueOf(currentVal));
                                    listener.PlusPressed(position);


                                } else {
                                    int maxQty = Integer.parseInt(model.getHQty());

                                    String txt = holder.etHQty.getText().toString().trim();
                                    int currentVal;

                                    try {
                                        currentVal = txt.isEmpty() ? 0 : Integer.parseInt(txt);
                                    } catch (Exception e) {
                                        currentVal = 0;
                                    }
                                    if (currentVal > maxQty) currentVal = maxQty;
                                    if (currentVal < 0) currentVal = 0;
                                    if (currentVal > 0) {
                                        currentVal -= 1;
                                    }
                                    holder.etHQty.setText(String.valueOf(currentVal));
                                    model.setCaseQty(String.valueOf(currentVal));
                                    listener.PlusPressed(position);
                                }

                            } else {
                                holder.etHQty.setText("0");
                                model.setCaseQty("0");

                            }
                        }
                    }
                }
            });

            holder.etHQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y") && value.equals("Y")) {
                        Intent intent;
                        intent = new Intent(cContext, ReturnRequestBatchActivity.class);
                        intent.putExtra("ItemId", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("Hqty", holder.etHQty.getText().toString());
                        intent.putExtra("Lqty", holder.etLQty.getText().toString());
                        intent.putExtra("sysHQty", model.getHQty());
                        intent.putExtra("sysLQty", model.getLQty());
                        intent.putExtra("Huom", model.getHuom());
                        intent.putExtra("Luom", model.getLuom());
                        intent.putExtra("TransType", model.getTransType());
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                    } else if (model.getSpec().equals("S") && value.equals("Y")) {
                        Intent intent;
                        intent = new Intent(cContext, ReturnRequestSerialActivity.class);
                        intent.putExtra("ItemId", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("Hqty", holder.etHQty.getText().toString());
                        intent.putExtra("Lqty", holder.etLQty.getText().toString());
                        intent.putExtra("sysHQty", model.getHQty());
                        intent.putExtra("sysLQty", model.getLQty());
                        intent.putExtra("Huom", model.getHuom());
                        intent.putExtra("Luom", model.getLuom());
                        intent.putExtra("TransType", model.getTransType());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                    } else {
//                        holder.etHQty.getText().clear();
                        holder.etHQty.setFocusable(true);
                        holder.etHQty.setFocusableInTouchMode(true);
                        holder.etHQty.requestFocus();
                        InputMethodManager imm = (InputMethodManager) cContext.getSystemService(Context.INPUT_METHOD_SERVICE);
                        if (imm != null) {
                            imm.showSoftInput(holder.etHQty, InputMethodManager.SHOW_IMPLICIT);
                        }
                    }
                }
            });
            holder.etLQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y") && value.equals("Y")) {
                        Intent intent;
                        intent = new Intent(cContext, ReturnRequestBatchActivity.class);
                        intent.putExtra("ItemId", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("Hqty", holder.etHQty.getText().toString());
                        intent.putExtra("Lqty", holder.etLQty.getText().toString());
                        intent.putExtra("sysHQty", model.getHQty());
                        intent.putExtra("sysLQty", model.getLQty());
                        intent.putExtra("Huom", model.getHuom());
                        intent.putExtra("Luom", model.getLuom());
                        intent.putExtra("TransType", model.getTransType());
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                    } else if (model.getSpec().equals("S") && value.equals("Y")) {
                        Intent intent;
                        intent = new Intent(cContext, ReturnRequestSerialActivity.class);
                        intent.putExtra("ItemId", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("Hqty", holder.etHQty.getText().toString());
                        intent.putExtra("Lqty", holder.etLQty.getText().toString());
                        intent.putExtra("sysHQty", model.getHQty());
                        intent.putExtra("sysLQty", model.getLQty());
                        intent.putExtra("Huom", model.getHuom());
                        intent.putExtra("Luom", model.getLuom());
                        intent.putExtra("TransType", model.getTransType());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        ((ReturnRequestDetailActivity) cContext).startActivityForResult(intent, 1);
                    } else {
//                        holder.etLQty.getText().clear();
                        holder.etHQty.setFocusable(true);
                        holder.etHQty.setFocusableInTouchMode(true);
                        holder.etHQty.requestFocus();
                    }
                }
            });
            holder.etHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
//                    holder.etCaseQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "case", holder.etHQty);
                        holder.etHQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {
                        holder.etHQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
//                        if (listener != null) {
//                            view.post(new Runnable() {
//                                @Override
//                                public void run() {
//                                    listener.PlusPressed(position);
//                                }
//                            });
//                        }
                    }

                }
            });
            holder.etLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
//                        holder.etPieceQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "piece", holder.etLQty);
                        holder.etLQty.addTextChangedListener(holder.textWatcher);

                        isEditing = true;
                    } else {
                        holder.etLQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                        if (listener != null) {
                            view.post(new Runnable() {
                                @Override
                                public void run() {
                                    listener.PlusPressed(position);
                                }
                            });
                        }
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }
    @Override
    public int getItemCount()
    {
        return List.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemCode,tvItemName,tv_Batch,tvHigherQty,tvLowerQty, tvHUom, tvLUom,tv_reason_added,tv_seperator_reason_image,tv_val_perc_txt, tvTransType;
        RelativeLayout rl_layout,rl_item;
        EditText etHQty, etLQty;
        LinearLayout llHPlus,llLPlus, llHMinus, llLMinus;
        ImageView ivHMinus, ivHplus, ivLminus, ivLPlus;
        public CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView,  CustomTextWatcher watcher) {
            super(itemView);
            tv_Batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvHigherQty = itemView.findViewById(R.id.tv_HQty_elg_qty);
            tvLowerQty = itemView.findViewById(R.id.tv_luom_elg_qty);
            tvHUom = itemView.findViewById(R.id.tv_Hqty_elg_qty);
            tvLUom = itemView.findViewById(R.id.tv_Huom_elg_qty);
            rl_layout = itemView.findViewById(R.id.rl_layout);
            rl_item = itemView.findViewById(R.id.rl_item);
            etHQty = itemView.findViewById(R.id.et_higher_qty);
            etLQty = itemView.findViewById(R.id.et_lower_qty);
            llHPlus = itemView.findViewById(R.id.li_plus_case_sales_adapter);
            llLPlus = itemView.findViewById(R.id.li_pc_plus_collection_detail_adapter);
            llHMinus = itemView.findViewById(R.id.li_minus_case_collection_detail_adapter);
            llLMinus = itemView.findViewById(R.id.li_pc_minus_collection_detail_adapter);
            ivHMinus = itemView.findViewById(R.id.iv_minus_case_collection_detail_adapter);
            ivLminus = itemView.findViewById(R.id.iv_pc_minus_collection_detail_adapter);
            ivHplus = itemView.findViewById(R.id.iv_plus_case_collection_detail_adapter);
            ivLPlus = itemView.findViewById(R.id.iv_pc_plus_collection_detail_adapter);
            tvTransType = itemView.findViewById(R.id.tv_trans_type_invoice_summary_adapter);
            tv_reason_added = itemView.findViewById(R.id.tv_reason_added);

            tv_reason_added = itemView.findViewById(R.id.tv_reason_added);
            tv_val_perc_txt = itemView.findViewById(R.id.tv_val_perc_txt);
            tv_seperator_reason_image = itemView.findViewById(R.id.tv_seperator_reason_image);
            this.textWatcher = watcher;


        }
    }
    public void updateList(ArrayList<ReturnRequestDetailDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal;
        private EditText etPieceQty;


        public void updatePosition(int position, String tvFlag,  EditText etPieceQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.etPieceQty = etPieceQty;

        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (isEditing) {
                    strText = s.toString().trim();

                    if (tvFlag.equals("case")) {
                        List.get(position).setCaseQty(strText);
                        if (List.get(position).getCaseQty().equals("")) {
                            List.get(position).setCaseQty("0");
//                            listener.PlusPressed(position);
                        } else {
                            if (List.get(position).getWeighingItem().equals("Y")) {
                                String sysQtyStr = List.get(position).getHQty();

                                if (strText.equals(".") || strText.equals("-")) {
                                    return; // don't parse yet
                                }

                                double sysQty = Double.parseDouble(sysQtyStr);
                                double enteredQty = Double.parseDouble(strText);

                                if (sysQty > enteredQty) {
                                    List.get(position).setCaseQty(strText);
//                                    listener.PlusPressed(position);
                                } else {
                                    List.get(position).setCaseQty(List.get(position).getHQty());
//                                    listener.PlusPressed(position);
                                }

//
//                            if (Double.parseDouble(List.get(position).getHQty())>Double.parseDouble(strText)) {
//                                List.get(position).setCaseQty(strText);
//                                listener.PlusPressed(position);}
//                            else{
//                                List.get(position).setCaseQty(List.get(position).getHQty());
//                                listener.PlusPressed(position);
//                            }
//                                listener.PlusPressed(position);
                            } else {
                                if (Integer.parseInt(List.get(position).getHQty()) > Integer.parseInt(strText)) {
                                    List.get(position).setCaseQty(strText);
//                                    listener.PlusPressed(position);
                                } else {
                                    List.get(position).setCaseQty(List.get(position).getHQty());
//                                    listener.PlusPressed(position);
                                }
//                                listener.PlusPressed(position);
                            }

                        }

                    } else {
                        List.get(position).setPieceQty(strText);
                        if (List.get(position).getPieceQty().equals("")) {
                            List.get(position).setPieceQty("0");
//                            listener.PlusPressed(position);
                        }
//                    else if (Integer.parseInt(item_list.get(position).getPieceQty()) >= Integer.parseInt(item_list.get(position).getLowerUpc())) {
//                        int newVal = Integer.parseInt(item_list.get(position).getLowerUpc()) - 1;
//                        item_list.get(position).setPieceQty(String.valueOf(newVal));
//                        etPieceQty.setText(String.valueOf(newVal));
//                        etPieceQty.setSelection(etPieceQty.getText().length());
//                        listener.PlusPressed(position);
//                    }
                        else {
                            if (List.get(position).getWeighingItem().equals("Y")) {
                                if (Double.parseDouble(List.get(position).getLQty()) > Double.parseDouble(strText)) {
                                    List.get(position).setPieceQty(strText);
//                                    listener.PlusPressed(position);
                                } else {
                                    List.get(position).setPieceQty(List.get(position).getLQty());
//                                    listener.PlusPressed(position);
                                }
//                                listener.PlusPressed(position);
                            } else {
                                if (Integer.parseInt(List.get(position).getLQty()) > Integer.parseInt(strText)) {
                                    List.get(position).setPieceQty(strText);
//                                    listener.PlusPressed(position);
                                } else {
                                    List.get(position).setPieceQty(List.get(position).getLQty());
//                                    listener.PlusPressed(position);
                                }
//                                listener.PlusPressed(position);
                            }

                        }

                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
            }
//
//            try {
//                orderedQty = ((Integer.parseInt(List.get(position).getHigherUpc()) * Integer.parseInt(List.get(position).getCaseQty()))
//                        + (Integer.parseInt(List.get(position).getLowerUpc()) + Integer.parseInt(List.get(position).getPieceQty())));
//            }
//            catch (Exception ex)
//            {
//
//            }
//            List.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//


        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Log.d("piece", etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
            Log.d("piece", etPieceQty.toString());
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }





}