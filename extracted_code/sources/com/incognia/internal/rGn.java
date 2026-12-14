package com.incognia.internal;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class rGn implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Ssq f38001W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f38002b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38003f9 = LazyKt.lazy(byg.f37012b);
    public final F4x sVU = new F4x();

    public rGn(Context context, Ssq ssq) {
        this.f38002b = context;
        this.f38001W = ssq;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38003f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        Wi wi2;
        try {
            Result.Companion companion = Result.INSTANCE;
            r3 b7 = this.f38001W.b();
            if (b7 == null) {
                wi2 = new Wi((String) this.f38003f9.getValue(), null);
            } else {
                this.sVU.getClass();
                long j10 = b7.f37988b;
                long j11 = b7.f37986W;
                long j12 = b7.f37989f9;
                String str = b7.f37983P;
                String str2 = b7.f37982L;
                wi2 = new Wi((String) this.f38003f9.getValue(), new D(j10, j11, j12, str, b7.DOu, b7.f37984R, this.f38002b.getApplicationInfo().className, b7.f37990n9, str2));
            }
            m66constructorimpl = Result.m66constructorimpl(wi2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
