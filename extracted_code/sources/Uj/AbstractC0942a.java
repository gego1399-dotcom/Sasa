package Uj;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0942a {
    static {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m73isSuccessimpl(m66constructorimpl)) {
            m66constructorimpl = Boolean.TRUE;
        }
        Object m66constructorimpl2 = Result.m66constructorimpl(m66constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m72isFailureimpl(m66constructorimpl2)) {
            m66constructorimpl2 = bool;
        }
        ((Boolean) m66constructorimpl2).getClass();
    }

    public static final C0947d a(Function1 compute) {
        Intrinsics.d(compute, "compute");
        return new C0947d(compute);
    }
}
