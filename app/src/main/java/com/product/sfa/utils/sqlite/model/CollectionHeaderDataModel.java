package com.product.sfa.utils.sqlite.model;

public class CollectionHeaderDataModel {
        private int pKey;
        private String id;
        private String user_id;
        private String attachImagePo;
        private String otherAttachImage;
        private String signature;

    public String getMsa_id() {
        return msa_id;
    }

    public void setMsa_id(String msa_id) {
        this.msa_id = msa_id;
    }

    public String getPch_ID() {
        return pch_ID;
    }

    public void setPch_ID(String pch_ID) {
        this.pch_ID = pch_ID;
    }

    private String msa_id;
        private String pch_ID;

    public String getHeaderID() {
        return headerID;
    }

    public void setHeaderID(String headerID) {
        this.headerID = headerID;
    }

    private String headerID;

    public String getOoa_id() {
        return ooa_id;
    }

    public void setOoa_id(String ooa_id) {
        this.ooa_id = ooa_id;
    }

    private String ooa_id;

    public String getOrd_AssignedRot() {
        return ord_AssignedRot;
    }

    public void setOrd_AssignedRot(String ord_AssignedRot) {
        this.ord_AssignedRot = ord_AssignedRot;
    }

    private String ord_AssignedRot;
        private String attachType,mustSellId;

    public String getIsAssigned() {
        return isAssigned;
    }

    public void setIsAssigned(String isAssigned) {
        this.isAssigned = isAssigned;
    }

    private String isAssigned;

    public String getAssignedRoute() {
        return assignedRoute;
    }

    public void setAssignedRoute(String assignedRoute) {
        this.assignedRoute = assignedRoute;
    }

    private String assignedRoute;


    public String getMustSellId() {
        return mustSellId;
    }

    public void setMustSellId(String mustSellId) {
        this.mustSellId = mustSellId;
    }

    public String getAttachType() {
        return attachType;
    }

