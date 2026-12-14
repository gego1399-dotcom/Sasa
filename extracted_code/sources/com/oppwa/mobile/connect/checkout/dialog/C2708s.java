package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.oppwa.mobile.connect.payment.bankaccount.IdealPaymentParams;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2708s {

    /* renamed from: a, reason: collision with root package name */
    private static final String f39238a = "com.oppwa.mobile.connect.checkout.dialog.s";

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f39239b = {IdealPaymentParams.DEFAULT_COUNTRY, "DE", "AT", "DK", "FI", "NO", "SE"};

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : f39239b) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static C2709t a(String str, String str2) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C2709t c2709t = new C2709t();
                c2709t.d(a(jSONObject.getJSONObject("title"), str2));
                c2709t.b(a(jSONObject.getJSONObject("linkTitle"), str2));
                c2709t.a(a(jSONObject.getJSONObject("link"), str2));
                c2709t.c(a(jSONObject.getJSONObject("terms"), str2));
                return c2709t;
            } catch (JSONException e10) {
                Log.e(f39238a, e10.getMessage());
            }
        }
        return null;
    }

    public static String a(Context context) {
        String country = context.getResources().getConfiguration().locale.getCountry();
        return a(country) ? country : "DE";
    }

    private static String a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }
}
