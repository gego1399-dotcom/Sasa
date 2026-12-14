package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class FH implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35449W = LazyKt.lazy(UbY.f36513b);

    /* renamed from: b, reason: collision with root package name */
    public final xkd f35450b;

    public FH(xkd xkdVar) {
        this.f35450b = xkdVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35449W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[Catch: all -> 0x004a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:5:0x0005, B:20:0x0044), top: B:4:0x0005 }] */
    @Override // com.incognia.internal.P0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.yE r6, com.incognia.internal.WA r7) {
        /*
            r5 = this;
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L66
            com.incognia.internal.xkd r6 = r5.f35450b     // Catch: java.lang.Throwable -> L66
            r0 = 0
            com.incognia.internal.Ssq r1 = r6.f38641b     // Catch: java.lang.Throwable -> L4a
            java.lang.String r2 = r1.olU     // Catch: java.lang.Throwable -> L4a
            com.incognia.internal.OFM r3 = com.incognia.internal.OFM.f36083b     // Catch: java.lang.Throwable -> L41
            int r3 = r3.b()     // Catch: java.lang.Throwable -> L41
            java.lang.String r4 = r1.olU     // Catch: java.lang.Throwable -> L2e
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)     // Catch: java.lang.Throwable -> L2e
            if (r4 != 0) goto L1c
            boolean r4 = r1.f36422f9     // Catch: java.lang.Throwable -> L2e
            if (r4 != 0) goto L1c
            goto L2e
        L1c:
            android.content.pm.PackageManager r4 = r1.f36420W     // Catch: java.lang.Throwable -> L2e
            android.content.pm.PackageInfo r2 = com.incognia.internal.Uck.b(r4, r2, r3)     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L2e
            com.incognia.internal.H2T r1 = r1.sVU     // Catch: java.lang.Throwable -> L2e
            r1.getClass()     // Catch: java.lang.Throwable -> L2e
            com.incognia.internal.r3 r1 = com.incognia.internal.H2T.b(r2, r0)     // Catch: java.lang.Throwable -> L2e
            goto L2f
        L2e:
            r1 = r0
        L2f:
            if (r1 == 0) goto L41
            java.util.List r1 = r1.PqK     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L41
            r2 = 0
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L41
            android.content.pm.Signature r1 = (android.content.pm.Signature) r1     // Catch: java.lang.Throwable -> L41
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Throwable -> L41
            goto L42
        L41:
            r1 = r0
        L42:
            if (r1 == 0) goto L4a
            com.incognia.internal.Ssq r6 = r6.f38641b     // Catch: java.lang.Throwable -> L4a
            java.lang.Boolean r0 = r6.b(r1)     // Catch: java.lang.Throwable -> L4a
        L4a:
            kotlin.Lazy r6 = r5.f35449W     // Catch: java.lang.Throwable -> L66
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L66
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L66
            com.incognia.internal.Y7G r1 = new com.incognia.internal.Y7G     // Catch: java.lang.Throwable -> L66
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L66
            com.incognia.internal.P7R r2 = new com.incognia.internal.P7R     // Catch: java.lang.Throwable -> L66
            com.incognia.internal.pFh r3 = new com.incognia.internal.pFh     // Catch: java.lang.Throwable -> L66
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L66
            r2.<init>(r6, r0, r3)     // Catch: java.lang.Throwable -> L66
            java.lang.Object r6 = kotlin.Result.m66constructorimpl(r2)     // Catch: java.lang.Throwable -> L66
            goto L71
        L66:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m66constructorimpl(r6)
        L71:
            com.incognia.internal.Bo7.b(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.FH.b(com.incognia.internal.yE, com.incognia.internal.WA):void");
    }
}
