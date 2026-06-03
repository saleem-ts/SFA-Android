package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.PromotionListAssignment;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.ItemDetailActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RetRequestPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemsSelUOMDataModel;

import java.util.ArrayList;
import java.util.Locale;

public class ScheduleReturnRequestWOInvoiceAdapter  extends RecyclerView.Adapter<ScheduleReturnRequestWOInvoiceAdapter.ViewHolderItem> implements  CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<CollectionReqDetailsDataModel> item_list;
    String isPage;
    Boolean isEditing = false;
    LanguageManager languageManager;
    boolean higher = false, lower = false;

    String flag ="N",isApproved;
    CollectionDetailsListener listener;
    ReturnRequestImageListener ivListener;
    String cusId;
    double total;
    public ScheduleReturnRequestWOInvoiceAdapter(Context cContext, ArrayList<CollectionReqDetailsDataModel> item_list,String cusId,double total,String isApproved) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.cusId = cusId;
        this.total = total;
        this.isApproved = isApproved;

        languageManager = new LanguageManager(cContext);
        this.listener = (CollectionDetailsListener) cContext;
        this.ivListener = (ReturnRequestImageListener) cContext;
        RetRequestPriceChangeTempTableAdapter.init(cContext);




    }

    public ScheduleReturnRequestWOInvoiceAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.schedule_return_request_w_o_invoice_adapter, parent, false);
        return new ScheduleReturnRequestWOInvoiceAdapter.ViewHolderItem(view, new ScheduleReturnRequestWOInvoiceAdapter.CustomTextWatcher(), cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @SuppressLint("ResourceAsColor")
    public void onBindViewHolder(ScheduleReturnRequestWOInvoiceAdapter.ViewHolderItem holder, int position) {

        try {
            CollectionReqDetailsDataModel model = item_list.get(position);
            enableViews(holder);
            holder.etHQty.setText("");
            holder.etLQty.setText("");
            holder.tvItemCode.setText(model.getPrdCode());
            holder.tvItemName.setText(model.getItm_name());
            byte[] Array = (model.getItem_img());
            if (Array != null && Array.length > 0) {
                holder.tv_seperator_reason_image.setVisibility(View.GONE);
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
            if("Y".equals(model.getWeighingItem())){
                holder.etHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etHQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
            }else{
                holder.etHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            updatePriceChangeStatus(holder, model);


            holder.tvHigherUom.setText(model.getH_uom_name());
            holder.tvLowerUom.setText(model.getL_uom_name());
            holder.etHQty.setText(model.getCaseQty());
            holder.etLQty.setText(model.getPieceQty());
            holder.hPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));
            holder.lPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));
            if (model.getSpec().equals("Y")) {
                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Batch.setText(R.string.batch);
                holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

            } else {
                holder.tv_Batch.setVisibility(View.GONE);
            }
            String h = model.getH_uom_name();
            String l = model.getL_uom_name();

            if ((h != null && h.equals(l)) || (l != null && l.isEmpty())) {
                disableViews(holder);
            }
            if ("Y".equals(model.getSpec())) {
                holder.etHQty.setFocusable(false);
                holder.etHQty.setFocusableInTouchMode(false);
                holder.etHQty.setClickable(true);
                holder.etHQty.setCursorVisible(false);
                holder.etHQty.setKeyListener(null);
                holder.etLQty.setFocusable(false);
                holder.etLQty.setFocusableInTouchMode(false);
                holder.etLQty.setClickable(true);
                holder.etLQty.setCursorVisible(false);
                holder.etLQty.setKeyListener(null);
            } else {
                holder.etHQty.setFocusable(true);
                holder.etHQty.setFocusableInTouchMode(true);
                holder.etHQty.setClickable(true);
                holder.etHQty.setCursorVisible(true);
                holder.etLQty.setFocusable(true);
                holder.etLQty.setFocusableInTouchMode(true);
                holder.etLQty.setClickable(true);
                holder.etLQty.setCursorVisible(true);
            }


        if (isApproved.equals("approved") || isApproved.equals("rejected")) {
                holder.csPlusIv.setEnabled(false);
                holder.csPlusIv.setAlpha(0.5f);
                holder.pcPlusIv.setEnabled(false);
                holder.pcPlusIv.setAlpha(0.5f);
                holder.pcMinusIV.setEnabled(false);
                holder.pcMinusIV.setAlpha(0.5f);
                holder.csMinusIv.setEnabled(false);
                holder.csMinusIv.setAlpha(0.5f);
                holder.etHQty.setEnabled(false);
                holder.etHQty.setAlpha(0.5f);
                holder.etLQty.setEnabled(false);
                holder.etLQty.setAlpha(0.5f);
                holder.tvLowerUom.setEnabled(false);
                holder.tvHigherUom.setEnabled(false);
            }

            holder.csPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (model.getSpec().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, AddBatchActivity.class);
                            intent.putExtra("ItemId", model.getCld_itm_id());
                            intent.putExtra("ItemCode", model.getPrdCode());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getCaseQty());
                            intent.putExtra("sysLQty", model.getPieceQty());
                            intent.putExtra("Huom", model.getH_uom_name());
                            intent.putExtra("Luom", model.getL_uom_name());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("WeighingItem", model.getWeighingItem());
                            ((ScheduleReturnRequestWOInvoiceDetailActivity) cContext).startActivityForResult(intent, 3);
                        } else {
                            holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etHQty.clearFocus();

                            boolean isWeighing = "Y".equalsIgnoreCase(model.getWeighingItem());

                            if (holder.etHQty.getText().length() > 0) {
                                if (isWeighing) {
                                    String txt = holder.etHQty.getText().toString().trim();
                                    if (txt.isEmpty() || txt.equals(".")) {
                                        txt = "0";
                                    }
                                    double val;
                                    try {
                                        val = Double.parseDouble(txt);
                                    } catch (Exception e) {
                                        val = 0.0;
                                    }

                                    val = val + 1.0;
                                    holder.etHQty.setText(
                                            String.format(
                                                    Locale.US,
                                                    "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                                    val
                                            )
                                    );
                                    model.setCaseQty(String.valueOf(val));
                                    // --- Weighing (double increment) ---
//                                    double val = Double.parseDouble(holder.etHQty.getText().toString().trim());
//                                    val = val + 1.0; // increment step
//                                    holder.etHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
//                                    model.setCaseQty(String.valueOf(val));
                                } else {
                                    // --- Normal (int increment) ---
                                    int val = Integer.parseInt(holder.etHQty.getText().toString().trim());
                                    val = val + 1;
                                    holder.etHQty.setText(String.valueOf(val));
                                    model.setCaseQty(String.valueOf(val));
                                }

                                isEditing = false;

                            } else {
                                // ✅ Empty field → default set
                                if (isWeighing) {
                                    holder.etHQty.setText("1.0");
                                    model.setCaseQty("1.0");
                                } else {
                                    holder.etHQty.setText("1");
                                    model.setCaseQty("1");
                                }
                            }

                            listener.PlusPressed(position);
                        }
                    }
                }
            });
            holder.pcPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (model.getSpec().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, AddBatchActivity.class);
                            intent.putExtra("ItemId", model.getCld_itm_id());
                            intent.putExtra("ItemCode", model.getPrdCode());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getCaseQty());
                            intent.putExtra("sysLQty", model.getPieceQty());
                            intent.putExtra("Huom", model.getH_uom_name());
                            intent.putExtra("Luom", model.getL_uom_name());
                            intent.putExtra("WeighingItem", model.getWeighingItem());
