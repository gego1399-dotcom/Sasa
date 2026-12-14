package com.adjust.sdk.sig;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.adjust.sdk.AdjustConfig;
import io.sentry.SentryBaseEvent;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.UnrecoverableKeyException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f24264a = false;

    public static void a(Set set, Map map, Map map2) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (map.containsKey(str)) {
                map2.put(str, (String) map.get(str));
            }
        }
    }

    public static void a(Context context, c cVar, a aVar, Map map, String str, String str2) {
        byte[] bArr;
        if (f24264a) {
            Log.e("SignerInstance", "sign: library received error. It has locked down");
            return;
        }
        if (map == null || map.isEmpty() || str == null || str2 == null) {
            Log.e("SignerInstance", "sign: One or more parameters are null");
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        boolean equals = AdjustConfig.ENVIRONMENT_SANDBOX.equals(map.get(SentryBaseEvent.JsonKeys.ENVIRONMENT));
        if (equals) {
            simpleDateFormat.format(new Date(System.currentTimeMillis()));
        }
        map.put("activity_kind", str);
        map.put("client_sdk", str2);
        int i10 = 2;
        while (true) {
            bArr = null;
            if (i10 <= 0) {
                break;
            }
            try {
                cVar.a(context);
                bArr = cVar.a(context, map.toString().getBytes(StandardCharsets.UTF_8));
                break;
            } catch (b e10) {
                Log.e("SignerInstance", "sign: Api is less than JellyBean-4-18");
                f24264a = true;
                map.remove("activity_kind");
                map.remove("client_sdk");
                throw e10;
            } catch (InvalidKeyException e11) {
                e = e11;
            } catch (UnrecoverableKeyException e12) {
                e = e12;
            } catch (Exception e13) {
                Log.e("SignerInstance", "sign: Received an Exception: " + e13.getMessage(), e13);
                map.remove("activity_kind");
                map.remove("client_sdk");
                throw e13;
            }
            Log.e("SignerInstance", "sign: Received a retriable exception: " + e.getMessage(), e);
            Log.e("SignerInstance", "sign: Attempting retry #" + i10);
            i10 += -1;
            cVar.getClass();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("key2");
            context.getSharedPreferences("adjust_keys", 0).edit().remove("encrypted_key").apply();
        }
        if (i10 == 0) {
            f24264a = true;
            map.remove("activity_kind");
            map.remove("client_sdk");
            return;
        }
        if (equals) {
            simpleDateFormat.format(new Date(System.currentTimeMillis()));
        }
        byte[] b7 = ((NativeLibHelper) aVar).b(context, map, bArr, cVar.f24263a);
        if (equals) {
            simpleDateFormat.format(new Date(System.currentTimeMillis()));
        }
        if (b7 == null) {
            Log.e("SignerInstance", "sign: Returned an null signature. Exiting...");
            map.remove("activity_kind");
            map.remove("client_sdk");
        } else {
            map.put("signature", Base64.encodeToString(b7, 2));
            map.remove("activity_kind");
            map.remove("client_sdk");
            if (equals) {
                simpleDateFormat.format(new Date(System.currentTimeMillis()));
            }
        }
    }
}