    public void setAttachType(String attachType) {
        this.attachType = attachType;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getOtherAttachImage() {
        return otherAttachImage;
    }

    public void setOtherAttachImage(String otherAttachImage) {
        this.otherAttachImage = otherAttachImage;
    }

    public String getAttachImagePo() {
        return attachImagePo;
    }

    public void setAttachImagePo(String attachImagePo) {
        this.attachImagePo = attachImagePo;
    }
    private byte[] image;

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getDraft_php() {
        return draft_php;
    }

    public void setDraft_php(String draft_php) {
        this.draft_php = draft_php;
    }

    private String draft_php;
        private String void_date;
        private String create_date,created_by,status,payment_type;
        private String transType,key,pass,overridetype,creditlimitkey,creditlimitpass,voidkey,voidpass;
        String Type,order_update_status,discount;

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public String getOrder_update_status() {
        return order_update_status;
    }

    public void setOrder_update_status(String order_update_status) {
        this.order_update_status = order_update_status;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getVoidkey() {
        return voidkey;
    }

    public void setVoidkey(String voidkey) {
        this.voidkey = voidkey;
    }

    public String getVoidpass() {
        return voidpass;
    }

    public void setVoidpass(String voidpass) {
        this.voidpass = voidpass;
    }

    public String getCreditlimitkey() {
        return creditlimitkey;
    }

    public void setCreditlimitkey(String creditlimitkey) {
        this.creditlimitkey = creditlimitkey;
    }

    public String getCreditlimitpass() {
        return creditlimitpass;
    }

    public void setCreditlimitpass(String creditlimitpass) {
        this.creditlimitpass = creditlimitpass;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getOverridetype() {
        return overridetype;
    }

    public void setOverridetype(String overridetype) {
        this.overridetype = overridetype;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

    public String getPayment_type() {
        return payment_type;
    }

    public void setPayment_type(String payment_type) {
        this.payment_type = payment_type;
    }

    public String getCreate_date() {
            return create_date;
        }

        public void setCreate_date(String create_date) {
            this.create_date = create_date;
        }

        public String getCreated_by() {
            return created_by;
        }

        public void setCreated_by(String created_by) {
            this.created_by = created_by;
        }

        public String getVoid_date() {
            return void_date;
        }

        public void setVoid_date(String void_date) {
            this.void_date = void_date;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        private String transaction_id;
        private String cus_id;
        private String oty_id;
        private String clr_id;
        private String ord_room_no;
        private String ord_coll_remarks;
        private String create_date_time;
        private String clr_collection_number;
        private String collection_date;
        private String collection_time;
        private String customer_name;
        private String customer_code;
        private String mode;
        private String order_id;
        private String geoCode;
        private String geoName;
        private String update_status;
        private String optionsImage,expectedDate,rot_ID;
        private String orderNumber;
        private String grandTotal,lpoNumber;

    public String getLpoNumber() {
        return lpoNumber;
    }

    public void setLpoNumber(String lpoNumber) {
        this.lpoNumber = lpoNumber;
    }

    public String getCustomer_name_arabic() {
        return customer_name_arabic;
    }

    public void setCustomer_name_arabic(String customer_name_arabic) {
        this.customer_name_arabic = customer_name_arabic;
    }

    private String customer_name_arabic;

    public String getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(String grandTotal) {
        this.grandTotal = grandTotal;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getRot_ID() {
            return rot_ID;
        }

        public void setRot_ID(String rot_ID) {
            this.rot_ID = rot_ID;
        }

        public String getExpectedDate() {
            return expectedDate;
        }

        public void setExpectedDate(String expectedDate) {
            this.expectedDate = expectedDate;
        }

        private String subTotal,vat,totalAmount;
        private String collectionAmount,voidFlag,voidDate;

    public String getVoidDate() {
        return voidDate;
    }

    public void setVoidDate(String voidDate) {
        this.voidDate = voidDate;
    }

    public String getVoidFlag() {
            return voidFlag;
        }

        public void setVoidFlag(String voidFlag) {
            this.voidFlag = voidFlag;
        }

        public String getCollectionAmount() {
            return collectionAmount;
        }

        public void setCollectionAmount(String collectionAmount) {
            this.collectionAmount = collectionAmount;
        }

        public String getSubTotal() {
            return subTotal;
        }

        public void setSubTotal(String subTotal) {
            this.subTotal = subTotal;
        }

        public String getVat() {
            return vat;
        }

        public void setVat(String vat) {
            this.vat = vat;
        }

        public String getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(String totalAmount) {
            this.totalAmount = totalAmount;
        }

        public String getOptionsImage() {
            return optionsImage;
        }

        public void setOptionsImage(String optionsImage) {
            this.optionsImage = optionsImage;
        }

        public String getCustomer_name() {
            return customer_name;
        }
        public void setCustomer_name(String customer_name) {
            this.customer_name = customer_name;
        }

        public String getCustomer_code() {
            return customer_code;
        }

        public void setCustomer_code(String customer_code) {
            this.customer_code = customer_code;
        }

        public int getpKey() {
            return pKey;
        }

        public void setpKey(int pKey) {
            this.pKey = pKey;
        }

        public String getTransaction_id() {
            return transaction_id;
        }

        public void setTransaction_id(String transaction_id) {
            this.transaction_id = transaction_id;
        }

        public String getCus_id() {
            return cus_id;
        }

        public void setCus_id(String cus_id) {
            this.cus_id = cus_id;
        }

        public String getOty_id() {
            return oty_id;
        }

        public void setOty_id(String oty_id) {
            this.oty_id = oty_id;
        }

        public String getClr_id() {
            return clr_id;
        }

        public void setClr_id(String clr_id) {
            this.clr_id = clr_id;
        }

        public String getOrd_room_no() {
            return ord_room_no;
        }

        public void setOrd_room_no(String ord_room_no) {
            this.ord_room_no = ord_room_no;
        }

        public String getOrd_coll_remarks() {
            return ord_coll_remarks;
        }

        public void setOrd_coll_remarks(String ord_coll_remarks) {
            this.ord_coll_remarks = ord_coll_remarks;
        }

        public String getCreate_date_time() {
            return create_date_time;
        }

        public void setCreate_date_time(String create_date_time) {
            this.create_date_time = create_date_time;
        }

        public String getClr_collection_number() {
            return clr_collection_number;
        }

        public void setClr_collection_number(String clr_collection_number) {
            this.clr_collection_number = clr_collection_number;
        }

        public String getCollection_date() {
            return collection_date;
        }

        public void setCollection_date(String collection_date) {
            this.collection_date = collection_date;
        }

        public String getCollection_time() {
            return collection_time;
        }

        public void setCollection_time(String collection_time) {
            this.collection_time = collection_time;
        }

        public String getMode() {
            return mode;
        }

        public void setMode(String mode) {
            this.mode = mode;
        }

        public String getOrder_id() {
            return order_id;
        }

        public void setOrder_id(String order_id) {
            this.order_id = order_id;
        }

        public String getGeoCode() {
            return geoCode;
        }

        public void setGeoCode(String geoCode) {
            this.geoCode = geoCode;
        }

        public String getGeoName() {
            return geoName;
        }

        public void setGeoName(String geoName) {
            this.geoName = geoName;
        }

        public String getUpdate_status() {
            return update_status;
        }

        public void setUpdate_status(String update_status) {
            this.update_status = update_status;
        }

    public String getFreeSample() {
        return FreeSample;
    }

    public void setFreeSample(String freeSample) {
        FreeSample = freeSample;
    }

    String FreeSample;


}
