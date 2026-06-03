package com.product.sfa;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductsTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew.OffTakeSalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.InvoiceServiceChargeTableAdapter;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.InvoiceDetialLmdDeliveryTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryHeaderTableAdapter;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerActivity.CustomerTaskDataModel;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ArPrintingStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssetTrackingDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.DeliveryStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImageNewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImagePdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImageSignCopyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetialLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderLMDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoicePrintingStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewRequiredPartsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderRequestImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnFreeDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobImageNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOffTakeSalesDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.LiveLocationTrackingAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureAudioSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageCompetitorTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureVideoSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerActivityImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerProdComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageAssetRemoveTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageCaptureProductSpecComplaintTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryLocationTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapterTemp;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockInitialImgTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.PlanogramImageTableAdapter;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.sqlite.model.FGValueDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.ReturnFreeDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageCompetitorDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CaptureAudioSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CaptureVideoSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CompetitorActivitiesDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerGeneralComplaintDBModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerProdComplaintsDBModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ManualStartTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageCoolerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerSurveyDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.MessageBroadcastingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageCoolerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageMerchandizingDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolerSurveyDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockPricingHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.MyApplication.versionLabeling;
import static com.product.sfa.utils.volley.Constants.BadReturnImagesPHP;
import static com.product.sfa.utils.volley.Constants.CusActivityDetailTag;
import static com.product.sfa.utils.volley.Constants.CusRequestDetailTag;
import static com.product.sfa.utils.volley.Constants.CusTransAttachmentImagePHP;
import static com.product.sfa.utils.volley.Constants.DocumentUploadPHP;
import static com.product.sfa.utils.volley.Constants.GetClosedRequestResponseTag;
import static com.product.sfa.utils.volley.Constants.InsAsstAddPHP;
import static com.product.sfa.utils.volley.Constants.InsAsstRemovePHP;
import static com.product.sfa.utils.volley.Constants.InsDocumentPdfPHP;
import static com.product.sfa.utils.volley.Constants.InsServiceJobKeys;
import static com.product.sfa.utils.volley.Constants.InsServiceJobPHP;
import static com.product.sfa.utils.volley.Constants.InsServiceJobTag;
import static com.product.sfa.utils.volley.Constants.InsServiceRequestPHP;
import static com.product.sfa.utils.volley.Constants.InsServiceRequestRequestKeys;
import static com.product.sfa.utils.volley.Constants.InsServiceRequestTag;
import static com.product.sfa.utils.volley.Constants.InsUpdateDeliveryStatusTag;
import static com.product.sfa.utils.volley.Constants.InsertUserTrackingPHP;
import static com.product.sfa.utils.volley.Constants.InsertUserTrackingRequestKeys;
import static com.product.sfa.utils.volley.Constants.InsertUserTrackingTag;
import static com.product.sfa.utils.volley.Constants.OrderLPOImagePHP;
import static com.product.sfa.utils.volley.Constants.OutOfStockInsertTag;
import static com.product.sfa.utils.volley.Constants.PostServiceJobImagePHP;
import static com.product.sfa.utils.volley.Constants.PostServiceRequestImagePHP;
import static com.product.sfa.utils.volley.Constants.UpdateDeliveryStatusForPreDelTag;
import static com.product.sfa.utils.volley.Constants.insAdvPaymentTag;
import static com.product.sfa.utils.volley.Constants.insCompActTag;
import static com.product.sfa.utils.volley.Constants.insCusRetailPriceTag;
import static com.product.sfa.utils.volley.Constants.insItemAvailPHP;
import static com.product.sfa.utils.volley.Constants.insItemAvailRequestKeys;
import static com.product.sfa.utils.volley.Constants.insItemAvailTag;
import static com.product.sfa.utils.volley.Constants.insSurveyTag;
import static com.product.sfa.utils.volley.Constants.updateAssetTrackingPHP;
import static com.product.sfa.utils.volley.Constants.updateAssetTrackingRequestKeys;
import static com.product.sfa.utils.volley.Constants.updateAssetTrackingTag;
import static com.product.sfa.utils.volley.Constants.uploadAssetSurveyImageTag;
import static com.product.sfa.utils.volley.Constants.uploadCompetitorImageTag;
import static com.product.sfa.utils.volley.Constants.uploadCustomerActivityTag;
import static com.product.sfa.utils.volley.Constants.uploadImageTag;
import static com.product.sfa.utils.volley.Constants.uploadProductComplaintImageTag;
import static com.product.sfa.utils.volley.Constants.uploadSurveyImageTag;


public class DataSynchronizing implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    Context context;
    ProgressBar progressBar;
    String page;
    Boolean progressFlag = false;
    Boolean alertFlag = false;
    private LogFile logFile;
    CustomerDataModel cusData;
    DeliveryDetailsDataModel DelDetailsData;
    ManualDownloadCallback listener;
    private RequestQueue rQueue;
    private static final int CHUNK_SIZE = 1024 * 1024; // 1MB chunk size


    public DataSynchronizing(Context context, String page, Activity activity) {
        this.context = context;
        this.page = page;
        progressBar = new ProgressBar(context);
        progressBar.setCancelable(false);
        if (logFile == null)
            logFile = new LogFile(context);
    }

    public void callAllOfflineData() {
        initTables();

        if (page.equals("customerOperation")) {
            progressFlag = true;
            alertFlag = true;
        }else if (page.equals("manualDownload")) {
            progressFlag = true;
            alertFlag = true;
            listener = (ManualDownloadCallback) context;
        } else if (page.equals("customerExit")) {
            progressFlag = true;
            alertFlag = true;
        }else if (page.equals("customerStart")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("loadOut")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("loadIn")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("home")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("loadTransfer")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("inventoryReconfirmation")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("loadRequest")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("vantovan")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("pendingUpload")) {
            uploadSurveyVideo();
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("arCollectionAH")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("advanceCollectionAH")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("OrderRequestAH")) {
            progressFlag = true;
            alertFlag = true;
        }
        else if (page.equals("salesAH")) {
            progressFlag = true;
            alertFlag = true;
        }



        if (progressFlag) {
            progressBar.setCancelable(false);
            progressBar.setTitle(context.getResources().getString(R.string.Please_wait));
            progressBar.setDescription(context.getResources().getString(R.string.Sync_offline_data));
            progressBar.show();
        }

        uploadStartVisit();
    }

    private void afterFinishUpload(){
        if (progressBar.isShowing()) {
            try {
                progressBar.dismiss();
            }
            catch (Exception ex)
            {

            }
        }
        if (alertFlag) {
            String packageName = context.getPackageName();
            if (page.equals("loadOut")) {
                Intent intent = new Intent("loadOut");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("loadIn")) {
                Intent intent = new Intent("loadIn");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("loadTransfer")) {
                Intent intent = new Intent( "loadTransfer");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("inventoryReconfirmation")) {
                Intent intent = new Intent( "inventoryReconfirmation");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("loadRequest")) {
                Intent intent = new Intent( "loadRequest");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("vantovan")) {
                Intent intent = new Intent( "vantovan");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("customerStart")) {
                Intent intent = new Intent( "customerStart");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("customerExit")) {
                Intent intent = new Intent( "customerExit");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("home")) {
                Intent intent = new Intent( "home");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("pendingUpload")) {
                Intent intent = new Intent( "pendingUpload");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("arCollectionAH")) {
                Intent intent = new Intent( "arCollectionAH");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("advanceCollectionAH")) {
                Intent intent = new Intent( "advanceCollectionAH");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("OrderRequestAH")) {
                Intent intent = new Intent( "OrderRequestAH");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }
            else if(page.equals("salesAH")) {
                Intent intent = new Intent( "salesAH");
                intent.setPackage(packageName);
                context.sendBroadcast(intent);
            }


            else if (page.equals("manualDownload")){
                listener.finished();
            } else {

                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage(context.getResources().getString(R.string.Sync_Completed));
                builder.setPositiveButton(context.getResources().getString(R.string.ok), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
                AlertDialog alert = builder.create();
                alert.show();
            }

        }
    }

    public void initTables() {
        CustomerVisitStatusTableAdapter.init(context);
        CaptureAudioSurveyTableAdapter.init(context);
        CustomerTableAdapter.init(context);
        NewCollectionHeaderTableAdapter.init(context);
        NewCollectionDetailTableAdapter.init(context);
        InvoiceHeaderTableAdapter.init(context);
        InvoiceDetailTableAdapter.init(context);
        ReturnFreeDetailsTableAdapter.init(context);
        InventoryProductsTableAdapter.init(context);
        InventoryHeaderTableAdapter.init(context);
        AdvancePaymentHeaderTableAdapter.init(context);
        ARCollectionHeaderTableAdapter.init(context);
        ARCollectionDetailTableAdapter.init(context);
        PromotionDetailQualificationTableAdapter.init(context);
        PromotionDetailAssignmentTableAdapter.init(context);
        PromotionDetailQualificationTableAdapterSL.init(context);
        PromotionDetailAssignmentTableAdapterSL.init(context);
        ManualStartTableAdapter.init(context);
        ImageTableAdapter.init(context);
        CaptureImageMerchandisingTableAdapter.init(context);
        CaptureImageCoolerSurveyTableAdapter.init(context);
        ItemAvilabiltyTableAdapter.init(context);
        MessageBroadcastingTableAdapter.init(context);
        CaptureImageCompetitorTableAdapter.init(context);
        CaptureImageSurveyTableAdapter.init(context);
        CaptureVideoSurveyTableAdapter.init(context);
        CustomerSurveyHeaderTableAdapter.init(context);
        CompetitorActivitiesTableAdapter.init(context);
        CustomerSurveyDetailsTableAdapter.init(context);
        OuOfStockItemPricingHeaderTableAdapter.init(context);
        OutOfStockInitialImgTableAdapter.init(context);
        CustomerCoolerUpdateTableAdapter.init(context);
        CustomerCoolerSurveyDetailsTableAdapter.init(context);
        CompletedTaskTableAdapter.init(context);
        CustomerGenComplaintsTableAdapter.init(context);
        ImageCaptureProductSpecComplaintTableAdapter.init(context);
        CustomerProdComplaintsTableAdapter.init(context);
        OutOfStockHeaderTableAdapter.init(context);
        ItemPricingTableAdapter.init(context);
        LiveLocationTrackingAdapter.init(context);
        CustomerActivityImageTableAdapter.init(context);
        CusActivityDetailTableAdapter.init(context);
        ImageNewRequestTableAdapter.init(context);
        NewRequestTableAdapter.init(context);
        InvoicePrintingStatusTableAdapter.init(context);
        ArPrintingStatusTableAdapter.init(context);
        AssetTrackingDetailsTableAdapter.init(context);
        CustomerCoolersTableAdapter.init(context);
        OutOfStockTableAdapter.init(context);
        InventoryLocationTable.init(context);

        ServiceRequestHeaderTableAdapter.init(context);

        PendingReturnTableAdapter.init(context);
        ServiceJobHeaderNewTableAdapter.init(context);
        NewRequiredPartsTableAdapter.init(context);
        ServiceJobImageNewTableAdapter.init(context);
        InvoiceHeaderServiceJobTableAdapter.init(context);
        InvoiceDetailServiceJobTableAdapter.init(context);
        OrderRequestImageAndPdfTableAdapter.init(context);
        OrderARInvoiceImageAndPdfTableAdapter.init(context);
        ImageAssetRemoveTableAdapter.init(context);
        ImageSignCopyTableAdapter.init(context);
        ImagePdfTableAdapter.init(context);
        PlanogramImageTableAdapter.init(context);
        ReturnBatchDataTableAdapter.init(context);
        InvoiceBatchTableAdapter.init(context);
        DeliveryHeaderTableAdapter.init(context);
        NewDeliveryHeaderTableAdapter.init(context);
        InvoiceHeaderLMDDeliveryTableAdapter.init(context);
        InvoiceDetialLmdDeliveryTableAdapter.init(context);
        InvoiceBatchLmdDeliveryTableAdapter.init(context);
        InvoiceHeaderLMDTableAdapter.init(context);
        InvoiceDetialLmdTableAdapter.init(context);
        InvoiceBatchLmdTableAdapter.init(context);
        ItemAvilabiltyTableAdapterTemp.init(context);
        InvoiceServiceChargeTableAdapter.init(context);
        FGValueTableAdapter.init(context);
        FGValueTempTableAdapter.init(context);

        TempOffTakeSalesDetailTableAdapter.init(context);
        DeliveryStatusTableAdapter.init(context);

    }

    //Start PHP
    public void uploadStartVisit() {
      //  TempOffTakeSalesDetailTableAdapter.deleteTempLoadReqTable();
        String geoCode = "";
        String geoName = "";
        ArrayList<CustomerVisitStatusDataModel> visitStatusDataModels = new ArrayList<>();
        visitStatusDataModels.addAll(CustomerVisitStatusTableAdapter.getAllStartNotUploaded());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_customer_visit));
        if (visitStatusDataModels.size() != 0) {
            if (visitStatusDataModels.get(0).getStartGeoCode() != null) {
                geoCode = visitStatusDataModels.get(0).getStartGeoCode();
            }
            if (visitStatusDataModels.get(0).getStartGeoCodeName() != null) {
                geoName = visitStatusDataModels.get(0).getStartGeoCodeName();
            }
            // String jsonReasonString = createReasonJsonForStart(visitStatusDataModels.get(0).getId(),
            //         visitStatusDataModels.get(0).getCusID());
            String manStartReasonID = visitStatusDataModels.get(0).getMan_start_res_id();
            String isSch ="Y";
            if(visitStatusDataModels.get(0).getCus_unsch_start().equals("N"))
            {
                isSch="N";
            }
            else
            {
                isSch="Y";
            }
            String geoLocAccuracy ="";
            try {
                geoLocAccuracy = visitStatusDataModels.get(0).getGeo_loc_accuracy();
                geoLocAccuracy = (geoLocAccuracy != null) ? geoLocAccuracy : "";
            }
            catch (Exception ex)
            {
                geoLocAccuracy="";
            }
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.customerStartExitPHP)
                    .setKeys(Constants.customerStartExitRequestKeys)
                    .setValues(new String[]{
                            visitStatusDataModels.get(0).getCusID(),
                            visitStatusDataModels.get(0).getCusStartDateTime(),
                            "",
                            visitStatusDataModels.get(0).getUserID(),
                            visitStatusDataModels.get(0).getCusCreatedDate(),
                            visitStatusDataModels.get(0).getUdpID(),
                            geoCode,
                            "",
                            "",
                            "",
                            "0",
                            visitStatusDataModels.get(0).getMode(),
                            visitStatusDataModels.get(0).getIstran(),
                            visitStatusDataModels.get(0).getNotranreasoncode(),
                            visitStatusDataModels.get(0).getCusStartType(),
                            manStartReasonID,
                            isSch,
                            visitStatusDataModels.get(0).getCus_start_reason_id(),
                            visitStatusDataModels.get(0).getSel_override_key(),
                            visitStatusDataModels.get(0).getSel_override_pass(),
                            visitStatusDataModels.get(0).getOverride_sel_type(),
                            geoLocAccuracy,
                            visitStatusDataModels.get(0).getIsoutsidefence(),
                            "N",
                            context.getString(R.string.datakey),
                            LoginSharedPref.getRotCompanyCode()
                    })
                    .setTag(Constants.customerStartExitTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setSupplementary(new String[]{"start", visitStatusDataModels.get(0).getTransactionID()})
                    .start();



        } else {
            uploadEndVisit();
        }


    }

    public void uploadEndVisit() {
       // TempOffTakeSalesDetailTableAdapter.deleteTempLoadReqTable();
        String geoCode = "";
        String geoName = "";
        ArrayList<CustomerVisitStatusDataModel> visitStatusDataModels = new ArrayList<>();
        visitStatusDataModels.addAll(CustomerVisitStatusTableAdapter.getAllExitNotUploaded());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_customer_visit));
        if (visitStatusDataModels.size() != 0) {
            if (visitStatusDataModels.get(0).getExitGeoCode() != null) {
                geoCode = visitStatusDataModels.get(0).getExitGeoCode();
            }
            if (visitStatusDataModels.get(0).getExitGeoCodeName() != null) {
                geoName = visitStatusDataModels.get(0).getExitGeoCodeName();
            }
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.customerStartExitPHP)
                    .setKeys(Constants.customerStartExitRequestKeys)
                    .setValues(new String[]{
                            visitStatusDataModels.get(0).getCusID(),
                            "",
                            visitStatusDataModels.get(0).getCusExitDateTime(),
                            visitStatusDataModels.get(0).getUserID(),
                            visitStatusDataModels.get(0).getCusCreatedDate(),
                            visitStatusDataModels.get(0).getUdpID(),
                            "",
                            "",
                            geoCode,
                            "",
                            visitStatusDataModels.get(0).getCseID(),
                            visitStatusDataModels.get(0).getMode(),
                            visitStatusDataModels.get(0).getIstran(),
                            visitStatusDataModels.get(0).getNotranreasoncode(),
                            "",
                            "",
                            "",
                            "",
                            "",
                            "",
                            "",
                            "",
                            "",
                            visitStatusDataModels.get(0).getIs_Productive(),
                            context.getString(R.string.datakey),
                            LoginSharedPref.getRotCompanyCode()
                    })
                    .setTag(Constants.customerStartExitTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setSupplementary(new String[]{"exit", visitStatusDataModels.get(0).getTransactionID()})
                    .start();


//            Log.d("uploadEndVisit",visitStatusDataModels.get(0).getCusID());
//            Log.d("", "");
//            Log.d("uploadEndVisit",visitStatusDataModels.get(0).getCusExitDateTime());
//                    Log.d("uploadEndVisit",visitStatusDataModels.get(0).getUserID());
//            Log.d("uploadEndVisit",visitStatusDataModels.get(0).getCusCreatedDate());
//            Log.d("uploadEndVisit",visitStatusDataModels.get(0).getUdpID());
//            Log.d("uploadEndVisit", "");
//            Log.d("uploadEndVisit", "");
//            Log.d("uploadEndVisit",geoCode);
//                    Log.d("uploadEndVisit","");
//                            Log.d("uploadEndVisit",visitStatusDataModels.get(0).getCseID());
//                                    Log.d("uploadEndVisit",visitStatusDataModels.get(0).getMode());
//                                            Log.d("uploadEndVisit",visitStatusDataModels.get(0).getIstran());
//            Log.d("uploadEndVisit", visitStatusDataModels.get(0).getNotranreasoncode());
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit","");
//            Log.d("uploadEndVisit",visitStatusDataModels.get(0).getIs_Productive());
//            Log.d("uploadEndVisit",context.getString(R.string.datakey));
        } else {
            uploadLiveLocationData();
//            uploadCollectionData();

        }

    }
    public void uploadLiveLocationData(){
        ArrayList<LocationDBModel> locationDataModels = new ArrayList<>();
        locationDataModels.addAll(LiveLocationTrackingAdapter.getNotUploadData());
        if (locationDataModels.size() != 0) {
            String jsonArray = createLiveLocationJson();
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + InsertUserTrackingPHP)
                    .setListener(this)
                    .setKeys(InsertUserTrackingRequestKeys)
                    .setValues(new String[]{jsonArray,
                            context.getString(R.string.datakey)
                    })
                    .setTag(InsertUserTrackingTag)
//                    .setLogfile(true)
//                    .setFullResponsePrint(true)
                    .start();
        }
        else {
            uploadCollectionData();
        }

    }

    private String createLiveLocationJson() {
        ArrayList<LocationDBModel> data = LiveLocationTrackingAdapter.getNotUploadData();
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {

                obj.put("usrID", data.get(i).getUsrID());
                obj.put("udpID", data.get(i).getUdpId());
                obj.put("GeoCode", data.get(i).getGeoCode());
                obj.put("CreatedDate", data.get(i).getDate());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }

    public void uploadCollectionData() {
        String geoCode = "";
        String geoName = "";
        String platform = "Android" + versionLabeling;
        ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels = new ArrayList<>();
        collectionHeaderDataModels.addAll(NewCollectionHeaderTableAdapter.getNotUploadDatainsert());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_order_request));

        if (collectionHeaderDataModels.size() != 0) {

            CollectionHeaderDataModel model = collectionHeaderDataModels.get(0);
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(model.getExpectedDate());
            model2.setFromFormat(DateTimeModel.DD_MM_YYY);
            model2.setToFormat(DateTimeModel.YYYYMMDD);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
//            String date = DateTimeUtils.parseTwoDifferentDateFormats(model2);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransaction_id());
            if (cseID.length() == 0){
                cseID = "0";
            }
            String free_sample_appr_id =
                    (model.getHeaderID() != null && !model.getHeaderID().trim().isEmpty())
                            ? model.getHeaderID()
                            : "";
            String ooa_id =
                    (model.getOoa_id() != null && !model.getOoa_id().trim().isEmpty())
                            ? model.getOoa_id()
                            : "";
            String must_sell_appr_id =
                    (model.getMsa_id() != null && !model.getMsa_id().trim().isEmpty())
                            ? model.getMsa_id()
                            : "";
            String price_change_appr_id =
                    (model.getPch_ID() != null && !model.getPch_ID().trim().isEmpty())
                            ? model.getPch_ID()
                            : "";
            JSONObject obj = new JSONObject();

            try {
                obj.put("msa_id",must_sell_appr_id);
                obj.put("fsh_ID", free_sample_appr_id);
                obj.put("ooa_ID", ooa_id);
                obj.put("pch_ID", price_change_appr_id);
            } catch (JSONException e) {
                e.printStackTrace();
            }

            String XMLApprovalID = obj.toString();
            String jsonArray = createCollectionDetailJson(model.getpKey());
            String jsonFGValueArray = createFGValueJsonOR(String.valueOf(model.getpKey()));
            String QualXML = createPromotionDetailQualificationJson(String.valueOf(model.getpKey()));
            String AssgXML = createPromotionDetailAssignmentJson(String.valueOf(model.getpKey()));
            if (model.getGeoCode() != null) {
                geoCode = model.getGeoCode();
            }
            if (model.getGeoName() != null) {
                geoName = model.getGeoName();
            }
            String voidflag="N";
            if(model.getVoidFlag().equals("1"))
            {
                voidflag="Y";
            }
            else
            {
                voidflag="N";
            }

            String signatureImgorder = "";
            if(model.getSignature() !=null){
                signatureImgorder = model.getSignature();
            }

            Double totaldiscount=NewCollectionDetailTableAdapter.getCollectionTotalDiscAmount(Integer.parseInt(String.valueOf(model.getpKey())));
            Double totwithoutdiscount=totaldiscount+Double.parseDouble(model.getSubTotal());
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.collectionInsertPHP)
                    .setKeys(Constants.collectionInsertRequestKeys)
                    .setValues(new String[]{model.getCus_id(), model.getOrd_coll_remarks(), LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(), platform,
                            jsonArray, model.getCreate_date_time(), cseID, geoCode, geoName, model.getMode(), StartEndDayProcessSharedPref.getUdpId(), model.getClr_collection_number(),
                            model.getSubTotal(), model.getVat()
                            , model.getTotalAmount(), date,QualXML,AssgXML,model.getPayment_type(),"Offline",model.getVoidDate(),voidflag,
                            model.getCreditlimitkey(), model.getCreditlimitpass(),model.getKey(),model.getPass(),model.getVoidkey(),model.getVoidpass(),LoginSharedPref.getUsrId(),"App",String.valueOf(totaldiscount),String.valueOf(totwithoutdiscount),context.getString(R.string.datakey),model.getType(),
                            signatureImgorder,model.getLpoNumber(),model.getMustSellId(),LoginSharedPref.getRotCompanyCode(),model.getOverridetype(),jsonFGValueArray,XMLApprovalID})
                    .setTag(Constants.collectionInsertTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setSupplementary(model.getpKey())
                    .start();


        } else {
            uploadCollectionUpdateData();
        }
    }


        public void uploadCollectionUpdateData() {
        String geoCode = "";
        String geoName = "";
        String platform = "Android" + versionLabeling;
        ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels = new ArrayList<>();
        collectionHeaderDataModels.addAll(NewCollectionHeaderTableAdapter.getNotUploadDataupload());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_order_request));

        if (collectionHeaderDataModels.size() != 0) {

            CollectionHeaderDataModel model = collectionHeaderDataModels.get(0);
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(model.getExpectedDate());
            model2.setFromFormat(DateTimeModel.DD_MM_YYY);
            model2.setToFormat(DateTimeModel.YYYYMMDD);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransaction_id());
            if (cseID.length() == 0){
                cseID = "0";
            }
            String jsonArray = createCollectionDetailJson(model.getpKey());
            String QualXML = createPromotionDetailQualificationJson(String.valueOf(model.getpKey()));
            String AssgXML = createPromotionDetailAssignmentJson(String.valueOf(model.getpKey()));
            if (model.getGeoCode() != null) {
                geoCode = model.getGeoCode();
            }
            if (model.getGeoName() != null) {
                geoName = model.getGeoName();
            }
            String voidflag="N";
            if(model.getVoidFlag().equals("1"))
            {
                voidflag="Y";
            }
            else
            {
                voidflag="N";
            }
            String signatureImgorder = "";
            if(model.getSignature() !=null){
                signatureImgorder = model.getSignature();
            }
            Double totaldiscount=NewCollectionDetailTableAdapter.getCollectionTotalDiscAmount(Integer.parseInt(String.valueOf(model.getpKey())));
            Double totwithoutdiscount=totaldiscount+Double.parseDouble(model.getSubTotal());
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + Constants.collectionUpdateInsertPHP)
                    .setKeys(Constants.collectionUpdateInsertRequestKeys)
                    .setValues(new String[]{model.getCus_id(), model.getOrd_coll_remarks(), LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(), platform,
                            jsonArray, model.getCreate_date_time(), cseID, geoCode, geoName, model.getMode(), StartEndDayProcessSharedPref.getUdpId(), model.getClr_collection_number(),
                            model.getSubTotal(), model.getVat()
                            , model.getTotalAmount(), date,QualXML,AssgXML,model.getPayment_type(),"Offline",model.getVoidDate(),voidflag,
                            model.getCreditlimitkey(), model.getCreditlimitpass(),model.getKey(),model.getPass(),model.getVoidkey(),model.getVoidpass(),LoginSharedPref.getUsrId(),"App",String.valueOf(totaldiscount),String.valueOf(totwithoutdiscount),context.getString(R.string.datakey),model.getType(),signatureImgorder})
                    .setTag(Constants.collectionUpdateInsertTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setSupplementary(model.getpKey())
                    .start();


        } else {
            imageUploadOrderReqPoData();
        }
    }

    public void imageUploadOrderReqPoData() {
        try {
            ArrayList<CollectionHeaderDataModel> imageData = OrderRequestImageAndPdfTableAdapter.getAllListByImageNotUploaded();
            progressBar.setDescription(context.getResources().getString(R.string.Syncing_order_image));
            if (imageData.size() != 0) {

                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + OrderLPOImagePHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                        if (progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        OrderRequestImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                        imageUploadOrderReqPoData();
                                       // Alert(resultResponse);
                                    }
                                    else{
                                        if (resultResponse.contains("Success")) {
                                            OrderRequestImageAndPdfTableAdapter.updateUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            String ordNumber = OrderRequestImageAndPdfTableAdapter.getOrderNumber();
                                            String path1 = "/SFA/OrderPdf/";
                                            deleteFile(ordNumber,path1);
                                            imageUploadOrderReqPoData();
                                        } else {
                                            if (progressBar.isShowing()) {
                                                progressBar.dismiss();
                                            }
                                            OrderRequestImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            imageUploadOrderReqPoData();
                                            //showAlertDialog("Alert", context.getResources().getString(R.string.order_image_upload_failed_please_try_again), "OK", "", "","");


                                        }
                                    }
                                } catch (Exception e) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    OrderRequestImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                    imageUploadOrderReqPoData();
                                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                OrderRequestImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                imageUploadOrderReqPoData();
                                //Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("OrderNo", imageData.get(0).getClr_collection_number());
                        Log.d("OrderNo", imageData.get(0).getClr_collection_number());
                        params.put("UserID",  LoginSharedPref.getUsrId());
                        Log.d("UserID",  LoginSharedPref.getUsrId());
                        params.put("attachType",  "I");
                        Log.d("attachType",  "I");
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();

                        String fileName;
                        byte[] byteArray;

                        String collectionNumber = imageData.get(0).getClr_collection_number();
                        String pdfFilePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/OrderPdf/" + collectionNumber + ".pdf";
                        String path = "/SFA/OrderPdf/";
                        // Check if PDF file exists for the collection number
                        boolean pdfExists = checkPdfExists(pdfFilePath);

                        if (pdfExists) {
                            byteArray = convertPdfToByteArray(imageData.get(0).getClr_collection_number(),path); // Convert PDF file to byte array
                            fileName = "pdfCapture" + date + ".pdf";
                        }else {
                            fileName = "imgCapture" + date + ".jpg";
                            String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                            byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        }
                        if(byteArray.length>0) {
                            params.put("file", new DataPart(fileName, byteArray)); // Add the data part
                        }
                        return params;

                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);


            } else {
                uploadDeliveryStatus();
            }
        }
        catch (Exception e){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
    private void uploadDeliveryStatus() {
        try {
            ArrayList<DeliveryHeaderDataModel> delivery_note_list = new ArrayList<>();
            progressBar.setDescription(context.getResources().getString(R.string.update_delivery_status));
            delivery_note_list = DeliveryHeaderTableAdapter.getAllDeliveryNotDelData();
            if (delivery_note_list.size() != 0) {
                String jsonArray = createNotDeliveredJson();

                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + Constants.InsUpdateDeliveryStatusPHP)
                        .setTag(InsUpdateDeliveryStatusTag)
                        .setKeys(Constants.InsUpdateDeliveryStatusRequestKeys)
                        .setValues(new String[]{jsonArray,"ND",LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId()})
                        .setLogfile(true)
                        .setListener(this)
                        .setSupplementary(delivery_note_list.get(0).getpKey())
                        .start();
            } else {
                uploadStatusForPreDeliveryInvoice();
            }
        } catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }
    private void uploadStatusForPreDeliveryInvoice() {
//        try {
            ArrayList<DeliveryHeaderDataModel> delivery_note_list = new ArrayList<>();
            delivery_note_list = NewDeliveryHeaderTableAdapter.getAllData();
            if (delivery_note_list.size() != 0) {
                DateTimeModel modelTime = new DateTimeModel();
                modelTime.setValue(delivery_note_list.get(0).getCreatedDate());
                modelTime.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                modelTime.setToFormat(DateTimeModel.YYYYMMDD_HH_MM);
                String time = DateTimeUtils.parseTwoDateFormats(modelTime);
                String transactionAmt = null;
                if(!delivery_note_list.get(0).getTransactionAmt().equals("") || delivery_note_list.get(0).getTransactionAmt()==null){
                   transactionAmt = delivery_note_list.get(0).getTransactionAmt().replace(",", "");
                }else{
                    transactionAmt = "0";
                }
                String conversionFactor= null;
                String paymentCurrency = null;
                if(!delivery_note_list.get(0).getConversionFactor().equals("") || delivery_note_list.get(0).getConversionFactor()==null){
                    conversionFactor = delivery_note_list.get(0).getConversionFactor().replace(",", "");
                }else{
                    conversionFactor = "0";
                }

                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + Constants.UpdateDeliveryStatusForPreDelPHP)
                        .setTag(UpdateDeliveryStatusForPreDelTag)
                        .setKeys(Constants.UpdateDeliveryStatusForPreDelRequestKeys)
                        .setValues(new String[]{delivery_note_list.get(0).getSalesId(),delivery_note_list.get(0).getDeliveryStatus(),time,LoginSharedPref.getBaseCurrency(),
                                conversionFactor,delivery_note_list.get(0).getTransactionCurrency(),transactionAmt})
                        .setLogfile(true)
                        .setListener(this)
                        .setSupplementary(delivery_note_list.get(0).getpKey())
                        .start();
            } else {
                uploadSalesData();
            }
