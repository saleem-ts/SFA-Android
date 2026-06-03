package com.product.sfa.customer.customeroperation.customerprofile;

import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.CreditTermsActivity;
import com.product.sfa.customer.customeroperation.customerprofile.customerSetting.CustomerSettingsActivity;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepostHeaderActivity;
import com.product.sfa.customer.customeroperation.customerprofile.specialpricing.SpecialPricingActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.promotion.PromotionListNewActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerSequenceDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CustomerMasterPHP;
import static com.product.sfa.utils.volley.Constants.CustomerMasterRequestKeys;
import static com.product.sfa.utils.volley.Constants.CustomerMasterTag;
import static com.product.sfa.utils.volley.Constants.GetCusMapDetailTag;
import static com.product.sfa.utils.volley.Constants.GetCusSplPriceDetailTag;
import static com.product.sfa.utils.volley.Constants.GetCusSplPriceHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerMapHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerPromoAssignmentTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerPromoQualificationTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerPromoRangeTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerPromotionsTag;
import static com.product.sfa.utils.volley.Constants.SelectCustomerSettingsTag;


public class CustomerProfileActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    Button btn_customer_icon;
    TextView tvCustomerType, tvCustomerId, tvCustomerName, tvCsName, tvCsMail, tvCsPhone, tvCsAddress, tvCsType, tvTotalCredit, tvNoOfInvoices, tvHoldStatus, tvGeocode, tvNewCusAttachment, tvVatCertLabel, tvTradeLiccenceLabel, tvStartDateTradeLicense, tvExpDateTradeLicense, tvOtherLabel, tvAttachedDocType, tvDocType, tvAttachVatCert, tvAttachTradeLicense, tvUpdateTradeLicense, tvStartDateTradeLicence, tvExpDate, tvAttachOthers;
    TextView tvActivityTitle, tvWhatsapp, tvUsedCredit, tvAvailableCredit, tvCreditDays, tvCustomerCategory, tvCusSelectionType, tvCusSelectionEnforcement,tvGeocodeLabelProfile,tvCuselectionProfile,tvGracesDays,tvTrnNo,tv_security_deposit;
    ImageView ivContact, ivMail, ivSendmail, ivPhone, ivCall, ivAddress, ivLocate, ivBack, ivWhatsapp, ivWhatsappIcon, ivPayArrow, ivAttach1, ivAttach2, ivAttach3, ivAttach4, ivCalender1, ivCalender2;
    CardView   cvTrade, cvVatCertAttachment, cvTradeLicenseAttach, cvTradeLicenseUpdate, cvStartDateNewCus, cvExpDateNewCus, cvOtherAttach;
    RelativeLayout rlTitle, rlBack,cv_security_deposit, CvSpclPricing,cvPromotionDetails,cvCusItemList;
    View albView;
    Uri uriVatCertificate, uriTradeLicense, uriOther;
    String vatCertificateName = "", tradeLicenseName = "", otherFileName = "";
    CustomerDataModel customerDataModel = new CustomerDataModel();
    String customer_id, transaction_id;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    LinearLayout rlUpdateCustomer,ll_customer_settings_profile;
    RelativeLayout  cv_customer_settings,cvAttatchmentCustomerProfile;
    LinearLayout liCreditTc,llGeocode1,llGeocodeData1,llGeocode2,llGeocodeData2,lin_divider3,lin_divider4,lin_divider5,li_Type1,
            li_TypeData,li_TypeDetail1,li_TypeDetailData1,li_TypeDetail2,li_TypeDetailData2,ll_profile17,ll_profile18;
   CustomerDataModel cusData;
    public ProgressBar progressBar;
    LogFile logFile;
    Boolean progressFlag = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerTableAdapter.init(this);
            TypeListTableAdapter.init(this);
            CusSpecialPriceDetailTableAdapter.init(this);
            CusMapHeaderTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            CusSpecialPriceHeaderTableAdapter.init(this);
            CusMapDetailTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            CustomerSequenceTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_customer_profile);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        CustomerTransactionMasterTableAdapter.init(this);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            btn_customer_icon = findViewById(R.id.btn_customer_icon_customer_profile);
            tvCustomerId = findViewById(R.id.tv_customer_id_customer_profile);
            tvCustomerName = findViewById(R.id.tv_customer_name_customer_profile);
            tvCsName = findViewById(R.id.tv_cs_name_customer_profile);
            tvCsMail = findViewById(R.id.tv_cs_mail_customer_profile);
            tvCsPhone = findViewById(R.id.tv_cs_phone_customer_profile);
            tvCsAddress = findViewById(R.id.tv_cs_address1_customer_profile);
            tvCsType = findViewById(R.id.tv_customer_type_value_customer_profile);
            tvTotalCredit = findViewById(R.id.tv_tot_credit_value_customer_profile);
            //tvUsedCredit = findViewById(R.id.tv_used_credit_value_customer_profile);
            //   tvUsedCredit = findViewById(R.id.tv_used_credit_value_customer_profile);
            //   tvAvailableCredit = findViewById(R.id.tv_avl_credit_value_customer_profile);
            tvCreditDays = findViewById(R.id.tv_credit_days_value_profile);
            ivContact = findViewById(R.id.iv_contact_customer_profile);
            ivMail = findViewById(R.id.iv_mail_customer_profile);
            ivSendmail = findViewById(R.id.iv_sendmail_customer_profile);
            ivPhone = findViewById(R.id.iv_phone_customer_profile);
            ivCall = findViewById(R.id.iv_call_customer_profile);
            ivAddress = findViewById(R.id.iv_address_customer_profile);
            ivLocate = findViewById(R.id.iv_locate_customer_profile);
            tvWhatsapp = findViewById(R.id.tv_whatsapp_customer_profile);
            ivWhatsappIcon = findViewById(R.id.iv_whatsapp_icon_customer_profile);
            ivWhatsapp = findViewById(R.id.iv_whatsapp_customer_profile);
            tvCustomerCategory = findViewById(R.id.tv_customer_category_profile1);
            tvNoOfInvoices = findViewById(R.id.tv_no_of_invoices_customer_profile);
            tvHoldStatus = findViewById(R.id.tv_hold_status_profile);
            tvGracesDays = findViewById(R.id.tv_grace_days_profile);
            tvGeocode = findViewById(R.id.tv_geocode_customer_profile);
            cvPromotionDetails = findViewById(R.id.cv_promotion_details_customer_profile);
            cvCusItemList = findViewById(R.id.cv_cus_item_list_customer_profile);
            CvSpclPricing = findViewById(R.id.cv_spcl_pricing_customer_profile);
            liCreditTc = findViewById(R.id.li_cr_tc);
            tvCustomerType = findViewById(R.id.tv_cus_type_value_customer_profile);
            ivPayArrow = findViewById(R.id.iv_pay_type_arrow);
            tvCusSelectionType = findViewById(R.id.tv_Customer_selection);
            tvCusSelectionEnforcement = findViewById(R.id.tv_customer_selection_enforcement_profile);
            tvNewCusAttachment = findViewById(R.id.tv_new_cus_attachment);
            tvVatCertLabel = findViewById(R.id.tv_vat_cert_label);
            tvTradeLiccenceLabel = findViewById(R.id.tv_trade_License_label);
            tvStartDateTradeLicence = findViewById(R.id.tv_start_date_trade_license);
            tvExpDateTradeLicense = findViewById(R.id.tv_expdate_trade_license);
            tvOtherLabel = findViewById(R.id.tv_other_label);
            tvAttachedDocType = findViewById(R.id.tv_attached_doc_type);
            tvDocType = findViewById(R.id.tv_doc_type);
            tvAttachVatCert = findViewById(R.id.tv_attach_vat_cert);
            tvAttachTradeLicense = findViewById(R.id.tv_attach_trade_License);
            tvUpdateTradeLicense = findViewById(R.id.tv_update_trade_License);
            tvStartDateTradeLicence = findViewById(R.id.tv_startdate_trade_license);
            tvExpDate = findViewById(R.id.tv_expdate_trade_license);
            tvAttachOthers = findViewById(R.id.tv_attach_other);
            ivAttach1 = findViewById(R.id.iv_attach1);
            ivAttach2 = findViewById(R.id.iv_attach2);
            ivAttach3 = findViewById(R.id.iv_attach3);
            ivAttach4 = findViewById(R.id.iv_attach4);
            ivCalender1 = findViewById(R.id.iv_calender1);
            ivCalender2 = findViewById(R.id.iv_calender2);
            cvVatCertAttachment = findViewById(R.id.cv_vat_cert_attach);
            cvTradeLicenseAttach = findViewById(R.id.cv_trade_License_attach);
            cvTradeLicenseUpdate = findViewById(R.id.cv_trade_License_update);
            cvStartDateNewCus = findViewById(R.id.cv_start_date_new_cus);
            cvExpDateNewCus = findViewById(R.id.cv_exp_date_new_cus);
            cvOtherAttach = findViewById(R.id.cv_other_attach);
            cvAttatchmentCustomerProfile = findViewById(R.id.cv_documents);
            tvGeocodeLabelProfile = findViewById(R.id.tv_geocode_label_profile);
            tvCuselectionProfile = findViewById(R.id.tv_cuselection_profile);
            llGeocode1 = findViewById(R.id.ll_profile9);
            llGeocodeData1 = findViewById(R.id.ll_profile10);
            llGeocode2 = findViewById(R.id.ll_profile11);
            llGeocodeData2 = findViewById(R.id.ll_profile12);
            lin_divider3 = findViewById(R.id.lin_divider3);
            lin_divider4 = findViewById(R.id.lin_divider4);
            lin_divider5 = findViewById(R.id.lin_divider5);

            li_Type1 = findViewById(R.id.ll_profile7);
            li_TypeData = findViewById(R.id.ll_profile8);

            li_TypeDetail1 = findViewById(R.id.ll_customer_profile2);
            li_TypeDetailData1 = findViewById(R.id.ll_profile2);
            li_TypeDetail2 = findViewById(R.id.ll_profile13);
            li_TypeDetailData2 = findViewById(R.id.ll_profile16);
            tvTrnNo = findViewById(R.id.tv_cus_trn_nuber);
            rlUpdateCustomer = findViewById(R.id.rl_update_customer);
            ll_customer_settings_profile = findViewById(R.id.ll_customer_settings_profile);
            cv_customer_settings = findViewById(R.id.ll_customer_settings);
            cv_security_deposit = findViewById(R.id.cv_security_deposit);
            tv_security_deposit = findViewById(R.id.tv_Security_Deposit_val);

            ll_profile17 = findViewById(R.id.ll_profile17);
            ll_profile18 = findViewById(R.id.ll_profile18);

            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            logFile = new LogFile(this);

            new DismissKeyboard(this, findViewById(R.id.rl_customer_profile));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initValuesToViews() {
        try {
            String name;
            if (languageManager.getLang().equals("en"))
                name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("10");

            else
                name = CustomerTransactionMasterTableAdapter.getTRN_Arabic_NameFromId("10");
            tvActivityTitle.setText(name);

            customerDataModel = CustomerTableAdapter.getSingleRouteCustomers(customer_id);
            tvCsMail.setText(customerDataModel.getCus_Email());
            tvCsPhone.setText(customerDataModel.getCus_Phone());
            tvWhatsapp.setText(customerDataModel.getCus_Phone());
            if (languageManager.getLang().equals("en")) {
                tvCsAddress.setText(customerDataModel.getCus_Address());
            } else {
                tvCsAddress.setText(customerDataModel.getCusAddressArabic());
            }
            tvCustomerId.setText(customerDataModel.getCus_Code());
            tvCsType.setText(customerDataModel.getRcs_CusType());
            tvCsType.setText(customerDataModel.getRcs_CusType());
            tvTotalCredit.setText(customerDataModel.getRcs_TotalCreditLimit());
//        tvUsedCredit.setText(customerDataModel.getRcs_UsedCreditLimit());
            //    tvAvailableCredit.setText(customerDataModel.getRcs_AvailableCreditLimit());

            if (customerDataModel.getRcs_CusType().equals("CS")) {
                tvCreditDays.setText("0");
                tvGracesDays.setText("0");
            } else {
                String creditvalue = customerDataModel.getRcs_CreditDays();
                String grace = customerDataModel.getRcs_Grace_days();

                int creditValueInt = Integer.parseInt(creditvalue);
                int graceInt = Integer.parseInt(grace);

                int credit = creditValueInt - graceInt;

                tvCreditDays.setText(String.valueOf(credit));


//            tvCreditDays.setText(customerDataModel.getRcs_CreditDays());
                tvGracesDays.setText(customerDataModel.getRcs_Grace_days());
            }
//        tvCusSelectionEnforcement.setText(customerDataModel.getCus_enforce_customerselection());

            String enf_value = customerDataModel.getCus_enforce_customerselection();
            if ("Y".equals(enf_value)) {
                tvCusSelectionEnforcement.setText(getResources().getString(R.string.enable));
            } else {
                tvCusSelectionEnforcement.setText(getResources().getString(R.string.disable));
            }


            if (languageManager.getLang().equals("en")) {
                btn_customer_icon.setText(String.valueOf(customerDataModel.getCus_Name().charAt(0)).toUpperCase());
                tvCsName.setText(customerDataModel.getCus_Name());
                tvCustomerName.setText(customerDataModel.getCus_Name());
                tvCustomerCategory.setText(TypeListTableAdapter.getCusType(customerDataModel.getCus_type()));
            } else if (languageManager.getLang().equals("ar")) {
                btn_customer_icon.setText(String.valueOf(customerDataModel.getCusNameArabic().charAt(0)).toUpperCase());
                tvCsName.setText(customerDataModel.getCusNameArabic());
                tvCustomerName.setText(customerDataModel.getCusNameArabic());
                tvCustomerCategory.setText(TypeListTableAdapter.getCusTypeArabic(customerDataModel.getCus_type()));
            }
            tvTrnNo.setText(customerDataModel.getCsh_TRN());
//        tvHoldStatus.setText(customerDataModel.getCus_hold());
            tvGeocode.setText(customerDataModel.getCus_GeoCode());

            String hold_status = customerDataModel.getCus_hold();
            if ("Y".equals(hold_status)) {
                tvHoldStatus.setText(getResources().getString(R.string.enable));

            } else {
                tvHoldStatus.setText(getResources().getString(R.string.disable));

            }

            if (customerDataModel.getCustCategoryType().equals("NC")) {
                // tvCustomerType.setText("Normal Customer");
                tvCustomerType.setText(getResources().getText(R.string.Direct_Invoicing));
            } else {
                // tvCustomerType.setText("Order Delivery Customer");
                tvCustomerType.setText(getResources().getText(R.string.Order_Delivery_Customer));
            }
            if (customerDataModel.getRcs_NoOfInvoice().equals("")) {
                tvNoOfInvoices.setText("0");
            } else {
                tvNoOfInvoices.setText(customerDataModel.getRcs_NoOfInvoice());
            }

            if (customerDataModel.getRcs_CusType().equals("CR") || customerDataModel.getRcs_CusType().equals("TC")) {
                ivPayArrow.setVisibility(View.VISIBLE);
            } else {
                ivPayArrow.setVisibility(View.INVISIBLE);
            }

            if (customerDataModel.getRcs_SelectionType().equals("G")) {
                tvCusSelectionType.setText(getResources().getString(R.string.Geo_Fencing));
            } else if (customerDataModel.getRcs_SelectionType().equals("M")) {
                tvCusSelectionType.setText(getResources().getString(R.string.Manual_Start));
            } else if (customerDataModel.getRcs_SelectionType().equals("B")) {
                tvCusSelectionType.setText(getResources().getString(R.string.Barcode));
            }

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String value = (cusData.getRcs_CustomerProfileSettings());
            if (value.contains("PRM")) {
                cvPromotionDetails.setVisibility(View.VISIBLE);
            } else {
                cvPromotionDetails.setVisibility(View.GONE);
            }
            if (value.contains("CDS")) {
                cvAttatchmentCustomerProfile.setVisibility(View.VISIBLE);
            } else {
                cvAttatchmentCustomerProfile.setVisibility(View.GONE);
            }
            if (value.contains("SPR")) {
                CvSpclPricing.setVisibility(View.VISIBLE);
            } else {
                CvSpclPricing.setVisibility(View.GONE);
            }
            if (value.contains("CIM")) {
                cvCusItemList.setVisibility(View.VISIBLE);
            } else {
                cvCusItemList.setVisibility(View.GONE);
            }
            if (value.contains("SDD")) {
                cv_security_deposit.setVisibility(View.VISIBLE);
            } else {
                cv_security_deposit.setVisibility(View.GONE);
            }
            if (value.contains("GCD")) {
                llGeocode1.setVisibility(View.VISIBLE);
                llGeocodeData1.setVisibility(View.VISIBLE);
                llGeocode2.setVisibility(View.VISIBLE);
                llGeocodeData2.setVisibility(View.VISIBLE);
                lin_divider3.setVisibility(View.VISIBLE);
            } else {
                llGeocode1.setVisibility(View.GONE);
                llGeocodeData1.setVisibility(View.GONE);
                llGeocode2.setVisibility(View.GONE);
                llGeocodeData2.setVisibility(View.GONE);
                lin_divider3.setVisibility(View.GONE);
            }
            if (value.contains("PTH")) {
                li_Type1.setVisibility(View.VISIBLE);
                li_TypeData.setVisibility(View.VISIBLE);
                lin_divider4.setVisibility(View.VISIBLE);
            } else {
                li_Type1.setVisibility(View.GONE);
                li_TypeData.setVisibility(View.GONE);
                lin_divider4.setVisibility(View.GONE);
            }
            if (value.contains("PTD")) {
                li_TypeDetail1.setVisibility(View.VISIBLE);
                li_TypeDetailData1.setVisibility(View.VISIBLE);
                li_TypeDetail2.setVisibility(View.VISIBLE);
                li_TypeDetailData2.setVisibility(View.VISIBLE);
                lin_divider5.setVisibility(View.VISIBLE);
            } else {
                li_TypeDetail1.setVisibility(View.GONE);
                li_TypeDetailData1.setVisibility(View.GONE);
                li_TypeDetail2.setVisibility(View.GONE);
                li_TypeDetailData2.setVisibility(View.GONE);
                lin_divider5.setVisibility(View.GONE);
            }
            if (LoginSharedPref.getRouteType().equals("DO") || LoginSharedPref.getRouteType().equals("DL")) {
                cv_customer_settings.setVisibility(View.GONE);
            } else {
                cv_customer_settings.setVisibility(View.VISIBLE);
            }
            if (value.contains("SDD")) {
                String securitydeposit = customerDataModel.getEnable_cash_deposit();
                if ("Y".equals(securitydeposit)) {
                    tv_security_deposit.setText(getResources().getString(R.string.enable));

                } else {
                    tv_security_deposit.setText(getResources().getString(R.string.disable));

                }
            } else {
                ll_profile17.setVisibility(View.GONE);
                ll_profile18.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            cvCusItemList.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    cvCusItemList.startAnimation(fadeInAnimation);
                    Intent intent = new Intent(CustomerProfileActivity.this, CustomerItemListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);

                }
            });
            cvPromotionDetails.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    cvPromotionDetails.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(CustomerProfileActivity.this, PromotionListNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
            });
            cvAttatchmentCustomerProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    cvAttatchmentCustomerProfile.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(CustomerProfileActivity.this, CustomerAttachmentsActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
            });
            ivSendmail.setOnClickListener(view -> {
                if (customerDataModel.getCus_Email().trim().length() > 0) {
                    Intent intent = new Intent(Intent.ACTION_SEND);
                    intent.setType("message/rfc822");
                    intent.putExtra(Intent.EXTRA_EMAIL, new String[]{customerDataModel.getCus_Email()});
                    intent.putExtra(Intent.EXTRA_SUBJECT, "Any subject if you want");
                    intent.setPackage("com.google.android.gm");
                    if (intent.resolveActivity(getPackageManager()) != null)
                        startActivity(intent);
                    else
                        Toast.makeText(this, getResources().getString(R.string.gmail_app_is_not_installed), Toast.LENGTH_SHORT).show();
                }
            });
            ivWhatsappIcon.setOnClickListener(view -> {
                if (customerDataModel.getCus_Phone().trim().length() > 0) {
                    Uri uri = Uri.parse("smsto:" + tvWhatsapp.getText().toString());
                    Intent i = new Intent(Intent.ACTION_SENDTO, uri);
                    i.setPackage("com.whatsapp");
                    startActivity(Intent.createChooser(i, ""));
                }
            });
            ivCall.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    callPhoneNumber();
                }
            });
            ivLocate.setOnClickListener(view -> {
                if (!customerDataModel.getCus_GeoCode().equals("")) {

                    //String uri = String.format(Locale.ENGLISH, "geo:0,0?q=Danat Al Ain Resort al salam street abu dhabi", tvCsAddress.toString());
                    String uri = "http://maps.google.com/maps?q=loc:" + customerDataModel.getCus_GeoCode() + " (" + tvCsAddress.getText().toString() + ")";
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                    startActivity(intent);

                }

            });
            CvSpclPricing.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(CustomerProfileActivity.this, SpecialPricingActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }
            });

            liCreditTc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (customerDataModel.getRcs_CusType().equals("CR") || customerDataModel.getRcs_CusType().equals("TC")) {
                        Intent intent = new Intent(CustomerProfileActivity.this, CreditTermsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        startActivity(intent);
                    } else {

                    }
                }
            });
            rlUpdateCustomer.setOnClickListener(v -> {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle(getResources().getString(R.string.Please_wait));
                        progressBar.setDescription(getResources().getString(R.string.resyncing_on_progress)); // Use setMessage if it's a ProgressDialog
                        progressBar.show();
                        progressFlag = true;
                    }

                    if (LoginSharedPref.getRouteType().equals("DO")) {
                        new CustomVolleyRequest.Builder()
                                .with(this)
                                .setUrl(URLNEW + CustomerMasterPHP)
                                .setListener(this)
                                .setKeys(CustomerMasterRequestKeys)
                                .setValues(new String[]{
                                        createCustIDJson(customer_id), LoginSharedPref.getUsrId()
                                })
                                .setTag(CustomerMasterTag)
                                .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                                .setLogfile(true)
                                .start();
                    } else {
                        new CustomVolleyRequest.Builder()
                                .with(this)
                                .setUrl(URLNEW + Constants.SelectCustomerSettingsPHP)
                                .setTag(SelectCustomerSettingsTag)
                                .setKeys(Constants.SelectCustomerSettingsRequestKeys)
                                .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id})
                                // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                                .setListener(this)
                                .setLogfile(true)
                                .start();
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.ok), "", SelectCustomerSettingsTag);
                }

            });
            ll_customer_settings_profile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(CustomerProfileActivity.this, CustomerSettingsActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);

                }
            });

            cv_security_deposit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    cv_security_deposit.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(CustomerProfileActivity.this, SecurityDepostHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("isPage", "customer");
                    startActivity(intent);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private String createCustIDJson(String cusid) {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        //for (int i = 0; i < data.size(); i++) {
        obj = new JSONObject();
        try {

            obj.put("CusID", cusid);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);
        //}
        return String.valueOf(jsonArray);
    }

//    public void downloadCustomer() {
//        CheckNetworkStatus status = new CheckNetworkStatus(this);
//        if (status.isConnected() != null) {
//            pbDownload.setDescription("Downloading customers...");
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URLNEW + CustomerMasterPHP)
//                    .setListener(this)
//                    .setKeys(CustomerMasterRequestKeys)
//                    .setValues(new String[]{
//                            createCustIDJson(cusId),LoginSharedPref.getUsrId()
//                    })
//                    .setTag(CustomerMasterTag)
//                    .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
//                    .setLogfile(true)
//                    .start();
//        } else {
//
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);
//
//        }
//
//    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        try {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
            if (requestCode == 101) {
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    callPhoneNumber();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public void callPhoneNumber() {
        try {
            if (Build.VERSION.SDK_INT > 22) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(CustomerProfileActivity.this, new String[]{
                            Manifest.permission.CALL_PHONE}, 101);
                    return;
                }
                if (customerDataModel.getCus_Phone().length() > 0) {
                    Intent callIntent = new Intent(Intent.ACTION_CALL);
                    callIntent.setData(Uri.parse("tel:" + tvCsPhone.getText().toString()));
                    startActivity(callIntent);
                }
            } else {
                if (customerDataModel.getCus_Phone().trim().length() > 0) {
                    Intent callIntent = new Intent(Intent.ACTION_CALL);
                    callIntent.setData(Uri.parse("tel:" + tvCsPhone.getText().toString()));
                    startActivity(callIntent);
                }
            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void getCustomerMapDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCusMapDetailPHP)
                    .setTag(GetCusMapDetailTag)
                    .setKeys(Constants.GetCusMapDetailRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.UserListTag);
        }
    }

    private void getCustomerMapHeaderData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerMapHeaderPHP)
                    .setTag(GetCustomerMapHeaderTag)
                    .setKeys(Constants.GetCustomerMapHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.UserListTag);
        }
    }
    private void getCustomerSpclPriceHeaderData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
