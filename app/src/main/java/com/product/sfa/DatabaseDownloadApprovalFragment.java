package com.product.sfa;

import android.app.Dialog;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;

import com.product.sfa.customer.customeroperation.startexitprocess.StartDayListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.SelDatabaseImportApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.SelDatabaseImportApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.SelDatabaseImportApprovalStatusTag;
import static com.product.sfa.utils.volley.ConstantsNew.CancelDatabaseImportJson;
import static com.product.sfa.utils.volley.ConstantsNew.CancelDatabaseImportKeys;
import static com.product.sfa.utils.volley.ConstantsNew.CancelDatabaseImportPHP;
import static com.product.sfa.utils.volley.ConstantsNew.CancelDatabaseImportTag;

public class DatabaseDownloadApprovalFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String TransID,isApproved="N",Date,Time,UdpID, dbUrl;
    public ProgressBar progressBar;
    StartDayListener listener;

    private LogFile logFile;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (StartDayListener) mContext;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.CENTER | Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        setCancelable(false);
        Bundle bundle = getArguments();

        TransID = bundle.getString("TransID","");
        view = inflater.inflate(R.layout.fragment_database_download_approval, container, false);

        cast(view);
        btConfirm.setAlpha(0.5f);
        btConfirm.setEnabled(false);
        listeners();
        return view;
    }

    private void cast(View view) {
        rlRefresh = view.findViewById(R.id.rl_refresh);
        tvApprovalName = view.findViewById(R.id.tv_approval);
        tvStatus = view.findViewById(R.id.tv_Status);
        btCancel = view.findViewById(R.id.btn_cancel);
        btConfirm = view.findViewById(R.id.btn_confirm);
        progressBar = new ProgressBar(mContext);


    }


    private void listeners() {
        btCancel.setOnClickListener(v -> {
            showAlertDialog("", mContext.getResources().getString(R.string.do_you_want_to_cancel_the_import),
                    getResources().getString(R.string.yes), getResources().getString(R.string.no),"cancel");
        });
        btConfirm.setOnClickListener(v -> {
            if(isApproved.equals("A")) {

                listener.importDatabase(dbUrl);
//                progressBar.setCancelable(false);
//                progressBar.setTitle(getResources().getString(R.string.Please_wait));
//                progressBar.setDescription("Downloading files");
//                progressBar.show();
//                Toast.makeText(mContext.getApplicationContext(),mContext.getResources().getString(R.string.your_download_is_in_progress), Toast.LENGTH_SHORT).show();

//                downloadDatabase(dbUrl, "SFAAPPDB.DB");
                dismiss();

            }
            if(isApproved.equals("R")){
                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.approval_has_been_denied),
                        mContext.getResources().getString(R.string.ok), "", "");
                dismiss();
            }
        });
        rlRefresh.setOnClickListener(v -> {
            getApprovalStatus();
        });

    }
    private void cancelDBImport() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + CancelDatabaseImportPHP)
                    .setTag(CancelDatabaseImportTag)
                    .setKeys(CancelDatabaseImportKeys)
                    .setValues(new String[]{TransID, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", CancelDatabaseImportTag);
        }
    }
    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + SelDatabaseImportApprovalStatusPHP)
                    .setTag(SelDatabaseImportApprovalStatusTag)
                    .setKeys(SelDatabaseImportApprovalStatusKeys)
                    .setValues(new String[]{TransID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", SelDatabaseImportApprovalStatusTag);
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }




    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("cancel")) {
            cancelDBImport();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.SelDatabaseImportApprovalStatusTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.something_went_wrong_please_try_again), mContext.getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelDatabaseImportApprovalStatusJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        for (int i = 0; i < res.length; i++) {
                            if (!res[i][0].equals("P")) {
                                btConfirm.setAlpha(1.0f);
                                btConfirm.setEnabled(true);
                                tvStatus.setText(mContext.getResources().getString(R.string.action_taken));
                                if (res[i][0].equals("R")) {
                                    isApproved = "R";
                                    showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.approval_has_been_denied),
                                            mContext.getResources().getString(R.string.ok), "", "");
                                    dismiss();
                                } else {
                                    isApproved = "A";
                                    Date = res[i][1];
                                    dbUrl = res[i][2];
                                    Log.d("DB_URL", "Database download URL: " + dbUrl);
                                }


                                break;
                            } else {
                                btConfirm.setAlpha(0.5f);
                                btConfirm.setEnabled(false);
                                isApproved = "N";
                                tvStatus.setText(R.string.Pending_Approval);
                            }
                        }

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.SelDatabaseImportApprovalStatusPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
        if (tag == CancelDatabaseImportTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.something_went_wrong_please_try_again), mContext.getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, CancelDatabaseImportJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        if (res[0][0].equals("1")) {
                            showAlertDialog("", getResources().getString(R.string.approval_was_cancelled_successfully),
                                    mContext.getResources().getString(R.string.ok), "", "");
                            dismiss();
                        } else {
                            showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.something_went_wrong_please_try_again), mContext.getResources().getString(R.string.ok), "", "");
                        }
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(CancelDatabaseImportPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == Constants.SelDatabaseImportApprovalStatusTag) {
            showAlertDialog(mContext.getResources().getString(R.string.alert), errorMessage, mContext.getResources().getString(R.string.try_again), mContext.getResources().getString(R.string.Discard),Constants.SelDatabaseImportApprovalStatusTag);
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelDatabaseImportApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

        }
    }
