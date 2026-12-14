package com.incognia.internal;

import android.os.SystemClock;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class xyU implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f38652b = LazyKt.lazy(T3.f36431b);

    public xyU(W6 w6) {
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38652b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new ecq((String) this.f38652b.getValue(), new oVD(SystemClock.elapsedRealtime(), System.currentTimeMillis(), W6.b(), TimeZone.getDefault().getID())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