//            if (!(isFinishing()) && !progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCusSplPriceHeaderPHP)
                    .setTag(GetCusSplPriceHeaderTag)
                    .setKeys(Constants.GetCusSplPriceHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", GetCusSplPriceHeaderTag);
        }
    }
    private void getCustomerSpclPriceDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCusSplPriceDetailPHP)
                    .setTag(GetCusSplPriceDetailTag)
                    .setKeys(Constants.GetCusSplPriceDetailRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", GetCusSplPriceDetailTag);
        }
    }
    private void getCustomerPromotionData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerPromotionsPHP)
                    .setTag(GetCustomerPromotionsTag)
                    .setKeys(Constants.GetCustomerPromotionsRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", GetCustomerPromotionsTag);
        }
    }
    private void getCustomerPromoQualificationData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerPromoQualificationPHP)
                    .setTag(GetCustomerPromoQualificationTag)
                    .setKeys(Constants.GetCustomerPromoQualificationKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", GetCustomerPromoQualificationTag);
        }
    }
    private void getCustomerPromoAssignmentData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerPromoAssignmentPHP)
                    .setTag(GetCustomerPromoAssignmentTag)
                    .setKeys(Constants.GetCustomerPromoAssignmentKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", GetCustomerPromoAssignmentTag);
        }
    }
    private void getCustomerPromoRangeData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerPromoRangePHP)
                    .setTag(GetCustomerPromoRangeTag)
                    .setKeys(Constants.GetCustomerPromoRangeKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", GetCustomerPromoRangeTag);
        }
    }

    public void customersequenceinsertion() {

        ArrayList<CustomerDataModel> list = CustomerTableAdapter.getAllRouteCustomersforseq();
        if (list.size() != 0) {
            ArrayList<CustomerSequenceDataModel> seqmodel = new ArrayList<>();
            int j=0;
            for (int i = 0; i < list.size(); i++) {
                CustomerSequenceDataModel model = new CustomerSequenceDataModel();
                model.setCusID(list.get(i).getCus_ID());
                if(list.get(i).getIsScheduled().equals("Y")) {
                    model.setSeqno(j + 1);
                    j=j+1;
                }
                else
                {
                    model.setSeqno(0);
                }
                seqmodel.add(model);

            }
            long k= CustomerSequenceTableAdapter.insertCustomerSequence(seqmodel);
        }
        finish();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case CustomerMasterTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
//                    finish();
                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CustomerTableAdapter.insertData(String.valueOf(resultArray));
                        } catch (JSONException e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog("Route customer php" + Constants.CustomerMasterPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }
                        }
                        customersequenceinsertion();

                    }
                    //downloadCustomerOrderType();
                }
                break;
                case SelectCustomerSettingsTag: {

                    if (response.contains(Constants.JSON_NO_DATA)) {
//                    if(progressBar.isShowing()){
//                        progressBar.dismiss();
//                    }
                        CustomerTableAdapter.deleteCustomerById(customer_id);
                        getCustomerMapHeaderData();
                    } else {
                        //CustomerTableAdapter.deleteCustomerData();
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CustomerTableAdapter.deleteCustomerById(customer_id);
                            CustomerTableAdapter.insertData(String.valueOf(resultArray));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
//                    if(progressBar.isShowing()){
//                        progressBar.dismiss();
//                    }
                        getCustomerMapHeaderData();

                    }

                }
                break;
                case GetCustomerMapHeaderTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCustomerMapHeaderPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

                        CusMapHeaderTableAdapter.deleteCusMapHeaderId(customer_id);
                        getCustomerMapDetailData();
                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CusMapHeaderTableAdapter.deleteCusMapHeaderId(customer_id);
                            CusMapHeaderTableAdapter.insertData(String.valueOf(resultArray));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        getCustomerMapDetailData();
                    }

                }
                break;
                case GetCusMapDetailTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCusMapDetailPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