//        } catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }
    private String createNotDeliveredJson() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<DeliveryHeaderDataModel> data;
        try {
            data = DeliveryHeaderTableAdapter.getAllDeliveryNotDelData();

            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("dsp_ID", data.get(i).getDsp_id());
                    obj.put("ReasonID", "1");

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
        return String.valueOf(jsonArray);
    }

    public void uploadSalesData() {
        String geoCode = "";
        String geoName = "";
        String type = "";
        String platform = "App";// "Android" + versionLabeling;
        String jsonRetBatch = "";


        ArrayList<SalesHeaderDataModel> salesHeaderDataModels = new ArrayList<>();
        salesHeaderDataModels.addAll(InvoiceHeaderTableAdapter.getNotUploadData());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_sales));
        if (salesHeaderDataModels.size() != 0) {
            SalesHeaderDataModel model = salesHeaderDataModels.get(0);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
            if (cseID.length() == 0){
                cseID = "0";
            }
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
//            if (cusData.getRcs_CusType().equals("CR")) {
//                type = "CH";
//            } else {
//                type = "C";
//            }
            String jsonArray = createSalesDetailJson(String.valueOf(model.getpKey()));
            String jsonApprovalIdArray = createApprovalIdDetailJson(String.valueOf(model.getpKey()));
            String jsonArrayQual = createPromotionDetailQualificationJsonSL(String.valueOf(model.getpKey()));
            String jsonArrayAssign = createPromotionDetailAssignmentJsonSL(String.valueOf(model.getpKey()));
            String jsonArrayBBF = createReturnFreeDetailJson(String.valueOf(model.getpKey()));
            String jsonPrintStatus = createPrintingStatusJson(String.valueOf(model.getpKey()),cseID);
            String jsonArrayFgDetail = createPromotionDetailFGJsonSL(String.valueOf(model.getpKey()));
            String jsonArrayFgValueDetail = createFGValueJsonSL(String.valueOf(model.getpKey()));
            String jsonArrayRestrictedPromoDataDetail = createRestrictedPromoJsonSL(String.valueOf(model.getpKey()),model.getCusId(),cusData.getCsh_id());


            //            if(model.getRetType().equals("OP") || model.getRetType().equals("RE") || model.getRetType().equals("SC") || model.getRetType().equals("BBF")) {
//                jsonRetBatch = createOpenRetnBatchDetailJson(String.valueOf(model.getpKey()), model.getRetType());
//            } else {
//                jsonRetBatch =createSalesBatchDetailJson(String.valueOf(model.getpKey()));
//            }

            try
            {
                // Create a combined JSON array to hold data from both methods
                JSONArray combinedArray = new JSONArray();

                // Get JSON data from open return batch details if available
                String openRetnBatchData = createOpenRetnBatchDetailJson(String.valueOf(model.getpKey()));
                if (openRetnBatchData != null && !openRetnBatchData.isEmpty()) {
                    JSONArray openRetnBatchArray = new JSONArray(openRetnBatchData);
                    for (int i = 0; i < openRetnBatchArray.length(); i++) {
                        combinedArray.put(openRetnBatchArray.getJSONObject(i));
                    }
                }

                // Get JSON data from sales batch details if available
                String salesBatchData = createSalesBatchDetailJson(String.valueOf(model.getpKey()));
                if (salesBatchData != null && !salesBatchData.isEmpty()) {
                    JSONArray salesBatchArray = new JSONArray(salesBatchData);
                    for (int i = 0; i < salesBatchArray.length(); i++) {
                        combinedArray.put(salesBatchArray.getJSONObject(i));
                    }
                }

                // Convert combined array to a string for uploading
                jsonRetBatch = combinedArray.toString();
            } catch (JSONException e) {
                e.printStackTrace();
            }

//            String LPONumber ="";
//            if (model.getLPO_NUMBER() != null) {
//                 LPONumber = model.getLPO_NUMBER();
//                // Further code
//            } else {
//                 LPONumber ="";
//            }

            String Comment = model.getRemarks();
            String receiptImg = "";
            if(model.getImgCashReceipt() !=null){
                receiptImg = model.getImgCashReceipt();
            }
            String receiptImg2 = "";
            if(model.getImgCashReceipt2() !=null){
                receiptImg2 = model.getImgCashReceipt2();
            }
            if (model.getGeoCode() != null) {
                geoCode = model.getGeoCode();
            }
            if (model.getGeoName() != null) {
                geoName = model.getGeoName();
            }
            String voidflag="N";
            String voiduser="";
            String voidtime="";
            String voidmode="";
            String voidplatform="";
            String mustSellTransId="";
            String conversionFactor="0";
            String transactionAmt="0";
            String InvType="";
            String sal_PaymentCurrency="";
            if (model.getTransactionCurrency() != null && !model.getTransactionCurrency().isEmpty()) {
                sal_PaymentCurrency = model.getTransactionCurrency();
            }
            if (model.getConversionFactor() != null && !model.getConversionFactor().isEmpty()) {
                conversionFactor = model.getConversionFactor();
            }
            if (model.getTransactionAmt() != null && !model.getTransactionAmt().isEmpty()) {

//                transactionAmt=model.getTransactionAmt();
                transactionAmt = model.getTransactionAmt().replace(",", "");
            }
            if(model.getVoidFlag().equals("1"))
            {
                voidflag="Y";
                voiduser=LoginSharedPref.getUsrId();
                voidtime=model.getVoidDate();
                voidmode="Offline";
                voidplatform="App";
            }
            else
            {
                voidflag="N";
                voiduser="";
                voidtime="";
                voidmode="";
                voidplatform="";
            }
            String paytype="";
            if(model.getPayment_type().equals("CR"))
            {
                paytype="CR";
            }
            else
            {
                paytype="CS";
            }
            if (model.getMust_sell_transId() == null)
            {
                mustSellTransId="";
            }
            else
            {
                mustSellTransId=model.getMust_sell_transId();
            }
            if (model.getInvType()== null)
            {
                InvType="SL";
            }
            else if (model.getInvType().equals("GBR"))
            {
                InvType="GBR";
            }
            else if (model.getInvType().equals("GR"))
            {
                InvType="GR";
            }
            else if (model.getInvType().equals("BR"))
            {
                InvType="BR";
            }
            String signatureImg = "";
            if(model.getSignature() !=null){
                signatureImg = model.getSignature();
            }
            Log.d("signaturehere",signatureImg);
         String DeliveryInfo = "[]";
         if (LoginSharedPref.getRouteType().equals("DL"))
             DeliveryInfo = createDelStatusJson(model.getSaleNumber());

            //skipping large double scientific notation

//            DecimalFormat df = new DecimalFormat("0.00");
            DecimalFormat df = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
            df.setGroupingUsed(false);

            Double inv_SubTotal_WO_Discount= Double.parseDouble(model.getTotalSalesAmt().toString())+
                    Double.parseDouble( model.getTotalGoodReturnAmt().toString())+
                    Double.parseDouble( model.getTotalBadReturnAmt().toString());

            String SubTotal_WO_Discount = df.format(inv_SubTotal_WO_Discount);

            Double sal_SubTotal = Double.parseDouble(model.getTotalSalesAmt().toString())+
                    Double.parseDouble( model.getTotalGoodReturnAmt().toString())+
                    Double.parseDouble( model.getTotalBadReturnAmt().toString())-
                    Double.parseDouble(model.getTotalDiscountAmt().toString());

            String sale_SubTotal=df.format(sal_SubTotal);

            Double tot_good_Rtn_Amt= model.getTotalGoodReturnAmt();
            String tot_GR_Amount=df.format(tot_good_Rtn_Amt);

            Double tot_Bad_Rtn_Amt= model.getTotalBadReturnAmt();
            String tot_BR_Amount=df.format(tot_Bad_Rtn_Amt);

            Double good_Rtn_Amt= model.getTotalGoodReturnAmt();
            String GR_Amount=df.format(good_Rtn_Amt);

            Double vat= model.getVat();
            String vat_Amt=df.format(vat);

            Double tot_DiscAmt= model.getTotalDiscountAmt();
            String tot_Disc_Amt=df.format(tot_DiscAmt);

            Double tot_sale_Amt= model.getTotalSalesAmt();
            String tot_Sales_Amt=df.format(tot_sale_Amt);


            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.salesInsertPHP)
                    .setKeys(Constants.salesInsertRequestKeys)
                    .setValues(new String[]{
                            model.getCusId(),
                            Comment,
                            LoginSharedPref.getRouteId(),
                            LoginSharedPref.getUsrId(),
                            model.getCreatedDateTime(),
                            jsonArray,
                            model.getSaleNumber(),
//                            model.getSubTotal().toString(),
                            sale_SubTotal,
                            vat_Amt,
                            //model.getTotalSalesAmt().toString(),
                            platform,
                            cseID,
                            StartEndDayProcessSharedPref.getUdpId(),
                            "Offline",//model.getMode(),
                            geoCode,
                            geoName,
                            tot_Sales_Amt,
                            String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", model.getTotalInvoiceAmt()),
                            tot_GR_Amount,
                            tot_BR_Amount,
                            model.getTotalFreeSampleAmt().toString(),
                            model.getTotalPaidAmt().toString(),
                            //cusData.getRcs_CusType(),
                            paytype,
                            // model.getSignature(),
                            signatureImg,
                            jsonArrayQual,
                            jsonArrayAssign,
                            tot_Disc_Amt,
                            //String.valueOf(Double.parseDouble(model.getSubTotal().toString())+Double.parseDouble(model.getTotalDiscountAmt().toString())),
                            SubTotal_WO_Discount,
                            jsonArrayBBF,
                            model.getOrd_ID().toString(),
                            model.getPayment_type(),
                            receiptImg,
                            voidmode,
                            voidtime,
                            model.getCreditlimitkey(), model.getCreditlimitpass(),model.getKey(),model.getPass(),model.getVoidkey(),model.getVoidpass(),voidflag,voiduser,voidplatform,model.getAltinvnumber(),jsonPrintStatus,model.getFgseperate(),model.getDelivery_status(),model.getScheduledRequestNumber(),receiptImg2,
                            context.getString(R.string.datakey),mustSellTransId,model.getLPO_NUMBER(),jsonArrayFgDetail,jsonRetBatch,LoginSharedPref.getRotCompanyCode(),model.getOverridetype(),LoginSharedPref.getBaseCurrency(),conversionFactor,
                            sal_PaymentCurrency,transactionAmt,InvType,jsonArrayFgValueDetail,"[]","[]",jsonArrayRestrictedPromoDataDetail,cusData.getCsh_id(),model.getDelNoteInvoiceType() ,DeliveryInfo,jsonApprovalIdArray})

                    .setTag(Constants.salesInsertTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("sal_Signature,Reciept")
                    .setSupplementary(model.getpKey())
                    .start();

        } else {
//            uploadServiceReqData();
            //BadReturnImageUpload();
            //uploadDeliveryData();
            uploadOffTakeData();
//            uploadServiceReqData();


        }

    }
    public void uploadOffTakeData() {

        String geoCode = "";
        String geoName = "";
        String type = "";
        String platform = "App";// "Android" + versionLabeling;
        String jsonRetBatch = "";
        ArrayList<OffTakeSalesDetailDataModel> OffTakeSalesDetailDataModels = new ArrayList<>();
        OffTakeSalesDetailDataModels.addAll(TempOffTakeSalesDetailTableAdapter.getNotUploadData());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_offtake));
        if (OffTakeSalesDetailDataModels.size() != 0) {

            OffTakeSalesDetailDataModel model = OffTakeSalesDetailDataModels.get(0);
//            InvoiceHeaderLMDTableAdapter.updateUploadStatus(model.getpKey());
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransaction_id());
            if (cseID.length() == 0){
                cseID = "0";
            }
            String cus_id=CustomerVisitStatusTableAdapter.getCustomerid(model.getTransaction_id());
            String inv_id="0";
            String DetailXML = createOfftakeJson();

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + ConstantsNew.InsOfftakeInvoiceDataPHP)
                    .setKeys(ConstantsNew.InsOfftakeInvoiceDataRequestKeys)
                    .setValues(new String[]{

                            LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),
                            cseID,inv_id,cus_id,LoginSharedPref.getRotCompanyCode(),DetailXML
                    })
                    .setTag(ConstantsNew.InsOfftakeInvoiceDataTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    //.setExcludePrinting("sal_Signature,Reciept")
                    .setSupplementary(model.getTransaction_id())
                    .start();

        } else {
            TempOffTakeSalesDetailTableAdapter.deleteTempLoadReqTable();
//            uploadServiceReqData();
            uploadDeliveryData();

//            uploadServiceReqData();


        }

    }
    public void uploadDeliveryData() {

        String geoCode = "";
        String geoName = "";
        String type = "";
        String platform = "App";// "Android" + versionLabeling;
        String jsonRetBatch = "";
        ArrayList<SalesHeaderDataModel> salesHeaderDataModels = new ArrayList<>();
        salesHeaderDataModels.addAll(InvoiceHeaderLMDDeliveryTableAdapter.getNotUploadData());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_returns));
        if (salesHeaderDataModels.size() != 0) {

            SalesHeaderDataModel model = salesHeaderDataModels.get(0);
//            InvoiceHeaderLMDTableAdapter.updateUploadStatus(model.getpKey());
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
            if (cseID.length() == 0){
                cseID = "0";
            }
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(model.getCreatedDate());
            model2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            model2.setToFormat(DateTimeModel.DD_MMM_YYYY_1);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            DateTimeModel modelTime = new DateTimeModel();
            modelTime.setValue(model.getCreatedDate());
            modelTime.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            modelTime.setToFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String time = DateTimeUtils.parseTwoDateFormats(modelTime);
            String DetailXML = createDeliveryDetailJson(String.valueOf(model.getpKey()),model.getInvoiceType());
            String BatchXML = createDeliveryBatchDetailJson(String.valueOf(model.getpKey()));
            String Comment = model.getRemarks();
            Double grandTotal =0.0;
            try {
                grandTotal = model.getSubTotal() + model.getVat();
            }
            catch (Exception e){

            }
            String receiptImg = "";
            if(model.getImgCashReceipt() !=null){
                receiptImg = model.getImgCashReceipt();
            }
            String receiptImg2 = "";
            if(model.getImgCashReceipt2() !=null){
                receiptImg2 = model.getImgCashReceipt2();
            }
            if (model.getGeoCode() != null) {
                geoCode = model.getGeoCode();
            }
            if (model.getGeoName() != null) {
                geoName = model.getGeoName();
            }
            String voidflag="N";
            String voiduser="";
            String voidtime="";
            String voidmode="";
            String voidplatform="";
            if(model.getVoidFlag().equals("Y"))
            {
                voidflag="Y";
                voiduser=LoginSharedPref.getUsrId();
                voidtime=model.getVoidDate();
                voidmode="Offline";
                voidplatform="App";
            }
            else
            {
                voidflag="N";
                voiduser="";
                voidtime="";
                voidmode="";
                voidplatform="";
            }
            String paytype="";
//            if(model.getPayment_type().equals("CR"))
//            {
//                paytype="CR";
//            }
//            else
//            {
//                paytype="CS";
//            }
            paytype=model.getPayment_type();
            String signatureImg = "";
            if(model.getSignature() !=null){
                signatureImg = model.getSignature();
            }

            String conversionFactor="0";
            String transactionAmt="0";

            if(!model.getConversionFactor().equals("") || model.getConversionFactor()==null){
                conversionFactor=model.getConversionFactor();
            }
            if(!model.getTransactionAmt().equals("") || model.getTransactionAmt()==null){
//                transactionAmt=model.getTransactionAmt();
                transactionAmt = model.getTransactionAmt().replace(",", "");
            }

            String documentTypeChangeApprovalId =
                    (model.getDocumentTypeChangeApprovalID() != null && !model.getDocumentTypeChangeApprovalID().trim().isEmpty())
                            ? model.getDocumentTypeChangeApprovalID()
                            : "";

            String paymentTermsChangeApprovalId =
                    (model.getPaymentTermsChangeApprovalID() != null && !model.getPaymentTermsChangeApprovalID().trim().isEmpty())
                            ? model.getPaymentTermsChangeApprovalID()
                            : "";

            String pdApprovalId =
                    (model.getPdApprovalID() != null && !model.getPdApprovalID().trim().isEmpty())
                            ? model.getPdApprovalID()
                            : "";
            JSONObject obj = new JSONObject();

            try {
                obj.put("dah_ID",pdApprovalId);
                obj.put("dct_ID",documentTypeChangeApprovalId);
                obj.put("cso_ID",paymentTermsChangeApprovalId);
            } catch (JSONException e) {
                e.printStackTrace();
            }

            String XMLApprovalID = obj.toString();

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + Constants.InsSalesInvoicePostDelInvoicePHP)
                    .setKeys(Constants.InsSalesInvoicePostDelInvoiceKeys)
                    .setValues(new String[]{
                            model.getSaleNumber(),DetailXML,BatchXML,model.getCusId(),
                            Comment,LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),
                            date,String.valueOf(model.getSubTotal()),String.valueOf(model.getVat()),platform,model.getCusId(),cseID,
                            StartEndDayProcessSharedPref.getUdpId(),voidmode,geoCode,
                            geoName,"0","0","0","0","0",signatureImg,model.getDsp_ord_id(),"",voidmode,voidtime,
                            "","","","","","",voidflag,voiduser,voidplatform,"","",LoginSharedPref.getRotCompanyCode(),
                            model.getDelivery_status(),model.getRrhID(),model.getSaleNumber(),"0",paytype,"0",String.valueOf(model.getSubTotal()),"",time,model.getDspId(),model.getInvoiceType(),String.valueOf(grandTotal),
                            LoginSharedPref.getBaseCurrency(),conversionFactor,model.getTransactionCurrency(),transactionAmt,model.getDelNoteInvoiceType(),XMLApprovalID
                    })
                    .setTag(Constants.InsSalesInvoicePostDelInvoiceTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("sal_Signature,Reciept")
                    .setSupplementary(model.getpKey())
                    .start();

        } else {
//            uploadServiceReqData();
            uploadReturnData();

//            uploadServiceReqData();


        }

    }

    public void uploadReturnData() {
        String geoCode = "";
        String geoName = "";
        String type = "";
        String platform = "App";// "Android" + versionLabeling;
        String jsonRetBatch = "";
        ArrayList<SalesHeaderDataModel> salesHeaderDataModels = new ArrayList<>();
        salesHeaderDataModels.addAll(InvoiceHeaderLMDTableAdapter.getNotUploadData());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_returns));
        if (salesHeaderDataModels.size() != 0) {

            SalesHeaderDataModel model = salesHeaderDataModels.get(0);
            String dspId="0";
//            InvoiceHeaderLMDTableAdapter.updateUploadStatus(model.getpKey());
            dspId = InvoiceHeaderLMDTableAdapter.getSingleDspId(String.valueOf(model.getpKey()));
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
            if (cseID.length() == 0){
                cseID = "0";
            }
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(model.getCreatedDate());
            model2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            model2.setToFormat(DateTimeModel.DD_MMM_YYYY_1);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            DateTimeModel modelTime = new DateTimeModel();
            modelTime.setValue(model.getCreatedDate());
            modelTime.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            modelTime.setToFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String time = DateTimeUtils.parseTwoDateFormats(modelTime);
            String DetailXML = createReturnDetailJson(String.valueOf(model.getpKey()));
            String BatchXML = createRetnBatchDetailJson(String.valueOf(model.getSaleNumber()));
            String Comment = model.getRemarks();
            Double grandTotal =0.0;
            try {
                grandTotal = model.getSubTotal() + model.getVat();
            }
            catch (Exception e){

            }

            String receiptImg = "";
            if(model.getImgCashReceipt() !=null){
                receiptImg = model.getImgCashReceipt();
            }
            String receiptImg2 = "";
            if(model.getImgCashReceipt2() !=null){
                receiptImg2 = model.getImgCashReceipt2();
            }
            if (model.getGeoCode() != null) {
                geoCode = model.getGeoCode();
            }
            if (model.getGeoName() != null) {
                geoName = model.getGeoName();
            }
            String voidflag="N";
            String voiduser="";
            String voidtime="";
            String voidmode="";
            String voidplatform="";
            if(model.getVoidFlag().equals("1"))
            {
                voidflag="Y";
                voiduser=LoginSharedPref.getUsrId();
                voidtime=model.getVoidDate();
                voidmode="Offline";
                voidplatform="App";
            }
            else
            {
                voidflag="N";
                voiduser="";
                voidtime="";
                voidmode="";
                voidplatform="";
            }
            String paytype="";
            if(model.getPayment_type().equals("CR"))
            {
                paytype="CR";
            }
            else
            {
                paytype="CS";
            }
            String signatureImg = "";
            if(model.getSignature() !=null){
                signatureImg = model.getSignature();
            }
            String sal_ord_ID ="0";
//            ,String.valueOf(grandTotal)

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + Constants.InsReturnInvoicePostDelInvoicePHP)
                    .setKeys(Constants.InsReturnInvoicePostDelInvoiceKeys)
                    .setValues(new String[]{
                            DetailXML,BatchXML,model.getReturnRequestNumber(),model.getCusId(),
                            Comment,LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),
                            date,String.valueOf(model.getSubTotal()),String.valueOf(model.getVat()),platform,model.getCusId(),cseID,
                            StartEndDayProcessSharedPref.getUdpId(),voidmode,geoCode,
                            geoName,"0","0","0","0","0",signatureImg,"","",voidmode,voidtime,
                            "","","","","","","N",voiduser,voidplatform,"","",LoginSharedPref.getRotCompanyCode(),
                            model.getDelivery_status(),model.getRrhID(),model.getSaleNumber(),"0",paytype,
                            "0","0","","","",""
                    })
                    .setTag(Constants.InsReturnInvoicePostDelInvoiceTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("sal_Signature,Reciept")
                    .setSupplementary(model.getpKey())
                    .start();

        } else {
//            uploadServiceReqData();
            BadReturnImageUpload();

//            uploadServiceReqData();


        }

    }
    private String createDeliveryDetailJson(String clrId,String invType) {
        ArrayList<SalesDetailDataModel> data = InvoiceDetialLmdDeliveryTableAdapter.getReturnDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                Double lRtnPrice = 0.00,hRtnPrice = 0.00;
                Double lineTotal = 0.00;
                Double discount = 0.00;
                Double vatamt=0.00;
                Double piecedisc=0.00;
                Double Grandtot = vatamt + discount;
                obj.put("sld_itm_ID", data.get(i).getCld_itm_id());
                obj.put("sld_HigherUOM", data.get(i).getSelectedHigherUom());
                obj.put("sld_LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("sld_HigherQty", data.get(i).getCaseQty());
                obj.put("sld_LowerQty", data.get(i).getPieceQty());
                obj.put("sld_HigherPrice", data.get(i).getCasePrice());
                obj.put("sld_LowerPrice", data.get(i).getPiecePrice());
                obj.put("sld_LineTotal", data.get(i).getLineTotal());
                obj.put("sld_TransType", data.get(i).getTransactionType());
                obj.put("sld_TotalQty", data.get(i).getOdd_TotalQty());
                obj.put("sld_VatPercent", data.get(i).getVatPercent());
                obj.put("sld_Discount", data.get(i).getDiscount());
                obj.put("sld_ReturnHigherUOM", data.get(i).getAdjHUom());
                obj.put("sld_ReturnLowerUOM", data.get(i).getAdjLUom());
                obj.put("sld_ReturnHigherQty", data.get(i).getAdj_qty());
                obj.put("sld_ReturnLowerQty", data.get(i).getAdj_pc_qty());
                obj.put("sld_PieceDiscount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", piecedisc));
                Double Subtotalwithdisc = Double.parseDouble(data.get(i).getLineTotal())
                        - Double.parseDouble(data.get(i).getDiscount());

                if (Double.parseDouble(data.get(i).getVatPercent()) > 0) {
                    vatamt = Subtotalwithdisc * Double.parseDouble(data.get(i).getVatPercent()) / 100;

                }
                Grandtot = vatamt + Subtotalwithdisc;
                obj.put("sld_GrandTotal",String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Grandtot));
                obj.put("sld_LineVAT", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",vatamt));
                obj.put("sld_HUOMRtnAmount", "0");
                obj.put("sld_LUOMRtnAmount", "0");
                obj.put("sld_ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));
                obj.put("sld_StdHigherPrice",  data.get(i).getStdCasePiece());
                obj.put("sld_StdLowerPrice", data.get(i).getStdPiecePrice());
                obj.put("sld_SellingHigherPrice", data.get(i).getSellingCasePrice());
                obj.put("sld_SellingLowerPrice", data.get(i).getSellingPiecePrice());
                //   obj.put("ind_Subtotal_WDiscount", data.get(i).getLineTotal());
//                obj.put("sld_ReturnType", "");
                if(invType.equals("IBD")) {
                    obj.put("sld_ReturnType", "GR");
                }
                else {
                    obj.put("sld_ReturnType", "");
                }
                if(data.get(i).getSal_id()==null || data.get(i).getSal_id().equals("")){
                    obj.put("sal_ID", "0");
                }
                else {
                    obj.put("sal_ID", data.get(i).getSal_id());
                }
                //  obj.put("sld_ReasonID", data.get(i).getRsn_id());
                obj.put("sld_ReasonID", "1");
                obj.put("sld_SubTotalWD", data.get(i).getLineTotal());

            } catch (JSONException e) {
                e.printStackTrace();
            }

            jsonArray.put(obj);
            Log.d("obj", String.valueOf(obj));
        }

        return String.valueOf(jsonArray);
    }
    private String createOfftakeJson() {
        ArrayList<OffTakeSalesDetailDataModel> data = TempOffTakeSalesDetailTableAdapter.getNewLoadReqDetailsToSaveNew();
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {

                obj.put("ItemId", data.get(i).getItemId());
                obj.put("HigherUOM", data.get(i).getSelectedHigherUom());
                obj.put("HigherQty", data.get(i).getCaseQty());
                obj.put("LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("LowerQty", data.get(i).getPieceQty());
                obj.put("TotalQty", data.get(i).getOdd_TotalQty());


            } catch (JSONException e) {
                e.printStackTrace();
            }

            jsonArray.put(obj);
            Log.d("obj", String.valueOf(obj));
        }

        return String.valueOf(jsonArray);
    }
    private String createDeliveryBatchDetailJson(String salNumber) {
        ArrayList<BatchArrayList> data = InvoiceBatchLmdDeliveryTableAdapter.getAllBatchOpenDataNotUpload(salNumber);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getAdj_Qty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    //  model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    model2.setToFormat(DateTimeModel.DD_MMM_YYYY_1);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);
                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate",date);
                    obj.put("OrdQty", data.get(i).getBatchQty());
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("AdjQty", data.get(i).getAdj_Qty());
                    obj.put("LIQty", "0");
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", "");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }
    private String createReturnDetailJson(String clrId) {
        ArrayList<SalesDetailDataModel> data = InvoiceDetialLmdTableAdapter.getReturnDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                Double lRtnPrice = 0.00,hRtnPrice = 0.00;
                Double lineTotal = 0.00;
                Double discount = 0.00;
                Double vatamt=0.00;
                Double piecedisc=0.00;
                Double Grandtot = vatamt + discount;
//                Double Subtotalwithdisc=Double.parseDouble(data.get(i).getLineTotal())
//                        -Double.parseDouble(data.get(i).getDiscount());

                if(Double.parseDouble(data.get(i).getVatPercent())>0)
                {
                    vatamt=Double.parseDouble(data.get(i).getLineTotal())*Double.parseDouble(data.get(i).getVatPercent())/100;
                    if(Double.parseDouble(data.get(i).getOdd_TotalQty())>0) {
                        piecedisc = Double.parseDouble(data.get(i).getDiscount()) / Double.parseDouble(data.get(i).getOdd_TotalQty());
                    }
                    else {
                        piecedisc =0.00;
                    }

                }
                obj.put("sld_itm_ID", data.get(i).getCld_itm_id());
                obj.put("sld_HigherUOM", "");
                obj.put("sld_LowerUOM", "");
                obj.put("sld_HigherQty", data.get(i).getCaseQty());
                obj.put("sld_LowerQty", data.get(i).getPieceQty());
                obj.put("sld_HigherPrice", "0");
                obj.put("sld_LowerPrice", "0");
                obj.put("sld_LineTotal", data.get(i).getLineTotal());
                obj.put("sld_TransType", data.get(i).getTransactionType());
                obj.put("sld_TotalQty", data.get(i).getOdd_TotalQty());
                obj.put("sld_VatPercent", data.get(i).getVatPercent());
                obj.put("sld_Discount", "0");
                obj.put("sld_ReturnHigherUOM", "");
                obj.put("sld_ReturnLowerUOM", "");
                obj.put("sld_ReturnHigherQty", data.get(i).getElgretcaseQty());
                obj.put("sld_ReturnLowerQty", data.get(i).getElgretpieceQty());
                obj.put("sld_PieceDiscount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", piecedisc));
                obj.put("sld_GrandTotal", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));
                obj.put("sld_LineVAT", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",vatamt));
                obj.put("sld_HUOMRtnAmount", "0");
                obj.put("sld_LUOMRtnAmount", "0");
                obj.put("sld_ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));
                obj.put("sld_StdHigherPrice", "0");
                obj.put("sld_StdLowerPrice", "0");
                obj.put("sld_SellingHigherPrice", "0");
                obj.put("sld_SellingLowerPrice", "0");
                obj.put("sld_ReturnType", data.get(i).getRetType());
                if(data.get(i).getSal_id()==null || data.get(i).getSal_id().equals("")){
                    obj.put("sal_ID", "0");
                }
                else {
                    obj.put("sal_ID", data.get(i).getSal_id());
                }
                //  obj.put("sld_ReasonID", data.get(i).getRsn_id());
                obj.put("sld_ReasonID", "1");
                obj.put("sld_SubTotalWD", data.get(i).getLineTotal());

            } catch (JSONException e) {
                e.printStackTrace();
            }

            jsonArray.put(obj);
            Log.d("obj", String.valueOf(obj));
        }

        return String.valueOf(jsonArray);
    }
    private String createRetnBatchDetailJson(String salNumber) {
        ArrayList<BatchArrayList> data = InvoiceBatchLmdTableAdapter.getAllBatchOpenDataNotUpload(salNumber);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getBatchQty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    //  model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    model2.setToFormat(DateTimeModel.DD_MMM_YYYY_1);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);

                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate",date);
                    obj.put("OrdQty", data.get(i).getBatchQty());
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("AdjQty", data.get(i).getBatchQty());
                    obj.put("LIQty", "0");
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", "");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }

    public void uploadAssetData() {
        String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
        ArrayList<CaptureImageAssetTrackingArrayList> asset_list = new ArrayList<>();
        asset_list.addAll(AssetTrackingDetailsTableAdapter.getNotUploadData());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_asset_data));
        if (asset_list.size() != 0) {
            CaptureImageAssetTrackingArrayList model = asset_list.get(0);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransaction_id());
            if (cseID.length() == 0){
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(context);
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(MyApplication.URL +updateAssetTrackingPHP)
                        .setTag(updateAssetTrackingTag)
                        .setListener(this)
                        .setKeys(updateAssetTrackingRequestKeys)
                        .setValues(new String[]{String.valueOf(model.getCus_id()), LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), model.getAsc_id(), String.valueOf(model.getImages()),cseID,"", createdDate,"13", context.getString(R.string.datakey) })
                        .setSupplementary(asset_list.get(0).getPkey())
                        .setLogfile(true)
                        .setExcludePrinting("image")
                        .start();

            }

        } else {


        }

    }

    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

