package com.incognia.internal;

import dg.C2972c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class kP implements Gg {

    /* renamed from: W, reason: collision with root package name */
    public final Ssq f37545W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37546b;

    /* renamed from: f9, reason: collision with root package name */
    public D5f f37547f9 = aNe.f36890b;
    public static final String sVU = (String) wGk.Qs.getValue();
    public static final String gmP = (String) wGk.Wjn.getValue();

    public kP(pl2 pl2Var, Ssq ssq) {
        this.f37546b = pl2Var;
        this.f37545W = ssq;
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f37547f9 = tOI.f38169b;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37546b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f37547f9 = b66.f36939b;
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f37547f9;
    }

    public final void b(i1 i1Var) {
        if (njO.b(this, new C2972c(16, this, i1Var))) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        i1Var.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KcS(sVU)))).getValue());
        Unit unit = Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(com.incognia.internal.kP r8, kotlin.jvm.functions.Function1 r9) {
        /*
            com.incognia.internal.Ssq r8 = r8.f37545W
            com.incognia.internal.r3 r8 = r8.b()
            r0 = 0
            if (r8 == 0) goto L10
            long r1 = r8.f37986W
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            goto L11
        L10:
            r1 = r0
        L11:
            if (r8 == 0) goto L84
            com.incognia.internal.kT r2 = com.incognia.internal.QHn.f36286b
            java.lang.String r3 = com.incognia.internal.kP.gmP
            java.lang.Long r4 = r2.sVU(r3)
            if (r4 == 0) goto L27
            java.lang.Long r2 = r2.sVU(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r2 != 0) goto L84
        L27:
            java.lang.String r8 = r8.Qs
            if (r8 != 0) goto L2c
            goto L32
        L2c:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L32
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L32
            goto L33
        L32:
            r2 = r0
        L33:
            com.incognia.internal.SO r8 = new com.incognia.internal.SO
            if (r2 != 0) goto L38
            goto L68
        L38:
            java.util.zip.CRC32 r3 = new java.util.zip.CRC32     // Catch: java.lang.Throwable -> L68
            r3.<init>()     // Catch: java.lang.Throwable -> L68
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L68
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L68
            r5 = 8192(0x2000, float:1.14794E-41)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L51
        L46:
            int r6 = r4.read(r5)     // Catch: java.lang.Throwable -> L51
            if (r6 <= 0) goto L53
            r7 = 0
            r3.update(r5, r7, r6)     // Catch: java.lang.Throwable -> L51
            goto L53
        L51:
            r3 = move-exception
            goto L62
        L53:
            r7 = -1
            if (r6 != r7) goto L46
            long r5 = r3.getValue()     // Catch: java.lang.Throwable -> L51
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L51
            r4.close()     // Catch: java.lang.Throwable -> L68
            goto L69
        L62:
            throw r3     // Catch: java.lang.Throwable -> L63
        L63:
            r5 = move-exception
            P4.y.A(r4, r3)     // Catch: java.lang.Throwable -> L68
            throw r5     // Catch: java.lang.Throwable -> L68
        L68:
            r3 = r0
        L69:
            if (r2 == 0) goto L73
            long r4 = r2.length()
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
        L73:
            r8.<init>(r3, r0)
            com.incognia.internal.kT r0 = com.incognia.internal.QHn.f36286b
            java.lang.String r2 = com.incognia.internal.kP.sVU
            com.incognia.internal.FZA r3 = com.incognia.internal.FZA.f35503b
            r0.b(r2, r8, r3)
            java.lang.String r8 = com.incognia.internal.kP.gmP
            r0.b(r8, r1)
        L84:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            com.incognia.internal.kT r8 = com.incognia.internal.QHn.f36286b
            java.lang.String r0 = com.incognia.internal.kP.sVU
            com.incognia.internal.Ob r1 = com.incognia.internal.Ob.f36112b
            java.lang.Object r8 = r8.b(r1, r0)
            com.incognia.internal.SO r8 = (com.incognia.internal.SO) r8
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)
            kotlin.Result r8 = kotlin.Result.m65boximpl(r8)
            r9.invoke(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.kP.b(com.incognia.internal.kP, kotlin.jvm.functions.Function1):void");
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        this.f37547f9 = L4.f35829b;
        cj0.invoke();
    }
}
