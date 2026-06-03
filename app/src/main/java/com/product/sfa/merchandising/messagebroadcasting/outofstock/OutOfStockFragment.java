package com.product.sfa.merchandising.messagebroadcasting.outofstock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.messagebroadcasting.SelectItemDialogFragment;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.mechandising.MessageBroadcastingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.MessagesBroadcastingDBModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class OutOfStockFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, Serializable {

    private static final String INITIAL_INSERT_STATUS = "0";
    public Spinner spinner_outOfStock;
    View v;
    CardView btn_send,btn_share;
    EditText etMsg;
    TextView tvItemCount;
    RecyclerView rv_outOfStock;
    RelativeLayout rel_addbtn;
    OutOfStockAdaptor outOfStockAdapterRv;
    ArrayList<OutOfStockDBModel> outOfStockRvLists;
    ArrayList<OutOfStockDBModel> outOfStockSelectedLists;
    Context mContext;
    String customer_id, transaction_id, pkey, headId,fromPage;
    SelectItemDialogFragment dialogFragment;
    Boolean firstTime = true, isEdit;
    ProgressBar progressBar;
    private LogFile logFile;

    LinearLayout ll_rv;
    private Bitmap bitmap;

    public OutOfStockFragment() {
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        firstTime = false;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MessageBroadcastingTableAdapter.init(mContext);
        OutOfStockTableAdapter.init(mContext);
        CustomerTableAdapter.init(mContext);


    }

    @Override
    public void onResume() {
        super.onResume();
        try {

            LocalBroadcastManager.getInstance(getContext()).registerReceiver(aLBReceiver,
                    new IntentFilter("anEvent"));
            LocalBroadcastManager.getInstance(getContext()).registerReceiver(prdlist,
                    new IntentFilter("outofstock"));
            LocalBroadcastManager.getInstance(getContext()).registerReceiver(adapter,
                    new IntentFilter("outofstockAdapter"));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onDestroy() {
        try {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(aLBReceiver);
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(prdlist);
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(adapter);
            super.onDestroy();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);
        try {
            if (menuVisible) {
                if (!firstTime) {
                    etMsg.setText("");
                    outOfStockSelectedLists.clear();
                    tvItemCount.setText(String.valueOf(outOfStockSelectedLists.size()));
                    outOfStockAdapterRv.notifyDataSetChanged();
                }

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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        try {
            v = inflater.inflate(R.layout.fragment_out_of_stock, container, false);
            if (logFile == null)
                logFile = new LogFile(mContext);
            customer_id = getArguments().getString("customer_id");
            transaction_id = getArguments().getString("transaction_id");
            pkey = getArguments().getString("pkey");
            headId = getArguments().getString("headId");
            isEdit = getArguments().getBoolean("isEdit");
            fromPage = getArguments().getString("fromPage");
            cast(v);
            action();
            initRecyclerView();
            getAllItem();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
        return v;
    }


    public void cast(View v) {
        try {
            new DismissKeyboard(getActivity(), v.findViewById(R.id.rl_outofstock));
            rel_addbtn = v.findViewById(R.id.rl_select_items);
            tvItemCount = v.findViewById(R.id.tv_itemcount);
            rv_outOfStock = v.findViewById(R.id.rv_outOfStock);
            etMsg = v.findViewById(R.id.et_notes_capture);
            btn_send = v.findViewById(R.id.cv_btn_send_outofstock);
            btn_share = v.findViewById(R.id.cv_btn_share_outofstock);
            ll_rv = v.findViewById(R.id.ll_rv);
            progressBar = new ProgressBar(mContext);
            outOfStockRvLists = new ArrayList<>();
            outOfStockSelectedLists = new ArrayList<>();

            if (fromPage.equals("ah")) {
                rel_addbtn.setVisibility(View.GONE);
                etMsg.setFocusable(false);
                btn_share.setVisibility(View.GONE);
                btn_send.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getAllItem() {

//        ArrayList<CustomerProductsDataModel> prodData = CustomerProductsTableAdapter.getAllCustomerProducts(customer_id);
//        for (int i = 0; i < prodData.size(); i++) {
//            OutOfStockDBModel model = new OutOfStockDBModel();
//            model.setPrd_ID(prodData.get(i).getPrdID());
//            model.setPrd_Name(prodData.get(i).getPrdName());
//            model.setIsSelected("N");
//            model.setBrd_ID(prodData.get(i).getBrd_ID());
//            model.setBrd_Name(BrandTableAdapter.getSingleBrandName(prodData.get(i).getBrd_ID()));
//            model.setCat_ID(prodData.get(i).getCat_ID());
//            model.setCat_Name(CategoryTableAdapter.getSingleCategoryName(prodData.get(i).getCat_ID()));
//            model.setSct_ID(prodData.get(i).getSct_ID());
//            model.setSct_Name(SubCategoryTableAdapter.getSingleSubCategoryName(prodData.get(i).getSct_ID(),
//                    prodData.get(i).getCat_ID()));
//            model.setSct_code(SubCategoryTableAdapter.getSingleSubCategoryName(prodData.get(i).getSct_ID(),
//                    prodData.get(i).getCat_ID()));
//
//            outOfStockRvLists.add(model);
//        }
        try {
            if (isEdit) {
                ArrayList<MessagesBroadcastingDBModel> model = MessageBroadcastingTableAdapter.getSingleUserData(pkey);
                etMsg.setText(model.get(0).getMessage());
                ArrayList<OutOfStockDBModel> list = OutOfStockTableAdapter.getAllUserDataWithHeadID(headId);
                for (int i = 0; i < list.size(); i++) {
                    list.get(i).setIsSelected("Y");
                    outOfStockSelectedLists.add(list.get(i));
                }
                outOfStockAdapterRv.notifyDataSetChanged();
            }
            tvItemCount.setText(String.valueOf(outOfStockSelectedLists.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getSelectedItem() {
        try {
            outOfStockSelectedLists.clear();
            for (int i = 0; i < outOfStockRvLists.size(); i++) {
                OutOfStockDBModel model = outOfStockRvLists.get(i);
                if (model.getIsSelected().equals("Y")) {
                    outOfStockSelectedLists.add(model);
                }

            }
            tvItemCount.setText(String.valueOf(outOfStockSelectedLists.size()));
            outOfStockAdapterRv.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initRecyclerView() {
        try {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false);
            rv_outOfStock.setLayoutManager(linearLayoutManager);
            outOfStockAdapterRv = new OutOfStockAdaptor(outOfStockSelectedLists, mContext, fromPage);
            rv_outOfStock.setAdapter(outOfStockAdapterRv);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setRv_outOfStock() {
        ArrayList<OutOfStockDBModel> list = OutOfStockTableAdapter.getAllUserData(customer_id);
        for (int i = 0; i < list.size(); i++) {
            OutOfStockDBModel data = new OutOfStockDBModel();
            data.setPrd_Name(list.get(i).getPrd_Name());
            outOfStockRvLists.add(data);
        }
        outOfStockAdapterRv.notifyDataSetChanged();

    }

    public void action() {
        try {
            rel_addbtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(mContext, OutOfStockProductListActivity.class);
                    intent.putExtra("item_list", outOfStockSelectedLists);
                    intent.putExtra("customer_id", customer_id);
                    mContext.startActivity(intent);
//                dialogFragment = new SelectItemDialogFragment();
//                Bundle bundle = new Bundle();
//                bundle.putSerializable("item_list", outOfStockRvLists);
//                dialogFragment.setArguments(bundle);
//                dialogFragment.show(getActivity().getSupportFragmentManager(), "AlertCustomerStart");
                }
            });

            btn_send.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    checkIfDataEntered("save");
                }
            });

            btn_share.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    checkIfDataEntered("share");

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }


    private void checkIfDataEntered(String tag) {
        try {
            if (etMsg.getText().toString().trim().equals("")) {
                Toast.makeText(getContext(), getResources().getString(R.string.Please_enter_remark), Toast.LENGTH_SHORT).show();
            } else if (outOfStockSelectedLists.size() == 0) {
                Toast.makeText(getContext(), getResources().getString(R.string.please_select_items), Toast.LENGTH_SHORT).show();
            } else {
                new CustomAlertDialog.Builder()
                        .with(mContext)
                        .setTitle("")
                        .setDescription(getResources().getString(R.string.Do_you_want_to_save))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .isCancelable(true)
                        .setListener(this)
                        .setTag(tag)
                        .show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }

    public void saveData(String tag) {
        try {
            long headid = 0;
            if (tag.equals("share")) {
                createPdf();
            }
            MessagesBroadcastingDBModel model = new MessagesBroadcastingDBModel();
            model.setMessage(etMsg.getText().toString());
            model.setCus_ID(customer_id);
            model.setTransaction_ID(transaction_id);
            model.setFlag("O");
            if (isEdit) {
                MessageBroadcastingTableAdapter.updateGeneralMsgStatus(model, pkey);
                headid = Long.valueOf(pkey);
            } else {
                headid = MessageBroadcastingTableAdapter.insertSingleGeneralComplaint(model);
            }


            if (headid > 0) {
                OutOfStockTableAdapter.deleteOneRecord(String.valueOf(headid));
                for (int i = 0; i < outOfStockSelectedLists.size(); i++) {
                    OutOfStockDBModel data = new OutOfStockDBModel();
                    data.setHead_ID(String.valueOf(headid));
                    data.setCus_ID(customer_id);
                    data.setPrd_ID(outOfStockSelectedLists.get(i).getPrd_ID());
                    data.setPrd_Name(outOfStockSelectedLists.get(i).getPrd_Name());
                    data.setSct_code(outOfStockSelectedLists.get(i).getSct_code());
                    data.setSct_Name(outOfStockSelectedLists.get(i).getSct_Name());
                    data.setBrd_Name(outOfStockSelectedLists.get(i).getBrd_Name());
                    data.setCat_Name(outOfStockSelectedLists.get(i).getCat_Name());
                    data.setPrd_code(outOfStockSelectedLists.get(i).getPrd_code());
                    OutOfStockTableAdapter.insertSingleOutOftStockMsg(data);

                }
                etMsg.setText("");
                outOfStockSelectedLists.clear();
                tvItemCount.setText(String.valueOf(outOfStockSelectedLists.size()));
                outOfStockAdapterRv.notifyDataSetChanged();
                if (tag.equals("save")) {
                    Toast.makeText(mContext, getResources().getString(R.string.out_of_stock_msg_successfully_inserted), Toast.LENGTH_SHORT).show();
                    if (getActivity() != null) {
                        getActivity().finish();
                    }
                } else {
                    sharePdf();
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    public void saveItemInList(SpinnerDataModel model) {
        try {

            boolean isExists = false;

            for (int i = 0; i < outOfStockRvLists.size(); i++) {
                if (outOfStockRvLists.get(i).getPrd_Name().equals(model.getName())) {
                    isExists = true;
                    break;
                }
            }

            if (isExists) {
                Loggable.d("Already exists");
                Toast.makeText(getContext(), getResources().getString(R.string.already_exists), Toast.LENGTH_SHORT).show();
            } else {

                saveOutOfStockMsg2DB();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }

    private void fetchOutOfStockItemsFromDB() {
        try {

            clearListFromAdapter();

            ArrayList<OutOfStockDBModel> list = OutOfStockTableAdapter.getAllUserData(customer_id);
            for (int i = 0; i < list.size(); i++) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_Name(list.get(i).getPrd_Name());
                outOfStockRvLists.add(data);
            }
            outOfStockAdapterRv.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void clearListFromAdapter() {
        if (outOfStockAdapterRv != null) {
            outOfStockRvLists.clear();
            outOfStockAdapterRv.notifyDataSetChanged();
        }
    }

    private void clearData() {
        if (etMsg.getText().length() > 0) {
            etMsg.setText("");
        }
        clearListFromAdapter();
    }

    private void saveOutOfStockMsg2DB() {
        try {

            OutOfStockDBModel data = new OutOfStockDBModel();
            int pos = spinner_outOfStock.getSelectedItemPosition();


            data.setCus_ID(customer_id);

            data.setDph_ID(StartEndDayProcessSharedPref.getUdpId());
            data.setUsr_ID(LoginSharedPref.getUsrId());

            data.setMsgStatus(INITIAL_INSERT_STATUS);
            if (etMsg.getText().length() > 0) {
                data.setMsgStatus(String.valueOf(etMsg.getText()));
            } else {
                data.setMsgStatus("");
            }

            long id = OutOfStockTableAdapter.insertSingleOutOftStockMsg(data);
            if (id > 0) {
                //Toast.makeText(mContext, "Enter Customer name",Toast.LENGTH_SHORT).show();
                Loggable.d("Out Of Stock prd inserted to DB " + id);

            } else {
                Loggable.d("Out Of Stock prd insertion issue");
                Toast.makeText(mContext, getResources().getString(R.string.out_of_stock_messsage_was_not_saved_offline), Toast.LENGTH_SHORT).show();
            }
            clearData();

            fetchOutOfStockItemsFromDB();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void saveOutOfStockWithFinalMsg() {

        ArrayList<OutOfStockDBModel> data = OutOfStockTableAdapter.getAllOutOfStockMsg(customer_id);
        Loggable.d("saveOutOfStockWithFinalMsg data count: " + data.size());
        for (int i = 0; i < data.size(); i++) {
            String enteredMsg = String.valueOf(etMsg.getText());
            String id = String.valueOf(data.get(i).getID());
            int stat = OutOfStockTableAdapter.updMsgToOutOfStockRows(enteredMsg, id);
            if (stat > 0) {
                Loggable.d("Msg inserted to id: " + id);
            } else {
                Loggable.d("issue while inserting to id: " + id);
            }
        }
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            //    insertHeaderDataPhpCall();
        } else {
            Toast.makeText(mContext, getResources().getString(R.string.Check_your_network), Toast.LENGTH_SHORT).show();
        }
    }

//    private void insertHeaderDataPhpCall() {
//        ArrayList<OutOfStockDBModel> data = OutOfStockTableAdapter.getAllUserData(customerId);
//        for (int i = 0; i < data.size(); i++) {
//            String[] inputValues = new String[]{data.get(i).getCus_ID(), data.get(i).getUsr_ID(), data.get(i).getDph_ID(), data.get(i).getMessage(), getString(R.string.datakey)};
//           Loggable.d(data.get(i).getCus_ID() +"\n"+  data.get(i).getUsr_ID()+"\n"+data.get(i).getDph_ID()+"\n"+ data.get(i).getMessage());
//            progressBar.show();
//            new CustomVolleyRequest.Builder()
//                    .with(mContext)
//                    .setUrl(URL + Constants.insOutOfStockHeaderPHP)
//                    .setKeys(Constants.insStockHeaderKeys)
//                    .setValues(inputValues)
//                    .setListener(this)
//                    .setTag(Constants.insStockHeaderTag)
//                    .setSupplementary((int)data.get(i).getID())
//                    .start();
//        }
//    }

//    private void insertOutOfStockDetailCall(int headerId) {
//
//
//        JSONArray jsonArray = new JSONArray();
//
//        try {
//            ArrayList<OutOfStockDBModel> data = OutOfStockTableAdapter.getAllUserDataWithHeadID(customerId, headerId);
//            Loggable.d(String.valueOf(data.size()));
//            for (int i = 0; i < data.size(); i++) {
//                JSONObject jObjectType = new JSONObject();
//                jObjectType.put("cohID", data.get(i).getHead_ID());
//                jObjectType.put("prdID", data.get(i).getPrd_ID());
//                jObjectType.put("Remarks", data.get(i).setMsgStatus());
//                jObjectType.put("UsrID", LoginSharedPref.getUserId());
//                Loggable.d( data.get(i).setMsgStatus());
//                jsonArray.put(jObjectType);
//            }
//            Loggable.d("json Array : " + jsonArray);
//            String[] inputValues = new String[]{String.valueOf(jsonArray), getString(R.string.datakey)};
//
//            new CustomVolleyRequest.Builder()
//                    .with(mContext)
//                    .setUrl(MyApplication.URL + Constants.insOutOfStockDetailPHP)
//                    .setKeys(Constants.insStockDetailKeys)
//                    .setValues(inputValues)
//                    .setListener(this)
//                    .setTag(Constants.insStockDetailTag)
//                    .setSupplementary(headerId)
//                    .start();
//
//        } catch (Exception e) {
//            throw new RuntimeException("Issue while creating json obj");
//        }
//
//    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == Constants.insStockHeaderTag) {
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (response.contains(Constants.JSON_NO_DATA)) {
                    Loggable.d("No Data available");
                    Toast.makeText(mContext, getResources().getString(R.string.No_data_available),
                            Toast.LENGTH_SHORT).show();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res1 = CustomVolleyRequest.returnResponse(response, Constants.insStockHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        Loggable.d(res1[0][1]);
                        if (res1[0][1].equals("Success")) {
                            OutOfStockDBModel data1 = new OutOfStockDBModel();
                            data1.setMsgStatus(Variables.DATA_IN_PHP_STATUS);
                            data1.setID(Integer.parseInt(String.valueOf(supplementary)));
                            data1.setHead_ID(res1[0][0]);
                            int headUpd = OutOfStockTableAdapter.updMsgToOutOfStockHeadId(data1);
                            if (headUpd > 0) {
                                Loggable.d("OutOfStock Msg DB " + supplementary + " updated" + response);
                            } else {
                                Loggable.d("Issue with OutOfStock Msg DB, id = " + supplementary + " update");
                            }

                            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
                            if (status.isConnected() != null) {
                                //     insertOutOfStockDetailCall(Integer.parseInt(res1[0][1]));
                            } else {
                                Toast.makeText(mContext, getResources().getString(R.string.Check_your_network),
                                        Toast.LENGTH_SHORT).show();
                            }

                        } else {
                            Loggable.d("OutOfStock Msg insertion failed");
                            Toast.makeText(mContext, getResources().getString(R.string.out_of_stock_msg_insertion_failed_saved_online), Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.insOutOfStockHeaderPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

            } else if (tag.equals(Constants.insStockDetailTag)) {
                Loggable.d("yy" + response);
                progressBar.dismiss();
                if (response.contains(Constants.JSON_NO_DATA)) {
                    Loggable.d("No Data available");
                    Toast.makeText(mContext, getResources().getString(R.string.No_data_available),
                            Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        if (response.contains("Success")) {
                            Loggable.d("OutOfStock Msg Detailed successfully inserted");

                            OutOfStockDBModel data = new OutOfStockDBModel();
                            data.setID(Integer.parseInt(String.valueOf(supplementary)));
                            // setting the status as '2' to indicate the detail php also successfull
                            data.setMsgStatus("2");

                            int updStatus = OutOfStockTableAdapter.updateOutOfStockMsgStatus(data);
                            if (updStatus > 0) {
                                Loggable.d("OutOfStock Msg detailed DB " + supplementary + " updated");

                            } else {
                                Loggable.d("Issue with OutOfStock Msg detailed DB, id = " + supplementary + " update");
                            }
                            Toast.makeText(mContext, getResources().getString(R.string.out_of_stock_msg_successfully_inserted),
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Loggable.d("OutOfStock Msg detailed insertion failed");
                            Toast.makeText(mContext, getResources().getString(R.string.out_of_stock_msg_insertion_failed_saved_online),
                                    Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.insOutOfStockDetailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            clearData();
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
        if (tag == Constants.insStockHeaderTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.insOutOfStockHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

            Loggable.d("The error in the request was : " + errorMessage + Constants.insOutOfStockHeaderPHP);
            Toast.makeText(mContext, getResources().getString(R.string.The_error_in_the_request_was) + errorMessage + ", " + Constants.insOutOfStockHeaderPHP, Toast.LENGTH_SHORT).show();
        } else if (tag == Constants.insStockDetailTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.insOutOfStockDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

            Loggable.d("The error in the request was : " + errorMessage + Constants.insStockDetailTag);
            Toast.makeText(mContext, getResources().getString(R.string.The_error_in_the_request_was) + errorMessage + ", " + Constants.insOutOfStockDetailPHP, Toast.LENGTH_SHORT).show();
        }
        clearData();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("save")) {
                saveData(String.valueOf(tag));
            } else if (String.valueOf(tag).equals("share")) {
                saveData(String.valueOf(tag));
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


    private BroadcastReceiver aLBReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            outOfStockRvLists = (ArrayList<OutOfStockDBModel>) intent.getSerializableExtra("item_list");

            getActivity().runOnUiThread(new Runnable() {
                public void run() {
                    getSelectedItem();

//                    outOfStockAdapterRv = new OutOfStockAdaptor(outOfStockSelectedLists, mContext);
//                    rv_outOfStock.setAdapter(outOfStockAdapterRv);
//                    outOfStockAdapterRv.notifyDataSetChanged();

                }
            });
        }
    };

    private BroadcastReceiver prdlist = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            outOfStockSelectedLists.clear();

            outOfStockSelectedLists.addAll((ArrayList<OutOfStockDBModel>) intent.getSerializableExtra("item_list"));

            getActivity().runOnUiThread(new Runnable() {
                public void run() {

                    tvItemCount.setText(String.valueOf(outOfStockSelectedLists.size()));
                    outOfStockAdapterRv.notifyDataSetChanged();

                }
            });
        }
    };

    private BroadcastReceiver adapter = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            getActivity().runOnUiThread(new Runnable() {
                public void run() {

                    tvItemCount.setText(String.valueOf(outOfStockSelectedLists.size()));
                    outOfStockAdapterRv.notifyDataSetChanged();

                }
            });
        }
    };


//    private JSONArray createJson(int headerId) {
//        ArrayList<OutOfStockDBModel> data = OutOfStockTableAdapter.getAllUserDataWithHeadID(customerId, headerId);
//        JSONObject obj;
//        JSONArray jsonArray = new JSONArray();
//        for (int i = 0; i < data.size(); i++) {
//            obj = new JSONObject();
//            try {
//                obj.put("cohID", data.get(i).getHead_ID());
//                obj.put("prdID", data.get(i).getPrd_ID());
//                obj.put("Remarks", data.get(i).getMessage());
//                obj.put("UsrID", LoginSharedPref.getUserId());
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//            jsonArray.put(obj);
//        }
//        return jsonArray;
//
//    }


    public void createPdf() {
        try {

            int pageNum = 1;
            Date c = Calendar.getInstance().getTime();
            SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy-hh-mm", Locale.ENGLISH);
            String formattedDate = df.format(c);
            File folder = new File(Environment.getExternalStorageDirectory().getPath()
                    + "/Merchandiser/", "Message");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            File PrevRoot = new File(Environment.getExternalStorageDirectory().getPath() +
                    "/Merchandiser/Message/Message.pdf");
            if (PrevRoot.exists()) {
                PrevRoot.delete();
            }
            try {
                final File file = new File(folder, "Message.pdf");
                file.createNewFile();

                FileOutputStream fOut = new FileOutputStream(file);
                PdfDocument document = new PdfDocument();
                PdfDocument.PageInfo pageInfo = new
                        PdfDocument.PageInfo.Builder(1000, 2000, pageNum).create();

                PdfDocument.Page page = document.startPage(pageInfo);
                Canvas canvas = page.getCanvas();

                Paint paint = new Paint();
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                paint.setTextSize(28.0f);
                canvas.drawText("Out of Stock", pageInfo.getPageWidth() / 2, 40, paint);

                paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
                paint.setTextSize(12.0f);
                canvas.drawText("(Message Broadcasting)", pageInfo.getPageWidth() / 2, 70, paint);

                paint.setTextAlign(Paint.Align.LEFT);
                paint.setTextSize(18.0f);
                SimpleDateFormat dfD = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
                String formattedDateD = dfD.format(c);
                canvas.drawText("Date : " + formattedDateD, 40, 160, paint);

                SimpleDateFormat dfT = new SimpleDateFormat("hh:mm:ss", Locale.ENGLISH);
                String formattedDateT = dfT.format(c);
                canvas.drawText("Time : " + formattedDateT, 40, 180, paint);
                canvas.drawText("User : " + LoginSharedPref.getUserName(), 40, 200, paint);
                canvas.drawText("Customer code : " + CustomerTableAdapter.getSingleCustomerCode(customer_id), 40, 220, paint);
                canvas.drawText("Customer : " + CustomerTableAdapter.getSingleCustomerName(customer_id), 40, 240, paint);


                paint.setTextSize(23.0f);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                canvas.drawText("Remark : ", 40, 300, paint);
                paint.setTextSize(20.0f);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
                String startCharacters = etMsg.getText().toString().substring(0, Math.min(etMsg.getText().toString().length(), 110));
                canvas.drawText(startCharacters, 40, 320, paint);
                if (etMsg.length() > 100) {
                    String endCharacters = etMsg.getText().toString().substring(111, Math.min(etMsg.getText().toString().length(), 120));
                    canvas.drawText(endCharacters, 40, 360, paint);
                }


                paint.setTextSize(23.0f);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                canvas.drawText("Products : ", 40, 400, paint);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));


                int y = 450;
                int noOfProductInPage = 9;
                for (int i = 0; i < outOfStockSelectedLists.size(); i++) {
                    if (i < 9) {
                        String str1 = outOfStockSelectedLists.get(i).getPrd_code() + " | " + outOfStockSelectedLists.get(i).getBrd_Name();
                        paint.setTextSize(20.0f);
                        canvas.drawText(str1, 40, y, paint);
                        String str2 = outOfStockSelectedLists.get(i).getPrd_Name();
                        paint.setTextSize(23.0f);
                        canvas.drawText(str2, 40, y + 40, paint);
                        String str3 = outOfStockSelectedLists.get(i).getCat_Name() + " | " + outOfStockSelectedLists.get(i).getSct_Name();
                        paint.setTextSize(20.0f);
                        canvas.drawText(str3, 40, y + 80, paint);
                        canvas.drawLine(20, y + 120, pageInfo.getPageWidth() - 20, y + 120, paint);
                        y = y + 180;
                        if (i == noOfProductInPage - 1) {
                            pageNum = pageNum + 1;
                            document.finishPage(page);
                            document.writeTo(fOut);
                        }
                    } else {

                        if (i == noOfProductInPage) {
                            noOfProductInPage = noOfProductInPage + 10;
                            y = 150;
                            pageInfo = new PdfDocument.PageInfo.Builder(1000, 2000, pageNum).create();
                            page = document.startPage(pageInfo);
                            canvas = page.getCanvas();

                        }

                        if (i < noOfProductInPage) {
                            String str1 = outOfStockSelectedLists.get(i).getPrd_code() + " | " + outOfStockSelectedLists.get(i).getBrd_Name();
                            paint.setTextSize(20.0f);
                            canvas.drawText(str1, 40, y, paint);
                            String str2 = outOfStockSelectedLists.get(i).getPrd_Name();
                            paint.setTextSize(23.0f);
                            canvas.drawText(str2, 40, y + 40, paint);
                            String str3 = outOfStockSelectedLists.get(i).getCat_Name() + " | " + outOfStockSelectedLists.get(i).getSct_Name();
                            paint.setTextSize(20.0f);
                            canvas.drawText(str3, 40, y + 80, paint);
                            canvas.drawLine(20, y + 120, pageInfo.getPageWidth() - 20, y + 120, paint);
                            y = y + 180;

                            if (i == noOfProductInPage - 1) {
                                pageNum = pageNum + 1;
                                document.finishPage(page);
                                document.writeTo(fOut);
                            }
                        }
                    }

                }


                document.finishPage(page);
                document.writeTo(fOut);
                document.close();

            } catch (IOException e) {
                Log.i("error", e.getLocalizedMessage());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }

//    public void demo() {
//        bitmap = LoadBitmap(ll_rv, ll_rv.getWidth(), ll_rv.getHeight());
//        createPdf();
//    }

//    private void createPdf() {
//        WindowManager windowManager = (WindowManager) mContext.getSystemService(Context.WINDOW_SERVICE);
//        DisplayMetrics displayMetrics = new DisplayMetrics();
//        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
//        float width = displayMetrics.widthPixels;
//        float height = displayMetrics.heightPixels;
//        int convertWidth = (int) width, convertHeight = (int) height;
//
//        Date c = Calendar.getInstance().getTime();
//        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy-hh-mm", Locale.ENGLISH);
//        String formattedDate = df.format(c);
//        File folder = new File(Environment.getExternalStorageDirectory().getPath()
//                + "/Merchandiser/", "MsgPdf");
//        if (!folder.exists()) {
//            folder.mkdirs();
//        }
//
//        File PrevRoot = new File(Environment.getExternalStorageDirectory().getPath()+
//                "/Merchandiser/LogFile/Message.pdf" );
//        if (PrevRoot.exists()) {
//            PrevRoot.delete();
//        }
//
//        try {
//            final File file = new File(folder, "Message.pdf");
//            file.createNewFile();
//
//            FileOutputStream fOut = new FileOutputStream(file);
//
//
//            PdfDocument document = new PdfDocument();
//            PdfDocument.PageInfo pageInfo = new
//                    PdfDocument.PageInfo.Builder(convertWidth, convertHeight, 1).create();
//
//            PdfDocument.Page page = document.startPage(pageInfo);
//
//            Canvas canvas = page.getCanvas();
//
//            Paint paint = new Paint();
//            canvas.drawPaint(paint);
//            bitmap = Bitmap.createScaledBitmap(bitmap, convertWidth, convertHeight, true);
//            canvas.drawBitmap(bitmap, 0, 0, null);
//
//            document.finishPage(page);
//            document.writeTo(fOut);
//            document.close();
//
//        } catch (IOException e) {
//            Log.i("error", e.getLocalizedMessage());
//        }
//    }


//    private Bitmap LoadBitmap(View v, int width, int height) {
//
//        Bitmap bitmap1 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
//        Canvas canvas = new Canvas(bitmap1);
//        v.draw(canvas);
//        return bitmap1;
//
//    }

    public void sharePdf() {
        try {

            StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
            StrictMode.setVmPolicy(builder.build());
            File file = new File(Environment.getExternalStorageDirectory().getPath() +
                    "/Merchandiser/Message/Message.pdf");
            if (!file.exists()) {
                Toast.makeText(mContext, getResources().getString(R.string.file_doesnot_exists), Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intentShare = new Intent(Intent.ACTION_SEND);
            intentShare.setType("application/pdf");
            intentShare.putExtra(Intent.EXTRA_STREAM, Uri.parse("file://" + file));
            startActivity(Intent.createChooser(intentShare, getResources().getString(R.string.share_the_file)));
            getActivity().finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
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