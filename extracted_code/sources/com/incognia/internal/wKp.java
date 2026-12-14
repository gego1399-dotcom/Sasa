package com.incognia.internal;

import dg.C2980k;
import dg.P;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class wKp implements toE {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cFV f38572b;

    public wKp(cFV cfv) {
        this.f38572b = cfv;
    }

    @Override // com.incognia.internal.toE
    public final void b(BGx bGx) {
        cFV cfv = this.f38572b;
        njO.b(cfv, new P(cfv, bGx, 1));
    }

    public static final void b(cFV cfv, BGx bGx) {
        String str = cFV.f37024L;
        if (bGx == null) {
            cfv.getClass();
            return;
        }
        if (P5q.b(bGx, cfv.b(false, true))) {
            BGx R5 = cFV.R();
            QHn.f36286b.b(cFV.f37024L, bGx, pVP.f37864b);
            Function1 function1 = cfv.Qs;
            if (function1 != null) {
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl(cFV.R())));
                cfv.Qs = null;
                return;
            }
            Pair b7 = cfv.b(bGx, R5);
            boolean booleanValue = ((Boolean) b7.f50799a).booleanValue();
            U91 u91 = (U91) b7.f50800b;
            if (!booleanValue || u91 == null) {
                return;
            }
            cfv.f37034f9.b(new Nh(u91));
        }
    }

    @Override // com.incognia.internal.toE
    public final void b(String str, boolean z5) {
        cFV cfv = this.f38572b;
        njO.b(cfv, new C2980k(cfv, str, z5, 2));
    }

    public static final void b(cFV cfv, String str, boolean z5) {
        Function1 function1;
        String str2 = cFV.f37024L;
        if (z5) {
            if (cfv.DOu() && (function1 = cfv.Qs) != null) {
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl(cFV.R())));
                cfv.Qs = null;
                return;
            } else {
                if (((JSONObject) cfv.f37033b.f36368b.get()).optBoolean(cFV.qnE, true)) {
                    cfv.f37034f9.b(new Nh(Kcw.f35802W));
                    return;
                }
                return;
            }
        }
        cfv.getClass();
    }
}