//                    CusMapDetailTableAdapter.deleteCusMapHeader();
                        getCustomerSpclPriceHeaderData();
                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
//                        CusMapDetailTableAdapter.deleteCusMapHeader();
                            CusMapDetailTableAdapter.insertDataCusProfile(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        getCustomerSpclPriceHeaderData();
                    }
                }
                break;

                case GetCusSplPriceHeaderTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCusSplPriceHeaderPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

                        CusSpecialPriceHeaderTableAdapter.deleteCustomerItemsDataById(customer_id);
                        getCustomerSpclPriceDetailData();
                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CusSpecialPriceHeaderTableAdapter.deleteCustomerItemsDataById(customer_id);
                            CusSpecialPriceHeaderTableAdapter.insertDataCusProfile(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        getCustomerSpclPriceDetailData();
                    }
                }
                break;
                case GetCusSplPriceDetailTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCusSplPriceDetailPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

//                    CusSpecialPriceDetailTableAdapter.deleteCusMapHeader();
                        getCustomerPromotionData();
                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
//                        CusSpecialPriceDetailTableAdapter.deleteCusMapHeader();
                            CusSpecialPriceDetailTableAdapter.insertDataCusProfile(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        getCustomerPromotionData();
                    }
                }
                break;
                case GetCustomerPromotionsTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCustomerPromotionsPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

                        PromotionTableAdapter.deletePromotionDataById(customer_id);
                        getCustomerPromoQualificationData();
                    } else {
//
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            PromotionTableAdapter.deletePromotionDataById(customer_id);
                            PromotionTableAdapter.insertDataCusProfile(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        getCustomerPromoQualificationData();
                    }
                }
                break;
                case GetCustomerPromoQualificationTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCustomerPromoQualificationPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

