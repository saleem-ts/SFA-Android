package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnReqPriceChange;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeAdapterSales;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageFragment;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.RetRequestPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class PriceChangeReturnRequestActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, ReturnRequestImageListener {
    TextView tvItemCode, tvItemName,tvTitle,tvPriceDesc,tvNoPriceChangeTxt;
    RelativeLayout rlBack,rlUomDetails;
    RelativeLayout rlButton,rlPriceChange;
    View albView;
    Button btnUpdate,btnCancel;
    CardView btnPromoDetail;
    RecyclerView rvItems;
    ImageView ivImage;
    String itemId,itemCode,itemName,cusID,
            paymentType,hLimit,lLimit,isApproved,caseQty,pieceQty,higherUom,lowerUom,pos;
    int confirmFlag=0;
    String cusData,fromPage,isPriceChange;
    CustomerDataModel cusDataModel;
    ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
    ArrayList<PriceChangeDataModel> priceList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    PriceChangeReturnRequestAdapter priceChangeAdapter;

    ImageView ivImageReciept, iv_close_load_out_fragment;
    Bitmap chequeImageBitmap;
    private Boolean isImageSet;
    byte[] byteArray,itemImg,itemImage;
    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    String img,Reason;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_price_change_return_request);
            RetRequestPriceChangeTempTableAdapter.init(this);
            TempReturnRequestTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            getIntentValues();
            cast();
            setSpinnerReason();
            initValuesToValues();
            initCustomerRecyclerView();
            getItemData();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            rlBack = albView.findViewById(R.id.rl_back);
            tvTitle = albView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_item_code);
            tvItemName = findViewById(R.id.tv_item_name);
            rvItems = findViewById(R.id.rv_uom_items);
            btnUpdate = findViewById(R.id.btn_confirm);
            btnCancel = findViewById(R.id.btn_cancel);
            btnPromoDetail = findViewById(R.id.cv_promo_details);
            ivImage = findViewById(R.id.iv_item);

            tvPriceDesc = findViewById(R.id.tv_item_price_update_desc);
            rlUomDetails = findViewById(R.id.rl_uom);
            rlButton = findViewById(R.id.rl_button);
            tvNoPriceChangeTxt = findViewById(R.id.tv_no_price_change);

            ivImageReciept = findViewById(R.id.iv_add_receipt_ar_collection);
            iv_close_load_out_fragment = findViewById(R.id.iv_close_load_out_fragment);
            spReason = findViewById(R.id.sp_categories);
            rlPriceChange = findViewById(R.id.rl_price_change);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initCustomerRecyclerView() {
        try {
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            priceChangeAdapter = new PriceChangeReturnRequestAdapter(this, priceList, caseQty, pieceQty, higherUom, lowerUom);
            rvItems.setAdapter(priceChangeAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getIntentValues() {

        if (getIntent().hasExtra("itemCode")) {
            itemId = getIntent().getStringExtra("itemId");
            itemCode = getIntent().getStringExtra("itemCode");
            itemName = getIntent().getStringExtra("itemName");
            cusID = getIntent().getStringExtra("cusId");
            paymentType = getIntent().getStringExtra("payType");
            itemImage = getIntent().getByteArrayExtra("item_image");
            fromPage = getIntent().getStringExtra("fromPage");
            isApproved = getIntent().getStringExtra("isApproved");
            caseQty = getIntent().getStringExtra("caseQty");
            pieceQty = getIntent().getStringExtra("pieceQty");
            higherUom = getIntent().getStringExtra("higherUom");
            lowerUom = getIntent().getStringExtra("lowerUom");
            Reason = getIntent().getStringExtra("Reason");
            pos = getIntent().getStringExtra("pos");
            isPriceChange = getIntent().getStringExtra("isPriceChange");

        } else {
            throw new RuntimeException("No itemId has been send via intent");
        }

    }
    private void initValuesToValues() {
        try {
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            tvTitle.setText(getResources().getString(R.string.item_detail));
            if (isPriceChange.equals("Y"))
                rlPriceChange.setVisibility(View.VISIBLE);
            else
                rlPriceChange.setVisibility(View.GONE);
            tvPriceDesc.setText(getResources().getString(R.string.Price_Update_Range_min) + lLimit + "%" + getResources().getString(R.string.Max) + hLimit + "%");

            isImageSet = false;
            if (itemImg != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(itemImg, 0, itemImg.length);
                ivImageReciept.setImageBitmap(bitmap);
            }
            if (itemImage != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(itemImage, 0, itemImage.length);
                ivImageReciept.setImageBitmap(bitmap);
            }

            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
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
    private void getItemData()
    {
        try {
            list.clear();
            priceList.clear();

            if (RetRequestPriceChangeTempTableAdapter.IsItemExistsInDb(itemId) > 0) {
                list = RetRequestPriceChangeTempTableAdapter.getPriceChangeData(itemId);
                for (int i = 0; i < list.size(); i++) {
//                if((Double.parseDouble(caseQty)>0 && higherUom.equals(list.get(i).getUomID()) || (Double.parseDouble(pieceQty)>0 && lowerUom.equals(list.get(i).getUomID())))) {
                    PriceChangeDataModel model = new PriceChangeDataModel();
                    model.setUomName(list.get(i).getUomName());
                    model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(itemId, list.get(i).getUomID()));
                    model.setSpclPrice(list.get(i).getSpclPrice());
                    model.setUomId(list.get(i).getUomID());
                    model.setUomUpc(list.get(i).getUpc());
                    model.setReturnPrice(list.get(i).getReturnPrice());
                    Double csHigherPercent = Double.parseDouble(list.get(i).getReturnPrice()) + ((Double.parseDouble(list.get(i).getReturnPrice()) * Double.parseDouble(hLimit)) / 100.00);
                    Double csLowerPercent = Double.parseDouble(list.get(i).getReturnPrice()) - ((Double.parseDouble(list.get(i).getReturnPrice()) * Double.parseDouble(lLimit)) / 100.00);
                    model.setPriceRange((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent)));
                    model.sethPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent));
                    model.setlPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent));
                    model.setUpdatePrice(list.get(i).getUpdatePrice());
                    priceList.add(model);
//                }
                }
            } else {
                list = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPERetReq(itemId, cusID, paymentType);
                for (int i = 0; i < list.size(); i++) {
//                     if((Double.parseDouble(caseQty)>0 && higherUom.equals(list.get(i).getUomID()) || (Double.parseDouble(pieceQty)>0 && lowerUom.equals(list.get(i).getUomID())))) {
                         PriceChangeDataModel model = new PriceChangeDataModel();
                         model.setUomName(list.get(i).getUomName());
                         model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(itemId, list.get(i).getUomID()));
                         model.setSpclPrice(list.get(i).getPrice());
                         model.setUomId(list.get(i).getUomID());
                         model.setUomUpc(list.get(i).getUpc());
                         model.setReturnPrice(list.get(i).getReturnPrice());
                         Double csHigherPercent = Double.parseDouble(list.get(i).getReturnPrice()) + ((Double.parseDouble(list.get(i).getReturnPrice()) * Double.parseDouble(hLimit)) / 100.00);
                         Double csLowerPercent = Double.parseDouble(list.get(i).getReturnPrice()) - ((Double.parseDouble(list.get(i).getReturnPrice()) * Double.parseDouble(lLimit)) / 100.00);
                         model.setPriceRange((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent)));
                         model.sethPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent));
                         model.setlPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent));
                         model.setUpdatePrice(list.get(i).getReturnPrice());
                priceList.add(model);
