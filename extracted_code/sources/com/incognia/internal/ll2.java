package com.incognia.internal;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class ll2 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37631W = LazyKt.lazy(id.f37418b);

    /* renamed from: b, reason: collision with root package name */
    public final Dm f37632b;

    public ll2(Dm dm2) {
        this.f37632b = dm2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37631W.getValue();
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
            String str = (String) this.f37631W.getValue();
            Set b7 = this.f37632b.b();
            m66constructorimpl = Result.m66constructorimpl(new NmR(str, b7 != null ? CollectionsKt.G0(b7) : null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
