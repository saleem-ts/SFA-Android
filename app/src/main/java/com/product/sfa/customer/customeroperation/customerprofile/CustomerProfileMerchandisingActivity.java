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
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;

import com.product.sfa.R;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;


public class CustomerProfileMerchandisingActivity extends AppCompact {

    Button btn_customer_icon;
    TextView tvCustomerType, tvCustomerId, tvCustomerName, tvCsName, tvCsMail, tvCsPhone, tvCsAddress, tvCsType, tvTotalCredit, tvNoOfInvoices, tvHoldStatus, tvGeocode, tvNewCusAttachment, tvVatCertLabel, tvTradeLiccenceLabel, tvStartDateTradeLicense, tvExpDateTradeLicense, tvOtherLabel, tvAttachedDocType, tvDocType, tvAttachVatCert, tvAttachTradeLicense, tvUpdateTradeLicense, tvStartDateTradeLicence, tvExpDate, tvAttachOthers;
    TextView tvActivityTitle, tvWhatsapp, tvUsedCredit, tvAvailableCredit, tvCreditDays, tvCustomerCategory, tvCusSelectionType, tvCusSelectionEnforcement;
    ImageView ivContact, ivMail, ivSendmail, ivPhone, ivCall, ivAddress, ivLocate, ivBack, ivWhatsapp, ivWhatsappIcon, ivPayArrow, ivAttach1, ivAttach2, ivAttach3, ivAttach4, ivCalender1, ivCalender2;
    CardView cvPromotionDetails, cvCusItemList, CvSpclPricing, cvTrade, cvVatCertAttachment, cvTradeLicenseAttach, cvTradeLicenseUpdate, cvStartDateNewCus, cvExpDateNewCus, cvOtherAttach,cvAttatchmentCustomerProfile;
    RelativeLayout rlTitle, rlBack;
    View albView;
    Uri uriVatCertificate, uriTradeLicense, uriOther;
    String vatCertificateName = "", tradeLicenseName = "", otherFileName = "";
    CustomerDataModel customerDataModel = new CustomerDataModel();
    String customer_id, transaction_id;
    LanguageManager languageManager;
    LinearLayout liCreditTc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerTableAdapter.init(this);
            TypeListTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_customer_profile_merchandising);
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
            throw new RuntimeException("No customerID has been send via intent");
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


            languageManager = new LanguageManager(this);

            new DismissKeyboard(this, findViewById(R.id.rl_customer_profile));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getString(R.string.customer_profile));
            customerDataModel = CustomerTableAdapter.getSingleRouteCustomers(customer_id);
            tvCsMail.setText(customerDataModel.getCus_Email());
            tvCsPhone.setText(customerDataModel.getCus_Phone());
            tvWhatsapp.setText(customerDataModel.getCus_Phone());
            tvCsAddress.setText(customerDataModel.getCus_Address());
            tvCustomerId.setText(customerDataModel.getCus_Code() + " - ");
            tvCusSelectionEnforcement.setText(customerDataModel.getCus_enforce_customerselection());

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
            //tvHoldStatus.setText(customerDataModel.getCus_hold());
            tvGeocode.setText(customerDataModel.getCus_GeoCode());

//        if (customerDataModel.getCustCategoryType().equals("NC")) {
//            // tvCustomerType.setText("Normal Customer");
//            tvCustomerType.setText(getResources().getText(R.string.Direct_Invoicing));
//        } else {
//            // tvCustomerType.setText("Order Delivery Customer");
//            tvCustomerType.setText(getResources().getText(R.string.Order_Delivery_Customer));
//        }
//        if (customerDataModel.getRcs_NoOfInvoice().equals("")) {
//            tvNoOfInvoices.setText("0");
//        } else {
//            tvNoOfInvoices.setText(customerDataModel.getRcs_NoOfInvoice());
//        }
//
//        if (customerDataModel.getRcs_CusType().equals("CR")) {
//            ivPayArrow.setVisibility(View.VISIBLE);
//        } else {
//            ivPayArrow.setVisibility(View.INVISIBLE);
//        }

            if (customerDataModel.getRcs_SelectionType().equals("G")) {
                tvCusSelectionType.setText(getResources().getString(R.string.Geo_Fencing));
            } else if (customerDataModel.getRcs_SelectionType().equals("M")) {
                tvCusSelectionType.setText(getResources().getString(R.string.Manual_Start));
            } else if (customerDataModel.getRcs_SelectionType().equals("B")) {
                tvCusSelectionType.setText(getResources().getString(R.string.Barcode));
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
                    Intent intent = new Intent(CustomerProfileMerchandisingActivity.this, CustomerItemListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }
            });
//        cvPromotionDetails.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(CustomerProfileMerchandisingActivity.this, PromotionListNewActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                startActivity(intent);
//            }
//        });
            cvAttatchmentCustomerProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(CustomerProfileMerchandisingActivity.this, CustomerAttachmentsActivity.class);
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
                        Toast.makeText(this, "Gmail App is not installed", Toast.LENGTH_SHORT).show();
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
//        CvSpclPricing.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(CustomerProfileMerchandisingActivity.this, SpecialPricingActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                startActivity(intent);
//            }
//        });

//        liCreditTc.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (customerDataModel.getRcs_CusType().equals("CR") || customerDataModel.getRcs_CusType().equals("TC")) {
//                    Intent intent = new Intent(CustomerProfileMerchandisingActivity.this, CreditTermsActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    startActivity(intent);
//                } else {
//
//                }
//            }
//        });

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
                    ActivityCompat.requestPermissions(CustomerProfileMerchandisingActivity.this, new String[]{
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
}
