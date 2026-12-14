package com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay;

import android.content.Context;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutHelper;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.checkout.meta.WpwlOptions;
import com.oppwa.mobile.connect.provider.HttpUtils;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f39149a;

    /* renamed from: b, reason: collision with root package name */
    protected final CheckoutSettings f39150b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39151c;

    public a(Context context, CheckoutSettings checkoutSettings, String str) {
        this.f39149a = context;
        this.f39150b = checkoutSettings;
        this.f39151c = str;
    }

    private String a() {
        return HttpUtils.getBaseUrl(this.f39150b.getProviderMode());
    }

    public Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put("{checkoutId}", this.f39150b.getCheckoutId());
        hashMap.put("{baseUrl}", a());
        hashMap.put("{shopperResultUrl}", CheckoutHelper.getShopperResultUrl());
        hashMap.put("{brands}", this.f39151c);
        hashMap.put("{css}", "");
        hashMap.put("{wpwl}", c());
        hashMap.put("{submitButton}", "");
        return hashMap;
    }

    public String c() {
        String str;
        WpwlOptions wpwlOptions = this.f39150b.getWpwlOptions().get(this.f39151c);
        if (wpwlOptions != null) {
            str = wpwlOptions.getWpwlConfigurations() + ";";
        } else {
            str = "{ };";
        }
        Logger.info("WpwlOptions: " + str);
        return str;
    }

    public String formatHtml(String str) {
        for (Map.Entry<String, String> entry : b().entrySet()) {
            if (entry.getKey() != null) {
                str = str.replace(entry.getKey(), entry.getValue() != null ? entry.getValue() : "");
            }
        }
        return str;
    }
}
