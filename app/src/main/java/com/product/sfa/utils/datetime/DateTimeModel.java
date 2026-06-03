package com.product.sfa.utils.datetime;

/**
 * The listed sample formats can be used to quickly set up the model class's setter and getter methods
 *
 * <blockquote>
 *     <table border="0cellspacing=3cellpadding=0" style="margin-right: calc(70%); width: 50%;">
 *         <thead>
 *             <tr style="background-color: rgb(204, 204, 255);">
 *                 <th align="left" style="width: 50%;"><span style='font-family: "Courier New", courier; color: rgb(0, 0, 0);'>PATTERN</span></th>
 *                 <th align="left" style="width: 50%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;">VALUE</span></span></th>
 *             </tr>
 *         </thead>
 *         <tbody>
 *             <tr style="background-color: rgb(230, 230, 230);">
 *                 <td style="width: 50%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;"><code>DD_MM_YYYY</code></span></span></td>
 *                 <td style="width: 50%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;"><code>dd-MM-yyyy</code></span></span></td>
 *             </tr>
 *             <tr style="background-color: rgb(255, 255, 255);">
 *                 <td style="width: 50%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;"><code>YYYY_MM_DD</code></span></span></td>
 *                 <td style="width: 50%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;"><code>yyyy-MM-dd</code></span></span></td>
 *             </tr>
 *             <tr style="background-color: rgb(230, 230, 230);">
 *                 <td style="width: 50%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;"><code>HH_MM_A</code></span></span></td>
 *                 <td style="width: 50%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;"><code>hh:mm a</code></span></span></td>
 *             </tr>
 *         </tbody>
 *     </table>
 * </blockquote>
 *
 * <p><br></p>
 * The listed are the setter and getter methods
 *
 * <blockquote>
 *     <table border="0cellspacing=3cellpadding=0" style="margin-right: calc(20%); width: 80%;">
 *         <thead>
 *             <tr style="background-color: rgb(204, 204, 255);">
 *                 <th align="left" style="width: 20%;"><span style='font-family: "Courier New", courier; color: rgb(0, 0, 0);'>ARGS</span></th>
 *                 <th align="left" style="width: 80%;"><span style="color: rgb(0, 0, 0);"><span style="font-family: Courier New, courier;">SETTER &amp; GETTER</span></span></th>
 *             </tr>
 *         </thead>
 *         <tbody>
 *             <tr style="background-color: rgb(230, 230, 230);">
 *                 <td style="width: 20%;">
 *                     <span style="color: rgb(0, 0, 0);">
 *                         <span style="font-family: Courier New, courier;">
 *                             <code>
 *                                 dateTime
 *                             </code></span></span> </td>
 *                 <td style="width: 80%;">
 *                     <span style="color: rgb(0, 0, 0);">
 *                         <span style="font-family: Courier New, courier;">
 *                             <code>
 *                                 <span style="color: rgb(0, 0, 0);">
 *                                     <span style="font-family: Courier New, courier;">
 *                                         <code>
 *                                             getDateTime(), setDateTime(String dateTime)
 *                             </code></span></span></td>
 *             </tr>
 *             <tr style="background-color: rgb(255, 255, 255);">
 *                 <td style="width: 20%;">
 *                     <span style="color: rgb(0, 0, 0);">
 *                         <span style="font-family: Courier New, courier;">
 *                             <code>
 *                                 fromFormat
 *                             </code></span></span><br></td>
 *                 <td style="width: 80%;">
 *                     <span style="color: rgb(0, 0, 0);">
 *                         <span style="font-family: Courier New, courier;">
 *                             <code>
 *                                 <span style="color: rgb(0, 0, 0); font-family: monospace; font-size: medium; font-style: normal; font-variant-ligatures: normal; font-variant-caps: normal; font-weight: 400; letter-spacing: normal; orphans: 2; text-align: start; text-indent: 0px; text-transform: none; white-space: normal; widows: 2; word-spacing: 0px; -webkit-text-stroke-width: 0px; text-decoration-style: initial; text-decoration-color: initial; display: inline !important; float: none;">
 *                                     getFromFormat(), setFromFormat(String dateTime)</span>
 *                             </code></span></span></td>
 *             <tr style="background-color: rgb(230, 230, 230);">
 *                 <td style="width: 20%;">
 *                     <span style="color: rgb(0, 0, 0);">
 *                         <span style="font-family: Courier New, courier;">
 *                             <code>
 *                                 toFormat
 *                             </code></span></span> </td>
 *                 <td style="width: 80%;">
 *                     <span style="color: rgb(0, 0, 0);">
 *                         <span style="font-family: Courier New, courier;">
 *                             <code>
 *                                 <span style="color: rgb(0, 0, 0);">
 *                                     <span style="font-family: Courier New, courier;">
 *                                         <code>
 *                                             getToFormat(), setToFormat(String dateTime)
 *                             </code></span></span></td>
 *             </tr>
 *         </tbody>
 *     </table>
 * </blockquote>
 */
