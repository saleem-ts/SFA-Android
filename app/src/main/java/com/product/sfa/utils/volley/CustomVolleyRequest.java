package com.product.sfa.utils.volley;

import android.content.Context;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.toolbox.StringRequest;
import com.product.sfa.R;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;


import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

/**
 * Created by Ecosoft Solutions on 06,July,2020
 **/
@SuppressWarnings("unused")
public class CustomVolleyRequest {

    private static final String TAG = "CustomVolleyRequest";

    private Context mContext;
    private CustomVolleyRequestModel model;
    private OnCustomVolleyRequestCallBack listener;
    private CustomVolleySingleton volleyInstance;
    private LogFile logFile;

    public CustomVolleyRequest(Context context) {
        this.mContext = context;
    }

    private CustomVolleyRequest(Context context, CustomVolleyRequestModel model) {
        this.mContext = context;
        this.model = model;
        if (logFile == null) {
            logFile = new LogFile(context);
        }
        initStringRequest();
    }

    /**
     * Returns multi dimensional response value from corresponding json data
     * Else returns Null
     */
    public static String[][] returnResponse(String response, String[] json, String jsonArrayName) {
        String[][] res = null;
        try {
            int i, j;
            JSONObject jsonObject = new JSONObject(response);
            JSONArray arrayImages = jsonObject.getJSONArray(jsonArrayName);
            res = new String[arrayImages.length()][json.length];
            for (i = 0; i < arrayImages.length(); i++) {
                JSONObject jsonObject1 = arrayImages.getJSONObject(i);
                for (j = 0; j < json.length; j++) {
                    res[i][j] = jsonObject1.getString(json[j]).trim();
                    if (res[i][j].equals("null")) {
                        res[i][j] = "";
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return res;
    }

    private void initStringRequest() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, model.getUrl(),
                response -> {
                    response = response.trim().replaceAll("[\n\r]", "");
                    Loggable.d("CustomRequest", model.getUrl() + ":::" + response);
                    if (model.getListener() != null) {
                        model.getListener().onVolleySuccessEventListener(response, model.getKeys(),
                                model.getValues(), model.getTag(), model.getSupplementary(),
                                model.getUrl());

                        if (model.isLogfile()) {
                            printResponse(response, model.getKeys(), model.getValues(), model.getTag(), model.getUrl());
                        }
                    }
                },
                error -> {
                    String message = null;
                    if (error instanceof NetworkError) {
                        message= mContext.getResources().getString(R.string.networkerror_pleasecheck);
                    } else if (error instanceof ServerError) {
                        message= mContext.getResources().getString(R.string.server_error);
                    } else if (error instanceof AuthFailureError) {
                        message= mContext.getResources().getString(R.string.auth_failure);
                    } else if (error instanceof ParseError) {
                        message= mContext.getResources().getString(R.string.parsing_error);
                    } else if (error instanceof TimeoutError) {
                        message= mContext.getResources().getString(R.string.timeout_error);
                    }
                    if (message == null) {
                        message = error.toString();
                    }
                    Loggable.d("CustomRequest", model.getUrl() + ":::" + message);
                    if (model.getListener() != null) {
                        model.getListener().onVolleyErrorEventListener(message, model.getKeys(),
                                model.getValues(), model.getTag(), model.getSupplementary(),
                                model.getUrl());

                        if (model.isLogfile()) {
                            printErrorResponse(message, model.getKeys(), model.getValues(), model.getTag(), model.getUrl());
                        }
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Loggable.d("CustomRequest", model.getUrl() + ":::\n" + model.getParams());
                return model.getParams();
            }

        };
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                model.getInitialTimeOut(),
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        if (model.getTag() != null)
            stringRequest.setTag(model.getTag());
        volleyInstance = CustomVolleySingleton.getInstance(mContext.getApplicationContext());
        volleyInstance.addToRequestQueue(stringRequest);
    }


    //write to logfile

    private void printResponse(String response, String[] keys, String[] values,
                               Object tag, String url) {

        try {
            if (logFile != null) {
                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());

                logFile.generateHeadLineLog(String.valueOf(tag) + "      ( " + date + " )");
                logFile.generateKeyValueLog("PHP", url);
                logFile.generateValueLog("Input Parameter :-");
                for (int i = 0; i < keys.length; i++) {
                    if (model.getExcludeString() == null) {
                        logFile.generateKeyValueLogShorting(keys[i], values[i]);
                    } else {
                        if (!(model.getExcludeString().contains(keys[i]))) {
                            logFile.generateKeyValueLogShorting(keys[i], values[i]);
                        } else {
                            logFile.generateKeyValueLogShorting(keys[i], "base64String");
                        }
                    }
                }
                logFile.generateValueLog("Response :-");

                if (!model.getIsFullResponsePrint()) {
                    if(response.contains(Constants.JSON_NO_DATA)){
                        logFile.generateValueLog(response);
                    }else{
                        logFile.generateValueLog("response");
                    }

                } else {
                    logFile.generateValueLog(response);
                }

            }
        } catch (Exception ex) {

        }


    }
    private void printErrorResponse(String response, String[] keys, String[] values,
                               Object tag, String url) {

        try {
            if (logFile != null) {
                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());

                logFile.generateHeadLineLog(String.valueOf(tag) + "      ( " + date + " )");
                logFile.generateKeyValueLog("PHP", url);
                logFile.generateValueLog("Input Parameter :-");

                for (int i = 0; i < keys.length; i++) {
                    if (model.getExcludeString() == null) {
                        logFile.generateKeyValueLogShorting(keys[i], values[i]);
                    } else {
                        if (!(model.getExcludeString().contains(keys[i]))) {
                            logFile.generateKeyValueLogShorting(keys[i], values[i]);
                        } else {
                            logFile.generateKeyValueLogShorting(keys[i], "base64String");
                        }
                    }
                }
                logFile.generateValueLog("Response :-");
                logFile.generateValueLog(response);
            }
        } catch (Exception ex) {

        }


    }

    private String truncateTextMaxLength(String text, int maxLength) {
        String result = text;
        int len = text.length();
        if (len < maxLength) {
            return result;
        }

        int i = text.lastIndexOf(0, maxLength);
        result = text.substring(0, i);

        return result;
    }

    /**
     * @param tag Pass the same tag which was used to create the request<br><br/>
     *            Can only be called after using {@link Builder Builder().start()}
     */
    public void cancelAllRequest(Object tag) {
        if (volleyInstance == null)
            throw new IllegalStateException("Can only be called after creating request");
        volleyInstance.getRequestQueue().cancelAll(tag);
    }

    public interface OnCustomVolleyRequestCallBack {
        void onVolleySuccessEventListener(String response, String[] keys, String[] values,
                                          Object tag, Object supplementary, String url);

        void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values,
                                        Object tag, Object supplementary, String url);
    }

