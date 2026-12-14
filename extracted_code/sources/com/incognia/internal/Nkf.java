package com.incognia.internal;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class Nkf {

    /* renamed from: W, reason: collision with root package name */
    public final long f36037W;

    /* renamed from: b, reason: collision with root package name */
    public final W6 f36038b;
    public Object sVU = null;

    /* renamed from: f9, reason: collision with root package name */
    public long f36039f9 = 0;

    public Nkf(W6 w6, long j10) {
        this.f36038b = w6;
        this.f36037W = j10;
    }

    public final void b(Object obj) {
        this.f36038b.getClass();
        this.f36039f9 = SystemClock.elapsedRealtime();
        this.sVU = obj;
    }

    public final boolean b() {
        if (this.sVU == null) {
            return true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = this.f36039f9;
        return elapsedRealtime < j10 || elapsedRealtime - j10 >= this.f36037W;
    }
}