//                        intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ScheduleReturnRequestWOInvoiceDetailActivity) cContext).startActivityForResult(intent, 3);
                        } else {
                            holder.pcPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etLQty.clearFocus();
                            int x = holder.etLQty.getText().length();
                            if (holder.etLQty.getText().length() > 0) {

                                int val = Integer.parseInt(holder.etLQty.getText().toString());
                                val = val + 1;
                                holder.etLQty.setText(String.valueOf(val));
                                model.setPieceQty(String.valueOf(val));
                                //
                                isEditing = false;
                                //int adjQty = Integer.parseInt(model.getHQty()) - val;
                                //TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
                                //                            TransferInDetailTableAdapter.updateCHQTY(TransferCode,model.getItemID(),String.valueOf(val));
                                //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
                            }

                            listener.PlusPressed(position);
                        }
                    }
                }
            });
            holder.pcMinusIV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (model.getSpec().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, AddBatchActivity.class);
                            intent.putExtra("ItemId", model.getCld_itm_id());
                            intent.putExtra("ItemCode", model.getPrdCode());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("Hqty", holder.etHQty.getText().toString());
                            intent.putExtra("Lqty", holder.etLQty.getText().toString());
                            intent.putExtra("sysHQty", model.getCaseQty());
                            intent.putExtra("sysLQty", model.getPieceQty());
                            intent.putExtra("Huom", model.getH_uom_name());
                            intent.putExtra("Luom", model.getL_uom_name());
                            intent.putExtra("WeighingItem", model.getWeighingItem());
