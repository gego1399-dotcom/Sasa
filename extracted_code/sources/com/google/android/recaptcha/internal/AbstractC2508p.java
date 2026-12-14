package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.google.android.recaptcha.internal.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2508p implements Y5 {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f32579a = new byte[0];

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f32580b = {0};

    /* renamed from: c, reason: collision with root package name */
    public static final Ve.a f32581c;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        EnumC2499o enumC2499o = EnumC2499o.f32556a;
        V7 v72 = V7.f32108b;
        hashMap.put(enumC2499o, v72);
        hashMap2.put(v72, enumC2499o);
        EnumC2499o enumC2499o2 = EnumC2499o.f32557b;
        V7 v73 = V7.f32109c;
        hashMap.put(enumC2499o2, v73);
        hashMap2.put(v73, enumC2499o2);
        EnumC2499o enumC2499o3 = EnumC2499o.f32558c;
        V7 v74 = V7.f32110d;
        hashMap.put(enumC2499o3, v74);
        hashMap2.put(v74, enumC2499o3);
        f32581c = new Ve.a(29, Collections.unmodifiableMap(hashMap), Collections.unmodifiableMap(hashMap2), false);
    }
}
