package com.google.android.gms.internal.measurement;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class E5 implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gd.s f29648b;

    public /* synthetic */ E5(gd.s sVar, int i10) {
        this.f29647a = i10;
        this.f29648b = sVar;
    }

    @Override // gd.s
    public final Object get() {
        int i10 = this.f29647a;
        gd.s sVar = this.f29648b;
        switch (i10) {
            case 0:
                Object obj = C2369z5.f30519j;
                return (X6) ((gd.g) sVar.get()).c();
            default:
                md.U u = (md.U) sVar.get();
                u.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                md.c0 c0Var = new md.c0(CallableC2202i7.f30253a);
                return new md.V(c0Var, ((md.X) u).f51815b.schedule(c0Var, 10000L, timeUnit));
        }
    }
}
