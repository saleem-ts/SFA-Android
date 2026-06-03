package com.product.sfa;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.OverRideDataTable;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;


public class OverRideNewFragment extends DialogFragmentChild {

    Button btCancel, btConfirm;
    TextView tvKeyText,tvId,tvCusName,tvOverRideType,tvKey;
    EditText etPassword;
    View view;
    Context mContext;
    ImageView btRefresh, ivCopy;
    int feature;
    String customer_id,customer_code,customer_name ,transaction_count , start_type,key,customer_arabic,index,orderType,overridetype;
    CustomerStartListener listener;
    CustomerCreditListener listener2;
    VoidListener voidlistener;
    int irnd=0;
    String expirationnew="";
    LanguageManager languageManager;
    LinearLayout llCancel;


    String[] features;



    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }


    public void onStart() {
        super.onStart();
        try {


            listener = (CustomerStartListener) mContext;
        }
        catch (Exception ex)
        {

        }
        try {


            listener2 = (CustomerCreditListener) mContext;
        }
        catch (Exception ex)
        {

        }
        try {


            voidlistener = (VoidListener) mContext;
        }
        catch (Exception ex)
        {

        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // 👇 bottom position
                window.setGravity(Gravity.BOTTOM);

                // 👇 slide animation
                window.setWindowAnimations(R.style.BottomDialogAnimation);

                // 👇 DULL EFFECT (Dimming)
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.7f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
            }
        }
    }




    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerVisitStatusTableAdapter.init(mContext);
        ReasonTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {
            customer_id = bundle.getString("customer_id");
            customer_code = bundle.getString("customer_code");
            customer_name = bundle.getString("customer_name");
            transaction_count = bundle.getString("transaction_count");
            start_type = bundle.getString("start_type");
            customer_arabic = bundle.getString("customer_arabic");
            orderType = bundle.getString("orderType");
            index = bundle.getString("index");
            features = start_type.split(",");
        }

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("customer_code", customer_code);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_count", transaction_count);
        outState.putString("start_type", start_type);
        outState.putString("customer_arabic", customer_arabic);
        outState.putString("orderType", orderType);
        outState.putString("index", index);
        features = start_type.split(",");
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_over_ride_new, container, false);
        tvId = view.findViewById(R.id.tv_id_override);
        OverRideDataTable.init(mContext);
        ReasonTableAdapter.init(mContext);
        CustomerVisitStatusTableAdapter.init(mContext);
        tvCusName = view.findViewById(R.id.tv_cus_name_overide);
        tvOverRideType = view.findViewById(R.id.tv_type_override);
        tvKey = view.findViewById(R.id.tv_key_override);
        etPassword = view.findViewById(R.id.et_password_override);
        btCancel = view.findViewById(R.id.btn_cancel_override);
        btConfirm = view.findViewById(R.id.btn_confirm_override);
//        btRefresh = view.findViewById(R.id.btn_refresh_override);
        tvKeyText = view.findViewById(R.id.tv_key);
        ivCopy = view.findViewById(R.id.iv_copy_settings);
        llCancel = view.findViewById(R.id.ll_cancel);



        overridetype=start_type;
        //tvId.setText(customer_id);
