package Ha;

import I2.C0484b;
import Na.AbstractC0624u;
import Na.C0626w;
import Na.D;
import Na.z;
import android.os.Bundle;
import android.util.Log;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nc.J0;
import org.json.JSONException;
import org.json.JSONObject;
import org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox;
import ya.A;
import ya.E;
import ya.o;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final J0 f6305a = new J0(o.a());

    public static final void a(String str, String skuDetails, boolean z5) {
        com.google.android.gms.auth.api.signin.internal.i iVar;
        J0 j02 = f6305a;
        Intrinsics.d(skuDetails, "skuDetails");
        C0626w b7 = z.b(o.b());
        if (b7 != null && E.a() && b7.f10725f) {
            HashMap hashMap = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject(skuDetails);
                Bundle bundle = new Bundle(1);
                bundle.putCharSequence("fb_iap_product_id", jSONObject.getString("productId"));
                bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
                bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
                bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
                bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString("title"));
                bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString("description"));
                String optString = jSONObject2.optString("type");
                bundle.putCharSequence("fb_iap_product_type", optString);
                if (Intrinsics.areEqual(optString, SubSampleInformationBox.TYPE)) {
                    bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                    bundle.putCharSequence("fb_iap_subs_period", jSONObject2.optString("subscriptionPeriod"));
                    bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                    String introductoryPriceCycles = jSONObject2.optString("introductoryPriceCycles");
                    Intrinsics.c(introductoryPriceCycles, "introductoryPriceCycles");
                    if (introductoryPriceCycles.length() != 0) {
                        bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                        bundle.putCharSequence("fb_intro_price_cycles", introductoryPriceCycles);
                    }
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    bundle.putCharSequence((String) entry.getKey(), (String) entry.getValue());
                }
                BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
                Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
                Intrinsics.c(currency, "getInstance(skuDetailsJSON.getString(\"price_currency_code\"))");
                iVar = new com.google.android.gms.auth.api.signin.internal.i(bigDecimal, currency, bundle, 6);
            } catch (JSONException e10) {
                Log.e("Ha.g", "Error parsing in-app subscription data.", e10);
                iVar = null;
            }
            if (iVar == null) {
                return;
            }
            if (z5) {
                AtomicBoolean atomicBoolean = AbstractC0624u.f10713a;
                if (AbstractC0624u.b("app_events_if_auto_log_subs", o.b(), false)) {
                    String str2 = Fa.g.g(skuDetails) ? "StartTrial" : "Subscribe";
                    BigDecimal F5 = iVar.F();
                    Currency y6 = iVar.y();
                    Bundle D10 = iVar.D();
                    j02.getClass();
                    if (E.a()) {
                        za.j jVar = (za.j) j02.f52359b;
                        jVar.getClass();
                        if (F5 == null || y6 == null) {
                            return;
                        }
                        if (D10 == null) {
                            D10 = new Bundle();
                        }
                        Bundle bundle2 = D10;
                        bundle2.putString("fb_currency", y6.getCurrencyCode());
                        jVar.a(str2, Double.valueOf(F5.doubleValue()), bundle2, true, d.b());
                        return;
                    }
                    return;
                }
            }
            BigDecimal F8 = iVar.F();
            Currency y10 = iVar.y();
            Bundle D11 = iVar.D();
            j02.getClass();
            HashSet hashSet = o.f58431a;
            if (E.a()) {
                za.j jVar2 = (za.j) j02.f52359b;
                jVar2.getClass();
                if (F8 == null) {
                    io.sentry.util.g gVar = D.f10601c;
                    io.sentry.util.g.n(A.f58367d, "AppEvents", "purchaseAmount cannot be null");
                    return;
                }
                if (y10 == null) {
                    io.sentry.util.g gVar2 = D.f10601c;
                    io.sentry.util.g.n(A.f58367d, "AppEvents", "currency cannot be null");
                    return;
                }
                if (D11 == null) {
                    D11 = new Bundle();
                }
                Bundle bundle3 = D11;
                bundle3.putString("fb_currency", y10.getCurrencyCode());
                jVar2.a("fb_mobile_purchase", Double.valueOf(F8.doubleValue()), bundle3, true, d.b());
                synchronized (za.j.f59114d) {
                }
                C0484b c0484b = za.h.f59099a;
                za.h.f59100b.execute(new A2.a(22, za.l.f59122d));
            }
        }
    }
}
