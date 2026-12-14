package com.incognia.internal;

import dg.P;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class kVL implements toE {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cFV f37558b;

    public kVL(cFV cfv) {
        this.f37558b = cfv;
    }

    @Override // com.incognia.internal.toE
    public final void b(String str, boolean z5) {
    }

    @Override // com.incognia.internal.toE
    public final void b(BGx bGx) {
        cFV cfv = this.f37558b;
        njO.b(cfv, new P(cfv, bGx, 0));
    }

    public static final void b(cFV cfv, BGx bGx) {
        String str = cFV.f37024L;
        jVu b7 = cfv.b(true, true);
        cfv.f37026E--;
        if (cfv.Qs == null) {
            if (bGx == null || !P5q.b(bGx, b7)) {
                return;
            }
            Pair b8 = cfv.b(bGx, cFV.R());
            boolean booleanValue = ((Boolean) b8.f50799a).booleanValue();
            U91 u91 = (U91) b8.f50800b;
            if (booleanValue && u91 != null) {
                cfv.f37034f9.b(new Nh(u91));
            }
            QHn.f36286b.b(cFV.f37024L, bGx, pVP.f37864b);
            return;
        }
        if (bGx != null && P5q.b(bGx, b7)) {
            QHn.f36286b.b(cFV.f37024L, bGx, pVP.f37864b);
            Function1 function1 = cfv.Qs;
            if (function1 != null) {
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl(cFV.R())));
            }
            cfv.Qs = null;
            return;
        }
        if (cfv.f37026E == 0) {
            Function1 function12 = cfv.Qs;
            if (function12 != null) {
                function12.invoke(Result.m65boximpl(Result.m66constructorimpl(null)));
            }
            cfv.Qs = null;
        }
    }
}