public class DateTimeModel {


    public static final String DD_MM_YYYY = "dd-MM-yyyy";
    public static final String DD_MM_YYYY_2 = "dd-MM-yyyy  HH:mm";
    public static final String DD_MM_YYY = "dd/MM/yy";
    public static final String DD_MM_YYYY3 = "dd/MM/yyyy";
    public static final String YYYY_MM_DD = "yyyy-MM-dd";
    public static final String YYYYMMDD = "yyyyMMdd";
    public static final String DD_MMM_YYYY = "dd-MMM-yyyy";
    public static final String DDMMMYYYY = "dd MMM yyyy";
    public static final String DD_M_YYYY = "dd-M-yyyy";
    public static final String DD_MMM_YY = "dd-MMM-yy";
    public static final String DD_MMM_YYYY_1 = "dd MMM yyyy";
    public static final String DD_MMM_YYYY_2 = "dd-MMM-yyyy";
    public static final String DD_MM_YY_HH_MM_2 = "dd-MM-yy | HH:mm";
    public static final String DD_MM_YY_HH_MM_3 = "yyyy-MM-dd-HH-mm";
    public static final String DD_MMM_YYYY_3 = "dd MMM yy";
    public static final String HH_MM_A_1 = "hh:mm a";
    public static final String HH_MM_A_24 = "HH:mm";
    public static final String HH_MM_A_2 = "hh.mm a";
    public static final String HH_MM_SS = "hh:mm:ss";
    public static final String HH_MM = "HH:mm";
    public static final String DDMMYYYY = "ddMMyyyy";
    public static final String DDMMYYYY3 = "dd MM yyyy";
    public static final String YYYY_MM_DD_HH_MM_SS_SSS = "yyyy-MM-dd-HH-mm-ss-SSS";
    public static final String YYYYMMDD_HH_MM_SS = "yyyyMMdd HH:mm:ss";
    public static final String DD_MMM_YYYY_HH_MM = "dd MMM yyyy | HH:mm";
    public static final String DD_MMM_YY_HH_MM = "dd MMM yy | HH:mm";
    public static final String DD_MM_YY = "ddMMyy";
    public static final String DD_MM_YY_HH_MM = "ddMMyyHHmm";
    public static final String DD_MM_YY_HH_MM_SS = "ddMMyyHHmmss";
    public static final String DD_MMM_YYYY_HH_MM_A = "dd MMM yyyy hh:mm a";
    public static final String DD_MMM_YYYY_HH_MM_A_24 = "dd MMM yyyy HH:mm a";
    public static final String DD_MM_YYYY_HH_MM1 = "ddMMyyyyhhmm";
    public static final String DD_MM_YYYY_HH_MM2 = "ddMMyyyyHHmm";
    public static final String YYYYMMDD_HH_MM = "yyyyMMdd HH:mm";
    public static final String DD_MMM_YYYY_HH_MM1 = "dd MMM yyyy hh:mm";
    public static final String HH_MM2 = "HH.mm";
    public static final String DDMMMYY = "dd MMM yy";
    public static final String DD_MMM_yy_HH_MM = "dd MMM yy - HH:mm";



    public String value;
    public String fromFormat;
    public String toFormat;

    public DateTimeModel() {
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getFromFormat() {
        return fromFormat;
    }

    public void setFromFormat(String fromFormat) {
        this.fromFormat = fromFormat;
    }

    public String getToFormat() {
        return toFormat;
    }

    public void setToFormat(String toFormat) {
        this.toFormat = toFormat;
    }
}
