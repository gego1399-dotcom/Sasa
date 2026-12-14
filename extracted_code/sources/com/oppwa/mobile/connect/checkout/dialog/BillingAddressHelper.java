package com.oppwa.mobile.connect.checkout.dialog;

import android.text.TextUtils;
import com.oppwa.mobile.connect.payment.BillingAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes4.dex */
public class BillingAddressHelper {
    private static String a(String str) {
        if (str == null) {
            return null;
        }
        return C2698h.b().get(str);
    }

    public static boolean checkMandatoryFieldsArePreconfigured(BillingAddress billingAddress) {
        return isValid(billingAddress.isStreet1Required(), billingAddress.getStreet1()) && isValid(billingAddress.isStreet2Required(), billingAddress.getStreet2()) && isValid(billingAddress.isCityRequired(), billingAddress.getCity()) && isValid(billingAddress.isStateRequired(), billingAddress.getState()) && isValid(billingAddress.isPostCodeRequired(), billingAddress.getPostCode()) && isValid(billingAddress.isCountryRequired(), billingAddress.getCountry());
    }

    public static String getMergedBillingAddressData(BillingAddress billingAddress) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(billingAddress.getStreet1());
        arrayList.add(billingAddress.getStreet2());
        arrayList.add(mergeCityStatePostCode(billingAddress.getCity(), a(billingAddress.getCountry(), billingAddress.getState()), billingAddress.getPostCode()));
        arrayList.add(a(billingAddress.getCountry()));
        arrayList.removeAll(Arrays.asList(null, ""));
        return TextUtils.join("\n", arrayList);
    }

    public static boolean isValid(boolean z5, String str) {
        if (z5) {
            return !TextUtils.isEmpty(str);
        }
        return true;
    }

    public static String mergeCityStatePostCode(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(str2);
        arrayList.add(str3);
        arrayList.removeAll(Arrays.asList(null, ""));
        return TextUtils.join(", ", arrayList);
    }

    private static String a(String str, String str2) {
        Map<String, String> a2;
        if (str != null) {
            if (CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY.equalsIgnoreCase(str)) {
                a2 = C2698h.c();
            } else {
                a2 = "CA".equalsIgnoreCase(str) ? C2698h.a() : null;
            }
            if (a2 != null && a2.containsKey(str2)) {
                return a2.get(str2);
            }
        }
        return str2;
    }
}
