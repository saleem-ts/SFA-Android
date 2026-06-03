package com.product.sfa.utils.retrofit2;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

import static com.product.sfa.utils.volley.Constants.insCusDocumentPHP;

public interface UploadFileCustomer {
    @Multipart
    @POST(insCusDocumentPHP)
    Call<ResponseBody> uploadFile(
            @Part("cusID") RequestBody cusID,
            @Part("DocName") RequestBody DocName,
            @Part("FromDate") RequestBody FromDate,
            @Part("ToDate") RequestBody ToDate,
            @Part("datakey") RequestBody datakey,
            @Part MultipartBody.Part pdf

    );
}
