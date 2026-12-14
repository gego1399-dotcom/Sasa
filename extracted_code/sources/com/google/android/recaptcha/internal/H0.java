package com.google.android.recaptcha.internal;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public abstract class H0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f31749a;

    public H0(Unsafe unsafe) {
        this.f31749a = unsafe;
    }

    public abstract boolean a(long j10, Object obj);

    public abstract void b(Object obj, long j10, boolean z5);

    public abstract float c(long j10, Object obj);

    public abstract void d(Object obj, long j10, float f6);

    public abstract double e(long j10, Object obj);

    public abstract void f(Object obj, long j10, double d7);
}
