package com.incognia.internal;

import dg.C2971b;
import dg.C2972c;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class jp implements Gg {

    /* renamed from: J, reason: collision with root package name */
    public final String f37506J;
    public D5f PqK = aNe.f36890b;

    /* renamed from: R, reason: collision with root package name */
    public final y6C f37507R;

    /* renamed from: V, reason: collision with root package name */
    public syj f37508V;

    /* renamed from: W, reason: collision with root package name */
    public final XuT f37509W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37510b;

    /* renamed from: f9, reason: collision with root package name */
    public final h3 f37511f9;
    public final CN1 gmP;
    public final y6C olU;
    public final W6 sVU;
    public static final String DOu = (String) wGk.yo0.getValue();
    public static final String IB = (String) wGk.aRN.getValue();
    public static final String Qs = (String) wGk.UJ.getValue();

    /* renamed from: E, reason: collision with root package name */
    public static final String f37504E = (String) wGk.qp.getValue();

    /* renamed from: n9, reason: collision with root package name */
    public static final String f37505n9 = (String) wGk.mim.getValue();

    public jp(pl2 pl2Var, XuT xuT, h3 h3Var, W6 w6, CN1 cn1, String str) {
        this.f37510b = pl2Var;
        this.f37509W = xuT;
        this.f37511f9 = h3Var;
        this.sVU = w6;
        this.gmP = cn1;
        this.f37506J = str;
        this.olU = new y6C(IB, pl2Var, new Gf(this));
        this.f37507R = new y6C(DOu, pl2Var, new NA(this));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.PqK = tOI.f38169b;
        this.f37509W.b(AZ.class, this.f37507R);
        this.f37509W.b(Ri.class, this.olU);
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37510b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.PqK = b66.f36939b;
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.PqK;
    }

    public static final void b(jp jpVar, Function0 function0) {
        jpVar.PqK = L4.f35829b;
        function0.invoke();
    }

    public final void b(CRN crn) {
        if (njO.b(this, new C2972c(15, this, crn))) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        crn.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KcS(Qs)))));
    }

    public static final void b(jp jpVar, Function1 function1) {
        if (!jpVar.gmP.b()) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new bJ(Qs)))));
            return;
        }
        syj syjVar = jpVar.f37508V;
        if (syjVar == null) {
            String str = jpVar.f37506J;
            String b7 = cxz.b();
            kT kTVar = QHn.f36287f9;
            String str2 = f37504E;
            Long sVU = kTVar.sVU(str2);
            syj syjVar2 = new syj(null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, b7, null, null, null, null, null, null, null, null, null, CnH.f35263E, String.valueOf(CnH.IB), null, null, null, null, null, 70901, null, null, null, null, null, null, null, TimeZone.getDefault().getID(), Long.valueOf(sVU != null ? sVU.longValue() : 0L), Long.valueOf(System.currentTimeMillis()), null);
            Long sVU2 = kTVar.sVU(str2);
            kTVar.b(str2, Long.valueOf((sVU2 != null ? sVU2.longValue() : 0L) + 1));
            jpVar.f37508V = syjVar2;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(syjVar2)));
            return;
        }
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(syjVar)));
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        this.f37509W.W(AZ.class, this.f37507R);
        this.f37509W.W(Ri.class, this.olU);
        njO.b(this, new C2971b(23, this, cj0));
    }
}