//                    PromoQualificationTableAdapter.deletePromoQualificationData();
                        getCustomerPromoAssignmentData();
                    } else {

                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
//                        PromoQualificationTableAdapter.deletePromoQualificationData();
                            PromoQualificationTableAdapter.insertDataCusProfile(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        getCustomerPromoAssignmentData();
                    }
                }
                break;
                case GetCustomerPromoAssignmentTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCustomerPromoAssignmentPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

//                    PromoAssignmentTableAdapter.deletePromoAssignmentData();
                        getCustomerPromoRangeData();
                    } else {
//
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
//                        PromoAssignmentTableAdapter.deletePromoAssignmentData();
                            PromoAssignmentTableAdapter.insertDataCusProfile(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        getCustomerPromoRangeData();
                    }
                }
                break;
                case GetCustomerPromoRangeTag: {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetCustomerPromoRangePHP);
                        logFile.generateKeyValueLog("Response", response);
                    }

                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
//                    PromoRangeTableAdapter.deletePromoRangeData();
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.updated_successfully),
                                getResources().getString(R.string.ok), "", null);
                        initValuesToViews();
                    } else {

//                    PromoRangeTableAdapter.deletePromoRangeData();
                        PromoRangeTableAdapter.insertDataCusProfile(
                                CustomVolleyRequest.returnResponse(
                                        response,
                                        Constants.GetCustomerPromoRangeJson,
                                        Constants.JSON_ARRAY_RESULT
                                )
                        );

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.updated_successfully),
                                getResources().getString(R.string.ok), "", null);
                        initValuesToViews();
                    }
                }
                break;

                default:
                    break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetCustomerPromoRangeTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCustomerPromoRangePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == SelectCustomerSettingsTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelectCustomerSettingsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == GetCustomerPromoAssignmentTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCustomerPromoAssignmentPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == GetCustomerPromoQualificationTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCustomerPromoQualificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == GetCustomerPromotionsTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCustomerPromotionsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == GetCusSplPriceDetailTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCusSplPriceDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == GetCusSplPriceHeaderTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCusSplPriceHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == GetCusMapDetailTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCusMapDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == GetCustomerMapHeaderTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCustomerMapHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        if (tag == CustomerMasterTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.CustomerMasterPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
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
}
