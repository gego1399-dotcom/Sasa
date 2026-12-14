package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.recaptcha.internal.y6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2595y6 {

    /* renamed from: b, reason: collision with root package name */
    public static final C2595y6 f32839b = new C2595y6();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f32840a = new AtomicReference(new J6(new Ye.f(1)));

    public final synchronized void a(H6 h6) {
        AtomicReference atomicReference = this.f32840a;
        Ye.f fVar = new Ye.f((J6) atomicReference.get());
        fVar.b(h6);
        atomicReference.set(new J6(fVar));
    }

    public final synchronized void b(K6 k62) {
        AtomicReference atomicReference = this.f32840a;
        Ye.f fVar = new Ye.f((J6) atomicReference.get());
        HashMap hashMap = fVar.f18754b;
        Class b7 = k62.b();
        if (hashMap.containsKey(b7)) {
            K6 k63 = (K6) hashMap.get(b7);
            if (!k63.equals(k62) || !k62.equals(k63)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(b7.toString()));
            }
        } else {
            hashMap.put(b7, k62);
        }
        atomicReference.set(new J6(fVar));
    }
}
