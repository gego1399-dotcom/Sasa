package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.recaptcha.internal.x6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2586x6 {

    /* renamed from: b, reason: collision with root package name */
    public static final C2586x6 f32814b = new C2586x6();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f32815a = new HashMap();

    public final synchronized void a(String str, W5 w52) {
        try {
            HashMap hashMap = this.f32815a;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, w52);
                return;
            }
            if (((W5) hashMap.get(str)).equals(w52)) {
                return;
            }
            String valueOf = String.valueOf(hashMap.get(str));
            String valueOf2 = String.valueOf(w52);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 45 + valueOf.length() + 17 + valueOf2.length());
            sb2.append("Parameters object with name ");
            sb2.append(str);
            sb2.append(" already exists (");
            sb2.append(valueOf);
            sb2.append("), cannot insert ");
            sb2.append(valueOf2);
            throw new GeneralSecurityException(sb2.toString());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            a((String) entry.getKey(), (W5) entry.getValue());
        }
    }
}