//        tvId.setText(getResources().getString(R.string.Customer_Code)+customer_code);
        tvCusName.setText(customer_code);

        if(languageManager.getLang().equals("en")) {
            //tvCusName.setText(customer_name);
//            tvCusName.setText(getResources().getString(R.string.Customer_Name)+customer_name);
            tvId.setText(customer_name);
        }
        else {
            //tvCusName.setText(customer_arabic);
            tvId.setText(customer_arabic);
        }

        if(start_type.equals("G"))
        {
            tvOverRideType.setText(getResources().getString(R.string.Geo_Fencing));
            feature=11;//Geo
        }
        if(start_type.equals("M"))
        {
            tvOverRideType.setText(getResources().getString(R.string.Manual_Selection));
            feature=17;//Manual Selection
        }
        if(start_type.equals("B"))
        {
            tvOverRideType.setText(getResources().getString(R.string.Barcode_Scanning));
            feature=13;//Barcode Selection
        }
        if(start_type.equals("CreditLimit"))
        {
            tvOverRideType.setText(getResources().getString(R.string.Credit_Limit_Amount));
            feature=19;//Credit Limit Amount
        }
        if(start_type.equals("CreditDays"))
        {
            tvOverRideType.setText(getResources().getString(R.string.Credit_Days));
            feature=23;//Credit Days
        }
        if(start_type.equals("Void"))
        {
            tvOverRideType.setText(getResources().getString(R.string.Void));
            feature=29;//Void
        }

        if(start_type.equals("Invoice Count"))
        {
            tvOverRideType.setText(getResources().getString(R.string.Invoice_Count));
            feature=33;//Void
        }

        if(start_type.equals("CreditDays, CreditLimit"))
        {
            start_type ="Credit Limit Amount & Credit Days";
            tvOverRideType.setText(getResources().getString(R.string.CreditDays_Credit_Limit_Amount));
            feature=35;//Credit Days, CreditLimit
        }
        if(start_type.equals("Invoice Count, CreditDays, CreditLimit"))
        {
            start_type ="Credit Limit Amount,Credit Days & Invoice Count";
            tvOverRideType.setText(getResources().getString(R.string.CreditDays_Credit_Limit_Amount_invoice));
            feature=37;//Credit Limit Amount,Credit Days & Invoice Count
        }
        if(start_type.equals("Invoice Count, CreditDays"))
        {
            start_type ="Credit Days & Invoice Count";
            tvOverRideType.setText(getResources().getString(R.string.CreditDays_Credit_invoice));
            feature=39;//Credit Days & Invoice Count
        }
        if(start_type.equals("Invoice Count, CreditLimit"))
        {
            start_type ="Credit Limit Amount & Invoice Count";
            tvOverRideType.setText(getResources().getString(R.string.invoice_Credit_Limit_Amount));
            feature=41;//Credit Limit Amount & Invoice Count
        }



        key=GenerateKey(feature);//"212730";
        //String p=GeneratePassword(key,10);


        tvKey.setText(key);


        btCancel.setOnClickListener(view -> dismiss());
        btConfirm.setOnClickListener(v -> {
            try {

                Calendar calendar = Calendar.getInstance();
                Date currentTime = calendar.getTime();
                //int current = (currentTime.getHours() % 10) * 100 + currentTime.getMinutes();
                int current = (currentTime.getHours() * 60) + currentTime.getMinutes();
                int expiration = GetExpirationTime(key);
                //String p= GeneratePassword(key,10);

                Calendar calendar1 = Calendar.getInstance();
                long TimeVariable1 = calendar1.getTimeInMillis();

                String p1 = GeneratePassword2(Long.parseLong(LoginSharedPref.getRouteId()), Long.parseLong(customer_id), 1,
                        tvKey.getText().toString().trim(), 10, etPassword.getText().toString().trim(), feature);

                String s = "0";
                if (etPassword.getText().toString().length() != 0) {
                    s = etPassword.getText().toString();
                } else {
                    s = "0";
                }
                //boolean t=checkExpired(current);
                if (Integer.parseInt(s.trim().toString()) != Integer.parseInt(p1.trim().toString())) {
                    //Toast.makeText(getActivity(), getResources().getString(R.string.Incorrect_Password) +"-"+ p1, Toast.LENGTH_SHORT).show();
                    Toast.makeText(getActivity(), getResources().getString(R.string.Incorrect_Password), Toast.LENGTH_SHORT).show();
                }


                //else if(current > expiration && checkExpired(current)) {
                else if (current > (Integer.parseInt(expirationnew) * irnd)) {
                    Toast.makeText(getActivity(), getResources().getString(R.string.Password_Expired), Toast.LENGTH_SHORT).show();
                } else {
                    if (start_type.equals("S")) {
                        notScheduleStarting();
                    } else if (start_type.equals("M") || start_type.equals("B") || start_type.equals("G")) {
                        manualStarting(tvKey.getText().toString().trim(),etPassword.getText().toString().trim());
                    } else if (start_type.equals("Credit Limit Amount,Credit Days & Invoice Count") ||start_type.equals("Credit Days & Invoice Count") ||
                            start_type.equals("Credit Limit Amount & Invoice Count") || start_type.equals("Credit Limit Amount & Credit Days")||
                            start_type.equals("CreditLimit") || start_type.equals("CreditDays") ||
                            start_type.equals("Invoice Count") ) {
                        OverRideDataTable.insertData(customer_code,customer_name,start_type,key,etPassword.getText().toString());
                        listener2.ContinueCollectionDetail(customer_id,tvKey.getText().toString().trim(),etPassword.getText().toString().trim(),start_type,orderType,overridetype);
                        dismiss();
                        //Toast.makeText(getActivity(), "Success", Toast.LENGTH_SHORT).show();
                    } else if (start_type.equals("Void")) {
                        voidlistener.callVoidPhpNew(Integer.parseInt(index),tvKey.getText().toString().trim(),etPassword.getText().toString().trim());
                        dismiss();
                    }
                }
            }
            catch (Exception ex)
            {
                if (etPassword.getText().toString().length() != 0) {
                    Toast.makeText(getActivity(), getResources().getString(R.string.Incorrect_Password), Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Toast.makeText(getActivity(), getResources().getString(R.string.Please_enter_password), Toast.LENGTH_SHORT).show();
                }
            }
        });
//        btRefresh.setOnClickListener(v -> {
//            etPassword.setText("");
//            key=GenerateKey(feature);//"212730";
//            //String p=GeneratePassword(key,10);
//            tvKey.setText(key);
//        });


        ivCopy.setOnClickListener(v -> {

            // Code to Copy the content of Text View to the Clip board.
            ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("simple text", tvKey.getText());
            clipboard.setPrimaryClip(clip);
            Toast.makeText(getActivity(), "Key  Copied",
                    Toast.LENGTH_LONG).show();
        });

        llCancel.setOnClickListener(v -> {
            dismiss();
        });

        return view;
    }

    public Boolean checkExpired(int current)
    {
        if(current==950 || current==951 || current==952 || current==953 || current==954 || current==955
                || current==956 || current==957 || current==958 || current==959 || current==150
                || current==151 || current==152 || current==153 || current==154 || current==155
                || current==156 || current==157 || current==158 || current==159
                || current==350
                || current==351 || current==352 || current==353 || current==354 || current==355
                || current==356 || current==357 || current==358 || current==359)
        {
            return false;
        }
        return true;
    }
    public void notScheduleStarting() {
//            ArrayList<ReasonModel> reasonData = new ArrayList<>();

        ArrayList<ReasonModel> model2 = new ArrayList<>();
        ReasonModel data2 = new ReasonModel();
        data2.setId("");
        data2.setReason("");
        model2.add(data2);

        int Tcount = Integer.parseInt(transaction_count) + 1;
        String transactionId = customer_id +
                DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;

        String unScheduledReasonId = CustomerVisitStatusTableAdapter.getCusUnschStartReasonId(transactionId);
        ArrayList<ReasonModel> model = new ArrayList<>();
        ReasonModel data = new ReasonModel();
        data.setId(unScheduledReasonId);
        data.setReason(ReasonTableAdapter.getSingleReasonName(unScheduledReasonId));
        model.add(data);

        listener.StartSuccessful(customer_id, transactionId, "M", model,"","",model2);
        dismiss();

    }

    public void manualStarting(String key,String pass) {
//        ArrayList<ReasonModel> reasonData = new ArrayList<>();
        int Tcount = Integer.parseInt(transaction_count) + 1;
        String transactionId = customer_id +
                DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;

        ArrayList<ReasonModel> model2 = new ArrayList<>();
        ReasonModel data2 = new ReasonModel();
        data2.setId("");
        data2.setReason("");
        model2.add(data2);

        String unScheduledReasonId = CustomerVisitStatusTableAdapter.getCusUnschStartReasonId(transactionId);
        ArrayList<ReasonModel> model = new ArrayList<>();
        ReasonModel data = new ReasonModel();
        data.setId(unScheduledReasonId);
        data.setReason(ReasonTableAdapter.getSingleReasonName(unScheduledReasonId));
        model.add(data);

        if(LoginSharedPref.getEnforceScheduleVisit().equals("Y")){
            listener.StartSuccessful(customer_id, transactionId, "UP", model,key,pass,model2);
        }
        else {
            listener.StartSuccessful(customer_id, transactionId, "M", model, key, pass,model2);
        }
        dismiss();

    }
    public  int GetExpirationTime(String key)//password, int shifter)
    {
        String tmp = ""+key.charAt(1) + key.charAt(2) + key.charAt(4);
        return Integer.parseInt(tmp);
    }

    public  String GeneratePassword2(long RouteCode, long CustomerCode, int CompanyCode,String key,int validityPeriod,String password, int Feature)
    {

        /*
        long CustomerVar = CustomerCode;
        if (CustomerVar == 0) CustomerVar = 1;
        CustomerVar *= (RouteCode * 33);
        String CustomerVariable = String.valueOf((CustomerVar / TimeVariable));
        String FeatureVariable = String.valueOf((long)(TimeVariable / (Feature * 100 + CompanyCode)));
        CustomerVariable = CustomerVariable.substring(CustomerVariable.length()-1);
        FeatureVariable = FeatureVariable.substring(FeatureVariable.length()-1);
        Random rnd = new Random();
        int irnd = rnd.nextInt((10 - 2)) + 2;
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MINUTE, validityPeriod);
        Date DateTime1 = calendar.getTime();
        String expiration = String.valueOf(((DateTime1.getHours() * 60 + DateTime1.getMinutes()) / irnd));
        expiration = String.format("%03d", Long.parseLong(expiration));
        String key = String.valueOf(irnd) + "" + FeatureVariable + "" + expiration + "" + CustomerVariable;
        return key;
        */
        long CustomerVar = CustomerCode;
        if (CustomerVar == 0) CustomerVar = 1;
        CustomerVar *= (RouteCode * 33);
        String CustomerVariable = String.valueOf((CustomerVar / Long.parseLong(key)));
        String FeatureVariable = String.valueOf(Long.parseLong(String.valueOf((Long.parseLong(key)) / (feature * 100 + CompanyCode))));



        CustomerVariable = CustomerVariable.substring(CustomerVariable.length() - 1);
        FeatureVariable = FeatureVariable.substring(FeatureVariable.length() - 1);

        irnd = Integer.parseInt(""+password.charAt(0));

        expirationnew = password.substring(2,5);

        String skey = String.valueOf(irnd) + FeatureVariable + expirationnew + CustomerVariable;
        return skey;
    }
    public  String GeneratePassword(String key, int validityPeriod) //, int shifter, int feature)
    {
        //return "";

        //get the base position where we will put each char
        //if (shifter == 0) shifter = rnd.Next(1, 5);

        //the shifter is always the first char of the password
        String password = ""; //shifter.ToString() + "XXXXX";
        String tmp = "";

        tmp = tmp + Minimize(key);
        tmp = tmp + Minimize(key.substring(0,3));
        tmp = tmp + Minimize(String.valueOf(Integer.parseInt(key) / 2));

        password = tmp;
        return password;
    }

    /* reduce the 3 digit part of the key to one digit */
    private  int Minimize(String key)
    {
        int tmp = 0;
        for (int i = 0; i < key.length(); i++)
        {
            tmp += Integer.parseInt(String.valueOf(key.charAt(i)));
        }

        if (tmp > 99)
            return Minimize(String.valueOf(tmp));
        if (tmp < 10)
            return (tmp += 30);
        else
            return tmp;
    }

    public  String GenerateKey(int Feature)  {
        int validityPeriod = 10;
        int n = 0;
        String key="";




        //long TimeVariable = System.DateTime.Now.Ticks;
        //long CustomerVar = MtsApplication.DbCustomer.CustomerNumber;
        //if (CustomerVar == 0) CustomerVar = 1;
        //string CustomerVariable = ((long)(TimeVariable / CustomerVar)).ToString();
        //string FeatureVariable = ((long)(TimeVariable / Feature)).ToString();
        //string CompanyVariable = ((long)(TimeVariable / System.DateTime.Now.Day / MtsApplication.CompanyCode)).ToString();

        Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        //Returns current time in millis
        long TimeVariable = calendar.getTimeInMillis();

        long CustomerVar = Long.parseLong(customer_id);
        //long CustomerVar = Long.parseLong("12");
        if (CustomerVar == 0) CustomerVar = 1;
        String CustomerVariable = String.valueOf((TimeVariable / CustomerVar));
        String FeatureVariable =  String.valueOf((TimeVariable / Feature));
        String CompanyVariable =  String.valueOf((TimeVariable / day/1));

        //CustomerVariable = CustomerVariable.Substring(CustomerVariable.Length - 1, 1);
        //FeatureVariable = FeatureVariable.Substring(FeatureVariable.Length - 1, 1);
        //CompanyVariable = CompanyVariable.Substring(CompanyVariable.Length - 1, 1);

        CustomerVariable = CustomerVariable.substring(CustomerVariable.length()-1);
        FeatureVariable = FeatureVariable.substring(FeatureVariable.length()-1);
        CompanyVariable = CompanyVariable.substring(CompanyVariable.length()-1);


        //get the expiration time of the password
        //DateTime expirationTime = System.DateTime.Now.AddMinutes(validityPeriod);
        calendar.add(Calendar.MINUTE, validityPeriod);

        //Calendar calendar = Calendar.getInstance();
        Date DateTimeAfterValidityPeriod = calendar.getTime();

        //set the expiration time in a 3 char digit [hmm]
        //string expiration = ((expirationTime.Hour % 10) * 100 + expirationTime.Minute).ToString();
        String expiration = String.valueOf((DateTimeAfterValidityPeriod.getHours() % 10) * 100 + DateTimeAfterValidityPeriod.getMinutes());

        //expiration = expiration.PadLeft(3, '0');
        expiration = String.format(Locale.US,"%03d", Integer.parseInt(expiration));
        //key = CustomerVariable + expiration[0].ToString() + expiration[1].ToString() + FeatureVariable + expiration[2].ToString() + CompanyVariable;
        key = CustomerVariable + expiration.charAt(0) + expiration.charAt(1) + FeatureVariable + expiration.charAt(2) + CompanyVariable;

        //String myTime = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM);
        SimpleDateFormat df = new SimpleDateFormat("HH:mm");
        Date d = DateTimeAfterValidityPeriod;
        Calendar cal = Calendar.getInstance();
        cal.setTime(d);
        //cal.add(Calendar.MINUTE, 10);
        String newTime = df.format(cal.getTime());
        tvKeyText.setText(getResources().getString(R.string.Key_)+" "+newTime+")");
        return key;

    }
}