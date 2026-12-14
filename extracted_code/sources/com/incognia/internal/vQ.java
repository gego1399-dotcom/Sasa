package com.incognia.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.adjust.sdk.Constants;
import j$.net.URLDecoder;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class vQ {

    /* renamed from: W, reason: collision with root package name */
    public final String f38342W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f38343b;

    /* renamed from: f9, reason: collision with root package name */
    public final SharedPreferences f38344f9;

    public vQ(Context context, String str) {
        this.f38343b = context;
        this.f38342W = str;
        this.f38344f9 = context.getSharedPreferences(str, 0);
    }

    public final String W(String str, String str2) {
        try {
            return (String) b(str, str2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:10:0x0023, B:15:0x002d, B:17:0x003e, B:21:0x0036), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 0
            android.content.SharedPreferences r1 = r3.f38344f9     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = r1.getString(r4, r0)     // Catch: java.lang.Throwable -> L43
            if (r4 == 0) goto L43
            java.util.concurrent.ConcurrentHashMap r4 = b(r4)     // Catch: java.lang.Throwable -> L43
            if (r4 == 0) goto L3b
            java.lang.String r1 = "encoding_type"
            java.lang.Object r1 = r4.get(r1)     // Catch: java.lang.Throwable -> L43
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = "object"
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L3b
            if (r4 == 0) goto L3b
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L36
            r2 = 1
            if (r1 == r2) goto L2d
            goto L3b
        L2d:
            java.lang.String r4 = com.incognia.internal.ICR.sVU(r4)     // Catch: java.lang.Throwable -> L43
            java.util.concurrent.ConcurrentHashMap r4 = b(r4)     // Catch: java.lang.Throwable -> L43
            goto L3c
        L36:
            java.util.concurrent.ConcurrentHashMap r4 = b(r4)     // Catch: java.lang.Throwable -> L43
            goto L3c
        L3b:
            r4 = r0
        L3c:
            if (r4 == 0) goto L43
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L43
            return r4
        L43:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.vQ.b(java.lang.String, java.lang.String):java.lang.Object");
    }

    public final void b() {
        this.f38344f9.edit().clear().commit();
        String parent = this.f38343b.getFilesDir().getParent();
        String concat = parent != null ? parent.concat(String.format("/shared_prefs/%s.xml", Arrays.copyOf(new Object[]{this.f38342W}, 1))) : null;
        if (concat != null) {
            File file = new File(concat);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static ConcurrentHashMap b(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = StringsKt.Q1(str, new String[]{";"}, 0, 6).iterator();
        while (it.hasNext()) {
            List Q12 = StringsKt.Q1((String) it.next(), new String[]{":"}, 0, 6);
            try {
                if (Q12.size() == 2) {
                    String str2 = (String) Q12.get(0);
                    String str3 = (String) Q12.get(1);
                    if (str3.length() >= 2 && str3.charAt(0) == '\"') {
                        concurrentHashMap.put(URLDecoder.decode(str2, Constants.ENCODING), URLDecoder.decode(str3.substring(1, str3.length() - 1), Constants.ENCODING));
                    } else {
                        concurrentHashMap.put(URLDecoder.decode(str2, Constants.ENCODING), URLDecoder.decode(str3, Constants.ENCODING));
                    }
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return concurrentHashMap;
    }
}
