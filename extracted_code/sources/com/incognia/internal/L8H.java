package com.incognia.internal;

import bg.a;
import dg.C2971b;
import dg.C2980k;
import dg.C2981l;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class L8H implements Gg {

    /* renamed from: J, reason: collision with root package name */
    public final sr f35833J;
    public D5f PqK = aNe.f36890b;

    /* renamed from: V, reason: collision with root package name */
    public PIe f35834V;

    /* renamed from: W, reason: collision with root package name */
    public final yC1 f35835W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f35836b;

    /* renamed from: f9, reason: collision with root package name */
    public final Ssq f35837f9;
    public final CN1 gmP;
    public final wyZ sVU;

    public L8H(pl2 pl2Var, yC1 yc1, Ssq ssq, wyZ wyz, W6 w6, CN1 cn1, sr srVar) {
        this.f35836b = pl2Var;
        this.f35835W = yc1;
        this.f35837f9 = ssq;
        this.sVU = wyz;
        this.gmP = cn1;
        this.f35833J = srVar;
    }

    public static final void W() {
        AtomicReference atomicReference = DDS.f35308b;
        DDS.b(RXl.f36344b);
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.PqK = tOI.f38169b;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f35836b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.PqK = b66.f36939b;
        njO.b(this, new a(6, this));
    }

    public final void gmP() {
        Lsv.b(new B5.K(17, this));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.PqK;
    }

    public static final void b(L8H l8h) {
        Object m66constructorimpl;
        l8h.getClass();
        try {
            Result.Companion companion = Result.INSTANCE;
            ArrayList b7 = l8h.f35833J.b();
            if (!b7.isEmpty()) {
                Lsv.b(b7);
            }
            m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m69exceptionOrNullimpl(m66constructorimpl);
        if (l8h.gmP.b()) {
            l8h.gmP();
        }
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(5, this, cj0));
    }

    public static final void b(L8H l8h, Function0 function0) {
        PIe pIe = l8h.f35834V;
        if (pIe != null) {
            Lsv.b(pIe);
        }
        l8h.f35834V = null;
        l8h.PqK = L4.f35829b;
        function0.invoke();
    }

    public final void b(Throwable th2, boolean z5) {
        njO.b(this, new C2980k(this, th2, z5, 0));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 com.incognia.internal.PIe, still in use, count: 2, list:
          (r3v0 com.incognia.internal.PIe) from 0x0059: MOVE (r10v0 com.incognia.internal.PIe) = (r3v0 com.incognia.internal.PIe)
          (r3v0 com.incognia.internal.PIe) from 0x004f: MOVE (r10v3 com.incognia.internal.PIe) = (r3v0 com.incognia.internal.PIe)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void b(com.incognia.internal.L8H r23, java.lang.Throwable r24, boolean r25) {
        /*
            r0 = r23
            com.incognia.internal.CN1 r1 = r0.gmP
            boolean r1 = r1.b()
            if (r1 != 0) goto Lb
            return
        Lb:
            com.incognia.internal.wyZ r1 = r0.sVU
            com.incognia.internal.P3H r1 = r1.b()
            com.incognia.internal.Ssq r2 = r0.f35837f9
            com.incognia.internal.r3 r2 = r2.b()
            com.incognia.internal.PIe r3 = new com.incognia.internal.PIe
            long r4 = java.lang.System.currentTimeMillis()
            java.util.TimeZone r6 = java.util.TimeZone.getDefault()
            java.lang.String r6 = r6.getID()
            java.lang.String r7 = r24.getMessage()
            if (r7 != 0) goto L2d
            java.lang.String r7 = "Unknown error"
        L2d:
            java.lang.String r8 = kotlin.jvm.internal.k.X(r24)
            java.lang.String r11 = r1.f36176f9
            java.lang.String r12 = r1.f36175b
            java.lang.String r13 = r1.sVU
            java.lang.String r14 = r1.gmP
            java.lang.String r15 = r1.f36171J
            java.lang.String r9 = r1.PqK
            int r1 = r1.f36173V
            java.lang.String r17 = java.lang.String.valueOf(r1)
            r1 = 0
            if (r2 == 0) goto L4b
            java.lang.String r10 = r2.f37984R
            r18 = r10
            goto L4d
        L4b:
            r18 = r1
        L4d:
            if (r2 == 0) goto L59
            r10 = r3
            r19 = r4
            long r3 = r2.f37988b
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L5d
        L59:
            r10 = r3
            r19 = r4
            r3 = r1
        L5d:
            if (r2 == 0) goto L61
            java.lang.String r1 = r2.DOu
        L61:
            com.incognia.internal.hc r2 = com.incognia.internal.hc.f37343b
            kotlin.Lazy r2 = com.incognia.internal.wGk.lK
            java.lang.Object r2 = r2.getValue()
            r21 = r2
            java.lang.String r21 = (java.lang.String) r21
            r22 = 524288(0x80000, float:7.34684E-40)
            r4 = r19
            r19 = r3
            r3 = r10
            r10 = 1
            r20 = r1
            r16 = r9
            r9 = r25
            r3.<init>(r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            if (r25 == 0) goto L84
            r0.b(r3)
            return
        L84:
            com.incognia.internal.Lsv.b(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.L8H.b(com.incognia.internal.L8H, java.lang.Throwable, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v0 com.incognia.internal.PIe, still in use, count: 3, list:
          (r7v0 com.incognia.internal.PIe) from 0x00a1: MOVE (r31v1 com.incognia.internal.PIe) = (r7v0 com.incognia.internal.PIe)
          (r7v0 com.incognia.internal.PIe) from 0x009c: MOVE (r31v4 com.incognia.internal.PIe) = (r7v0 com.incognia.internal.PIe)
          (r7v0 com.incognia.internal.PIe) from 0x0091: MOVE (r31v5 com.incognia.internal.PIe) = (r7v0 com.incognia.internal.PIe)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void b(com.incognia.internal.L8H r30, java.util.List r31) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.L8H.b(com.incognia.internal.L8H, java.util.List):void");
    }

    public static final void b(boolean z5) {
        if (z5) {
            Lsv.b();
        }
    }

    public final void b(PIe pIe) {
        this.f35834V = pIe;
        this.f35835W.b(o.h(pIe), IH0.f35681b, new Ag.b(24, this, pIe));
    }

    public static final void b(L8H l8h, PIe pIe, boolean z5) {
        njO.b(l8h, new C2980k(z5, pIe, l8h));
    }

    public static final void b(boolean z5, PIe pIe, L8H l8h) {
        if (!z5) {
            Lsv.b(pIe);
        }
        l8h.f35834V = null;
        new pl2(Pgh.f36235b, true).b(new C2981l(0));
    }
}
