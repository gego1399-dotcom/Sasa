package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes3.dex */
public abstract class r implements Y5 {

    /* renamed from: a, reason: collision with root package name */
    public static final Ve.a f32607a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f32608b;

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f32609c;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        EnumC2499o enumC2499o = EnumC2499o.f32556a;
        c8 c8Var = c8.f32230b;
        hashMap.put(enumC2499o, c8Var);
        hashMap2.put(c8Var, enumC2499o);
        EnumC2499o enumC2499o2 = EnumC2499o.f32557b;
        c8 c8Var2 = c8.f32231c;
        hashMap.put(enumC2499o2, c8Var2);
        hashMap2.put(c8Var2, enumC2499o2);
        EnumC2499o enumC2499o3 = EnumC2499o.f32558c;
        c8 c8Var3 = c8.f32232d;
        hashMap.put(enumC2499o3, c8Var3);
        hashMap2.put(c8Var3, enumC2499o3);
        f32607a = new Ve.a(29, Collections.unmodifiableMap(hashMap), Collections.unmodifiableMap(hashMap2), false);
        f32608b = new byte[0];
        f32609c = new byte[]{0};
    }
}
