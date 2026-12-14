package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class OG implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f36084b = LazyKt.lazy(Cg.f35254b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36084b.getValue();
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
            CnH cnH = CnH.f35271b;
            m66constructorimpl = Result.m66constructorimpl(new GUg((String) wGk.f38435L.getValue(), new DdD(CnH.f35269W, CnH.f35272f9, CnH.sVU, CnH.gmP, CnH.f35264J, CnH.PqK, CnH.f35268V, CnH.olU, cnH.b(), CnH.f35273n9, CnH.f35270Y, cnH.W(), cnH.f9(), cnH.sVU(), cnH.PqK(), cnH.gmP(), cnH.J(), CnH.f35266P, CnH.f35265L, CnH.FL, CnH.ar)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