//                        intent.putExtra("TransType", model.getTransType());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            ((ScheduleReturnRequestWOInvoiceDetailActivity) cContext).startActivityForResult(intent, 3);
                        } else {
                            holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etLQty.clearFocus();

                            if (holder.etLQty.getText().length() > 0) {
                                if (0 < Integer.parseInt(holder.etLQty.getText().toString())) {

                                    int val = Integer.parseInt(holder.etLQty.getText().toString());
                                    val = val - 1;
                                    holder.etLQty.setText(String.valueOf(val));
                                    model.setPieceQty(String.valueOf(val));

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

                            listener.PlusPressed(position);
                        }
                    }
                }
            });
            holder.csMinusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLQty.clearFocus();

                        boolean isWeighing = "Y".equalsIgnoreCase(model.getWeighingItem());

                        if (holder.etHQty.getText().length() > 0) {
                            if (isWeighing) {
                                String txt = holder.etHQty.getText().toString().trim();
                                if (txt.isEmpty() || txt.equals(".")) txt = "0";

                                double val;
                                try { val = Double.parseDouble(txt); }
                                catch (Exception e) { val = 0.0; }

                                // --- Weighing item (double decrement) ---
//                                double val = Double.parseDouble(holder.etHQty.getText().toString().trim());
                                if (val > 0) {
                                    val = val - 1.0; // step decrement
                                    if (val < 0) val = 0.0; // safeguard against negative
                                    holder.etHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                                    model.setCaseQty(String.valueOf(val));
                                } else {
                                    holder.etHQty.setText("0.0");
                                    model.setCaseQty("0.0");
                                }
                            } else {
                                // --- Normal item (int decrement) ---
                                int val = Integer.parseInt(holder.etHQty.getText().toString().trim());
                                if (val > 0) {
                                    val = val - 1;
                                    holder.etHQty.setText(String.valueOf(val));
                                    model.setCaseQty(String.valueOf(val));
                                } else {
                                    holder.etHQty.setText("0");
                                    model.setCaseQty("0");
                                }
                            }

                            isEditing = false;

                        } else {
                            // Empty field → reset to 0
                            if (isWeighing) {
                                holder.etHQty.setText("0.0");
                                model.setCaseQty("0.0");
                            } else {
                                holder.etHQty.setText("0");
                                model.setCaseQty("0");
                            }
                        }

                        listener.PlusPressed(position);
                    }
                }
            });

            holder.rlItemLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Log.d("HQTY", model.getCaseQty());
                    Log.d("LQTY", model.getPieceQty());
                    if (isApproved.equals("approved")) {
                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                    } else {
                        if (model.getCaseQty().equals("0") && model.getPieceQty().equals("0")) {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), "Please add Quantity ",
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        } else
                            ivListener.callPopup(model.getIndex());
                    }


                }
            });


            holder.etHQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y")) {
                        Intent intent;
                        intent = new Intent(cContext, AddBatchActivity.class);
                        intent.putExtra("ItemId", model.getCld_itm_id());
                        intent.putExtra("ItemCode", model.getPrdCode());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("Hqty", holder.etHQty.getText().toString());
                        intent.putExtra("Lqty", holder.etLQty.getText().toString());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLQty", model.getPieceQty());
                        intent.putExtra("Huom", model.getH_uom_name());
                        intent.putExtra("Luom", model.getL_uom_name());
                        intent.putExtra("WeighingItem", model.getWeighingItem());
//                        intent.putExtra("TransType", model.getTransType());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        ((ScheduleReturnRequestWOInvoiceDetailActivity) cContext).startActivityForResult(intent, 3);
                    } else{
                        holder.etHQty.setFocusable(true);
                        holder.etHQty.setFocusableInTouchMode(true);
                        holder.etHQty.requestFocus();
                    }
