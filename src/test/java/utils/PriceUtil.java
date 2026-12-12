package utils;

public final class PriceUtil {

    private PriceUtil() {
    }

    /** "Rs. 1,500" -> 1500 */
    public static int toInt(String price) {
        return Integer.parseInt(price.replaceAll("[^0-9]", ""));
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : PriceUtil.java
 * KIS KI HAI     : Utility / Helper file
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/PriceUtil.java
 * KYA KARTI HAI  : "Rs. 500" jaise text ko number (500) me badalti hai taaki price calculation verify ho sake
 * NOTE           : Isme koi change nahi karna.
 */
