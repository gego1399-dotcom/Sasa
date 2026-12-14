package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class mKN extends cQM {

    /* renamed from: f9, reason: collision with root package name */
    public final int f37688f9;
    public final Throwable gmP;
    public final String sVU;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public mKN(int r3, java.lang.String r4, java.lang.Throwable r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 1
            if (r0 == 0) goto L5
            r3 = 0
        L5:
            r6 = r6 & 4
            r0 = 0
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Network Exception: URL: "
            r6.<init>(r1)
            r6.append(r4)
            java.lang.String r1 = " Status: "
            r6.append(r1)
            r6.append(r3)
            java.lang.String r1 = " Cause: "
            r6.append(r1)
            if (r5 == 0) goto L28
            java.lang.String r0 = r5.getMessage()
        L28:
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r2.<init>(r6, r5)
            r2.f37688f9 = r3
            r2.sVU = r4
            r2.gmP = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.mKN.<init>(int, java.lang.String, java.lang.Throwable, int):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mKN)) {
            return false;
        }
        mKN mkn = (mKN) obj;
        return this.f37688f9 == mkn.f37688f9 && Intrinsics.areEqual(this.sVU, mkn.sVU) && Intrinsics.areEqual(this.gmP, mkn.gmP);
    }

    @Override // com.incognia.internal.cQM, java.lang.Throwable
    public final Throwable getCause() {
        return this.gmP;
    }

    public final int hashCode() {
        int b7 = VpS.b(this.sVU, Integer.hashCode(this.f37688f9) * 31, 31);
        Throwable th2 = this.gmP;
        return b7 + (th2 == null ? 0 : th2.hashCode());
    }
}