//newly added for bad return

    public void BadReturnImageUpload() {
        ArrayList<SalesDetailDataModel> asset_list = new ArrayList<>();
//        asset_list.addAll(ServiceRequestHeaderTableAdapter.getNotUploadData());

//        try {
            ArrayList<SalesDetailDataModel> imageData = InvoiceDetailTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {
                // String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(asset_list.get(0).getTransaction_id());

                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + BadReturnImagesPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                        if (progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        //BadReturnImageUpload();
                                       // Alert(resultResponse);
                                    }
                                    else{
                                        if (resultResponse.contains("Success")) {
                                            // ImageTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                            InvoiceDetailTableAdapter.updateImageStatus(String.valueOf(imageData.get(0).getCld_itm_id()),String.valueOf(imageData.get(0).getCld_clr_id()));
                                            BadReturnImageUpload();
                                        } else {
                                            if (progressBar.isShowing()) {
                                                progressBar.dismiss();
                                            }
                                           // BadReturnImageUpload();
                                             showAlertDialog("Alert", context.getResources().getString(R.string.return_image_upload_failed_please_try_again), "OK", "", "","");
//                                            Toast.makeText(context, "Upload Failed", Toast.LENGTH_SHORT).show();
                                        }
                                    }


                                } catch (Exception e) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    //BadReturnImageUpload();
                                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("TrnNo", imageData.get(0).getSalNumber());
                        params.put("prdID",  imageData.get(0).getCld_itm_id());
                        params.put("Attachment", "Y");
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        String imgBase64 = Base64.encodeToString(imageData.get(0).getItem_img(), Base64.DEFAULT);
                        byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        //Log.d("bytearray1", String.valueOf(byteArray));
                        params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);

