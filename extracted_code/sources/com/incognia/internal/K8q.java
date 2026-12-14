package com.incognia.internal;

import android.os.Environment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class K8q implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f35778b = LazyKt.lazy(Ijh.f35704b);

    public K8q(k8 k8Var) {
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35778b.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new hvm((String) wGk.jG.getValue(), new K0(Intrinsics.areEqual("mounted", Environment.getExternalStorageState()), k8.J(), k8.sVU(), k8.f9(), k8.b(), k8.gmP(), k8.W())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