//    private void downloadDatabase(String fileUrl, String fileName) {
//        OkHttpClient client = new OkHttpClient();
//
//        Request request = new Request.Builder()
//                .url(fileUrl)
//                .build();
//
//        client.newCall(request).enqueue(new Callback() {
//            @Override
//            public void onFailure(Call call, IOException e) {
//                e.printStackTrace();
//            }
//
//            @Override
//            public void onResponse(Call call, Response response) throws IOException {
//                if (!response.isSuccessful()) {
//                    throw new IOException("Unexpected code " + response);
//                }
//
//                // Save temp file
//                File file = new File(mContext.getApplicationContext().getFilesDir(), fileName);
//                try (BufferedSink sink = Okio.buffer(Okio.sink(file))) {
//                    sink.writeAll(response.body().source());
//                }
//
//                Log.d("Download", "Database downloaded: " + file.getAbsolutePath());
//
//                // Replace existing database
//                replaceDatabase(file, "SFAAPPDB.DB"); // <- make sure this matches your local DB name
//            }
//        });
//    }

//private void replaceDatabase(File downloadedFile, String dbName) {
//    File dbPath = mContext.getDatabasePath(dbName);
//
//    try {
//        // 1. Validate downloaded file
//        try (RandomAccessFile raf = new RandomAccessFile(downloadedFile, "r")) {
//            byte[] header = new byte[16];
//            raf.read(header);
//            String headerStr = new String(header, StandardCharsets.US_ASCII);
//            if (!headerStr.startsWith("SQLite format 3")) {
//                throw new IOException("Downloaded file is not a valid SQLite DB");
//            }
//        }
//
//        // 2. Close any open connections
//        SQLiteDatabase.releaseMemory();
//
//        // 3. Delete old DB if exists
//        if (dbPath.exists()) {
//            boolean deleted = dbPath.delete();
//            Log.d("DBReplace", "Old DB deleted: " + deleted);
//        }
//
//        // 4. Move downloaded file to databases directory
//        File targetDir = dbPath.getParentFile();
//        if (!targetDir.exists()) targetDir.mkdirs();
//
//        File newFile = new File(targetDir, dbName);
//        boolean moved = downloadedFile.renameTo(newFile);
//        Log.d("DBReplace", "New DB moved: " + moved + " -> " + newFile.getAbsolutePath());
//
//        if (progressBar != null && progressBar.isShowing()) {
//                progressBar.dismiss();
//        }
//        new Handler(Looper.getMainLooper()).post(() -> {
//            showAlertDialog(
//                    "",
//                    mContext.getResources().getString(R.string.download_completed_successfully),
//                    mContext.getResources().getString(R.string.ok),
//                    "",
//                    ""
//            );
//        });
//
//
//    } catch (Exception e) {
//        Log.e("DBReplace", "Failed to replace DB: " + e.getMessage(), e);
//        if (downloadedFile.exists()) downloadedFile.delete(); // cleanup bad file
//    }
//
//}

}