//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUserId(), StartEndProcessSharedPref.getDphId(),
//                            list.get(0).getCusId(), context.getString(R.string.datakey)})
//                    .setTag(uploadImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
//                    .start();

            } else {
                imageUploadAssetAddRequest();
            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
    }

    public void imageUploadAssetAddRequest() {
//        try{
            ArrayList<ImageDataModel> imageData = AssetTrackingDetailsTableAdapter.getAllListByImageNotUploadedNew();
            if (imageData.size() != 0) {

                String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(imageData.get(0).getTransactionId());
                byte[] byteArray;
                if (imageData.get(0).getImage() != null && imageData.get(0).getImage().length > 0) {
                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                    byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                }else {
                    byteArray = new byte[0];

                }
                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsAsstAddPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);

                                if (resultResponse.contains(Constants.JSON_NO_DATA)) {

                                    Alert(resultResponse);
                                } else {

                                    if (resultResponse.contains("Success")) {
                                        //AssetTrackingDetailsTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                        AssetTrackingDetailsTableAdapter.updateUploadImgStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                        imageUploadAssetAddRequest();
                                    }
                                    else{
                                        Toast.makeText(context, "Upload Failed", Toast.LENGTH_SHORT).show();
                                    }



                                }

                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("AssetTypeID", imageData.get(0).getAst_id());
                        params.put("SerialNo", "0");
                        params.put("AssetName", imageData.get(0).getAssetName());
                        params.put("ReasonID",imageData.get(0).getReasonid());
                        params.put("Remarks", imageData.get(0).getRemark());
                        params.put("UdpID", StartEndDayProcessSharedPref.getUdpId());
                        params.put("CusID", imageData.get(0).getCusId());
                        params.put("AssetUniqueID", imageData.get(0).getAst_unique_id());
                        params.put("UserID", LoginSharedPref.getUsrId());
                        params.put("rotID", LoginSharedPref.getRouteId());
                        params.put("cse_ID", cseID);
                        params.put("CompanyCode", LoginSharedPref.getRotCompanyCode());
                        params.put("ExpStartDate", imageData.get(0).getStartDay());
                        params.put("ExpEndDate", imageData.get(0).getEndDay());

                        Log.d("AssetTypeID", imageData.get(0).getAst_id());
                        Log.d("SerialNo", "0");
                        Log.d("AssetName", imageData.get(0).getAssetName());
                        Log.d("ReasonID",imageData.get(0).getReasonid());
                        Log.d("Remarks", imageData.get(0).getRemark());
                        Log.d("UdpID", StartEndDayProcessSharedPref.getUdpId());
                        Log.d("CusID", imageData.get(0).getCusId());
                        Log.d("AssetUniqueID", imageData.get(0).getAst_unique_id());
                        Log.d("UserID", LoginSharedPref.getUsrId());
                        Log.d("rotID", LoginSharedPref.getRouteId());
                        Log.d("cse_ID", cseID);
                        Log.d("CompanyCode", LoginSharedPref.getRotCompanyCode());
                        Log.d("ExpStartDate", imageData.get(0).getStartDay());
                        Log.d("ExpEndDate", imageData.get(0).getEndDay());

                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        //Log.d("bytearray1", String.valueOf(byteArray));
                        if(byteArray.length>0) {
                            params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
                        }
                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);


            } else {
                imageUploadAssetRemoveRequest();

            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
    }

    public void imageUploadAssetRemoveRequest() {
        ArrayList<ImageDataModel> imageData = ImageAssetRemoveTableAdapter.getAllListByImageNotUploaded();

        if (imageData.size() != 0) {

            String masterId = CustomerCoolersTableAdapter.getAssetmasteridForAsset(imageData.get(0).getCusId(),imageData.get(0).getAst_id());
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(imageData.get(0).getTransactionId());

            byte[] byteArray;
            String isImageAvailable;
            if (imageData.get(0).getImage() != null && imageData.get(0).getImage().length > 0) {
                String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                isImageAvailable = "Y";
            }else {
                byteArray = new byte[0];
                isImageAvailable = "N";

            }



            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsAsstRemovePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {

                                Alert(resultResponse);
                            } else {

                                if (resultResponse.contains("Success")) {
                                    ImageAssetRemoveTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadAssetRemoveRequest();
                                }
                                else{
                                    Toast.makeText(context, "Upload Failed", Toast.LENGTH_SHORT).show();
                                }



                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("AssetTypeID", imageData.get(0).getAst_type_id());
                    params.put("ReasonID", imageData.get(0).getReasonid());
                    params.put("Remarks", imageData.get(0).getRemark());
                    params.put("AssetID", imageData.get(0).getAst_id());
                    params.put("CusID", imageData.get(0).getCusId());
                    Log.d("CusID", imageData.get(0).getCusId());
                    params.put("UserID", LoginSharedPref.getUsrId());
                    params.put("rotID", LoginSharedPref.getRouteId());
                    params.put("AssetUniqueID", imageData.get(0).getAst_unique_id());
                    params.put("AssetMasterID", masterId);
                    params.put("udpID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("IsImage", isImageAvailable);
                    params.put("cse_ID", cseID);
                    params.put("CompanyCode", LoginSharedPref.getRotCompanyCode());
                    params.put("ExpRemvDate", imageData.get(0).getDate());
                    Log.d("ExpRemvDate", imageData.get(0).getDate());
                    Log.d("SerialNo", imageData.get(0).getSeq_no());
                    params.put("SerialNo", imageData.get(0).getSeq_no());
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                    params.put("img", new DataPart("imgCapture"+date+".jpg", byteArray));//imageData.get(0).getImage()
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);


        } else {
            uploadServiceReqData();

        }
    }
    public void uploadServiceReqData() {
        ArrayList<CaptureImageAssetTrackingArrayList> asset_list = new ArrayList<>();
        asset_list.addAll(ServiceRequestHeaderTableAdapter.getNotUploadData());

        progressBar.setDescription(context.getResources().getString(R.string.Syncing_asset_data));
        if (asset_list.size() != 0) {

            CaptureImageAssetTrackingArrayList model = asset_list.get(0);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransaction_id());
            String masterID = CustomerCoolersTableAdapter.getAssetmasteridForService(model.getCus_id(),model.getAsset_Code());
            if (cseID.length() == 0){
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(context);
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + InsServiceRequestPHP)
                        .setTag(InsServiceRequestTag)
                        .setListener(this)
                        .setKeys(InsServiceRequestRequestKeys)
                        .setValues(new String[]{asset_list.get(0).getAsc_id(), asset_list.get(0).getComplaint_type(), asset_list.get(0).getRemark(), asset_list.get(0).getCus_id(), StartEndDayProcessSharedPref.getUdpId(), cseID, asset_list.get(0).getSeq_no(), asset_list.get(0).getComplaint_title(),masterID,LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(asset_list.get(0).getSeq_no())
                        .setLogfile(true)
                        .start();

            }



        } else {

            imageUploadServiceReq();


        }

    }

    public void imageUploadServiceReq() {
        ArrayList<CaptureImageAssetTrackingArrayList> asset_list = new ArrayList<>();
        //asset_list.addAll(ServiceRequestHeaderTableAdapter.getNotUploadData());

        try {
            ArrayList<ImageDataModel> imageData = ServiceRequestHeaderTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {
                // String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(asset_list.get(0).getTransaction_id());

                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + PostServiceRequestImagePHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                        Alert(resultResponse);
                                    }
                                    else{
                                        if (resultResponse.contains("Success")) {
                                            // ImageTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                            ServiceRequestHeaderTableAdapter.updateImageStatus(String.valueOf(imageData.get(0).getId()));
                                            imageUploadServiceReq();
                                        } else {
                                            Toast.makeText(context, "Upload Failed", Toast.LENGTH_SHORT).show();
                                        }
                                    }


                                } catch (Exception e) {
                                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("ReqCode", imageData.get(0).getSeq_no());
                        Log.d("ReqCode", imageData.get(0).getSeq_no());
                        params.put("ImageType",  "ServiceReqst");
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                        byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        //Log.d("bytearray1", String.valueOf(byteArray));
                        params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);

//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUserId(), StartEndProcessSharedPref.getDphId(),
//                            list.get(0).getCusId(), context.getString(R.string.datakey)})
//                    .setTag(uploadImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
//                    .start();

            } else {
                // uploadInventoryData();
               // uploadServiceJobData();
              imageUploadServiceJobHeader();
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    public void imageUploadServiceJobHeader() {
//        try{
        String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
        final String jobStatus = "",actionType="";
        final  String remark ;
        final String cseID;
        ArrayList<ServiceRequestDetailDataModel> imageData = ServiceJobHeaderNewTableAdapter.getNotUploadData();
        if (imageData.size() != 0) {
            ServiceRequestDetailDataModel model = imageData.get(0);
            cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransaction_id());
            remark = NewRequiredPartsTableAdapter.getSingleRemark(imageData.get(0).getJobId());
            //  String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(imageData.get(0).setTransaction_id());
            byte[] byteArray;

            if (imageData.get(0).getSign() != null && imageData.get(0).getSign().length > 0) {
//                String imgBase64 = Base64.encodeToString(imageData.get(0).getSign(), Base64.DEFAULT);
//                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                byteArray = Base64.decode(imageData.get(0).getSign(), Base64.DEFAULT);
            }else {
                byteArray = new byte[0];
            }


            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsServiceJobPHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {

                                Alert(resultResponse);
                            } else {

                                if (resultResponse.contains("Success")) {
                                    //AssetTrackingDetailsTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                    ServiceJobHeaderNewTableAdapter.updateStatus(String.valueOf(imageData.get(0).getPkey()));

                                    //AssetTrackingDetailsTableAdapter.updateUploadImgStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadServiceJobHeader();
                                    Log.d("insert","Succes");
                                }
                                else{
                                    Toast.makeText(context, "Upload Failed", Toast.LENGTH_SHORT).show();
                                }
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("cusID", imageData.get(0).getCus_ID());
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("udpID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("reqID",imageData.get(0).getReq_ID());
                    if (cseID.length() == 0){
                        params.put("cse_ID", "0");
                    }else{
                        params.put("cse_ID", cseID);
                    }

//                    params.put("UdpID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("CreatedDate", createdDate);
                    params.put("JsonValue", getServiceJobHeaderJson(imageData.get(0).getPkey()));
                    params.put("Remarks", remark);
                    if(imageData.get(0).getStatus().contains("Action")){
                        params.put("Status", "AT");
                    }
                    else {
                        params.put("Status", "RS");
                    }
                    params.put("RequiredParts", getRequiredPartsJson(imageData.get(0).getJobId()));
                    params.put("jobID", imageData.get(0).getJobId());


                    if(imageData.get(0).getActionType()==null){
                        params.put("ActionType", "");
                    }
                    else {
                        params.put("ActionType", imageData.get(0).getActionType());
                    }

                    params.put("ActualStartTime", imageData.get(0).getActualStartTime());
                    params.put("ActualEndTime", imageData.get(0).getActualEndTime());


                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                    //Log.d("bytearray1", String.valueOf(byteArray));
                    params.put("img", new DataPart("imgCapture"+date+".jpg", byteArray));//imageData.get(0).getImage()
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);


        } else {
            // imageUploadAssetRemoveRequest();
            insertInvoiceServiceJob();

        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
    }

    public void uploadServiceJobData() {
        String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
        ArrayList<ServiceRequestDetailDataModel> asset_list = new ArrayList<>();
        asset_list.addAll(ServiceJobHeaderNewTableAdapter.getNotUploadData());
        progressBar.setDescription("Syncning sales job data....");
        if (asset_list.size() != 0) {
            ServiceRequestDetailDataModel model = asset_list.get(0);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransaction_id());
            if (cseID.length() == 0){
                cseID = "0";
            }
            String jobStatus = "",actionType="";
            if(asset_list.get(0).getStatus().contains("Action")){
                jobStatus="AT";
            }
            else {
                jobStatus="RS";
            }
            if(asset_list.get(0).getActionType()==null){
                actionType = "";
            }
            else {
                actionType = asset_list.get(0).getActionType();
            }
            String remark = NewRequiredPartsTableAdapter.getSingleRemark(asset_list.get(0).getJobId());



            CheckNetworkStatus status = new CheckNetworkStatus(context);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + InsServiceJobPHP)
                        .setTag(InsServiceJobTag)
                        .setListener(this)
                        .setKeys(InsServiceJobKeys)
                        .setValues(new String[]{asset_list.get(0).getCus_ID(), LoginSharedPref.getUsrId(),
                                StartEndDayProcessSharedPref.getUdpId(), asset_list.get(0).getReq_ID(), cseID, createdDate,
                                getServiceJobHeaderJson(asset_list.get(0).getPkey()),remark,jobStatus,
                                getRequiredPartsJson(asset_list.get(0).getJobId()),asset_list.get(0).getJobId(),actionType,asset_list.get(0).getActualStartTime(),asset_list.get(0).getActualEndTime()})
                        .setSupplementary(asset_list.get(0).getPkey())
                        .setLogfile(true)
                        .start();

            }

        } else {

            insertInvoiceServiceJob();


        }

    }
    public void insertInvoiceServiceJob(){
        String geoCode = "";
        String geoName = "";
        String type = "";
        String platform = "App";// "Android" + versionLabeling;

        ArrayList<SalesHeaderDataModel> salesHeaderDataModels = new ArrayList<>();
        salesHeaderDataModels.addAll(InvoiceHeaderServiceJobTableAdapter.getNotUploadData());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_sales));
        if (salesHeaderDataModels.size() != 0) {
            SalesHeaderDataModel model = salesHeaderDataModels.get(0);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
            if (cseID.length() == 0){
                cseID = "0";
            }
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
//            if (cusData.getRcs_CusType().equals("CR")) {
//                type = "CH";
//            } else {
//                type = "C";
//            }
            String jsonArray = createServiceInvoiceDetailJson(String.valueOf(model.getpKey()));
            String jsonService = createServiceChargeDetailJson(String.valueOf(model.getpKey()));
            String jsonApprovalId = createApprovalIdJson(String.valueOf(model.getApprovalHeadId()));

            String Comment = model.getRemarks();
            String receiptImg = "";
            if(model.getImgCashReceipt() !=null){
                receiptImg = model.getImgCashReceipt();
            }
            if (model.getGeoCode() != null) {
                geoCode = model.getGeoCode();
            }
            if (model.getGeoName() != null) {
                geoName = model.getGeoName();
            }

            String paytype="";
            if(model.getPayment_type().equals("CR"))
            {
                paytype="CR";
            }
            else
            {
                paytype="CS";
            }

            String signatureImg = "";
            if(model.getSignature() !=null){
                signatureImg = model.getSignature();
            }

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.InsInvoiceServiceJobPHP)
                    .setKeys(Constants.InsInvoiceServiceJobKeys)
                    .setValues(new String[]{
                            model.getCusId(),
                            Comment,
                            LoginSharedPref.getRouteId(),
                            LoginSharedPref.getUsrId(),
                            model.getCreatedDateTime(),
                            jsonArray,
                            model.getSaleNumber(),
                            model.getSubTotal().toString(),
                            model.getVat().toString(),
                            //model.getTotalSalesAmt().toString(),
                            platform,
                            cseID,
                            StartEndDayProcessSharedPref.getUdpId(),
                            "Offline",//model.getMode(),
                            geoCode,
                            geoName,
                            model.getTotalSalesAmt().toString(),
                            String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", model.getTotalInvoiceAmt()),
                            model.getTotalPaidAmt().toString(),
                            paytype,
                            signatureImg,
                            model.getTotalDiscountAmt().toString(),
                            model.getSubTotalWithoutDisc().toString(),
                            "",
                            model.getPayment_typeSub(),
                            receiptImg,model.getJobId(),jsonService,jsonApprovalId,
                            context.getString(R.string.datakey)})
                    .setTag(Constants.InsInvoiceServiceJobTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                  //  .setExcludePrinting("sal_Signature,Reciept")
                    .setSupplementary(model.getpKey())
                    .start();

        } else {
            imageUploadServiceJob();


        }


    }
    public void imageUploadServiceJob() {
        try {
            ArrayList<ImageDataModel> imageData = ServiceJobImageNewTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {
                // String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(asset_list.get(0).getTransaction_id());

                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + PostServiceJobImagePHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                        Alert(resultResponse);
                                    }
                                    else{
                                        if (resultResponse.contains("Success")) {
                                            // ImageTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                            ServiceJobImageNewTableAdapter.updateImageStatus(String.valueOf(imageData.get(0).getId()));
                                            imageUploadServiceJob();
                                        } else {
                                            if (progressBar.isShowing()) {
                                                progressBar.dismiss();
                                            }
                                           // Toast.makeText(context, "Upload Failed", Toast.LENGTH_SHORT).show();
                                        }
                                    }


                                } catch (Exception e) {
                                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("JobID", imageData.get(0).getJobId());
                        params.put("udpID", StartEndDayProcessSharedPref.getUdpId());
                        params.put("ImageType",  "ServiceJob");
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                        byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        //Log.d("bytearray1", String.valueOf(byteArray));
                        params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);

//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUserId(), StartEndProcessSharedPref.getDphId(),
//                            list.get(0).getCusId(), context.getString(R.string.datakey)})
//                    .setTag(uploadImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
//                    .start();

            } else {
                uploadInventoryData();
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
//    public void uploadPlanogramImageTag() {
//        ArrayList<PlanogramImageArrayList> list = PlanogramImageTableAdapter.getAllListByImageNotUploaded();
//        if (list.size() != 0) {
//
//            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
//            Calendar toCalendar = Calendar.getInstance();
//            String date = dateFormat.format(toCalendar.getTime());
//
//            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + Constants.PostPlanogramImagePHP,
//                    new Response.Listener<NetworkResponse>() {
//                        @Override
//                        public void onResponse(NetworkResponse response) {
//                            rQueue.getCache().clear();
//                            String resultResponse = new String(response.data);
//
//                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
//                                if (progressBar.isShowing()) {
//                                    progressBar.dismiss();
//                                }
//                                Alert(resultResponse);
//
//                            } else {
//                                PlanogramImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(list.get(0).getId()));
//                                uploadPlanogramImageTag();
//                            }
//
//                        }
//                    },
//                    new Response.ErrorListener() {
//                        @Override
//                        public void onErrorResponse(VolleyError error) {
//                            if (progressBar.isShowing()) {
//                                progressBar.dismiss();
//                            }
//                            Alert(error.getLocalizedMessage());
//                        }
//                    }) {
//
//                @Override
//                protected Map<String, String> getParams() throws AuthFailureError {
//                    Map<String, String> params = new HashMap<>();
//                    params.put("PlgCode", list.get(0).getPlgCode());
//                    params.put("UserID", LoginSharedPref.getUsrId());
//                    params.put("Remarks", list.get(0).getRemarks() );
//                    params.put("ResponseId",  list.get(0).getPlgId());
////                    params.put("datakey", context.getString(R.string.datakey));
//                    return params;
//                }
//
//                @Override
//                protected Map<String, DataPart> getByteData() {
//
//                    Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(list.get(0).getImage2(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);
//                    params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
//                    return params;
//                }
//            };
//
//            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
//                    0,
//                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
//                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
//            rQueue = Volley.newRequestQueue(context);
//            rQueue.add(volleyMultipartRequest);
//
//
//        } else {
//
//            uploadInventoryData();
//        }
//    }


    private String getServiceJobHeaderJson(int id) {
        ArrayList<ServiceRequestDetailDataModel> list = ServiceJobHeaderNewTableAdapter.getSurveyDetailValueNotUpload(String.valueOf(id));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("question", "Working Status");
                obj.put("answer",list.get(0).getWorkingStatus());
                obj.put("remarks","");
                obj.put("type","DD");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
}
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("question", "Service Type");
                obj.put("answer",list.get(0).getSelectedValue());
                obj.put("remarks",list.get(0).getRemark());
                obj.put("type","RB");


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);

            for (i = 0; i < list.size(); i++) {
                obj = new JSONObject();
                try {
                   obj.put("question", "Warranty");
                    obj.put("answer",list.get(0).getSelectedWarranty());
                    obj.put("remarks","");
                    obj.put("type","RB");


                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
           }
            for (i = 0; i < list.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("question", "Attach Images");
                    obj.put("answer","");
                    obj.put("remarks","");
                    obj.put("type","I");


                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
            for (i = 0; i < list.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("question", "Remarks");
                    obj.put("answer",list.get(0).getRemarkAt());
                    obj.put("remarks","");
                    obj.put("type","");


                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
}
        return String.valueOf(jsonArray);

    }
    private String getRequiredPartsJson(String jobId) {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

       ArrayList<SalesDetailDataModel> data = NewRequiredPartsTableAdapter.getRequiredPartsNotUpload(jobId);
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prdID", data.get(i).getItmId());
                obj.put("UOM", data.get(i).getH_uom_id());
                obj.put("Qty", data.get(i).getH_uom_qty());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    public void uploadInventoryData() {
        ArrayList<InventoryProductDataModel> list = InventoryProductsTableAdapter.getAllInventoryProductsNotUploaded();
        String platform = "Android" + versionLabeling;
        ArrayList<InventoryHeaderDataModel> inventoryHeaderDataModels = new ArrayList<>();
        inventoryHeaderDataModels.addAll(InventoryHeaderTableAdapter.getNotUploadData());
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_collection));

        if (inventoryHeaderDataModels.size() != 0) {

            InventoryHeaderDataModel model = inventoryHeaderDataModels.get(0);
            String ucpID = CustomerVisitStatusTableAdapter.getSingleUdpId(model.getTransactionID());
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            if (cseID.length() == 0){
                cseID = "0";
            }
            String[] inputValues = new String[]{model.getCusId(), LoginSharedPref.getRouteId(), ucpID,
                    cseID, model.getInventoryNumber(), "", LoginSharedPref.getUsrId(),
                    String.valueOf(createInventoryJson(String.valueOf(model.getpKey()))), String.valueOf(createInventoryProductHeaderJson(String.valueOf(model.getpKey()))),createdDate,context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()};
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.InsertInventoryPHP)
                    .setKeys(Constants.InsertInventoryRequestKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(Constants.InsertInventoryTag)
                    .setSupplementary(model.getpKey())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();

        } else {
            fetchPendingARCollectionHeaderData();
        }
    }
    private void fetchPendingARCollectionHeaderData() {

        ArrayList<ARCollectionHeaderDataModel> data = new ArrayList<>();
        data = ARCollectionHeaderTableAdapter.getArCollectionHeaderData(Variables.STATUS_DB_INSERTED);
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_AR_Collection));
        if (data.size() != 0) {
            uploadArCollectionData(data.get(0));
        } else {
            imageUploadOrderArInvoiceOtherAttachData();

        }
    }

    public void imageUploadOrderArInvoiceOtherAttachData() {

        try {
            ArrayList<CollectionHeaderDataModel> imageData = OrderARInvoiceImageAndPdfTableAdapter.getAllListByAttachImageNotUploaded();
            progressBar.setDescription(context.getResources().getString(R.string.Syncing_images));
            if (imageData.size() != 0) {

                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());


                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + CusTransAttachmentImagePHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                        if (progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        OrderARInvoiceImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                        imageUploadOrderArInvoiceOtherAttachData();
                                        //Alert(resultResponse);
                                    }
                                    else{

                                        if (resultResponse.contains("Success")) {

                                            OrderARInvoiceImageAndPdfTableAdapter.updateUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            String ordNumber = OrderARInvoiceImageAndPdfTableAdapter.getOrderNumber();
                                            String path1 = "/SFA/OrderArInvoice/";
                                            deleteFile(ordNumber,path1);
                                            imageUploadOrderArInvoiceOtherAttachData();
                                        } else {

                                            if (progressBar.isShowing()) {
                                                progressBar.dismiss();
                                            }
                                            OrderARInvoiceImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            imageUploadOrderArInvoiceOtherAttachData();
                                           // showAlertDialog("Alert", context.getResources().getString(R.string.image_upload_failed_please_try_again), "OK", "", "","");
                                        }
                                    }


                                } catch (Exception e) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    OrderARInvoiceImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                    imageUploadOrderArInvoiceOtherAttachData();
                                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                OrderARInvoiceImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                imageUploadOrderArInvoiceOtherAttachData();
                                //Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("TransNo", imageData.get(0).getClr_collection_number());
                        params.put("UserID",  LoginSharedPref.getUsrId());
                        params.put("CusOperation",  imageData.get(0).getAttachType());
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();

                        String fileName;
                        byte[] byteArray;

                        String collectionNumber = imageData.get(0).getClr_collection_number();
                        String pdfFilePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/OrderArInvoice/" + collectionNumber + ".pdf";
                        String path = "/SFA/OrderArInvoice/";
                        // Check if PDF file exists for the collection number
                        boolean pdfExists = checkPdfExists(pdfFilePath);

                        if (pdfExists) {
                            byteArray = convertPdfToByteArray(imageData.get(0).getClr_collection_number(),path); // Convert PDF file to byte array
                            fileName = "pdfCapture" + date + ".pdf";
                        }else {
                            fileName = "imgCapture" + date + ".jpg";
                            String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                            byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        }
                        params.put("file", new DataPart(fileName, byteArray)); // Add the data part
                        return params;

                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);


            } else {
                imageUploadDocumentlatest();
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    public void imageUploadDocumentlatest() {
        try {
            ArrayList<ImageDataModel> imageData = ImageSignCopyTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {
                progressBar.setCancelable(false);
                progressBar.setDescription(context.getResources().getString(R.string.Syncing_image_upload));
                progressBar.show();


                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + DocumentUploadPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    JSONObject jsonObject = new JSONObject(new String(response.data));
                                    jsonObject.toString().replace("\\\\", "");
                                    JSONArray dataArray = jsonObject.getJSONArray("result");
                                    JSONObject dataobj = dataArray.getJSONObject(0);
                                    if (resultResponse.contains(Constants.JSON_NO_DATA) || dataobj.optString("Mode").equals("0")) {
                                        ImageSignCopyTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                        imageUploadDocumentlatest();
//                            Alert(resultResponse);
                                    } else {
                                        ImageSignCopyTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(imageData.get(0).getId()));
                                        imageUploadDocumentlatest();
                                    }
                                } catch (Exception e) {
                                    ImageSignCopyTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadDocumentlatest();
                                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {

                                ImageSignCopyTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                imageUploadDocumentlatest();
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("Mode", "DL");
                        params.put("InvoiceID", imageData.get(0).getInv_Id());
                        params.put("UserID", LoginSharedPref.getUsrId());
                        params.put("AttachType", "Stamped");
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                        byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        //Log.d("bytearray1", String.valueOf(byteArray));
                        params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);

//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUserId(), StartEndProcessSharedPref.getDphId(),
//                            list.get(0).getCusId(), context.getString(R.string.datakey)})
//                    .setTag(uploadImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
//                    .start();

            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                uploadDocumentPdf();

            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
    public void uploadDocumentPdf(){
        try {
            ArrayList<ImageDataModel> imageData = ImagePdfTableAdapter.getAllNotUploadedPdf();
            if (imageData.size() != 0) {
                // progressBar.dismiss();
                progressBar.setCancelable(false);
                progressBar.setDescription(context.getResources().getString(R.string.Syncing_document_upload));
                progressBar.show();

                byte[] pdfByteArray = convertPdfToByteArrayPdf(imageData.get(0).getImagePdf());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsDocumentPdfPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {

                                    JSONObject jsonObject = new JSONObject(new String(response.data));
                                    jsonObject.toString().replace("\\\\", "");
                                    JSONArray dataArray = jsonObject.getJSONArray("result");
                                    JSONObject dataobj = dataArray.getJSONObject(0);
                                    if (resultResponse.contains(Constants.JSON_NO_DATA) || dataobj.optString("Res").equals("0")) {

                                        ImagePdfTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                        uploadDocumentPdf();
                                    } else {

                                        ImagePdfTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                        uploadDocumentPdf();
                                    }
                                } catch (Exception e) {

                                    ImagePdfTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    uploadDocumentPdf();
                                    Toast.makeText(context, "Error in uploading document pdf", Toast.LENGTH_SHORT).show();
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {

                                ImagePdfTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                uploadDocumentPdf();
                                Toast.makeText(context, "Error in uploading document pdf", Toast.LENGTH_SHORT).show();
//
                                //showAlertDialog(context.getResources().getString(R.string.Alert),"error in uploading document pdf", context.getResources().getString(R.string.Ok), "", "uploadPdf");
                            }
                        }) {


                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("INV_ID", imageData.get(0).getInv_Id());
                        return params;
                    }

                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        params.put("img", new DataPart(imageData.get(0).getInv_Id() + ".pdf", pdfByteArray));


                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(context);
                rQueue.add(volleyMultipartRequest);
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                uploadAdvancePaymentData();
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }




//    private void uploadAssetData() {
//        String id = null;
//        String img = null;
//        String cseID = null;
//        CaptureImageAssetTrackingArrayList customer_id;
//        customer_id =AssetTrackingDetailsTableAdapter.getSingleCustomerId();
//        ArrayList<CaptureImageAssetTrackingArrayList> itemList = new ArrayList<>();
//        for (CaptureImageAssetTrackingArrayList item : itemList) {
//             cseID = CustomerVisitStatusTableAdapter.getSingleCseId(item.getTransaction_id());
//        }
//        String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
//        for (int i = 0; i < itemList.size(); i++) {
//            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//            itemList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
//            byte[] byteArray = stream.toByteArray();
//            img = new String(byteArray, StandardCharsets.UTF_8);
//            id  = itemList.get(i).getID();
//
//
//        }
//        CheckNetworkStatus status = new CheckNetworkStatus(context);
//        if (status.isConnected() != null) {
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(MyApplication.URL +updateAssetTrackingPHP)
//                    .setTag(updateAssetTrackingTag)
//                    .setListener(this)
//                    .setKeys(updateAssetTrackingRequestKeys)
//                    .setValues(new String[]{String.valueOf(customer_id), LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), id, img,cseID,"", createdDate, context.getString(R.string.datakey) })
//                    .setSupplementary(null)
//                    .setLogfile(true)
//                    .start();
//
//        }
//
//
//
//
//    }

    private void uploadArCollectionData(ARCollectionHeaderDataModel model) {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
        if (cseID.length() == 0){
            cseID = "0";
        }
        String jsonVal = fetchArCollectionDetailWithHeaderID(String.valueOf(model.getpKey()));
        String jsonPrintArStatus = createPrintingArStatusJson(String.valueOf(model.getpKey()),cseID);
        String receiptImg = "";
        if(model.getCashReceiptImage() !=null){
            receiptImg = model.getCashReceiptImage();
        }
        String imgBase64 = "";
        if (model.getImage1() != null) {
            imgBase64 = model.getImage1();
        }
        String geoCode = "";
        String geoAddress = "";

        if (model.getGeoCodes() != null) {
            geoCode = model.getGeoCodes();
        }
        if (model.getGeoName() != null) {
            geoAddress = model.getGeoName();
        }
        String paymentMode = "";
        String receiptImg2 = "";
        if (model.getPaymentMode().equals("CASH") || model.getPaymentMode().equals("C")) {
            paymentMode = "C";
            if(model.getCashReceiptImage2() !=null){
                receiptImg2 = model.getCashReceiptImage2();
            }

        } else {
            paymentMode = "CH";
            if (model.getImage2() != null) {
                receiptImg2 = model.getImage2();
            }


        }
        String voidflag="N";
        if(model.getVoidFlag().equals("1"))
        {
            voidflag="Y";
        }
        else
        {
            voidflag="N";
        }
        String totalAmt = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getTotalBalanceAmount()));
        String totalCollectedAmt = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getTotalCollectedAmount()));
//        model.getArCollectionID(),
        new CustomVolleyRequest.Builder()
                .with(context)
                .setUrl(URL + Constants.insARCollectionPHP)
                .setKeys(Constants.insARCollectionRequestKeys)
                .setValues(new String[]{model.getCusID(), totalCollectedAmt,
                        totalAmt, LoginSharedPref.getUsrId(),
                        model.getCreatedDate(), geoCode, geoAddress
                        , cseID, jsonVal, paymentMode,
                        model.getBankID(), model.getChequeNo(),
                        model.getChequeDate(), imgBase64,
                        model.getCreationMode(), StartEndDayProcessSharedPref.getUdpId(), model.getComment(),
                        model.getSignature(),
                        model.getArCollectionID(),
                        model.getCashSubType(),
                        receiptImg,
                        model.getCreationMode(),
                        model.getVoidDate(),
                        voidflag,
                        model.getVoidkey(),model.getVoidpass(),LoginSharedPref.getUsrId(),"App",LoginSharedPref.getRouteId(),jsonPrintArStatus,receiptImg2,
                        context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode(),LoginSharedPref.getBaseCurrency(),
                         model.getSelectedCurrency(),model.getConversionFactor(),totalCollectedAmt})
                .setTag(Constants.insARCollectionTag)
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .setExcludePrinting("Image,arh_Signature,Reciept,Reciept2")
                .setSupplementary(model.getpKey())
                .start();
    }


    private void uploadAdvancePaymentData() {
        ArrayList<AdvPaymentHeaderDataModel> data = new ArrayList<>();
        data = AdvancePaymentHeaderTableAdapter.getAdvPaymentHeaderData(Variables.STATUS_DB_INSERTED);
        progressBar.setDescription(context.getResources().getString(R.string.Syncing_Advance_payment));
        if (data.size() != 0) {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(data.get(0).getTransactionID());
            if (cseID.length() == 0){
                cseID = "0";
            }
            String receiptImg = "";
            if(data.get(0).getCashReceiptImage() !=null){
                receiptImg = data.get(0).getCashReceiptImage();
            }
            String imgBase64 = "";
            if (data.get(0).getImage1() != null) {
                imgBase64 = data.get(0).getImage1();
            }
            String geoCode = "";
            String geoAddress = "";

            if (data.get(0).getGeoCodes() != null) {
                geoCode = data.get(0).getGeoCodes();
            }
            if (data.get(0).getGeoName() != null) {
                geoAddress = data.get(0).getGeoName();
            }
            String paymentMode = "";
            if (data.get(0).getPaymentMode().equals("CASH") || data.get(0).getPaymentMode().equals("C")) {
                paymentMode = "C";
            } else {
                paymentMode = "CH";
            }
            String voidflag="N";
            if(data.get(0).getVoidFlag().equals("1"))
            {
                voidflag="Y";
            }
            else
            {
                voidflag="N";
            }
            String totalCollectedAmt = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(data.get(0).getTotalCollectedAmount()));

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insAdvPaymentPHP)
                    .setKeys(Constants.insAdvPaymentKeys)
                    .setValues(new String[]{ data.get(0).getAdvPaymentID(),
                            StartEndDayProcessSharedPref.getUdpId(),cseID,
                            data.get(0).getCusID(), totalCollectedAmt,
                            paymentMode,  data.get(0).getBankID(),
                            data.get(0).getChequeNo(), data.get(0).getChequeDate(),imgBase64,
                            voidflag,
                            LoginSharedPref.getUsrId(),
                            data.get(0).getCreationMode(),"App",data.get(0).getCreatedDate(),
                            data.get(0).getCashSubType(),
                            receiptImg,
                            data.get(0).getVoidDate(),
                            data.get(0).getVoidkey(),data.get(0).getVoidpass(),
                            data.get(0).getSignature(),data.get(0).getComment(),LoginSharedPref.getRouteId(),
                            context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                    .setTag(insAdvPaymentTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("Signature,adp_ChequeImage,Reciept,adp_Signature")
                    .setSupplementary(data.get(0).getpKey())
                    .start();
        } else {
            imageUploadINF();
        }

    }

    //Merchandising

    public void imageUploadINF() {
        ArrayList<ImageDataModel> list = ImageTableAdapter.getAllListByImageNotUploaded();
        if (list.size() != 0) {

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.uploadImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                ImageTableAdapter.updateUploadStatus("Y",resultResponse, Integer.valueOf(list.get(0).getId()));
                                imageUploadINF();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("dphID",  StartEndDayProcessSharedPref.getUdpId());
                    params.put("custID",  list.get(0).getCusId());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("data", new DataPart("imgCapture", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);

            //    String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
//                            list.get(0).getCusId(), context.getString(R.string.datakey)})
//                    .setTag(uploadImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
            //            .setFullResponsePrint(true)
//                    .start();

        } else {
            uploadIntialNFinalcapture();
        }
    }

    public void uploadIntialNFinalcapture() {
        ArrayList<CaptureImageMerchandizingDataModel> list = CaptureImageMerchandisingTableAdapter.getListByNotUpoladed();
        if (list.size() != 0) {
            String url;
            if (list.get(0).getFlag().equals("after")) {
                url = URL + Constants.uploadAfterImageUrlPHP;
            } else {
                url = URL + Constants.uploadBeforeImageUrlPHP;
            }
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionId());
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(url)
                    .setKeys(Constants.uploadImageUrlRequestKeys)
                    .setValues(new String[]{list.get(0).getCustId(),ucpID,LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            createImageSequenceString(list.get(0).getFlag(),
                                    list.get(0).getTransactionId()),
                            list.get(0).getRemark(),createdDate,list.get(0).getCaptureType(),
                            context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                    .setTag(Constants.uploadImageUrlTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setSupplementary(list.get(0).getId())
                    .setExcludePrinting("Image")
                    .start();
        } else {
            uploadAvailability();
        }
    }

    public void uploadAvailability() {
        ArrayList<ItemAvailabilityDataModel> list = ItemAvilabiltyTableAdapter.getAllDataNotUploaded();
        if (list.size() != 0) {
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransaction_id());
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + insItemAvailPHP)
                    .setKeys(insItemAvailRequestKeys)
                    .setValues(new String[]{list.get(0).getCus_id(), StartEndDayProcessSharedPref.getUdpId(),
                            LoginSharedPref.getUsrId(), LoginSharedPref.getRouteId(), ucpID, String.valueOf(createItemAvailabilityJson(list.get(0).getTransaction_id())),createdDate,
                            context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                    .setTag(insItemAvailTag)
                    .setListener(this)
                    .setSupplementary(list.get(0).getTransaction_id())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();

        } else {
            uploadCompetitorImg();

        }
    }

//    public void uploadOutOfStockMsgDetails() {
//        ArrayList<MessagesBroadcastingDBModel> list = MessageBroadcastingTableAdapter.getAllNotUploaded("O");
//        if (list.size() != 0) {
//            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransaction_ID());
//            String[] inputValues = new String[]{list.get(0).getCus_ID(), ucpID, list.get(0).getUsr_ID(),
//                    list.get(0).getDph_ID(), list.get(0).getMessage(),
//                    String.valueOf(createOutOfStockJson(String.valueOf(list.get(0).getID()))),
//                    context.getString(R.string.datakey)};
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + Constants.insOutOfStockDetailPHP)
//                    .setKeys(Constants.insStockDetailKeys)
//                    .setValues(inputValues)
//                    .setListener(this)
//                    .setTag(Constants.insStockDetailTag)
//                    .setSupplementary(String.valueOf(list.get(0).getID()))
//                    .start();
//            if (logFile != null) {
//                logFile.generateHeadLineLog(Constants.insStockDetailTag);
//                logFile.generateKeyValueLog("PHP", Constants.insOutOfStockDetailPHP);
//                logFile.generateKeyValueLog("headId", String.valueOf(list.get(0).getID()));
//                logFile.generateKeyValueLog("TransactionID", String.valueOf(list.get(0).getTransaction_ID()));
//                logFile.generateKeyValueLog("cusId", list.get(0).getCus_ID());
//                logFile.generateKeyValueLog("ucpID", ucpID);
//                logFile.generateKeyValueLog("userID", list.get(0).getUsr_ID());
//                logFile.generateKeyValueLog("DphId", list.get(0).getDph_ID());
//                logFile.generateKeyValueLog("msg", list.get(0).getMessage());
//                logFile.generateKeyValueLog("json", String.valueOf(createOutOfStockJson(String.valueOf(list.get(0).getID()))));
//                logFile.generateKeyValueLog("Status", "called");
//            }
//        } else {
//
//            uploadCompetitorImg();
//
//        }
//    }

    public void uploadCompetitorImg() {
        ArrayList<CaptureImageCompetitorDataModel> list = CaptureImageCompetitorTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.uploadImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                CaptureImageCompetitorTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(list.get(0).getId()));
                                uploadCompetitorImg();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("dphID",  StartEndDayProcessSharedPref.getUdpId());
                    params.put("custID",  list.get(0).getCustId());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("data", new DataPart("img", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);





//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
//                            list.get(0).getCustId(), context.getString(R.string.datakey)})
//                    .setTag(uploadCompetitorImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
            // .setFullResponsePrint(true)
//                    .start();

        } else {

            uploadSurveyImg();

        }
    }
    public void uploadSurveyImg() {
        ArrayList<CaptureImageSurveyDataModel> list = CaptureImageSurveyTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.uploadImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                CaptureImageSurveyTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(list.get(0).getId()));
                                uploadSurveyImg();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("dphID",  StartEndDayProcessSharedPref.getUdpId());
                    params.put("custID",  list.get(0).getCustId());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("data", new DataPart("img", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);



//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
//                            list.get(0).getCustId(), context.getString(R.string.datakey)})
//                    .setTag(uploadSurveyImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
            // .setFullResponsePrint(true)
//                    .start();

        } else {

            uploadSurvey();

        }
    }

    public void uploadSurvey() {
        Log.d("Survey","surveycalled");
        ArrayList<CustomerSurveyHeaderDataModel> list = CustomerSurveyHeaderTableAdapter.getSurveyHeaderNotUpload();
        if (list.size() != 0) {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionId());
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String[] inputValues = new String[]{list.get(0).getDphId(), list.get(0).getCusId(),
                    cseID, list.get(0).getUserID(), createDynamicSurveyJson(list.get(0).getId()),createdDate,
                    context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode(),list.get(0).getSurveyNumber()};
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insSurveyPHP)
                    .setKeys(Constants.insSurveyKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(insSurveyTag)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setSupplementary(list.get(0).getId())
                    .start();


        } else {
            uploadCompetitorActivity();
        }
    }

    public void uploadCompetitorActivity() {
        ArrayList<CompetitorActivitiesDataModel> list = CompetitorActivitiesTableAdapter.getAllNotUploadData();
        if (list.size() != 0) {
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionID());
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String[] inputValues = new String[]{list.get(0).getCusID(), list.get(0).getUsrID(), list.get(0).getDph_ID(),
                    list.get(0).getCom_ID(), list.get(0).getAct_ID(),
                    list.get(0).getStartDay(), list.get(0).getEndDay(), list.get(0).getDesc(),
                    list.get(0).getSpace(), list.get(0).getRemarks(), ucpID,
                    String.valueOf(createCompetitorJson(String.valueOf(list.get(0).getId()))),createdDate,
                    context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()};

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insCompActPHP)
                    .setKeys(Constants.insCompActKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(insCompActTag)
                    .setSupplementary(list.get(0).getId())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();

        } else {

            uploadAssetSurveyImageTag();
        }
    }

    public void uploadAssetSurveyImageTag() {
        ArrayList<CaptureImageCoolerSurveyDataModel> list = CaptureImageCoolerSurveyTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.uploadImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                CaptureImageCoolerSurveyTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(list.get(0).getId()));
                                uploadAssetSurveyImageTag();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("dphID",  StartEndDayProcessSharedPref.getUdpId());
                    params.put("custID",  list.get(0).getCustId());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("data", new DataPart("img", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);




//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
//                            list.get(0).getCustId(), context.getString(R.string.datakey)})
//                    .setTag(uploadAssetSurveyImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
            // .setFullResponsePrint(true)
//                    .start();

        } else {

            uploadAssetTracking();
        }
    }




    public void uploadAssetTracking() {
        ArrayList<CustomCoolerUpdateDataModel> list = CustomerCoolerUpdateTableAdapter.getNotUploadList();

        if (list.size() != 0) {
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransId());
            String masterId = CustomerCoolersTableAdapter.getAssetmasteridForAsset(list.get(0).getCustId(),list.get(0).getClmID());
          //  String masterId = CustomerCoolersTableAdapter.getAssetmasterid(list.get(0).getCustId());
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String imgBase64 = " ";
            if (list.get(0).getImage() != null) {
                imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
            }

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.updateAssetTrackingPHP)
                    .setKeys(Constants.updateAssetTrackingRequestKeys)
                    .setValues(new String[]{list.get(0).getCustId(), list.get(0).getUserId(),
                            list.get(0).getDphId(), list.get(0).getClmID(), imgBase64, ucpID, createCoolerSurveyJson(list.get(0).getTransId()),createdDate,"",masterId, context.getString(R.string.datakey)})
                    .setTag(Constants.updateAssetTrackingTag)
                    .setListener(this)
                    .setSupplementary(list.get(0).getId())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("image")
                    .start();

        } else {
            uploadCustomerTask();
        }
    }

    public void uploadCustomerTask() {

        ArrayList<CompleteTasksDataModel> list = CompletedTaskTableAdapter.getAllNotUploadTask();
        if (list.size() != 0) {
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransaction_id());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.insTaskPHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            try {
                                JSONObject jsonObject = new JSONObject(new String(response.data));
                                jsonObject.toString().replace("\\\\", "");
                                JSONArray dataArray = jsonObject.getJSONArray("result");
                                JSONObject dataobj = dataArray.getJSONObject(0);
                                if (Integer.valueOf(dataobj.optString("Res")) > 0) {

                                    CompletedTaskTableAdapter.updateTaskUploadStatus(list.get(0).getId());
                                    uploadCustomerTask();
                                } else {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    Alert(dataobj.optString("Descr"));
                                }
                            } catch (JSONException e) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(e.getLocalizedMessage());
                                e.printStackTrace();
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("cst_dph_ID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("cst_ucp_ID", ucpID);
                    params.put("cst_UserRemarks", list.get(0).getRemark());
                    params.put("cst_CapturedTime", list.get(0).getCaptureTime());
                    params.put("cst_ID", list.get(0).getCst_ID());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("img", new DataPart("Task", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);

        } else {
            uploadOutOfStock();
        }

    }

    public void uploadOutOfStock() {
        ArrayList<OutOfStockPricingHeaderDataModel> list = OutOfStockHeaderTableAdapter.getAllBrandNotUploaded();
        if (list.size() != 0) {
            OutOfStockPricingHeaderDataModel model = list.get(0);
            String jsonArrayBrand = "";
            jsonArrayBrand =    createOutStockBrandJson(model.getId());
            String jsonArrayImage = "";
                    jsonArrayImage = createOutStockImageJson(model.getBrandId(),model.getTransactionID());
            String jsonArrayItems = "";
            jsonArrayItems = createOutStockItems(model.getBrandId(),model.getTransactionID());

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.OutOfStockInsertPHP)
                    .setKeys(Constants.OutOfStockInsertRequestKeys)
                    .setValues(new String[]{jsonArrayBrand, jsonArrayImage, jsonArrayItems, context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                    .setTag(OutOfStockInsertTag)
                    .setListener(this)
                    .setSupplementary(model.getpKey())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();

        } else {
            uploadGenComplaint();

        }
    }

    public void uploadGenComplaint() {
        ArrayList<CustomerGeneralComplaintDBModel> list = CustomerGenComplaintsTableAdapter.getAllGenComplaintNotUploaded();
        if (list.size() != 0) {
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionID());
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String[] inputValues = new String[]{list.get(0).getGenComp_Cus_ID(), LoginSharedPref.getUsrId() ,
                    StartEndDayProcessSharedPref.getUdpId(), list.get(0).getGenComp_Cus_Name(), list.get(0).getGenComp_Cus_Mob(),
                    list.get(0).getGetComp_Comp_ID(), list.get(0).getGenComp_Desc(), ucpID ,createdDate,context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()};

            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insGeneralComplaintPHP)
                    .setKeys(Constants.insGenCompKeys)
                    .setValues(inputValues)
                    .setTag(Constants.insGenCompTag)
                    .setListener(this)
                    .setSupplementary(list.get(0).getID())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();


        } else {

            uploadProductComplaintImg();
        }
    }

    public void uploadProductComplaintImg() {
        ArrayList<ImageDataModel> list = ImageCaptureProductSpecComplaintTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {
            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.uploadImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                ImageCaptureProductSpecComplaintTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(list.get(0).getId()));
                                uploadProductComplaintImg();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("dphID",  StartEndDayProcessSharedPref.getUdpId());
                    params.put("custID",  list.get(0).getCusId());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("data", new DataPart("img", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);



//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
//                            list.get(0).getCusId(), context.getString(R.string.datakey)})
//                    .setTag(uploadProductComplaintImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
//                    .start();

        } else {


            uploadProdComplaint();

        }
    }


    public void uploadProdComplaint() {
        ArrayList<CustomerProdComplaintsDBModel> list = CustomerProdComplaintsTableAdapter.getAllProductComplaintNotUploaded();
        if (list.size() != 0) {
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionID());
            DateTimeModel model = new DateTimeModel();
            model.setValue(list.get(0).getpComp_PrdDate());
            model.setFromFormat(DateTimeModel.DD_MMM_YYYY_2);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
            String urlString = getStringProductComplaintImgUrl(String.valueOf(list.get(0).getGenCompID()), String.valueOf(list.get(0).getID()));
            String[] inputValues = new String[]{list.get(0).getpComp_Cus_ID(), list.get(0).getpComp_Usr_ID(),
                    StartEndDayProcessSharedPref.getUdpId(), list.get(0).getpComp_PrdID(), list.get(0).getpComp_Batch_Code(),
                    list.get(0).getpComp_Comp_ID(), list.get(0).getpComp_Cus_Name(), list.get(0).getpComp_Desc(), parsedDate, ucpID,
                    list.get(0).getpComp_Cus_Mob(), urlString, context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()};
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insProductComplaintPHP)
                    .setKeys(Constants.insProdCompKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(Constants.insProdCompTag)
                    .setSupplementary(list.get(0).getID())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("psc_Image")
                    .start();

        } else {
            uploadCustomerActivityImg();
        }
    }

    public void uploadCustomerActivityImg() {
        ArrayList<ImageDataModel> list = CustomerActivityImageTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.uploadImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                CustomerActivityImageTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(list.get(0).getId()));
                                uploadCustomerActivityImg();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("dphID",  StartEndDayProcessSharedPref.getUdpId());
                    params.put("custID",  list.get(0).getCusId());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("data", new DataPart("img", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);

        } else {

            uploadCustomerActivity();


        }
    }

    public void uploadCustomerRequestImg() {
        ArrayList<ImageDataModel> list = ImageNewRequestTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.uploadImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                ImageNewRequestTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(list.get(0).getId()));
                                uploadCustomerRequestImg();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("userID", LoginSharedPref.getUsrId());
                    params.put("dphID",  StartEndDayProcessSharedPref.getUdpId());
                    params.put("custID",  list.get(0).getCusId());
                    params.put("datakey", context.getString(R.string.datakey));
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("data", new DataPart("img", list.get(0).getImage()));
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(context);
            rQueue.add(volleyMultipartRequest);

        } else {

            uploadCustomerRequest();


        }
    }

    public void uploadCustomerActivity() {
        ArrayList<CustomerTaskDataModel> list = CusActivityDetailTableAdapter.getCusActivityDataNotUpload();
        if (list.size() != 0) {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionId());
            String urlString = GetCusActivityUrlValue(String.valueOf(list.get(0).getTaskDetailId()), String.valueOf(list.get(0).getCusId()));
            String[] inputValues = new String[]{list.get(0).getTaskDetailId(),list.get(0).getRemark(),urlString,
                    LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),cseID,list.get(0).getTransactionId(),context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()};
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insCusActivityDetailPHP)
                    .setKeys(Constants.CusActivityDetailKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(CusActivityDetailTag)
                    .setSupplementary(list.get(0).getPkey())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("cai_CaptureImage")
                    .start();

        } else {
            uploadCustomerRequestImg();

        }
    }
    public void uploadClosedCustomerRequest() {
        ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getClosedCusRequestDataNotUpload();
        if (list.size() != 0) {
//            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionId());
//             String urlString = GetCusRequestUrlValue(String.valueOf(list.get(0).getReq_ID()), String.valueOf(list.get(0).getCustId()));
//            String urlString = GetCusRequestUrlValue(String.valueOf(list.get(0).getReq_code()), String.valueOf(list.get(0).getCustId()));
            String[] inputValues = new String[]{list.get(0).getReq_code(),context.getString(R.string.datakey)};
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.GetClosedRequestResponsePHP)
                    .setKeys(Constants.GetClosedRequestResponseRequestsKeys)
//                    .setValues(new String[]{String.valueOf(list.get(0).getReq_ID()),context.getString(R.string.datakey)})
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(GetClosedRequestResponseTag)
                    .setSupplementary(list.get(0).getPkey())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();

        } else {

            uploadItemRetailPrice();
        }
    }




    public void uploadCustomerRequest() {
        ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getCusRequestDataNotUpload();
        if (list.size() != 0) {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(list.get(0).getTransactionId());
            // String urlString = GetCusRequestUrlValue(String.valueOf(list.get(0).getReq_ID()), String.valueOf(list.get(0).getCustId()));
            String urlString = GetCusRequestUrlValue(String.valueOf(list.get(0).getReq_code()), String.valueOf(list.get(0).getCustId()));
            String[] inputValues = new String[]{list.get(0).getReq_code(),list.get(0).getRemark(),list.get(0).getReq_ID(),
                    LoginSharedPref.getUsrId(),list.get(0).getStaus(), urlString,list.get(0).getCustId(),StartEndDayProcessSharedPref.getUdpId(),cseID,list.get(0).getReqTransID(),context.getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()};
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insCusRequestDetailPHP)
                    .setKeys(Constants.CusRequestDetailKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(CusRequestDetailTag)
                    .setSupplementary(list.get(0).getPkey())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("rei_Image")
                    .start();

        } else {

//            uploadItemRetailPrice();
            uploadClosedCustomerRequest();
        }
    }

    public void uploadItemRetailPrice() {
        ArrayList<ItemPricingModel> data = ItemPricingTableAdapter.getAllCustomerProductsNotSyncedData("N");
        if (data.size() > 0) {
            String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(data.get(0).getTransaction_ID());
            String dphID = StartEndDayProcessSharedPref.getUdpId();
            String userID = LoginSharedPref.getUsrId();
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String[] inputValues = new String[]{context.getString(R.string.datakey),
                    data.get(0).getCusID(), dphID, ucpID, userID,
                    String.valueOf(createItemRetailPriceJson()),createdDate,LoginSharedPref.getRotCompanyCode()};
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.insCusRetailPricePHP)
                    .setKeys(Constants.insCusRetailPriceRequestKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(insCusRetailPriceTag)
                    .setSupplementary(data.get(0).getId())
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();


        } else {
          //  ();
            afterFinishUpload();

        }

    }
    public void uploadSurveyVideo() {
        ArrayList<CaptureVideoSurveyDataModel> list = CaptureVideoSurveyTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {
            int i=0;
            for(i=0;i<list.size();i++){

                VideoUploader videoUploader = new VideoUploader();  // Create an instance of VideoUploader
             //   videoUploader.uploadAudioFile(list.get(i).getAudioPath(),list.get(i).getCustId(),"",list.get(i).getId(),context);

                    videoUploader.uploadVideoInChunks(new File(list.get(i).getVideoPath()),String.valueOf(i),list.get(i).getCustId(),list.get(i).getSrmId(),list.get(i).getQid(),list.get(i).getId(),list.get(i).getSurveyNumber(),context);
            }
            if (i==list.size()){
                uploadSurveyAudio();
            }


        } else {
            uploadSurveyAudio();
        }
    }
    public void uploadSurveyAudio() {
        ArrayList<CaptureAudioSurveyDataModel> list = CaptureAudioSurveyTableAdapter.getAllImgDataNotUploaded();
        if (list.size() != 0) {
            int i=0;
            for(i=0;i<list.size();i++){

                VideoUploader videoUploader = new VideoUploader();  // Create an instance of VideoUploader
                videoUploader.uploadAudioFile(list.get(i).getAudioPath(),list.get(i).getCustId(),"",list.get(i).getId(),list.get(i).getSrmId(),list.get(i).getQid(),list.get(i).getSurveyNumber(),context);
                //    videoUploader.uploadVideoInChunks(new File(list.get(i).getVideoPath()),String.valueOf(i),list.get(i).getCustId(),list.get(i).getId(),context);
            }
            if (i==list.size()){
                afterFinishUpload();
            }


        } else {
            afterFinishUpload
                    ();
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.customerStartExitTag: {
                String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        String msg;
                        if (sup[0].equals("start")) {
                            msg = context.getResources().getString(R.string.Upload_failed_please_try_again);
                        } else {
                            msg = context.getResources().getString(R.string.Upload_failed_please_try_again);
                        }
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(msg);
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.ok), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }

                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.customerStartExitJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (!res[0][0].equals("0")) {

                            if (sup[0].equals("start")) {
                                CustomerVisitStatusTableAdapter.updateStartEndUploadStatus(sup[1], "start", res[0][0]);
                                uploadStartVisit();
                            } else {
                                CustomerVisitStatusTableAdapter.updateStartEndUploadStatus(sup[1], "exit", res[0][0]);
                                uploadSurveyVideo();
                                uploadEndVisit();
                            }
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                String msg;
                                if (sup[0].equals("start")) {
                                    msg = context.getResources().getString(R.string.Upload_failed_please_try_again);
                                } else {
                                    msg = context.getResources().getString(R.string.Upload_failed_please_try_again);
                                }
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(msg);
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog("customer start exit php called : " + Constants.customerStartExitPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case InsertUserTrackingTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.live_location_upload));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsertUserTrackingJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.live_location_upload));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {
//                        int updatedRowCount = NewCollectionHeaderTableAdapter.updateUploadStatus((int) supplementary);
                            // if(updatedRowCount > 0){
                            LiveLocationTrackingAdapter.deleteLocationData();
                            uploadLiveLocationData();
                            // }


                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("user tracking php called : " + InsertUserTrackingPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.collectionInsertTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Collection_details_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.collectionInsertJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Order_request_details_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {
                            int updatedRowCount = NewCollectionHeaderTableAdapter.updateUploadStatus((int) supplementary);
                            // if(updatedRowCount > 0){
                            uploadCollectionData();
                            // }


                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("order request insertion php called : " + Constants.collectionInsertPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.collectionUpdateInsertTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Collection_details_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.collectionUpdateInsertJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Order_request_details_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {
                            int updatedRowCount = NewCollectionHeaderTableAdapter.updateUploadStatus((int) supplementary);
                            // if(updatedRowCount > 0){
                            uploadCollectionUpdateData();
                            ;
                            // }


                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("order quotation confirmation : " + Constants.collectionUpdateInsertPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.salesInsertTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Sales_details_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.salesInsertJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Sales_details_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {


                            //add return tempory data here 01/09/2021
//                      InsertDataToReturnItemsFromDeliveryData((int) supplementary);
                            InvoiceHeaderTableAdapter.updateUploadStatus((int) supplementary);
                            ReturnBatchDataTableAdapter.updateUploadStatus((int) supplementary);
                            uploadSalesData();

                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("sales insertion php called : " + Constants.salesInsertPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case ConstantsNew.InsOfftakeInvoiceDataTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.off_take_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.InsOfftakeInvoiceDataJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.off_take_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {


                            //add return tempory data here 01/09/2021
//                      InsertDataToReturnItemsFromDeliveryData((int) supplementary);
                            //TempOffTakeSalesDetailTableAdapter.updateUploadStatus((String)supplementary);
                            TempOffTakeSalesDetailTableAdapter.updateUploadStatus();
                            uploadOffTakeData();

                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("off take insertion php called : " + ConstantsNew.InsOfftakeInvoiceDataPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants. InsInvoiceServiceJobTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Sales_details_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsInvoiceServiceJobJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Service_job_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {


                            //add return tempory data here 01/09/2021
//                      InsertDataToReturnItemsFromDeliveryData((int) supplementary);
                            InvoiceHeaderServiceJobTableAdapter.updateUploadStatus((int) supplementary);
                            InvoiceServiceChargeTableAdapter.updateUploadStatus((int) supplementary);
                            uploadSalesData();

                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("service job invoice insertion php called : " + Constants.InsInvoiceServiceJobPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.insARCollectionTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.AR_Collection_details_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.insARCollectionJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.AR_Collection_details_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {

                            ARCollectionHeaderTableAdapter.arCollectionUpdateStatus(Long.parseLong(String.valueOf(supplementary)), Variables.STATUS_PHP_INSERTED);
                            ARCollectionDetailTableAdapter.updateArCollectionDetailStatus(String.valueOf(supplementary), Variables.STATUS_PHP_INSERTED);
                            fetchPendingARCollectionHeaderData();
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("AR collection insertion php called : " + Constants.insARCollectionPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;
            case insAdvPaymentTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Advance_payment_details_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.insAdvPaymentJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Advance_payment_details_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {

                            AdvancePaymentHeaderTableAdapter.advPayementUpdateStatus(Long.parseLong(String.valueOf(supplementary)), Variables.STATUS_PHP_INSERTED);
                            uploadAdvancePaymentData();
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Advance payment insertion" + Constants.insAdvPaymentPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;
            case Constants.InsertInventoryTag: {
                String sup = String.valueOf(supplementary);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Inventory_details_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsertInventoryJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Inventory_details_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {
                            Log.d("pkey", String.valueOf(supplementary));
                            InventoryHeaderTableAdapter.updateUploadStatus((int) supplementary);
//                        InventoryHeaderTableAdapter.updateUploadStatus((String) supplementary);
                            // if(updatedRowCount > 0){
                            uploadInventoryData();
                            // }


                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("inventory insertion php called : " + Constants.InsertInventoryPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            //Merchandising
            case uploadImageTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.image_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        ImageTableAdapter.updateUploadStatus("Y", response, Integer.valueOf(sup));
                        imageUploadINF();
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("image uploading php called : " + Constants.uploadImagePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.uploadImageUrlTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.image_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.uploadImageUrlJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][1].contains("Images Uploaded Successfully")) {
                            CaptureImageMerchandisingTableAdapter.updateUploadStatus("Y", sup);
                            uploadIntialNFinalcapture();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("image upload url : " + Constants.uploadImageUrlTag);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.updateAssetTrackingTag: {
                String sup = String.valueOf((int) supplementary);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.assettracking_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.updateAssetTrackingJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][1].contains("Success")) {
                            CustomerCoolerUpdateTableAdapter.updateStatus(sup);
                            uploadAssetTracking();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Asset tracking insertion php called : " + updateAssetTrackingPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.InsServiceRequestTag: {
                String sup = String.valueOf(supplementary);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Service_request_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsServiceRequestJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][1].contains("Success")) {
                            ServiceRequestHeaderTableAdapter.updateStatus(sup);
                            uploadServiceReqData();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Service request insertion php called : " + InsServiceRequestPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case Constants.InsServiceJobTag: {
                String sup = String.valueOf((int) supplementary);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Service_job_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsServiceJobJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][1].contains("success")) {
                            ServiceJobHeaderNewTableAdapter.updateStatus(sup);
                            NewRequiredPartsTableAdapter.updateStatus(sup);
                            uploadServiceJobData();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("service job php called : " + InsServiceJobPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case Constants.insItemAvailTag: {
                String sup = String.valueOf(supplementary);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Itemavailability_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                else {
                    try {
                        if (response.contains("Success")) {
                            ItemAvilabiltyTableAdapter.updateStatus(sup);
                            ItemAvilabiltyTableAdapterTemp.updateStatus(sup);
//                            ItemAvilabiltyTableAdapter.deleteRecord(sup);
                            ItemAvilabiltyTableAdapterTemp.deleteRecord(sup);
//                            uploadAvailability();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Item availability insertion php called : " + Constants.insItemAvailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;

            case Constants.insStockHeaderTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Alert(response);
                }
                else {
                    try {
                        String[][] res1 = CustomVolleyRequest.returnResponse(response, Constants.insStockHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res1[0][0].equals("Success")) {
                            MessageBroadcastingTableAdapter.updateGeneralMsgStatus(sup);
                            //  uploadOutOfStockMsg();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("out of stock header php called : " + Constants.insOutOfStockHeaderPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
//            case Constants.insStockDetailTag: {
//                String sup = String.valueOf(supplementary);
//                if (logFile != null) {
//                    logFile.generateHeadLineLog((String) tag);
//                    logFile.generateKeyValueLog("pkey", sup);
//                    logFile.generateKeyValueLog("Response", response);
//                }
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                    Alert(response);
//                } else {
//                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.insStockDetailJson,
//                            Constants.JSON_ARRAY_RESULT);
//                    if (res[0][0].contains("Success")) {
//                        MessageBroadcastingTableAdapter.updateGeneralMsgStatus(sup);
//                        uploadOutOfStockMsgDetails();
//                    } else {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
//                        Alert(response);
//                    }
//                }
//            }
//            break;
            case uploadCompetitorImageTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Alert(response);
                } else {
                    try {
                        CaptureImageCompetitorTableAdapter.updateUploadStatus("Y", response, Integer.valueOf(sup));
                        uploadCompetitorImg();
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("uploading competitor image" + Constants.uploadImagePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case uploadSurveyImageTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Alert(response);
                } else {
                    try {
                        CaptureImageSurveyTableAdapter.updateUploadStatus("Y", response, Integer.valueOf(sup));
                        uploadSurveyImg();
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("survey image uploading php called : " + Constants.uploadImagePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case uploadAssetSurveyImageTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Alert(response);
                } else {
                    try {
                        CaptureImageCoolerSurveyTableAdapter.updateUploadStatus("Y", response, Integer.valueOf(sup));
                        uploadAssetSurveyImageTag();
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("image uploading php called : " + Constants.uploadImagePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case insCompActTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Competitor_Activities_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        if (response.contains("Success")) {
                            CompetitorActivitiesTableAdapter.updateActivityUploadStatus(sup);
                            uploadCompetitorActivity();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Competitor activity insertion php called : " + Constants.insCompActPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case insSurveyTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Survey_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.insSurveyJson, Constants.JSON_ARRAY_RESULT);
                        if (Integer.valueOf(res[0][1]) > 0) {
                            CustomerSurveyHeaderTableAdapter.updateSurveyDetailUploadStatus(sup);
                            uploadSurvey();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(res[0][2]);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Survey insertion php called" + Constants.insSurveyPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.OutOfStockInsertTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Out_Of_Stock_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OutOfStockInsertJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][1].contains("Success")) {
                            OutOfStockHeaderTableAdapter.updateOutOfStockUploadStatus(sup);
                            uploadOutOfStock();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Out of stock insertion php called : " + Constants.OutOfStockInsertPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case Constants.insGenCompTag: {
                String sup = String.valueOf(supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    Alert(response);
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Customer_Complaints_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        if (response.contains("Success")) {
                            CustomerGenComplaintsTableAdapter.updateGeneralComplaintsStatus("Y", sup);
                            uploadGenComplaint();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("General complaint insertion php called : " + Constants.insGeneralComplaintPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case Constants.insProdCompTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Product_Complaints_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                else {
                    try {
                        if (response.contains("Success")) {
                            CustomerProdComplaintsTableAdapter.updateProductComplaintsStatus(sup);
                            uploadProdComplaint();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("product complaint insertion php call : " + Constants.insProductComplaintPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;

            case uploadCustomerActivityTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Alert(response);
                } else {
                    try {
                        CustomerActivityImageTableAdapter.updateUploadStatus("Y", response, Integer.valueOf(sup));
                        uploadCustomerActivityImg();
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("customer activity image upload php call :" + Constants.uploadImagePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case CusActivityDetailTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Customer_activity_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.CusActivityDetailJson, Constants.JSON_ARRAY_RESULT);
                        if (Integer.valueOf(res[0][1]) > 0) {
                            CusActivityDetailTableAdapter.updateCusActivityDetailUploadStatus(sup);
                            uploadCustomerActivity();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(res[0][2]);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("customer activity detail insertion php call : " + Constants.insCusActivityDetailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case CusRequestDetailTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Customer_request_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.CusRequestDetailJson, Constants.JSON_ARRAY_RESULT);
                        if (Integer.valueOf(res[0][1]) > 0) {
                            NewRequestTableAdapter.updateCusRequestDetailUploadStatus(sup);
                            uploadCustomerRequest();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(res[0][2]);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("customer request insertion php:  " + Constants.insCusRequestDetailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case GetClosedRequestResponseTag: {
                String sup = String.valueOf((int) supplementary);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Closed_request_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetClosedRequestResponseJson, Constants.JSON_ARRAY_RESULT);
                        if (Integer.valueOf(res[0][1]) > 0) {
                            NewRequestTableAdapter.updateCusRequestDetailUploadStatus(sup);
                            uploadClosedCustomerRequest();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(res[0][2]);
                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetClosedRequestResponsePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case uploadProductComplaintImageTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Alert(response);
                } else {
                    try {
                        ImageCaptureProductSpecComplaintTableAdapter.updateUploadStatus("Y", response, Integer.valueOf(sup));
                        uploadProductComplaintImg();
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("product complaint image upload php called" + Constants.uploadImagePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case insCusRetailPriceTag: {
                String sup = String.valueOf((int) supplementary);

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Itemricing_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                else {
                    try {
                        if (response.contains("Success")) {
                            ItemPricingTableAdapter.updateItemPricingEntryStatus(sup, "Y");
                            uploadItemRetailPrice();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(response);
                        }
                    }
                    catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Item retail price insertion php : " + Constants.insCusRetailPricePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case InsUpdateDeliveryStatusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Delivery_status_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.Cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsUpdateDeliveryStatusJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (Integer.parseInt(res[0][0]) <= 0) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Delivery_status_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.Cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {
                            DeliveryHeaderTableAdapter.updateIsLoadOutStatusUploaded((int) supplementary);
                            uploadDeliveryStatus();
                        }
                    }
                    catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Item retail price insertion php : " + Constants.insCusRetailPricePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;
            case UpdateDeliveryStatusForPreDelTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Delivery_status_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.Cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateDeliveryStatusForPreDelJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (Integer.parseInt(res[0][0]) <= 0) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.Delivery_status_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.Cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {
                            NewDeliveryHeaderTableAdapter.updateDelStatus((int) supplementary);
                            uploadStatusForPreDeliveryInvoice();
                        }
                    }
                    catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Item retail price insertion php : " + Constants.insCusRetailPricePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;
            case Constants.InsSalesInvoicePostDelInvoiceTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.return_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsSalesInvoicePostDelInvoiceJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.return_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {


                            //add return tempory data here 01/09/2021
//                      InsertDataToReturnItemsFromDeliveryData((int) supplementary);
                            String dspId="0";
                            InvoiceHeaderLMDDeliveryTableAdapter.updateUploadStatus((int) supplementary);
                            dspId = InvoiceHeaderLMDDeliveryTableAdapter.getSingleDspId((String.valueOf((int) supplementary)));
                            if(dspId != null && !dspId.equals("0")) {
                                NewDeliveryHeaderTableAdapter.updateUploadStatusNew(dspId);
                            }
                            uploadDeliveryData();

                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("return insertion php called : " + Constants.InsSalesInvoicePostDelInvoicePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.InsReturnInvoicePostDelInvoiceTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.return_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsReturnInvoicePostDelInvoiceJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res[0][0].equals("0")) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            if (alertFlag) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage(context.getResources().getString(R.string.return_upload_failed_please_try_again));
                                builder.setCancelable(true);
                                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });
                                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        callAllOfflineData();
                                    }
                                });
                                AlertDialog alert = builder.create();
                                alert.show();
                            }
                        } else {
                            InvoiceHeaderLMDTableAdapter.updateUploadStatus((int) supplementary);
                            uploadReturnData();

                        }
                    }catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("return insertion php called : " + Constants.InsSalesInvoicePostDelInvoicePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case Constants.customerStartExitTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.customerStartExitPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                String[] sup = (String[]) supplementary;

                if (alertFlag) {
                    String msg;
                    if (sup[0].equals("start")) {
                        msg = context.getResources().getString(R.string.Customer_start_upload_failed_please_try_again);
                    } else {
                        msg = context.getResources().getString(R.string.Customer_exit_upload_failed_please_try_again);
                    }

                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(msg);
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case Constants.InsertUserTrackingTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsertUserTrackingPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.live_location_upload));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case Constants.collectionInsertTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.collectionInsertPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.order_Request_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case Constants.collectionUpdateInsertTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.collectionUpdateInsertPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.order_Request_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case Constants.salesInsertTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.salesInsertPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.Sales_details_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case Constants. InsInvoiceServiceJobTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsInvoiceServiceJobPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.Sales_details_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case Constants.insARCollectionTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insARCollectionPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.AR_Collection_details_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case insAdvPaymentTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insAdvPaymentPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.Advance_payment_details_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
                break;
            case Constants.InsertInventoryTag: {
                    if(logFile != null){
                        logFile.generateHeadLineLog( Constants.InsertInventoryPHP);
                        logFile.generateKeyValueLog("Response", errorMessage);
                    }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.Inventory_details_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case uploadImageTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.uploadImagePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.image_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;
            case Constants.uploadImageUrlTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.uploadBeforeImageUrlPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.image_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
                break;
            case Constants.updateAssetTrackingTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.updateAssetTrackingPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.assettracking_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
                }
                break;
            case Constants.InsServiceRequestTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsServiceRequestPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                if (alertFlag) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getResources().getString(R.string.Service_request_upload_failed_please_try_again));
                    builder.setCancelable(true);
                    builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            callAllOfflineData();
                        }
                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
            break;

            case Constants.InsServiceJobTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsServiceJobPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Service_job_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                break;
            case Constants.insItemAvailTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insItemAvailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Itemavailability_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                break;

            case insCompActTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insCompActPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Competitor_Activities_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                break;
            case insSurveyTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insSurveyPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Survey_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                break;
            case Constants.OutOfStockInsertTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.OutOfStockInsertPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Out_Of_Stock_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                break;

            case Constants.insGenCompTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insGeneralComplaintPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    Alert(response);
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Customer_Complaints_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                }
                break;

            case Constants.insProdCompTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insProductComplaintPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Product_Complaints_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                break;
            case CusActivityDetailTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insCusActivityDetailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Customer_activity_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                break;
            case CusRequestDetailTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insCusRequestDetailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Customer_request_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                break;

            case GetClosedRequestResponseTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetClosedRequestResponsePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Closed_request_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                break;

            case insCusRetailPriceTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.insCusRetailPricePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                 if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (alertFlag) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(context.getResources().getString(R.string.Itemricing_upload_failed_please_try_again));
                        builder.setCancelable(true);
                        builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                callAllOfflineData();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
//                    Alert(response);
                }
                break;

//                case insCusRetailPriceTag:
//            case insAdvPaymentTag:
//            case insCompActTag:
//            case insSurveyTag:
//            case CusActivityDetailTag:
            case uploadCompetitorImageTag:
//            case updateAssetTrackingTag:
//            case Constants.OutOfStockInsertTag:
            case uploadAssetSurveyImageTag:
//            case Constants.uploadImageUrlTag:
            case uploadSurveyImageTag:
//            case Constants.insProdCompTag:
//            case Constants.insGenCompTag:
            case uploadProductComplaintImageTag:
//            case CusRequestDetailTag:
//            case GetClosedRequestResponseTag:
                case uploadCustomerActivityTag:
            case Constants.insGenMsgTag:
            case Constants.insStockDetailTag:
            case Constants.insStockHeaderTag:
//            case uploadImageTag: {
//                String sup = String.valueOf(supplementary);
//
//                Alert(errorMessage);
//            }
//            break;
        }
    }


    private void Alert(String response) {
        if (alertFlag) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(context.getResources().getString(R.string.alert));
            builder.setMessage(response);
            builder.setCancelable(true);
            builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    callAllOfflineData();
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
        }
    }

    private boolean checkPdfExists(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }

    private byte[] convertPdfToByteArrayPdf(String filePath) {
        try {
            File pdfFile = new File(filePath);

            FileInputStream fileInputStream = new FileInputStream(pdfFile);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fileInputStream.read(buffer)) != -1) {
                byteArrayOutputStream.write(buffer, 0, length);
            }

            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            fileInputStream.close();

            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }


    private byte[] convertPdfToByteArray(String fileName,String path) {

        File savedFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + path+fileName+".pdf");
        byte[] pdfByteArray = null;

        try {
            InputStream inputStream = new FileInputStream(savedFile);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                byteArrayOutputStream.write(buffer, 0, length);
            }
            pdfByteArray = byteArrayOutputStream.toByteArray();

            // Close streams
            byteArrayOutputStream.close();
            inputStream.close();

            // File content successfully read into byte array
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(context, "Failed to read file content", Toast.LENGTH_SHORT).show();
        }
        return pdfByteArray;
    }
    public void deleteFile(String fileName,String path) {

        String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + path+fileName+".pdf";

        File destinationFolder = new File(destinationPath);

// Check if the folder exists before attempting to delete
        if (destinationFolder.exists()) {
            // Delete all files inside the folder first (if needed)
            File[] files = destinationFolder.listFiles();
            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }

            // Delete the folder itself
            if (destinationFolder.delete()) {
                // Folder deleted successfully
//                Toast.makeText(this, "PDF folder deleted successfully", Toast.LENGTH_SHORT).show();
            } else {
                // Unable to delete the folder
//                Toast.makeText(this, "Failed to delete PDF folder", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Folder does not exist
//            Toast.makeText(this, "PDF folder does not exist", Toast.LENGTH_SHORT).show();
        }

    }

    private JSONArray createInventoryJson(String pkey) {

//        ArrayList<InventoryProductDataModel> list = InventoryProductsTableAdapter.getAllInventoryProducts(pkey);
        ArrayList<InventoryProductDataModel> list = InventoryLocationTable.getAllInventoryProducts(pkey);

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {

                String UPC = RouteItemsTableAdapter.getPrdUpc(list.get(i).getPrd_id());
                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(list.get(i).getExp_date());
                model2.setFromFormat(DateTimeModel.DD_MM_YYY);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                obj.put("itmID", list.get(i).getPrd_id());
                obj.put("ExpDate", date);
                obj.put("BatchCode", list.get(i).getBatch_code());
                obj.put("Qty", list.get(i).getQuantity());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }

    private JSONArray createInventoryProductHeaderJson(String pkey) {

//        ArrayList<InventoryProductDataModel> list = InventoryProductsTableAdapter.getAllInventoryProducts(pkey);
        ArrayList<InventoryProductDataModel> list = InventoryLocationTable.getAllInventoryProductsHeader(pkey);

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmID", list.get(i).getPrd_id());
                obj.put("TotalQty", list.get(i).getTotalQty());
                obj.put("uomID", list.get(i).getUomId());
                obj.put("ihd_Location", list.get(i).getPrd_loc_id());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }

    private String fetchArCollectionDetailWithHeaderID(String headerID) {
        ArrayList<ARCollectionDetailDataModel> data;
        data = ARCollectionDetailTableAdapter.fetchArCollectionDetailData(headerID, Variables.STATUS_DB_INSERTED);
        return getARCollectionDetailJson(data);
    }
    private String createPrintingArStatusJson(String headerID,String cseId) {
        ArrayList<ARCollectionHeaderDataModel> data = ArPrintingStatusTableAdapter.getPrintStatusDetails(String.valueOf(headerID));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cse_ID", cseId);
                obj.put("udp_ID", StartEndDayProcessSharedPref.getUdpId());
                obj.put("ar_ID", data.get(i).getArh_ID());
                obj.put("ar_Number", data.get(i).getArCollectionID());
                obj.put("original_duplicateStatus", data.get(i).getOrgDupStatus());
                obj.put("CreatedDateTime",data.get(i).getCreatedDateTime());
                obj.put("PrinterName",data.get(i).getPrinterName());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String createCollectionDetailJson(int clrId) {
        ArrayList<CollectionReqDetailsDataModel> data = NewCollectionDetailTableAdapter.getNewCollectionDetailsforupload(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmID", data.get(i).getCld_itm_id());
                //obj.put("HigherQty", data.get(i).getCaseQty());
                //obj.put("LowerQty", data.get(i).getPieceQty());
                if(data.get(i).getSelectedHigherUom().equals("0"))
                {
                    obj.put("HigherQty", "0");
                }
                else {
                    obj.put("HigherQty", data.get(i).getCaseQty());
                }
                if(data.get(i).getSelectedLowerUom().equals("0"))
                {
                    obj.put("LowerQty", "0");
                }
                else {
                    obj.put("LowerQty", data.get(i).getPieceQty());
                }
                obj.put("HigherUOM", data.get(i).getSelectedHigherUom());
                obj.put("LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("HigherPrice", data.get(i).getCasePrice());
                obj.put("LowerPrice", data.get(i).getPiecePrice());
                obj.put("Price", data.get(i).getLineTotal());
                obj.put("TotalQty", data.get(i).getOdd_TotalQty());
                obj.put("odd_VATPercent", data.get(i).getVatPercent());
                obj.put("odd_Discount", data.get(i).getDiscount());
                obj.put("odd_TransType", data.get(i).getOdd_TransType());
                Double Subtotalwithdisc=Double.parseDouble(data.get(i).getLineTotal())
                        -data.get(i).getDiscount();
                Double vatamt=0.00;
                Double piecedisc=0.00;
                if(Double.parseDouble(data.get(i).getVatPercent())>0)
                {
                    vatamt=Subtotalwithdisc*Double.parseDouble(data.get(i).getVatPercent())/100;
                    //piecedisc=data.get(i).getDiscount()/Double.parseDouble(data.get(i).getOdd_TotalQty());

                }
                Double Grandtot=vatamt+Subtotalwithdisc;
                obj.put("odd_SubTotal", String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Subtotalwithdisc));
                obj.put("odd_VATAmount", String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamt));
                //obj.put("odd_Discount", String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", piecedisc));
                obj.put("odd_GrandTotal", String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));
                obj.put("odd_StdHigherPrice", data.get(i).getStdCasePiece());
                obj.put("odd_StdLowerPrice", data.get(i).getStdPiecePrice());
                obj.put("odd_SellingHigherPrice", data.get(i).getSellingCasePrice());
                obj.put("odd_SellingLowerPrice", data.get(i).getSellingPiecePrice());
                double discPercentage=0;
                try {
                    if (Double.parseDouble(data.get(i).getLineTotal())==0)
                        discPercentage=0;
                    else
                    discPercentage = data.get(i).getDiscount() / Double.parseDouble(data.get(i).getLineTotal());
                }
                catch (Exception e){
                    discPercentage=0;
                }
                obj.put("odd_DiscountPercentage", discPercentage);
                //  obj.put("odd_prh_ID", data.get(i).getOdd_TransType());
//                if(data.get(i).getHigherSpclPriceId().equals("0")  && data.get(i).getLowerSpclPriceId().equals("0")) {
//                    obj.put("odd_prh_ID", "0");
//                } else if(!data.get(i).getHigherSpclPriceId().equals("0")  && data.get(i).getLowerSpclPriceId().equals("0")) {
//                    obj.put("odd_prh_ID", data.get(i).getHigherSpclPriceId());
//                } else if(data.get(i).getHigherSpclPriceId().equals("0")  && !data.get(i).getLowerSpclPriceId().equals("0")) {
//                    obj.put("odd_prh_ID", data.get(i).getLowerSpclPriceId());
//                } else {
//                    obj.put("odd_prh_ID", data.get(i).getHigherSpclPriceId());
//                }
                if ("0".equals(data.get(i).getHigherSpclPriceId())
                        && "0".equals(data.get(i).getLowerSpclPriceId())) {

                    obj.put("odd_prh_ID", "0");

                } else if (!"0".equals(data.get(i).getHigherSpclPriceId())
                        && "0".equals(data.get(i).getLowerSpclPriceId())) {

                    obj.put("odd_prh_ID", data.get(i).getHigherSpclPriceId());

                } else if ("0".equals(data.get(i).getHigherSpclPriceId())
                        && !"0".equals(data.get(i).getLowerSpclPriceId())) {

                    obj.put("odd_prh_ID", data.get(i).getLowerSpclPriceId());

                } else {

                    obj.put("odd_prh_ID", data.get(i).getHigherSpclPriceId());
                }
                if (data.get(i).getIsPromo().equals("0"))
                    obj.put("PromoFlag", "N");
                    else
                    obj.put("PromoFlag", "Y");

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }


    private String getARCollectionDetailJson(ArrayList<ARCollectionDetailDataModel> data) {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
              String invId =  ARCollectionTableMasterAdapter.getSingleUomName(data.get(i).getInvId());
                if (invId.equals("0")||invId.equals(""))
              obj.put("invID", 0);
                else
                    obj.put("invID", data.get(i).getInvId());
                obj.put("Amount", data.get(i).getAllocatedAmt());
               // obj.put("mode_status", data.get(i).getMode_status());
                obj.put("mode_status", "E");
                obj.put("InvoiceID", data.get(i).getInvNumber());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("ArCollection Detail Json: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);



    }

    private String createSalesDetailJson(String clrId) {
        ArrayList<SalesDetailDataModel> data = InvoiceDetailTableAdapter.getSalesDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                Double lRtnPrice = 0.00,hRtnPrice = 0.00;
                obj.put("sld_itm_ID", data.get(i).getCld_itm_id());
                //obj.put("sld_HigherQty", data.get(i).getCaseQty());
                //obj.put("sld_LowerQty", data.get(i).getPieceQty());
                if(data.get(i).getSelectedHigherUom().equals("0"))
                {
                    obj.put("sld_HigherQty", "0");
                }
                else {
                    obj.put("sld_HigherQty", data.get(i).getCaseQty());
                }
                if(data.get(i).getSelectedLowerUom().equals("0"))
                {
                    obj.put("sld_LowerQty", "0");
                }
                else {
                    obj.put("sld_LowerQty", data.get(i).getPieceQty());
                }
                obj.put("sld_HigherPrice", data.get(i).getCasePrice());
                obj.put("sld_LowerPrice", data.get(i).getPiecePrice());
                obj.put("sld_HigherUOM", data.get(i).getSelectedHigherUom());
                obj.put("sld_LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("sld_ReasonID", data.get(i).getRsn_id());
                if(data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")){
                    obj.put("sld_LineTotal", "-"+data.get(i).getLineTotal());
                }
                else {
                    obj.put("sld_LineTotal", data.get(i).getLineTotal());
                }

                obj.put("sld_TransType", data.get(i).getTransactionType());
                obj.put("sld_TotalQty", data.get(i).getOdd_TotalQty());
                obj.put("sld_VatPercent", data.get(i).getVatPercent());
                if((data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")) && Double.parseDouble(data.get(i).getDiscount()) > 0){
                    obj.put("sld_Discount", "-"+data.get(i).getDiscount());
                }
                else {
                    obj.put("sld_Discount", data.get(i).getDiscount());
                }

                obj.put("sld_HUOMRtnAmount", data.get(i).gethUomreturnPrice());
                obj.put("sld_LUOMRtnAmount", data.get(i).getlUomreturnPrice());
                if(!(data.get(i).getlUomreturnPrice().equals(""))){
                    lRtnPrice = Double.parseDouble(data.get(i).getlUomreturnPrice());
                }
                if(!(data.get(i).gethUomreturnPrice().equals(""))){
                    hRtnPrice = Double.parseDouble(data.get(i).gethUomreturnPrice());
                }
                Double lineTotal = 0.00;
                Double discount = 0.00;


                Double Subtotalwithdisc=Double.parseDouble(data.get(i).getLineTotal())
                        -Double.parseDouble(data.get(i).getDiscount());

                Double vatamt=0.00;
                Double piecedisc=0.00;
                if(Double.parseDouble(data.get(i).getVatPercent())>0)
                {
                    vatamt=Subtotalwithdisc*Double.parseDouble(data.get(i).getVatPercent())/100;
                    if(Double.parseDouble(data.get(i).getOdd_TotalQty())>0) {
                        piecedisc = Double.parseDouble(data.get(i).getDiscount()) / Double.parseDouble(data.get(i).getOdd_TotalQty());
                    }
                    else {
                        piecedisc =0.00;
                    }

                }
//                DecimalFormat df = new DecimalFormat("0.00");
                DecimalFormat df = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
                df.setGroupingUsed(false);

                String sld_SubTotalWD = df.format(Subtotalwithdisc);

                if(data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")) {
                    obj.put("sld_VatAmount", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",vatamt));
                    obj.put("sld_SubTotalWD", "-"+sld_SubTotalWD);
                    Double Grandtot = vatamt + Subtotalwithdisc;
                    obj.put("sld_GrandTotal", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",Grandtot));
                    if (piecedisc <= 0) {
                        obj.put("sld_PieceDiscount", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", piecedisc));
                    } else {
                        obj.put("sld_PieceDiscount", "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", piecedisc));
                    }
                    obj.put("ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));

                }
                else {
                    obj.put("sld_VatAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamt));
                    obj.put("sld_SubTotalWD", String.valueOf(Subtotalwithdisc));
                    Double Grandtot = vatamt + Subtotalwithdisc;
                    obj.put("sld_GrandTotal", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));
                    obj.put("sld_PieceDiscount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", piecedisc));
                    obj.put("ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));

                }
                //obj.put("ReturnAmount", Double.parseDouble(data.get(i).getPieceQty())*lRtnPrice + Double.parseDouble(data.get(i).getCaseQty()) * hRtnPrice);

                if(data.get(i).getSal_id()==null || data.get(i).getSal_id().equals("")){
                    obj.put("sal_ID", "0");
                }
                else {
                    obj.put("sal_ID", data.get(i).getSal_id());
                }
                obj.put("sld_StdHigherPrice", data.get(i).getStdCasePiece());
                obj.put("sld_StdLowerPrice", data.get(i).getStdPiecePrice());
                obj.put("sld_SellingHigherPrice", data.get(i).getSellingCasePrice());
                obj.put("sld_SellingLowerPrice", data.get(i).getSellingPiecePrice());
                if(data.get(i).getTransactionType().equals("SL")  || data.get(i).getTransactionType().equals("FC") || data.get(i).getTransactionType().equals("FG")) {
                    obj.put("ReturnType", "N");
                }else {
                    obj.put("ReturnType", data.get(i).getRetType());
                }

                if ("0".equals(data.get(i).getHigherSpclPriceId()) && "0".equals(data.get(i).getLowerSpclPriceId())) {
                    obj.put("sld_prh_ID", "0");
                }else if (!"0".equals(data.get(i).getHigherSpclPriceId()) && "0".equals(data.get(i).getLowerSpclPriceId())) {
                    obj.put("sld_prh_ID", data.get(i).getHigherSpclPriceId());
                } else if ("0".equals(data.get(i).getHigherSpclPriceId()) && !"0".equals(data.get(i).getLowerSpclPriceId())) {
                    obj.put("sld_prh_ID", data.get(i).getLowerSpclPriceId());
                } else {
                    String higherId = data.get(i).getHigherSpclPriceId();
                    obj.put("sld_prh_ID", higherId != null ? higherId : "0");
                }



            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog("Alert", fullMessage,"OK", "", "","");
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createApprovalIdDetailJson(String clrId) {

        ArrayList<SalesHeaderDataModel> data = InvoiceHeaderTableAdapter.getArrovalIdDetails(clrId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        if(data.size()>0) {
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("pch_ID", data.get(i).getPch_ID());
                    obj.put("pcr_IDGR",  data.get(i).getGRPriceChangeReturnApprovalHeaderId());
                    obj.put("pcr_IDBR", data.get(i).getBRPriceChangeReturnApprovalHeaderId());
                    obj.put("rah_IDGR", data.get(i).getGr_Res_Returnapproval_headerid());
                    obj.put("rah_IDBR", data.get(i).getBr_Res_Returnapproval_headerid());
                    obj.put("ooa_ID", data.get(i).getOoa_ID());
                    obj.put("msa_id", data.get(i).getMsa_id());
                    obj.put("rah_IDSCGR",data.get(i).getGROp_SC_ReturnApprovalHeaderId());
                    obj.put("rah_IDSCBR", data.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                    obj.put("dct_ID", data.get(i).getDocumentTypeChangeApprovalID());
                    obj.put("cso_ID", data.get(i).getPaymentTermsChangeApprovalID());
                    obj.put("dah_ID", data.get(i).getPdApprovalID());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);
    }
    private String createServiceChargeDetailJson(String clrId) {

        ArrayList<ServiceChargeArrayList> data = InvoiceServiceChargeTableAdapter.getNotUploadData(clrId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        if(data.size()>0) {
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("fsc_ID", data.get(i).getServiceId());
                    obj.put("Price", data.get(i).getPrice());
                    Log.d("fsc_ID",data.get(i).getServiceId());
                    Log.d("Price",data.get(i).getPrice());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);
    }
    private String createApprovalIdJson(String approvalHeadId) {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        if(Double.parseDouble(approvalHeadId)>0) {
                obj = new JSONObject();
                try {
                    obj.put("sah_ID",approvalHeadId);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);

        }
        return String.valueOf(jsonArray);
    }
    private String createServiceInvoiceDetailJson(String clrId) {
        ArrayList<SalesDetailDataModel> data = InvoiceDetailServiceJobTableAdapter.getSalesDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                Double lRtnPrice = 0.00,hRtnPrice = 0.00;
                obj.put("sld_itm_ID", data.get(i).getCld_itm_id());
                obj.put("sld_HigherUOM", data.get(i).getH_uom_id());
                obj.put("sld_HigherQty", data.get(i).getCaseQty());
                obj.put("sld_HigherPrice", data.get(i).getCasePrice());
                obj.put("sld_LineTotal", data.get(i).getLineTotal());
                obj.put("sld_TransType", data.get(i).getTransactionType());
                obj.put("sld_TotalQty", data.get(i).getOdd_TotalQty());
                obj.put("sld_VatPercent", data.get(i).getVatPercent());
                obj.put("sld_Discount", data.get(i).getDiscount());
                Double GrandTotal =(Double.parseDouble(data.get(i).getCasePrice()))* Double.parseDouble(data.get(i).getCaseQty());
                obj.put("sld_GrandTotal", String.valueOf(GrandTotal));
                Double Subtotalwithdisc=0.00;
                if(data.get(i).getLineTotal() == null){
                    Subtotalwithdisc=0.00;
                }
                else {
                    Subtotalwithdisc = Double.parseDouble(data.get(i).getLineTotal());
                }

                Double vatamt=0.00;
                if(Double.parseDouble(data.get(i).getVatPercent())>0)
                {
                    vatamt=Subtotalwithdisc*Double.parseDouble(data.get(i).getVatPercent())/100;

                }
                obj.put("sld_VatAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",vatamt));
                obj.put("sld_StdHigherPrice", data.get(i).getStdCasePiece());
                obj.put("sld_SellingHigherPrice", data.get(i).getSellingCasePrice());
                obj.put("sld_SubTotalWD", data.get(i).getTotalWithoutDisc());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }


    private String createPromotionDetailQualificationJson(String clrId) {
        ArrayList<QualificationQtyDataModel> data = PromotionDetailQualificationTableAdapter.getQualificationDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("HigherQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getSelectedHigherUom());
                obj.put("LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("TotalQty", data.get(i).getTotQty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String createPromotionDetailAssignmentJson(String clrId) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapter.getAssignmentDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("HigherQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getHuomid());
                obj.put("LowerUOM", data.get(i).getLuomid());
                obj.put("TotalQty", data.get(i).getTotQty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }

    private String createPromotionDetailQualificationJsonSL(String clrId) {
        ArrayList<QualificationQtyDataModel> data = PromotionDetailQualificationTableAdapterSL.getQualificationDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("HihgerQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getSelectedHigherUom());
                obj.put("LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("TotalQty", data.get(i).getTotQty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }


    private String createOpenRetnBatchDetailJson(String salNumber) {
        ArrayList<BatchArrayList> data = ReturnBatchDataTableAdapter.getAllBatchOpenDataNotUpload(salNumber);


        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getBatchQty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setToFormat(DateTimeModel.YYYYMMDD);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate", date);
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("OrdQty", data.get(i).getBatchQty());
                    obj.put("AdjQty", "0");
                    obj.put("LIQty", "0");
                    if(!(data.get(i).getSlbSalId().equals("0")) && (data.get(i).getRetType().equals("RE") || data.get(i).getRetType().equals("SC"))) {
                        obj.put("slb_id", data.get(i).getSalId());
                    }else {
                        obj.put("slb_id", "0");
                    }
                    obj.put("slb_sal_ID", data.get(i).getSlbSalId());
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", data.get(i).getRetType());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }
    private String createSalesBatchDetailJson(String headId) {
        ArrayList<BatchArrayList> data = InvoiceBatchTableAdapter.getAllBatchUploadData(headId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getLiQty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setToFormat(DateTimeModel.YYYYMMDD);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate", date);
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("OrdQty", data.get(i).getLiQty());
                    obj.put("AdjQty", "0");
                    obj.put("LIQty", "0");
                    obj.put("slb_id", "0");
                    obj.put("slb_sal_ID", "0");
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", "N");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }
        private String createDelStatusJson(String headId) {
            ArrayList<SalesHeaderDataModel> data = DeliveryStatusTableAdapter.getNotUploadData(headId);
            JSONObject obj;
            JSONArray jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                //  if (Double.parseDouble(data.get(i).getLiQty()) > 0) {
                obj = new JSONObject();
                try {
                    Object value = data.get(i).getSal_BalanceDelCount();
                    int balanceCount = 0;

                    if (value != null) {
                        if (value instanceof Integer) {
                            balanceCount = (Integer) value;
                        } else if (value instanceof Double) {
                            balanceCount = ((Double) value).intValue();
                        } else if (value instanceof String) {
                            balanceCount = (int) Double.parseDouble((String) value);
                        }
                    }
                    obj.put("sal_PromoStatus", data.get(i).getSal_PromoStatus());
                    obj.put("sal_DelStatus", data.get(i).getSal_DelStatus());
                    if (balanceCount<0) {
                        balanceCount = balanceCount * -1;
                    }
                    obj.put("sal_BalanceDelCount", balanceCount);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                //}
            }

        return String.valueOf(jsonArray);

    }


    private String createPromotionDetailFGJsonSL(String clrId) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getFGDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("spi_prm_ID", data.get(i).getPrm_ID());
                obj.put("spi_QualificationItems", data.get(i).getQualitems());
                obj.put("spi_PromotionalItems", data.get(i).getAssignitems());
                obj.put("spi_SlabRangeFrom", data.get(i).getSlabfrom());
                obj.put("spi_SlabRangeTo",data.get(i).getSlabto());
                obj.put("spi_QualifiedQty", data.get(i).getTotqualqty());
                obj.put("spi_PromotionalQty", data.get(i).getTotassignqty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String createRestrictedPromoJsonSL(String clrId,String cus_id,String csh_id) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getRestrictedPromotionDetails(String.valueOf(clrId),cus_id);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                //prm_ID,rpd_csh_ID,rpd_cus_ID,Value
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("rpd_csh_ID", csh_id);
                obj.put("rpd_cus_ID", cus_id);
                obj.put("Value", data.get(i).getTotQty());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }

    private String createFGValueJsonSL(String clrId) {
        ArrayList<FGValueDataModel> data = FGValueTableAdapter.getAllAssignDetailsByid(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {


                obj.put("sfp_prm_ID", data.get(i).getPrm_ID());
                obj.put("sfp_cus_ID", data.get(i).getCus_ID());
                //obj.put("sfp_sal_ID", data.get(i).getSal_ID());
                obj.put("sfp_TotalValue", data.get(i).getTotal_value());
                obj.put("sfp_RemainingValue", data.get(i).getRemaining_value());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }


    private String createFGValueJsonOR(String clrId) {
        ArrayList<FGValueDataModel> data = FGValueTableAdapter.getAllAssignDetailsByid(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {


                obj.put("ofp_prm_ID", data.get(i).getPrm_ID());
                obj.put("ofp_cus_ID", data.get(i).getCus_ID());
                //obj.put("ofp_sal_ID", data.get(i).getSal_ID());
                obj.put("ofp_TotalValue", data.get(i).getTotal_value());
                obj.put("ofp_RemainingValue", data.get(i).getRemaining_value());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String createPromotionDetailAssignmentJsonSL(String clrId) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getAssignmentDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("HihgerQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getHuomid());
                obj.put("LowerUOM", data.get(i).getLuomid());
                obj.put("TotalQty", data.get(i).getTotQty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }


    private String createReturnFreeDetailJson(String clrId) {
        ArrayList<ReturnFreeDetailsDataModel> data = ReturnFreeDetailsTableAdapter.getDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("sld_itm_ID", data.get(i).getItm_ID());
                obj.put("sal_ID", data.get(i).getSal_ID());
                obj.put("spa_ReturnHQty", data.get(i).getH_uom_qty());
                obj.put("spa_ReturnLQty", data.get(i).getL_uom_qty());
                obj.put("spa_ReturnHUOM",data.get(i).getH_uom_id());
                obj.put("spa_ReturnLUOM", data.get(i).getL_uom_id());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }
    private String createPrintingStatusJson(String clrId,String cseId) {
        ArrayList<SalesHeaderDataModel> data = InvoicePrintingStatusTableAdapter.getPrintStatusDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cse_ID", cseId);
                obj.put("udp_ID", StartEndDayProcessSharedPref.getUdpId());
                obj.put("inv_ID", data.get(i).getSalId());
                obj.put("inv_Number", data.get(i).getSaleNumber());
                obj.put("original_duplicateStatus", data.get(i).getOrgDupStatus());
                obj.put("CreatedDateTime",data.get(i).getCreatedDateTime());
                obj.put("PrinterName",data.get(i).getPrinterName());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    //Merchandising
    private String createImageSequenceString(String flag, String transactionId) {

        ArrayList<ImageDataModel> list = ImageTableAdapter.getListforUploadAll(flag, transactionId);
        String img = "";
        for (int i = 0; i < list.size(); i++) {
            if (img.equals("")) {
                img = list.get(i).getImgUrl();
            } else {
                img = img + "," + list.get(i).getImgUrl();
            }
        }

        return img;

    }

    private JSONArray createJson(String flag, String transactionId) {
        String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(transactionId);
        ArrayList<ImageDataModel> list = ImageTableAdapter.getListforUploadAll(flag, transactionId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cusID", list.get(i).getCusId());
                obj.put("ucpID", ucpID);
                obj.put("usrID", LoginSharedPref.getUsrId());
                obj.put("dphID", StartEndDayProcessSharedPref.getUdpId());
                obj.put("Image", list.get(i).getImgUrl());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }

    private String createCoolerSurveyJson(String transid) {
        ArrayList<CustomerCoolerSurveyDetailsDataModel> list = CustomerCoolerSurveyDetailsTableAdapter.getCoolerSurveyDetailValue(transid);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                if (list.get(i).getQtype().equals("I")) {
                    obj.put("question", list.get(i).getQuestion());
                    obj.put("answer", GetCoolerUrlValue(list.get(i).getQuestion_ID(), transid));
                    obj.put("remarks", list.get(i).getRemark());
                    obj.put("type", list.get(i).getQtype());
                    //obj.put("QID", list.get(i).getQuestion_ID());
                    obj.put("aqm_ID", list.get(i).getClmID());
                } else {
                    obj.put("question", list.get(i).getQuestion());
                    obj.put("answer", list.get(i).getAnswervalue());
                    obj.put("remarks", list.get(i).getRemark());
                    obj.put("type", list.get(i).getQtype());
                    //obj.put("QID", list.get(i).getQuestion_ID());
                    obj.put("aqm_ID", list.get(i).getClmID());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);

    }
    private String GetCoolerUrlValue(String qid, String transid) {
        ArrayList<CaptureImageCoolerSurveyDataModel> list = CaptureImageCoolerSurveyTableAdapter.getImgurlData(qid, transid);
        String strvalue = "";
        for (int i = 0; i < list.size(); i++) {

            if (strvalue.length() == 0) {
                strvalue = strvalue + list.get(i).getImgUrl();
            } else {
                strvalue = strvalue + "," + list.get(i).getImgUrl();
            }
        }

        return strvalue;
    }

    private String GetCusRequestUrlValue(String reqTd, String Cusid) {
        ArrayList<ImageDataModel> list = ImageNewRequestTableAdapter.getImgurlData(reqTd, Cusid);
        String strvalue = "";
        for (int i = 0; i < list.size(); i++) {

            if (strvalue.length() == 0) {
                strvalue = strvalue + list.get(i).getImgUrl();
            } else {
                strvalue = strvalue + "," + list.get(i).getImgUrl();
            }
        }

        return strvalue;
    }

    private String GetCusActivityUrlValue(String tskId, String cusId) {
        ArrayList<ImageDataModel> list = CustomerActivityImageTableAdapter.getImgurlData(tskId, cusId);
        String strvalue = "";
        for (int i = 0; i < list.size(); i++) {

            if (strvalue.length() == 0) {
                strvalue = strvalue + list.get(i).getImgUrl();
            } else {
                strvalue = strvalue + "," + list.get(i).getImgUrl();
            }
        }

        return strvalue;
    }

    private JSONArray createItemAvailabilityJson(String transactionID) {

        ArrayList<ItemAvailabilityDataModel> list = ItemAvilabiltyTableAdapter.getAllData(transactionID);

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmID", list.get(i).getPrd_id());
                obj.put("availab", list.get(i).getIs_available());
                obj.put("reason", list.get(i).getRsn_id());
                obj.put("remark", list.get(i).getRemark());
                obj.put("stock", list.get(i).getStock());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }

    private JSONArray createOutOfStockJson(String headId) {
        ArrayList<OutOfStockDBModel> list = OutOfStockTableAdapter.getAllUserDataWithHeadID(headId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
//                obj.put("cohID", list.get(i).getHead_ID());
                obj.put("prdID", list.get(i).getPrd_ID());
                obj.put("Remarks", list.get(i).getMsgStatus());
                obj.put("UsrID", LoginSharedPref.getUsrId());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }
    private String createDynamicSurveyJson(int id) {
        ArrayList<CustomerSurveyDetailsDataModel> list = CustomerSurveyDetailsTableAdapter.getSurveyDetailValueNotUpload(String.valueOf(id));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                if (list.get(i).getQtype().equals("I")) {
                    obj.put("question", list.get(i).getQuestion());
                    obj.put("answer", GetUrlValue(list.get(i).getQuestion_ID(), String.valueOf(list.get(i).getHeaderID())));
                    obj.put("remarks", list.get(i).getRemark());
                    obj.put("type", list.get(i).getQtype());
                    obj.put("QID", list.get(i).getQuestion_ID());
                    obj.put("srmID", list.get(i).getSrm_ID());
                   // obj.put("srhNumber", list.get(i).getSurveyNumber());
                }else if (list.get(i).getQtype().equals("V")) {
                    obj.put("question", list.get(i).getQuestion());
                    obj.put("answer", GetUrlVideoValue(list.get(i).getQuestion_ID(), String.valueOf(list.get(i).getHeaderID())));
                    obj.put("remarks", list.get(i).getRemark());
                    obj.put("type", list.get(i).getQtype());
                    obj.put("QID", list.get(i).getQuestion_ID());
                    obj.put("srmID", list.get(i).getSrm_ID());
                   // obj.put("srhNumber ", list.get(i).getSurveyNumber());
                } else {
                    obj.put("question", list.get(i).getQuestion());
                    obj.put("answer", list.get(i).getAnswervalue());
                    obj.put("remarks", list.get(i).getRemark());
                    obj.put("type", list.get(i).getQtype());
                    obj.put("QID", list.get(i).getQuestion_ID());
                    obj.put("srmID", list.get(i).getSrm_ID());
                  //  obj.put("srhNumber ", list.get(i).getSurveyNumber());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);

    }
    private String GetUrlValue(String qid, String headerid) {
        ArrayList<CaptureImageSurveyDataModel> list = CaptureImageSurveyTableAdapter.getImgurlData(qid, headerid);
        String strvalue = "";
        for (int i = 0; i < list.size(); i++) {

            if (strvalue.length() == 0) {
                strvalue = strvalue + list.get(i).getImgUrl();
            } else {
                strvalue = strvalue + "," + list.get(i).getImgUrl();
            }
        }

        return strvalue;
    }
    private String GetUrlVideoValue(String qid, String headerid) {
        ArrayList<CaptureVideoSurveyDataModel> list = CaptureVideoSurveyTableAdapter.getImgurlData(qid, headerid);
        String strvalue = "";
        for (int i = 0; i < list.size(); i++) {

            if (strvalue.length() == 0) {
                strvalue = strvalue + list.get(i).getVideoPath();
            } else {
                strvalue = strvalue + "," + list.get(i).getVideoPath();
            }
        }

        return strvalue;
    }
    private JSONArray createCompetitorJson(String compId) {
        ArrayList<CaptureImageCompetitorDataModel> list = CaptureImageCompetitorTableAdapter.getImgUrl(compId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("img", list.get(i).getImgUrl());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }

    private String createOutStockBrandJson(String clrId) {
        ArrayList<OutOfStockPricingHeaderDataModel> data = OutOfStockHeaderTableAdapter.getAllBrandData(String.valueOf(clrId));
        Log.d("tra", data.get(0).getTransactionID());
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        String ucpID = CustomerVisitStatusTableAdapter.getSingleCseId(data.get(0).getTransactionID());
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("dphID", data.get(i).getDphId());
                obj.put("ucpID", ucpID);
                obj.put("cusID", data.get(i).getCusId());
                obj.put("rotID", data.get(i).getRotId());
                obj.put("brdID", data.get(i).getBrandId());
                obj.put("CreatedDate", data.get(i).getCreatedDate());
                obj.put("CompletedDate", data.get(i).getCompletedDate());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String createOutStockImageJson(String brdId,String transactionId) {
        ArrayList<ImageDataModel> data = new ArrayList<>();
        data.clear();
        data = OutOfStockInitialImgTableAdapter.getAllImageData(brdId,transactionId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("inlID", data.get(i).getInlId());
                obj.put("osd_InitailImage", data.get(i).getInitialImage());
                obj.put("osd_InitialRemarks", data.get(i).getInitialRemark());
                obj.put("osd_FinalImage", data.get(i).getFinalImage());
                obj.put("osd_FinalRemarks", data.get(i).getFinalRemark());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String createOutStockItems(String brdId,String Transaction_id) {
        ArrayList<OutOfStockPricingHeaderDataModel> data = OuOfStockItemPricingHeaderTableAdapter.getAllItemCheckHeaderData(brdId,Transaction_id);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmID", data.get(i).getPrdId());
                obj.put("status", data.get(i).getStockType());
                obj.put("inlID", data.get(i).getInlId());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String getStringProductComplaintImgUrl(String CheadID, String PheadID) {
        String urlSequance = "";
        ArrayList<ImageDataModel> list = ImageCaptureProductSpecComplaintTableAdapter.getListOfUrl(CheadID, PheadID);
        for (int i = 0; i < list.size(); i++) {
            if (urlSequance.equals("")) {
                urlSequance = urlSequance + list.get(i).getImgUrl();
            } else {
                urlSequance = urlSequance + " , " + list.get(i).getImgUrl();
            }

        }
        return urlSequance;
    }

    private JSONArray createItemRetailPriceJson() {
        ArrayList<ItemPricingModel> list = ItemPricingTableAdapter.getAllCustomerProductsNotSyncedData("N");
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prdID", list.get(i).getPrd_ID());
                obj.put("sellPrice", list.get(i).getSellPrice());
                obj.put("retPrice", list.get(i).getRetailPrice());
                obj.put("uomID", list.get(i).getUom_ID());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    //Merchandising
}

interface ManualDownloadCallback{
    void finished();
}



