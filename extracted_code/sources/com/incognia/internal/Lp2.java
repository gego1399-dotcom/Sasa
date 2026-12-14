package com.incognia.internal;

import android.location.Location;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Lp2 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35870W = LazyKt.lazy(pmm.f37894b);

    /* renamed from: b, reason: collision with root package name */
    public final fJi f35871b;

    public Lp2(fJi fji) {
        this.f35871b = fji;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35870W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        Integer num;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (CnH.b(CnH.f35271b, 31, 0, 2)) {
                Location location = new Location("");
                location.setMock(true);
                this.f35871b.getClass();
                num = fJi.b(location);
            } else {
                num = null;
            }
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35870W.getValue(), num, new Jj6(new I7U(num))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