//                    holder.etHQty.getText().clear();
                }
            });
            holder.etLQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y")) {
                        Intent intent;
                        intent = new Intent(cContext, AddBatchActivity.class);
                        intent.putExtra("ItemId", model.getCld_itm_id());
                        intent.putExtra("ItemCode", model.getPrdCode());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("Hqty", holder.etHQty.getText().toString());
                        intent.putExtra("Lqty", holder.etLQty.getText().toString());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLQty", model.getPieceQty());
                        intent.putExtra("Huom", model.getH_uom_name());
                        intent.putExtra("Luom", model.getL_uom_name());
                        intent.putExtra("WeighingItem", model.getWeighingItem());
//                        intent.putExtra("TransType", model.getTransType());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        ((ScheduleReturnRequestWOInvoiceDetailActivity) cContext).startActivityForResult(intent, 3);
                    } else{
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
                    }

                }
            });
            holder.etLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        holder.textWatcher.updatePosition(position, "piece", holder.etLQty);
                        holder.etLQty.addTextChangedListener(holder.textWatcher);

                        isEditing = true;
                    } else {
                        holder.etLQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });

            holder.tvHigherUom.setOnClickListener(v -> {
                if (LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                    Intent intent = new Intent(cContext, ScheduledReturnRequestWOIVMultipleuomActivity.class);
                    intent.putExtra("ItemId", model.getCld_itm_id());
                    intent.putExtra("ItemCode", model.getPrdCode());
                    intent.putExtra("ItemName", model.getItm_name());
                    intent.putExtra("ItemDesc", "");
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("dspId", "");
                    intent.putExtra("weighingItem", "");
                    intent.putExtra("sysHuomName", model.getH_uom_name());
                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                    intent.putExtra("sysHQty", model.getCaseQty());
                    intent.putExtra("sysLuom", model.getL_uom_name());
                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                    intent.putExtra("sysLQty", model.getPieceQty());
                    intent.putExtra("lowerUpc", model.getLowerUpc());
                    intent.putExtra("higherUpc", model.getHigherUpc());
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("vanStockHuom", model.getH_uom_name());
                    intent.putExtra("vanStockLuom", model.getL_uom_name());
//                intent.putExtra("vanStockHqty", model.());
//                intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                intent.putExtra("totalCount", holder.totPc.getText().toString());
//                intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                    intent.putExtra("customerId", model.getCusId());
//                intent.putExtra("payType", get);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("ApprovalStatus", "");
                    intent.putExtra("lineNumber", "");
                    intent.putExtra("reasonId", "0");//intent.putExtra("status",model.getStatus());
                    intent.putExtra("total", total);//intent.putExtra("status",model.getStatus());
                    ((ScheduleReturnRequestWOInvoiceDetailActivity) cContext).startActivityForResult(intent, 2);
                }
            });
            holder.tvLowerUom.setOnClickListener(v -> {
                if (LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                    Intent intent = new Intent(cContext, ScheduledReturnRequestWOIVMultipleuomActivity.class);
                    intent.putExtra("ItemId", model.getCld_itm_id());
                    intent.putExtra("ItemCode", model.getPrdCode());
                    intent.putExtra("ItemName", model.getItm_name());
                    intent.putExtra("ItemDesc", "");
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("dspId", "");
                    intent.putExtra("weighingItem", "");
                    intent.putExtra("sysHuomName", model.getH_uom_name());
                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                    intent.putExtra("sysHQty", model.getCaseQty());
                    intent.putExtra("sysLuom", model.getL_uom_name());
                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                    intent.putExtra("sysLQty", model.getPieceQty());
//                intent.putExtra("totalPiece", model.());
                    intent.putExtra("lowerUpc", model.getLowerUpc());
                    intent.putExtra("higherUpc", model.getHigherUpc());
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("vanStockHuom", model.getH_uom_name());
                    intent.putExtra("vanStockLuom", model.getL_uom_name());
//                intent.putExtra("vanStockHqty", model.());
//                intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                intent.putExtra("totalCount", holder.totPc.getText().toString());
//                intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                    intent.putExtra("customerId", model.getCusId());
//                intent.putExtra("payType", get);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("ApprovalStatus", "");
                    intent.putExtra("lineNumber", "");
                    intent.putExtra("reasonId", "0");//intent.putExtra("status",model.getStatus());
                    intent.putExtra("total", total);//intent.putExtra("status",model.getStatus());
                    ((ScheduleReturnRequestWOInvoiceDetailActivity) cContext).startActivityForResult(intent, 2);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage2", cContext.getResources().getString(R.string.ok), "", "","");
        }




    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public  class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvItemCode,tvItemName,tvHigherQty,tvLowerQty,hPrice,lPrice,tvHigherUom,tvLowerUom;
        EditText etHQty, etLQty;
        RelativeLayout rl_layout;
        LinearLayout llHPlus,llLPlus, llHMinus, llLMinus;
        Spinner spHigherUom, spLowerUom;

        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();
        LinearLayout llLowerUomView;
        public ScheduleReturnRequestWOInvoiceAdapter.CustomTextWatcher textWatcher;
        TextView csVal,pcVal,totPc,totEnteredPc,itmCode,tvStockHuomname,tvStockLuomname,tvApprovalStatus;
        TextView tvAedVal,tvMustSellStatus,tv_reason_added,tv_seperator_reason_image,tv_val_perc_txt;
        RelativeLayout rl_detail_section,rlItemLayout,rlItemDetailpromotion,rl_item;
        TextView tvOrdHUom,tvOrdLUom,tvOrdHQty,tvOrdLQty,tv_Batch;
        LinearLayout liHighUomSpinner,liLowUomSpinner;
        ImageView csPlusIv,csMinusIv,pcPlusIv,pcMinusIV;


        public ViewHolderItem(View itemView, ScheduleReturnRequestWOInvoiceAdapter.CustomTextWatcher watcher, Context context) {

            super(itemView);

            tv_Batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_collection_detail_adapter);
            llLowerUomView = itemView.findViewById(R.id.ll_pc);
            tvItemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
            etHQty = itemView.findViewById(R.id.et_adj_csqty_collection_detail_adapter);
            etLQty = itemView.findViewById(R.id.et_pc_adj_qty_collection_detail_adapter);
            llHPlus = itemView.findViewById(R.id.li_plus_case_sales_adapter);
            llLPlus = itemView.findViewById(R.id.li_pc_plus_collection_detail_adapter);
            llHMinus = itemView.findViewById(R.id.li_minus_case_collection_detail_adapter);
            llLMinus = itemView.findViewById(R.id.li_pc_minus_collection_detail_adapter);
            rl_layout = itemView.findViewById(R.id.rl_layout);
            spHigherUom = itemView.findViewById(R.id.sp_cs_collection_detail_adapter);
            spLowerUom = itemView.findViewById(R.id.sp_pc_collection_detail_adapter);
            tv_reason_added = itemView.findViewById(R.id.tv_reason_added);
            tv_val_perc_txt = itemView.findViewById(R.id.tv_val_perc_txt);
            hPrice = itemView.findViewById(R.id.tv_cs_price_collection_detail_adapter);
            lPrice = itemView.findViewById(R.id.tv_pc_price_collection_detail_adapter);
            tv_seperator_reason_image = itemView.findViewById(R.id.tv_seperator_reason_image);
            tvLowerUom = itemView.findViewById(R.id.tv_lower_uom_return_req_adapter);
            tvHigherUom = itemView.findViewById(R.id.tv_higher_uom_return_req_adapter);
            spHigherUom.setFocusableInTouchMode(true);
            spLowerUom.setFocusableInTouchMode(true);

            tvStockHuomname = itemView.findViewById(R.id.tv_van_stk);
            tvStockLuomname = itemView.findViewById(R.id.tv_pc);
            csVal = itemView.findViewById(R.id.tv_van_stk_val_sales_adapter);
            pcVal = itemView.findViewById(R.id.tv_pc_val_sales_adapter);
            totPc = itemView.findViewById(R.id.tv_tot_sales_adapter);
            totEnteredPc = itemView.findViewById(R.id.tv_tot_eneter_qty_pcs);
            itmCode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlItemLayout = itemView.findViewById(R.id.rl_item);
            rlItemDetailpromotion = itemView.findViewById(R.id.rl_cs_pc);
            rl_detail_section = itemView.findViewById(R.id.cl_layout_sales_adapter);

            tvMustSellStatus = itemView.findViewById(R.id.tv_must_sell_status);
            tvAedVal = itemView.findViewById(R.id.tv_aed_val_sales_adapter);


            tvOrdHUom = itemView.findViewById(R.id.tv_high_uom_sales_adapter);
            tvOrdLUom = itemView.findViewById(R.id.tv_low_uom_sales_adapter);
            tvOrdHQty = itemView.findViewById(R.id.tv_high_ord_qty_sales_adapter);
            tvOrdLQty = itemView.findViewById(R.id.tv_low_ord_qty_sales_adapter);
            liHighUomSpinner = itemView.findViewById(R.id.ll_cs_sales_adapter);
            liLowUomSpinner = itemView.findViewById(R.id.ll_pc_sales_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);




            csPlusIv = itemView.findViewById(R.id.iv_plus_case_collection_detail_adapter);
            csMinusIv = itemView.findViewById(R.id.iv_minus_case_collection_detail_adapter);
            pcPlusIv = itemView.findViewById(R.id.iv_pc_plus_collection_detail_adapter);
            pcMinusIV = itemView.findViewById(R.id.iv_pc_minus_collection_detail_adapter);

            this.textWatcher = watcher;

        }


    }

    public void updateList(ArrayList<CollectionReqDetailsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }

    public ArrayList<SpinnerDataModelUOM> getLowerUomList(ArrayList<SpinnerDataModelUOM> uomList, String higherUomUpc) {


        ArrayList<SpinnerDataModelUOM> spList = new ArrayList<>();
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < Integer.parseInt(higherUomUpc)) {
                spList.add(uomList.get(i));
            }
        }
        return spList;
    }

    public int getSelectedLowerUomPosition(ArrayList<SpinnerDataModel> list, String selectedUomID) {

        for (int i = 0; i < list.size(); i++) {

            if (Integer.parseInt(list.get(i).getId()) == Integer.parseInt(selectedUomID))
                return i;
        }

        return -1;
    }

    public RouteItemsSelUOMDataModel getLowerUomDetailList(ArrayList<RouteItemsSelUOMDataModel> uomList, String lowerUomId) {

        for (int i = 0; i < uomList.size(); i++) {
            if (uomList.get(i).getUomID().equals(lowerUomId)) {
                return uomList.get(i);
            }
        }

        return null;
    }



    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal,tvTotalEnteredQtypcs;
        private EditText etPieceQty,etCaseQty;
        private EditText csDelivery,pcDelivery;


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
                    String weighingItem = item_list.get(position).getWeighingItem(); // "Y" or "N"
                    if (strText.equals(".")) {
                        strText = "0.";   // keep decimal typing smooth
                        etPieceQty.removeTextChangedListener(this);
                        etPieceQty.setText(strText);
                        etPieceQty.setSelection(strText.length());
                        etPieceQty.addTextChangedListener(this);
                    }
                    // 🔹 Restrict decimals if NOT weighing
                    if (!"Y".equalsIgnoreCase(weighingItem)) {
                        if (strText.contains(".")) {
                            strText = strText.substring(0, strText.indexOf(".")); // strip decimals
                            etPieceQty.removeTextChangedListener(this);
                            etPieceQty.setText(strText);
                            etPieceQty.setSelection(strText.length());
                            etPieceQty.addTextChangedListener(this);
                        }
                    }

                    if (tvFlag.equals("case")) {
                        item_list.get(position).setCaseQty(strText);

                        if (strText.equals("")) {
                            item_list.get(position).setCaseQty("0");
                        }

                    } else {
                        item_list.get(position).setPieceQty(strText);

                        if (strText.equals("")) {
                            item_list.get(position).setPieceQty("0");
                        }
                    }

                    // 🔹 Recalculate totals & ordered qty
                    //try
                    {
                        double caseQty = Double.parseDouble(item_list.get(position).getCaseQty());
                        double pieceQty = Double.parseDouble(item_list.get(position).getPieceQty());
                        double casePrice = Double.parseDouble(item_list.get(position).getCasePrice());
                        double piecePrice = Double.parseDouble(item_list.get(position).getPiecePrice());

                        double total = (caseQty * casePrice) + (pieceQty * piecePrice);
                        item_list.get(position).setLineTotal(String.valueOf(total));

                        if (tvTotal != null) {
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                                    String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        }

                        if ("Y".equalsIgnoreCase(weighingItem)) {
                            // ✅ Weighing → calculate as double
                            double orderedQty = (Double.parseDouble(item_list.get(position).getHigherUpc()) * caseQty) +
                                    (Double.parseDouble(item_list.get(position).getLowerUpc()) * pieceQty);
                            item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                        } else {
                            // ✅ Normal → calculate as int
                            int orderedQty = (Integer.parseInt(item_list.get(position).getHigherUpc()) * (int) caseQty) +
                                    (Integer.parseInt(item_list.get(position).getLowerUpc()) * (int) pieceQty);
                            item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                        }
                    }
