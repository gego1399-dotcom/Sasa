package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public abstract class I0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f29357a;

    public I0(Unsafe unsafe) {
        this.f29357a = unsafe;
    }

    public abstract double a(long j10, Object obj);

    public abstract float b(long j10, Object obj);

    public abstract void c(Object obj, long j10, boolean z5);

    public abstract void d(Object obj, long j10, double d7);

    public abstract void e(Object obj, long j10, float f6);

    public abstract boolean f(long j10, Object obj);
}
