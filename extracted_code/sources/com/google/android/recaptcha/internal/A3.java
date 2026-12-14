package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class A3 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f31518a = new ConcurrentHashMap();

    public static final void a(int i10, long j10) {
        Integer valueOf = Integer.valueOf(i10);
        ConcurrentHashMap concurrentHashMap = f31518a;
        Object obj = concurrentHashMap.get(valueOf);
        if (obj == null) {
            obj = new C2601z3();
        }
        C2601z3 c2601z3 = (C2601z3) obj;
        c2601z3.f32846a++;
        c2601z3.f32847b += j10;
        c2601z3.f32848c = Math.max(j10, c2601z3.f32848c);
        concurrentHashMap.put(valueOf, c2601z3);
    }
}
