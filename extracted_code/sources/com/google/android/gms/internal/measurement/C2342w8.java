package com.google.android.gms.internal.measurement;

import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.measurement.w8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2342w8 extends Qb.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30488b;

    public /* synthetic */ C2342w8(int i10) {
        this.f30488b = i10;
    }

    @Override // Qb.a
    public final long y() {
        switch (this.f30488b) {
            case 0:
                return SystemClock.elapsedRealtimeNanos();
            default:
                return SystemClock.elapsedRealtime() * 1000000;
        }
    }
}
