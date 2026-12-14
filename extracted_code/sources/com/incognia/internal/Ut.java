package com.incognia.internal;

import android.location.Location;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Ut implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36530W = LazyKt.lazy(Jl.f35752b);

    /* renamed from: b, reason: collision with root package name */
    public final fJi f36531b;

    public Ut(fJi fji) {
        this.f36531b = fji;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36530W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        String str;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (CnH.b(CnH.f35271b, 31, 0, 2)) {
                Location location = new Location("");
                location.setMock(true);
                this.f36531b.getClass();
                str = location.toString();
            } else {
                str = null;
            }
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36530W.getValue(), str, new Hnm(new tKF(str))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
