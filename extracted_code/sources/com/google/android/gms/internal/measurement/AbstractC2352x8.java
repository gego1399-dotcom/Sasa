package com.google.android.gms.internal.measurement;

import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.measurement.x8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2352x8 {

    /* renamed from: a, reason: collision with root package name */
    public static final Qb.a f30501a;

    static {
        C2342w8 c2342w8;
        try {
            SystemClock.elapsedRealtimeNanos();
            c2342w8 = new C2342w8(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c2342w8 = new C2342w8(1);
        }
        f30501a = c2342w8;
    }
}
