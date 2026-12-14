package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class fM implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37203W = LazyKt.lazy(Df.f35340b);

    /* renamed from: b, reason: collision with root package name */
    public final xi8 f37204b;

    public fM(xi8 xi8Var) {
        this.f37204b = xi8Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37203W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        DfE dfE;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (CnH.b(CnH.f35271b, 21, 0, 2)) {
                dfE = new DfE((String) wGk.Btp.getValue(), new p8(this.f37204b.olU(), this.f37204b.V(), xi8.b(), this.f37204b.DOu(), this.f37204b.sVU(), this.f37204b.J(), xi8.gmP(), this.f37204b.R(), this.f37204b.PqK(), this.f37204b.W(), this.f37204b.f9()));
            } else {
                dfE = new DfE((String) wGk.Btp.getValue(), null);
            }
            m66constructorimpl = Result.m66constructorimpl(dfE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
