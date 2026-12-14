package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2146d1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f30181a;

    public abstract void a(Object obj, long j10, byte b7);

    public abstract boolean b(long j10, Object obj);

    public abstract boolean c(Level level);

    public abstract void d(d9 d9Var);

    public abstract void e(Object obj, long j10, boolean z5);

    public abstract float f(long j10, Object obj);

    public void g(RuntimeException runtimeException, D8 d8) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }

    public abstract void h(Object obj, long j10, float f6);

    public abstract double i(long j10, Object obj);

    public abstract void j(Object obj, long j10, double d7);
}
