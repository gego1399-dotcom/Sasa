package com.adjust.sdk.sig;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.adjust.sdk.AdjustConfig;
import io.sentry.SentryBaseEvent;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class Signer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f24259a = false;

    /* renamed from: b, reason: collision with root package name */
    public d f24260b;

    /* renamed from: c, reason: collision with root package name */
    public a f24261c;

    /* renamed from: d, reason: collision with root package name */
    public c f24262d;

    public static String getVersion() {
        return "3.67.0";
    }

    public final synchronized void a() {
        if (this.f24259a) {
            return;
        }
        this.f24260b = new d();
        this.f24262d = new c(Build.VERSION.SDK_INT);
        this.f24261c = new NativeLibHelper();
        this.f24259a = true;
    }

    public synchronized void onResume() {
        a();
        d dVar = this.f24260b;
        a aVar = this.f24261c;
        dVar.getClass();
        if (!d.f24264a) {
            ((NativeLibHelper) aVar).a();
        }
    }

    public synchronized void sign(Context context, Map<String, String> map, String str, String str2) {
        a();
        d dVar = this.f24260b;
        c cVar = this.f24262d;
        a aVar = this.f24261c;
        dVar.getClass();
        d.a(context, cVar, aVar, map, str, str2);
    }

    public synchronized void sign(Context context, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        try {
            a();
            d dVar = this.f24260b;
            c cVar = this.f24262d;
            a aVar = this.f24261c;
            dVar.getClass();
            if (map != null && !map.isEmpty() && map2 != null && map3 != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
                boolean equals = AdjustConfig.ENVIRONMENT_SANDBOX.equals(map.get(SentryBaseEvent.JsonKeys.ENVIRONMENT));
                if (equals) {
                    simpleDateFormat.format(new Date(System.currentTimeMillis()));
                }
                HashMap hashMap = new HashMap();
                d.a(map.keySet(), map, hashMap);
                String str = map2.get("activity_kind");
                String str2 = map2.get("client_sdk");
                if (!"b".equals(map2.get("a"))) {
                    d.a(context, cVar, aVar, hashMap, str, str2);
                    if (hashMap.containsKey("signature") && hashMap.containsKey("adj_signing_id") && hashMap.containsKey("headers_id") && hashMap.containsKey("algorithm") && hashMap.containsKey("native_version")) {
                        String str3 = (String) hashMap.get("adj_signing_id");
                        String str4 = (String) hashMap.get("headers_id");
                        String str5 = (String) hashMap.get("signature");
                        String str6 = (String) hashMap.get("algorithm");
                        String str7 = "algorithm=\"" + str6 + "\"";
                        map3.put("authorization", "Signature " + ("signature=\"" + str5 + "\"") + "," + ("adj_signing_id=\"" + str3 + "\"") + "," + str7 + "," + ("headers_id=\"" + str4 + "\"") + "," + ("native_version=\"" + ((String) hashMap.get("native_version")) + "\""));
                    }
                    Log.e("SignerInstance", "sign: Signature generation failed. Exiting...");
                }
                d.a(map.keySet(), map, map3);
                d.a(new HashSet(Arrays.asList("network_payload", "endpoint")), map2, map3);
                if (equals) {
                    simpleDateFormat.format(new Date(System.currentTimeMillis()));
                }
            }
            Log.e("SignerInstance", "sign: One or more parameters are null");
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
