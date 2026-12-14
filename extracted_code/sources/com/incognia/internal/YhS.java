package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class YhS implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f36799b = LazyKt.lazy(WhI.f36656b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36799b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        P6 p62;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = (String) this.f36799b.getValue();
            synchronized (BPv.f35205b) {
                try {
                    kT kTVar = QHn.f36286b;
                    String str2 = BPv.f35204W;
                    P6 p63 = (P6) kTVar.b(avG.f36918b, str2);
                    if (p63 == null) {
                        p63 = new P6();
                    }
                    p62 = new P6(p63.f36182b);
                    kTVar.b(str2, new P6(), vA.f38329b);
                } finally {
                }
            }
            m66constructorimpl = Result.m66constructorimpl(new iO(str, p62));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
