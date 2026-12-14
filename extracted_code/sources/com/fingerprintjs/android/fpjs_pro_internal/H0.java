package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.Regex;

/* loaded from: classes3.dex */
public final class H0 {
    public static N14263A23323 a(String str) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(al.m.p2(al.m.o2(al.m.n2(Regex.b(new Regex(P28427.F0.f27375e.vD14832N6715()), str), F0.f27144c), G0.f27153c)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return bk.component5(m66constructorimpl);
    }
}
