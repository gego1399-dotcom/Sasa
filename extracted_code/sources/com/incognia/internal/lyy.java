package com.incognia.internal;

import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class lyy extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public static final lyy f37657b = new lyy();

    public lyy() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object m66constructorimpl;
        boolean z5 = false;
        if (CnH.b(CnH.f35271b, 23, 0, 2)) {
            Lazy lazy = Mui.f35963b;
            try {
                Result.Companion companion = Result.INSTANCE;
                System.loadLibrary((String) wGk.imL.getValue());
                m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m69exceptionOrNullimpl(m66constructorimpl);
            z5 = Result.m73isSuccessimpl(m66constructorimpl);
        }
        return Boolean.valueOf(z5);
    }
}