//                         if (list.get(i).getUomID().equals(higherUom) && Integer.parseInt(caseQty) > 0) {
//                             priceList.add(model);
//                         }
//                         if (list.get(i).getUomID().equals(lowerUom) && Integer.parseInt(pieceQty) > 0) {
//                             priceList.add(model);
//                         }
//                     }
                }
            }
            priceChangeAdapter.notifyDataSetChanged();

            tvPriceDesc.setText(getResources().getString(R.string.Price_Update_Range_min) + lLimit + "%" + " " + getResources().getString(R.string.Max) + hLimit + "%");
            // getPriceRange();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {
                finish();
            });
            btnCancel.setOnClickListener(v -> {
                finish();
            });
            ivImageReciept.setOnClickListener(v -> {
                // showPictureDialog(isImageSet)
                AskPermission();
            });
            btnUpdate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (checkUpdatedData()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "");
                    } else {
                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm");
                    }

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void setSpinnerReason() {
        try {
            int pos = 0;
            spReasonList.clear();
            spReasonList = new ArrayList<>();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("SRR");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reason));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if (Reason.equals(location.get(i).getId())) {
                    pos = i + 1;
                }
                data.setName(location.get(i).getReason());
                spReasonList.add(data);
            }

            spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(PriceChangeReturnRequestActivity.this, spReasonList);
            spReason.setAdapter(spReasonAdapter);
            spReason.setSelection(pos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private boolean checkUpdatedData() {
        try {
            for (int i = 0; i < priceList.size(); i++) {
                //if(!(priceList.get(i).getUpdatePrice().equals("0.00"))){
                String updatePrice;
                if (priceList.get(i).getUpdatePrice().equals("")) {
                    updatePrice = "0";
                } else {
                    updatePrice = priceList.get(i).getUpdatePrice();
                }
                if ((Double.parseDouble(updatePrice) >= Double.parseDouble(priceList.get(i).getlPercentRange())) &&
                        (Double.parseDouble(updatePrice) <= Double.parseDouble(priceList.get(i).gethPercentRange()))) {
                    confirmFlag = 1;
                } else {
                    confirmFlag = 0;
                    break;
                    //}
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        if(confirmFlag == 0){
            return true;
        }
        else {
            return false;
        }
    }
    private boolean checkIsPriceChange() {

            int updatePrice = 0;
            try{
            for (int i = 0; i < priceList.size(); i++) {
                if (priceList.get(i).getUpdatePrice().equals(priceList.get(i).getReturnPrice())) {
                    updatePrice = 0;
                } else {
                    updatePrice = 1;
                    return true;
                }
            }
        }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
            }
        if(updatePrice==0)
            return false;
        else
            return true;

    }



    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        itemId = savedInstanceState.getString("itemId");
        itemCode = savedInstanceState.getString("itemCode");
        itemName = savedInstanceState.getString("itemName");
        cusID = savedInstanceState.getString("cusId");
        paymentType = savedInstanceState.getString("payType");
        itemImage = savedInstanceState.getByteArray("item_image");
        fromPage = savedInstanceState.getString("fromPage");
        isApproved = savedInstanceState.getString("isApproved");
        caseQty = savedInstanceState.getString("caseQty");
        pieceQty = savedInstanceState.getString("pieceQty");
        higherUom = savedInstanceState.getString("higherUom");
        lowerUom = savedInstanceState.getString("lowerUom");
        Reason = savedInstanceState.getString("Reason");
        pos = savedInstanceState.getString("pos");
        isPriceChange = savedInstanceState.getString("isPriceChange");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("itemId", itemId);
        outState.putString("itemCode", itemCode);
        outState.putString("itemName", itemName);
        outState.putString("cusId", cusID);
        outState.putString("payType", paymentType);
        outState.putByteArray("item_image", itemImage);
        outState.putString("fromPage",fromPage);
        outState.putString("isApproved",isApproved);
        outState.putString("caseQty",caseQty);
        outState.putString("pieceQty",pieceQty);
        outState.putString("higherUom",higherUom);
        outState.putString("lowerUom",lowerUom);
        outState.putString("Reason",Reason);
        outState.putString("pos",pos);
        outState.putString("isPriceChange",isPriceChange);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("confirm")) {
                if (checkIsPriceChange()) {
                    saveData();
                } else {

                    Executor executor = Executors.newSingleThreadExecutor();
                    executor.execute(() -> {
                        try {
                            Log.e("SaveData", ">>> saveData() started");

                            if (isImageSet && chequeImageBitmap != null) {
                                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                byteArray = stream.toByteArray();
                            }
                            else if (itemImage != null){
                                byteArray = itemImage;
                            }
                            else {
                                byteArray = null;
                            }

                            if (byteArray != null && byteArray.length > 0) {
                                ReturnRequestDetailDataModel model1 = new ReturnRequestDetailDataModel();
                                model1.setItem_img(byteArray);
                                model1.setPrd_id(itemId);
                                ReturnRequestImageTableAdapter.insertAllCaptureImage(model1);
                            }

                            runOnUiThread(() -> {

                                Intent intent = new Intent();
                                intent.putExtra("img", byteArray);
                                intent.putExtra("reason", spReasonList.get(spReason.getSelectedItemPosition()).getId());
                                intent.putExtra("pos", pos);
                                setResult(RESULT_OK, intent);
                                finish();
                            });
                        }
                        catch (Exception e) {
                            runOnUiThread(() -> showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", ""));
                            Log.e("SaveData", "Error saving", e);
                        }
                    });
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void saveData() {


        Executor executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            try {
                Log.e("SaveData", ">>> saveData() started");
            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
            for (int i = 0; i < priceList.size(); i++) {
                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(itemId);
                data.setUomId(priceList.get(i).getUomId());
                data.setUomName(priceList.get(i).getUomName());
                data.setSpclPrice(priceList.get(i).getSpclPrice());
                double updatePrice = 0;
                try {
                    updatePrice = Double.parseDouble(priceList.get(i).getUpdatePrice());
                } catch (Exception e) {
                    Log.e("SaveData", "Invalid number: " + priceList.get(i).getUpdatePrice(), e);
                }
                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", updatePrice
                ));
//                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(priceList.get(i).getUpdatePrice())));
                data.setUomUpc(priceList.get(i).getUomUpc());
                data.setReturnPrice(priceList.get(i).getReturnPrice());
                cusDataModel = CustomerTableAdapter.getSingleCustomerType(cusID);
                if (cusDataModel.getRcs_EnableRetPriceChange().equals("Y")) {
                    data.setIsApproved("N");
                } else {
                    data.setIsApproved("Y");
                }
                if (Double.parseDouble(priceList.get(i).getReturnPrice()) == Double.parseDouble(priceList.get(i).getUpdatePrice())) {
                    data.setIsChanged("N");
                } else {
                    int itemExist = TempReturnRequestTableAdapter.IsItemExistsInDb(itemId);
                    if (itemExist > 0) {
                        if (higherUom.equals(priceList.get(i).getUomId())) {
                            TempReturnRequestTableAdapter.updateHigherPrice(itemId, priceList.get(i).getUomId(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(priceList.get(i).getUpdatePrice())));
                        } else if (lowerUom.equals(priceList.get(i).getUomId())) {
                            TempReturnRequestTableAdapter.updateLowerPrice(itemId, priceList.get(i).getUomId(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(priceList.get(i).getUpdatePrice())));
                        }
                    }
                    data.setIsChanged("Y");
                }
                model.add(data);
            }
            RetRequestPriceChangeTempTableAdapter.insertPriceChange(model);


                try {
                    if (isImageSet && chequeImageBitmap != null) {
                        ByteArrayOutputStream stream = new ByteArrayOutputStream();
                        chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                        byteArray = stream.toByteArray();
                    } else if (itemImage != null){
                        byteArray = itemImage;
                    }
                    else
                        byteArray=null;

                    runOnUiThread(() -> {

                        if (byteArray != null && byteArray.length > 0) {
                        ReturnRequestDetailDataModel model1 = new ReturnRequestDetailDataModel();
                        model1.setItem_img(byteArray);
                        model1.setPrd_id(itemId);
                        ReturnRequestImageTableAdapter.insertAllCaptureImage(model1);
                    }

                        Intent intent = new Intent();
                        intent.putExtra("img", byteArray);
                        intent.putExtra("reason", spReasonList.get(spReason.getSelectedItemPosition()).getId());
                        intent.putExtra("pos", pos);
                        setResult(RESULT_OK, intent);
                        finish();
                    });
                }
                catch (Exception e){
                    Log.e("SaveData", "UI update failed", e);
                    showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
                }
                } catch (Exception e) {
                    runOnUiThread(() -> showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", ""));
                    Log.e("SaveData", "Error saving", e);
                }
            });


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void AskPermission() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            //  showSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }
    private void showImagePickerOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.Choose));
        String[] options = {getResources().getString(R.string.Camera)};//,getResources().getString(R.string.Gallery)};
        //   String[] options = {getResources().getString(R.string.Camera),getResources().getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage();
                    break;
                case 1:
                    chooseImageFromGallery();
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void takeCameraImage() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            //  fileName = System.currentTimeMillis() + ".jpg";
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            //  takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, getCacheImagePath(fileName));
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }
    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(this.getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                Loggable.d("Image Capture exception:", "" + ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }
    String currentPhotoPath = "";
    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", this.getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }
    private void chooseImageFromGallery() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            startActivityForResult(pickPhoto, 102);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();

    }
    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }
    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }
    private void setResultCancelled() {
        Intent intent = new Intent();
        setResult(Activity.RESULT_CANCELED, intent);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            switch (requestCode) {
                case 101:
                    if (resultCode == RESULT_OK) {
                        File imgFile = new File(currentPhotoPath);
                        if (imgFile.exists()) {
                            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                            myBitmap = getResizedBitmap(myBitmap, 1024);

                            ExifInterface ei = null;
                            try {
                                ei = new ExifInterface(imgFile.getAbsolutePath());
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                                    ExifInterface.ORIENTATION_UNDEFINED);

                            Bitmap rotatedBitmap = null;
                            switch (orientation) {
                                case ExifInterface.ORIENTATION_ROTATE_90:
                                    rotatedBitmap = rotateImage(myBitmap, 90);
                                    break;
                                case ExifInterface.ORIENTATION_ROTATE_180:
                                    rotatedBitmap = rotateImage(myBitmap, 180);
                                    break;
                                case ExifInterface.ORIENTATION_ROTATE_270:
                                    rotatedBitmap = rotateImage(myBitmap, 270);
                                    break;
                                case ExifInterface.ORIENTATION_NORMAL:
                                default:
                                    rotatedBitmap = myBitmap;
                            }

                            // Convert Bitmap to byte array
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            rotatedBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                            byteArray = byteArrayOutputStream.toByteArray();

                            // Convert byte array to Base64 string
                            String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);

                            // Now 'encodedImage' contains the Base64 representation of the image
                            ivImageReciept.setImageBitmap(rotatedBitmap);
                            img = encodedImage; // Assign the Base64 string to 'img'
                            ivImageReciept.setVisibility(View.VISIBLE);
                            chequeImageBitmap = rotatedBitmap;
                            isImageSet = true;
                        }
                        Toast.makeText(this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                    } else {
                        setResultCancelled();
                    }
                    break;

                case 102:
                    if (resultCode == RESULT_OK) {
                        if (data != null) {
                            Uri contentURI = data.getData();
                            try {
                                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                                bitmap = getResizedBitmap(bitmap, 1024);

                                // Convert Bitmap to byte array
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                byteArray = byteArrayOutputStream.toByteArray();

                                // Convert byte array to Base64 string
                                String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);

                                // Now 'encodedImage' contains the Base64 representation of the image
                                Toast.makeText(this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                                ivImageReciept.setImageBitmap(bitmap);
                                img = encodedImage; // Assign the Base64 string to 'img'
                                ivImageReciept.setVisibility(View.VISIBLE);
                                chequeImageBitmap = bitmap;
                                isImageSet = true;

                            } catch (IOException e) {
                                e.printStackTrace();
                                Toast.makeText(this, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
                            }
                        }
                    } else {
                        setResultCancelled();
                    }
                    break;

                default:
                    setResultCancelled();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    @Override
    public void confirm1(byte[] byteArray, String reasonId) {

    }

    @Override
    public void confirms(byte[] byteArray, String reasonId, String Pos) {

    }

    @Override
    public void callPopup(int pos) {

    }
}