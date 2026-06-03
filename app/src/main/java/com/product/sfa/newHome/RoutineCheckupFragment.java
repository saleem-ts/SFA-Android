package com.product.sfa.newHome;

import android.app.Dialog;
import android.content.Context;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartDayArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogRoundNew;

import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;


import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.RoutineCheckPHP;
import static com.product.sfa.utils.volley.Constants.RoutineCheckRequestKeys;
import static com.product.sfa.utils.volley.Constants.RoutineCheckTag;


public class RoutineCheckupFragment extends DialogFragment implements CustomAlertDialogRoundNew.OnAlertButtonClickListeners
        , CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    Context mContext;
    View view;
    TextView tvcancel;
    RecyclerView rvroutine_check;
    Button btnproceed;
    LanguageManager languageManager;
    RecyclerView.LayoutManager layoutManager;
    private RoutineCheckupAdapter startDayAdapter;
    ProgressBar progressBar;
    private ArrayList<StartDayArrayList> checkList = new ArrayList<>();
    private LogFile logFile;
    String[] name = {"Change arrangement", "Improve service","Extend timing","Introduce new brands", "Introduce useful offers"};
    String[] id = {"1", "2","3","4", "5"};


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_routine_checkup, container, false);
        try{

        cast(view);
        initRecyclerview();
//        dummydata();
        loaddata();
        action();
        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }

    private void dummydata() {
                for(int i=0;i< name.length;i++)
        {
            StartDayArrayList model = new StartDayArrayList();

            model.setRoutineCheckList(name[i]);
            model.setRtc_id(id[i]);
            model.setSelect(false);
            checkList.add(model); //saving data into arraylist

        }
        startDayAdapter.notifyDataSetChanged(); //notify to the adapater
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            // transparent background (so only CardView is visible)
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

            // set dialog width to 85% of screen width
            int width = (int) (requireContext().getResources().getDisplayMetrics().widthPixels * 0.95);
            dialog.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

    }

    private void initRecyclerview() {
        try{
        rvroutine_check = view.findViewById(R.id.rv_imageTaken);
        layoutManager = new androidx.recyclerview.widget.LinearLayoutManager(mContext);
        rvroutine_check.setLayoutManager(layoutManager);
        startDayAdapter = new RoutineCheckupAdapter(mContext, checkList);
        rvroutine_check.setAdapter(startDayAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    private void loaddata() {
        try{

//        rvroutine_check.setVisibility(View.VISIBLE); // hide initially
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + RoutineCheckPHP)
                    .setListener(this)
                    .setKeys(RoutineCheckRequestKeys)
                    .setValues(new String[]{getString(R.string.datakey)})
                    .setTag(RoutineCheckTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(mContext.getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];

        }

    }
    private void action() {
        try{
        tvcancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        btnproceed.setOnClickListener(v -> {

            // Generate JSON from the selected checklist
            String jsonToSend = getStartDayJson();

            // Check if any item was selected
            if (jsonToSend.equals("[]")) { // empty JSONArray
                customAlert(getString(R.string.complete_checkup));
            } else {
                // Pass JSON as a String extra to the next activity
//                Intent intent = new Intent(mContext, StartDayActivity.class); // replace with your target activity
//                intent.putExtra("selectedChecklistJson", jsonToSend);
//                startActivity(intent);
//                dismiss(); // close the dialog if needed
                StartDayFragment dialog = new StartDayFragment();
                Bundle bundle = new Bundle();
                bundle.putString("jsonToSend", jsonToSend);
                dialog.setArguments(bundle);
                dialog.show(requireActivity().getSupportFragmentManager(), "AddItemDetail");
                dismiss();
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }
    private void customAlert(String desc) {
        new CustomAlertDialogRoundNew.Builder()
                .with(mContext)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListenersnew(this)   // This fragment must implement the listener
                .setTag("Mandatory")
                .show();
    }

    private String getStartDayJson() {
        JSONArray jsonArray = new JSONArray();
        JSONObject obj;
        for(int i = 0; i < checkList.size(); i++){
            if(checkList.get(i).getSelect()){
                obj = new JSONObject();
                try {
                    obj.put("rtcID",checkList.get(i).getRtc_id());
                }catch (Exception e){
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        return String.valueOf(jsonArray);

    }

    private void cast(View view) {
        btnproceed = view.findViewById(R.id.btn_proceed_return_promotion);
        tvcancel = view.findViewById(R.id.tv_cancel);
        progressBar= new ProgressBar(mContext);
        languageManager= new LanguageManager(mContext);

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        if(tag == RoutineCheckTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.RoutineCheckPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.RoutineCheckJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                  checkList.clear();
                  for (int i = 0; i < res.length; i++) {
                        StartDayArrayList model = new StartDayArrayList();
                        model.setRtc_id(res[i][0]);
                        if(languageManager.getLang().equals("en")) {
                            model.setRoutineCheckList(res[i][1]);
                        }else if(languageManager.getLang().equals("ar")){
                            model.setRoutineCheckList(res[i][2]);
                        }
                        model.setSelect(false);
                        checkList.add(model);
                    }

                    startDayAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.RoutineCheckPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    public void closeSelf() {
        if (getActivity() != null) {
            getActivity().getSupportFragmentManager().popBackStack();
        }
    }




}