//                catch (Exception ex) {
//                    ex.printStackTrace();
//                }
                    listener.PlusPressed(position);
                }

            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
//                showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage1", cContext.getResources().getString(R.string.ok), "", "", "");
            }
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Log.d("piece",etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
            Log.d("piece",etPieceQty.toString());
        }
        private  Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }
    private void disableView(ViewGroup layout) {
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
    }

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(cContext)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }

    private void enableView(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
    }
    private void updatePriceChangeStatus(ScheduleReturnRequestWOInvoiceAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model) {
        try {
            if (RetRequestPriceChangeTempTableAdapter.IsUomExist(model.getCld_itm_id(), model.getSelectedHigherUom()) > 0) {
                holder.hPrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
            } else {
                holder.hPrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
            }
            if (RetRequestPriceChangeTempTableAdapter.IsUomExist(model.getCld_itm_id(), model.getSelectedLowerUom()) > 0) {
                holder.lPrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
            } else {
                holder.lPrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
            }


            if (model.getPriceChangeStatus() == null || !model.getPriceChangeStatus().equals("")) {
                if (model.getPriceChangeStatus().equals("A")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(" | " + cContext.getResources().getString(R.string.price_change_approved));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));

                } else if (model.getPriceChangeStatus().equals("R")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(" | " + cContext.getResources().getString(R.string.price_change_rejected));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#F83737"));
                } else {
                    holder.tvApprovalStatus.setVisibility(View.GONE);
                }
            } else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage2", cContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    private void disableViews(ScheduleReturnRequestWOInvoiceAdapter.ViewHolderItem holder ) {
        holder.llLowerUomView.setEnabled(false);
        holder.llLowerUomView.setAlpha(0.5f);

        holder.pcPlusIv.setEnabled(false);
        holder.pcPlusIv.setClickable(false);
        holder.pcPlusIv.setFocusable(false);
        holder.pcPlusIv.setAlpha(0.5f);
        holder.pcPlusIv.setOnTouchListener((v, event) -> true);

        holder.pcMinusIV.setEnabled(false);
        holder.pcMinusIV.setClickable(false);
        holder.pcMinusIV.setFocusable(false);
        holder.pcMinusIV.setAlpha(0.5f);
        holder.pcMinusIV.setOnTouchListener((v, event) -> true);

        holder.tvLowerUom.setEnabled(false);
        holder.tvLowerUom.setAlpha(0.5f);

        holder.etLQty.setEnabled(false);
        holder.etLQty.setClickable(false);
        holder.etLQty.setFocusable(false);
        holder.etLQty.setFocusableInTouchMode(false);
        holder.etLQty.setAlpha(0.5f);
    }
    private void enableViews(ScheduleReturnRequestWOInvoiceAdapter.ViewHolderItem holder) {
        holder.llLowerUomView.setEnabled(true);
        holder.llLowerUomView.setAlpha(1.0f);

        holder.pcPlusIv.setEnabled(true);
        holder.pcPlusIv.setClickable(true);
        holder.pcPlusIv.setFocusable(true);
        holder.pcPlusIv.setAlpha(1.0f);
        holder.pcPlusIv.setOnTouchListener(null); // Remove previous touch listener

        holder.pcMinusIV.setEnabled(true);
        holder.pcMinusIV.setClickable(true);
        holder.pcMinusIV.setFocusable(true);
        holder.pcMinusIV.setAlpha(1.0f);
        holder.pcMinusIV.setOnTouchListener(null); // Remove previous touch listener

        holder.tvLowerUom.setEnabled(true);
        holder.tvLowerUom.setAlpha(1.0f);

        holder.etLQty.setEnabled(true);
        holder.etLQty.setClickable(true);
        holder.etLQty.setFocusable(true);
        holder.etLQty.setFocusableInTouchMode(true);
        holder.etLQty.setAlpha(1.0f);
    }

}