    @SuppressWarnings("unused")
    public static final class Builder {
        private Context mContext;
        private CustomVolleyRequestModel model;

        /**
         * @param context pass the activity context where the request is taking place
         */
        public Builder with(Context context) {
            this.mContext = context;
            this.model = new CustomVolleyRequestModel();
            return this;
        }

        /**
         * @param url set the url to be served
         */
        public Builder setUrl(String url) {
            model.setUrl(url);
            return this;
        }

        /**
         * @param keys set the keys for the hashmap<br><br/>
         *             {@link #setValues(String[])} args length should be maintained here
         */
        public Builder setKeys(String[] keys) {
            model.setKeys(keys);
            return this;
        }

        /**
         * @param values set the values for the hashmap<br><br/>
         *               {@link #setKeys(String[])} args length should be maintained here
         */
        public Builder setValues(String[] values) {
            model.setValues(values);
            return this;
        }

        /**
         * @param tag sets the tag for the string request
         */
        public Builder setTag(Object tag) {
            model.setTag(tag);
            return this;
        }

        /**
         * @param supplementary set the supplementary values for the string request
         */
        public Builder setSupplementary(Object supplementary) {
            model.setSupplementary(supplementary);
            return this;
        }

        /**
         * @param logfile pass the activity or context for setting up the listener
         */
        public Builder setLogfile(boolean logfile) {
            model.setLogfile(logfile);
            return this;
        }


        /**
         * @param excludeString pass the activity or context for setting up the listener
         */
        public Builder setExcludePrinting(String excludeString) {
            model.setExcludeString(excludeString);
            return this;
        }

        /**
         * @param flag pass the activity or context for setting up the listener
         */
        public Builder setFullResponsePrint(boolean flag) {
            model.setIsFullResponsePrint(flag);
            return this;
        }

        /**
         * @param initialTimeOut set the timeout till the request should be cancelled
         */
        public Builder setInitialTimeOut(int initialTimeOut) {
            model.setInitialTimeOut(initialTimeOut);
            return this;
        }

        /**
         * @param listener pass the activity or context for setting up the listener
         */
        public Builder setListener(OnCustomVolleyRequestCallBack listener) {
            model.setListener(listener);
            return this;
        }


        /**
         * @throws IllegalStateException
         */
        @SuppressWarnings("JavaDoc")
        public CustomVolleyRequest start() {
            if (mContext == null) {
                throw new IllegalStateException("Activity must be specified using with() call before start() is called");
            }
            if (model == null) {
                throw new IllegalStateException("Volley Request details must be filled before start() is called");
            }
            if (model.getUrl() == null) {
                throw new IllegalStateException("Url must be non-null");
            }
            if (model.getKeys() == null) {
                throw new IllegalStateException("Keys must be non-null");
            }
            if (model.getValues() == null) {
                throw new IllegalStateException("Values must be non-null");
            }
            if (model.getKeys().length != model.getValues().length) {
                throw new IllegalStateException("Keys and Values must be of same length");
            }
            return new CustomVolleyRequest(mContext, model);
        }
    }

    public void cancelRequestQueue(String tag) {
        CustomVolleySingleton.getInstance(mContext).getRequestQueue().cancelAll(tag);
    }

    public void cancelAllRequestQueue(String[] tags) {
        for (String tag : tags) {
            CustomVolleySingleton.getInstance(mContext).getRequestQueue().cancelAll(tag);
        }
    }

    public void cancelAllRequestQueueFilter() {
        CustomVolleySingleton.getInstance(mContext).getRequestQueue().cancelAll(request -> true);
    }

}
