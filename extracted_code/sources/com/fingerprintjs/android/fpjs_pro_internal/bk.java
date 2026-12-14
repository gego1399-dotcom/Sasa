package com.fingerprintjs.android.fpjs_pro_internal;

import com.google.android.gms.location.LocationRequest;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class bk {

    /* renamed from: a, reason: collision with root package name */
    public static int f27950a;

    /* renamed from: b, reason: collision with root package name */
    public static int f27951b;

    static {
        b();
        a();
        f27950a = 0;
        f27951b = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <V, E> N14263A23323<V, E> D8871(N14263A23323<? extends N14263A23323<? extends V, ? extends E>, ? extends E> n14263a23323) {
        int i10 = (f27950a + 15) % 128;
        f27951b = i10;
        if (n14263a23323 instanceof component8) {
            int i11 = i10 + 101;
            f27950a = i11 % 128;
            if (i11 % 2 == 0) {
                return (N14263A23323) ((component8) n14263a23323).component9;
            }
            throw null;
        }
        if (!(n14263a23323 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        int i12 = i10 + 55;
        f27950a = i12 % 128;
        if (i12 % 2 == 0) {
            return n14263a23323;
        }
        throw null;
    }

    public static void a() {
    }

    public static void b() {
    }

    public static final <T> N14263A23323<T, Throwable> component5(Object obj) {
        f27950a = (f27951b + 7) % 128;
        if (Result.m73isSuccessimpl(obj)) {
            ResultKt.a(obj);
            return new component8(obj);
        }
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        Intrinsics.checkNotNull(m69exceptionOrNullimpl);
        setTopP6481 settopp6481 = new setTopP6481(m69exceptionOrNullimpl);
        int i10 = f27950a + LocationRequest.PRIORITY_NO_POWER;
        f27951b = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 14 / 0;
        }
        return settopp6481;
    }
}
