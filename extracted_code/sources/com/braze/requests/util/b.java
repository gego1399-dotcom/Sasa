package com.braze.requests.util;

import A.B;
import B5.X;
import U.m;
import android.os.SystemClock;
import com.braze.support.BrazeLogger;
import h1.AbstractC3533l;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: g, reason: collision with root package name */
    public static final int f25097g = (int) TimeUnit.SECONDS.toMillis(45);

    /* renamed from: a, reason: collision with root package name */
    public final int f25098a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25099b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25100c;

    /* renamed from: d, reason: collision with root package name */
    public final int f25101d;

    /* renamed from: e, reason: collision with root package name */
    public final Oj.e f25102e = Vb.c.a(SystemClock.uptimeMillis());

    /* renamed from: f, reason: collision with root package name */
    public int f25103f;

    public b(int i10, int i11, int i12, int i13) {
        this.f25098a = i10;
        this.f25099b = i11;
        this.f25100c = i12;
        this.f25101d = i13;
    }

    public final int a(int i10) {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new m(24, this), 7, (Object) null);
        Oj.e random = this.f25102e;
        int i11 = this.f25103f * this.f25101d;
        Intrinsics.d(random, "random");
        int min = Math.min(i10, i11) + random.c(Math.abs(i10 - i11) + 1);
        this.f25103f = Math.max(this.f25100c, Math.min(this.f25098a, min));
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new X(this, i10, min, 1), 7, (Object) null);
        return this.f25103f;
    }

    public final String toString() {
        int i10 = this.f25098a;
        int i11 = this.f25099b;
        int i12 = this.f25100c;
        int i13 = this.f25101d;
        Oj.e eVar = this.f25102e;
        int i14 = this.f25103f;
        boolean z5 = i14 != 0;
        StringBuilder k10 = j0.f.k(i10, i11, "ExponentialBackoffStateProvider(maxSleepDurationMs=", ", defaultNormalFlushIntervalMs=", ", minSleepDurationMs=");
        B.w(k10, i12, ", scaleFactor=", i13, ", randomSleepDurationGenerator=");
        k10.append(eVar);
        k10.append(", lastSleepDurationMs=");
        k10.append(i14);
        k10.append(", isBackingOff=");
        return AbstractC3533l.l(k10, z5, ")");
    }

    public static final String a(b bVar) {
        return j0.f.f(bVar.f25103f, "Computing new sleep delay. Previous sleep delay: ");
    }

    public static final String a(b bVar, int i10, int i11) {
        int i12 = bVar.f25103f;
        int i13 = bVar.f25098a;
        int i14 = bVar.f25100c;
        int i15 = bVar.f25101d;
        StringBuilder k10 = j0.f.k(i12, i10, "New sleep duration: ", " ms. Default sleep duration: ", " ms. Max sleep: ");
        B.w(k10, i13, " ms. Min sleep: ", i14, " ms. Scale factor: ");
        k10.append(i15);
        k10.append(" randomValueBetweenSleepIntervals: ");
        k10.append(i11);
        return k10.toString();
    }
}
