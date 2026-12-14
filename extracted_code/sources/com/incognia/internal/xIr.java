package com.incognia.internal;

import dg.Y;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class xIr implements Rfd {
    public static final String PqK = (String) wGk.f38516hl.getValue();

    /* renamed from: J, reason: collision with root package name */
    public final String f38611J;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f38612W;

    /* renamed from: b, reason: collision with root package name */
    public final P0 f38613b;

    /* renamed from: f9, reason: collision with root package name */
    public final L7E f38614f9;
    public final boolean gmP;
    public boolean sVU;

    public xIr(P0 p02, F3q f3q, boolean z5) {
        Boolean bool;
        this.f38613b = p02;
        this.f38612W = z5;
        L7E l7e = new L7E(p02.W(), f3q.f35427b, f3q.f35426W);
        this.f38614f9 = l7e;
        AI b7 = l7e.f35830W.b(l7e.f35831b);
        this.gmP = (b7 == null || (bool = b7.gmP) == null) ? false : bool.booleanValue();
        this.f38611J = PqK + p02.W();
    }

    public static final void f9(Function1 function1, xIr xir) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new TYz(xir.f38613b.W())))));
    }

    public final boolean W(pl2 pl2Var, Function1 function1) {
        Boolean bool;
        L7E l7e = this.f38614f9;
        AI b7 = l7e.f35830W.b(l7e.f35831b);
        if ((b7 == null || (bool = b7.f35137f9) == null) ? true : bool.booleanValue()) {
            return false;
        }
        pl2Var.b(new Y(function1, this, 1));
        return true;
    }

    public final boolean b(pl2 pl2Var, Function1 function1) {
        if (!this.sVU) {
            return false;
        }
        pl2Var.b(new Y(function1, this, 0));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (((r1 == null || (r1 = r1.f35134J) == null) ? true : r1.booleanValue()) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.pl2 r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11, java.util.ArrayList r12) {
        /*
            r8 = this;
            boolean r0 = r8.b(r9, r11)
            if (r0 != 0) goto L7a
            boolean r0 = r8.W(r9, r11)
            if (r0 != 0) goto L7a
            boolean r0 = r8.b(r9, r11, r12)
            if (r0 == 0) goto L14
            goto L7a
        L14:
            r0 = 1
            r8.sVU = r0
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            kotlin.jvm.internal.u r7 = new kotlin.jvm.internal.u
            r7.<init>()
            r1 = -1
            r7.f50900a = r1
            com.incognia.internal.L7E r1 = r8.f38614f9
            com.incognia.internal.ccL r2 = r1.f35830W
            java.lang.String r3 = r1.f35831b
            com.incognia.internal.AI r2 = r2.b(r3)
            if (r2 == 0) goto L39
            java.lang.Boolean r2 = r2.f35137f9
            if (r2 == 0) goto L39
            boolean r2 = r2.booleanValue()
            goto L3a
        L39:
            r2 = r0
        L3a:
            if (r2 == 0) goto L53
            com.incognia.internal.ccL r2 = r1.f35830W
            java.lang.String r1 = r1.f35831b
            com.incognia.internal.AI r1 = r2.b(r1)
            if (r1 == 0) goto L4f
            java.lang.Boolean r1 = r1.f35134J
            if (r1 == 0) goto L4f
            boolean r1 = r1.booleanValue()
            goto L50
        L4f:
            r1 = r0
        L50:
            if (r1 == 0) goto L53
            goto L54
        L53:
            r0 = 0
        L54:
            if (r0 == 0) goto L60
            com.incognia.internal.pl2 r0 = com.incognia.internal.mXi.f37696b
            java.lang.String r0 = r8.f38611J
            int r0 = com.incognia.internal.mXi.b(r0)
            r7.f50900a = r0
        L60:
            com.incognia.internal.P0 r0 = r8.f38613b
            com.incognia.internal.yE r1 = new com.incognia.internal.yE
            r3 = r8
            r2 = r9
            r6 = r10
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = r1
            com.incognia.internal.WA r1 = new com.incognia.internal.WA
            r3 = r2
            r6 = r5
            r2 = r7
            r7 = r11
            r5 = r4
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.b(r9, r1)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.xIr.b(com.incognia.internal.pl2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.util.ArrayList):void");
    }

    public static final void W(Function1 function1, xIr xir) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new bJ(xir.f38613b.W())))));
    }

    public static final void b(Function1 function1, xIr xir) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new uAV(xir.f38613b.W())))));
    }

    public final boolean b(pl2 pl2Var, Function1 function1, ArrayList arrayList) {
        if (this.f38614f9.b(arrayList)) {
            return false;
        }
        pl2Var.b(new Y(function1, this, 2));
        return true;
    }
}
