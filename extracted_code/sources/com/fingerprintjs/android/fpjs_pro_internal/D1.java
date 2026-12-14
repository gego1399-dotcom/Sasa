package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.raw_signal_providers.file_timestamps.FileTimestamps;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.google.android.gms.location.LocationRequest;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class D1 {

    /* renamed from: b, reason: collision with root package name */
    public static int f27041b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f27042c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27043d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27044e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final W1 f27045a;

    public D1(W1 w12) {
        this.f27045a = w12;
    }

    public static int a() {
        int i10 = f27041b;
        int i11 = i10 % 7970297;
        f27041b = i10 + 1;
        if (i11 != 0) {
            return f27042c;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f27042c = maxMemory;
        return maxMemory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final N14263A23323 b(String str) {
        N14263A23323 n14263a23323;
        f27043d = (f27044e + 77) % 128;
        N14263A23323<String, Throwable> component5 = bi.component5(CollectionsKt.listOf(P28427.C1830p2.f27663e.vD14832N6715(), str));
        if (!(component5 instanceof component8)) {
            if (!(component5 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            int i10 = f27044e;
            int i11 = ((i10 & LocationRequest.PRIORITY_NO_POWER) + (i10 | LocationRequest.PRIORITY_NO_POWER)) % 128;
            f27043d = i11;
            int i12 = ((i11 | 19) << 1) - (i11 ^ 19);
            f27044e = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 80 / 0;
            }
            return component5;
        }
        int i14 = f27043d;
        f27044e = ((i14 ^ 125) + ((i14 & 125) << 1)) % 128;
        String str2 = (String) ((component8) component5).component9;
        W1 w12 = this.f27045a;
        C2002t0 c2002t0 = new C2002t0();
        try {
            n14263a23323 = new component8(new FileTimestamps(((Number) c2002t0.a(W1.b(w12, str2, P28427.C1863t3.f27696e.vD14832N6715()))).longValue(), ((Number) c2002t0.a(W1.b(w12, str2, P28427.P1.f27456e.vD14832N6715()))).longValue(), ((Number) c2002t0.a(W1.b(w12, str2, P28427.C1859t.f27692e.vD14832N6715()))).longValue()));
            W1.f27826a = (W1.f27827b + 29) % 128;
        } catch (A unused) {
            n14263a23323 = c2002t0.f28437a;
            if (n14263a23323 == null) {
                W1.f27826a = (W1.f27827b + 65) % 128;
                n14263a23323 = null;
            }
            int i15 = W1.f27827b;
            W1.f27826a = ((i15 & 65) + (i15 | 65)) % 128;
        }
        int i16 = f27044e;
        int i17 = (i16 & 113) + (i16 | 113);
        f27043d = i17 % 128;
        if (i17 % 2 == 0) {
            return n14263a23323;
        }
        throw null;
    }
}
