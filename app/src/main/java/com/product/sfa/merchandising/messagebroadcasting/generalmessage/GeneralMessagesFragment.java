package com.product.sfa.merchandising.messagebroadcasting.generalmessage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.product.sfa.R;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.sqlite.adapter.mechandising.MessageBroadcastingTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.MessagesBroadcastingDBModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class GeneralMessagesFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    View genMsgFragmentView;
    CardView sendBtn;
    EditText etGenMsg;
    String customer_id, transaction_id,pkey,headId,fromPage;
    public ProgressBar progressBar;
    Boolean isEdit;
    Context mContext;
    private LogFile logFile;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Override
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);
        if (menuVisible) {

             //   etGenMsg.setText("");


        }
    }

    public GeneralMessagesFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MessageBroadcastingTableAdapter.init(mContext);
        // cast();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        try {
            genMsgFragmentView = inflater.inflate(R.layout.fragment_general_messages, container, false);

            customer_id = getArguments().getString("customer_id");
            transaction_id = getArguments().getString("transaction_id");
            pkey = getArguments().getString("pkey");
            headId = getArguments().getString("headId");
            isEdit = getArguments().getBoolean("isEdit");
            fromPage = getArguments().getString("fromPage");
            progressBar = new ProgressBar(mContext);
            if (logFile == null)
                logFile = new LogFile(mContext);
            cast(genMsgFragmentView);
            if (isEdit) {
                getcustomerdata();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

        return genMsgFragmentView;
    }

    private void cast(View v) {
        try {
            new DismissKeyboard(getActivity(), v.findViewById(R.id.rel_main_gen_msg));
            sendBtn = v.findViewById(R.id.cv_btn_send_generalmsg);
            etGenMsg = v.findViewById(R.id.et_notes_capture);
            sendBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (etGenMsg.getText().length() > 0) {

                        callSubmitAlert();
                    } else {
                        Toast.makeText(mContext, getResources().getString(R.string.please_enter_message), Toast.LENGTH_SHORT).show();
                    }
                }
            });
            if (fromPage.equals("ah")) {
                etGenMsg.setFocusable(false);
                sendBtn.setVisibility(View.GONE);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getcustomerdata() {
        try {
            ArrayList<MessagesBroadcastingDBModel> model = MessageBroadcastingTableAdapter.getSingleUserData(pkey);
            etGenMsg.setText(model.get(0).getMessage());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }
    public void callSubmitAlert() {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle("")
                .setDescription(getResources().getString(R.string.Do_you_want_to_save))
                .setPositiveButtonText(getResources().getString(R.string.yes))
                .setNegativeButtonText(getResources().getString(R.string.no))
                .isCancelable(true)
                .setListener(this)
                .setTag("save")
                .show();
    }

    private void sendButtonPressed() {
        try {
            MessagesBroadcastingDBModel data = new MessagesBroadcastingDBModel();
            data.setMessage(etGenMsg.getText().toString());
            data.setCus_ID(customer_id);
            data.setTransaction_ID(transaction_id);
            data.setFlag("G");
            if (isEdit) {
                MessageBroadcastingTableAdapter.updateGeneralMsgStatus(data, pkey);
            } else {
                MessageBroadcastingTableAdapter.insertSingleGeneralComplaint(data);
            }

            etGenMsg.setText("");
            Toast.makeText(mContext, getResources().getString(R.string.general_msg_successfully_inserted), Toast.LENGTH_SHORT).show();
            if (getActivity() != null) {
                getActivity().finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void insertGeneralMsgToDB(MessagesBroadcastingDBModel data) {

        long id = MessageBroadcastingTableAdapter.insertSingleGeneralComplaint(data);

        Loggable.d("Inserted GenMsg id = " + id);

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            insertGeneralMsgPhpCall();
            clearUIData();
        } else {
            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            Loggable.d("No Network Connection");
        }
    }

    private void clearUIData() {
        etGenMsg.setText("");
    }

    private void insertGeneralMsgPhpCall() {
        try {
            ArrayList<MessagesBroadcastingDBModel> contactList = new ArrayList<>();
            contactList = MessageBroadcastingTableAdapter.getAllUserData("2");
            for (int i = 0; i < contactList.size(); i++) {

                String[] inputValues = new String[]{contactList.get(i).getCus_ID(), contactList.get(i).getUsr_ID(), contactList.get(i).getDph_ID(), contactList.get(i).getMessage(), getString(R.string.datakey)};
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(MyApplication.URL + Constants.insGenMsgPHP)
                        .setKeys(Constants.insGenMsgKeys)
                        .setValues(inputValues)
                        .setListener(this)
                        .setTag(Constants.insGenMsgTag)
                        .setSupplementary(contactList.get(i).getID())
                        .start();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == Constants.insGenMsgTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    Loggable.d("No Data available");
                    Toast.makeText(mContext, getResources().getString(R.string.no_data_available)
                            , Toast.LENGTH_SHORT).show();
                    clearUIData();
                } else {
                    try {
                        if (response.contains("Success")) {
                            Loggable.d("General Msg successfully inserted");
                            MessagesBroadcastingDBModel data = new MessagesBroadcastingDBModel();
                            data.setMsgStatus(Variables.DATA_IN_PHP_STATUS);
                            data.setID((int) supplementary);
                            int updStatus = MessageBroadcastingTableAdapter.updateGeneralMsgStatus(String.valueOf(supplementary));

                            if (updStatus > 0) {
                                Loggable.d("Gen Msg DB " + supplementary + " updated");
                            } else {
                                Loggable.d("Issue with Gen Msg DB, id = " + supplementary + " update");
                            }
                            clearUIData();
                            Toast.makeText(mContext, getResources().getString(R.string.general_msg_successfully_inserted),
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Loggable.d("General Msg insertion failed");
                            clearUIData();
                            Toast.makeText(mContext, getResources().getString(R.string.general_msg_insertion_failed), Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.insGenMsgPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                }
                progressBar.dismiss();

            } else {
                clearUIData();
                Loggable.d("Something went wrong");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(logFile != null){
            logFile.generateHeadLineLog( Constants.insGenMsgPHP);
            logFile.generateKeyValueLog("Response", errorMessage);
        }
        Loggable.d("The error in the request was : " + errorMessage + Constants.insGenMsgPHP);
        Toast.makeText(mContext, getResources().getString(R.string.The_error_in_the_request_was) + errorMessage + ", " + Constants.insGenMsgPHP, Toast.LENGTH_SHORT).show();
        clearUIData();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("save")) {
                sendButtonPressed();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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
}