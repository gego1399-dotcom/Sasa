package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HOf extends cQM {

    /* renamed from: f9, reason: collision with root package name */
    public final String f35628f9;
    public final Throwable sVU;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HOf(java.lang.String r3, java.lang.Throwable r4) {
        /*
            r2 = this;
            java.lang.String r0 = "Network Exception: Unknown error URL: "
            java.lang.String r1 = " Cause: "
            java.lang.StringBuilder r0 = Rh.C.v(r0, r3, r1)
            if (r4 == 0) goto Lf
            java.lang.String r1 = r4.getMessage()
            goto L10
        Lf:
            r1 = 0
        L10:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            r2.<init>(r0, r4, r1)
            r2.f35628f9 = r3
            r2.sVU = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.HOf.<init>(java.lang.String, java.lang.Throwable):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HOf)) {
            return false;
        }
        HOf hOf = (HOf) obj;
        return Intrinsics.areEqual(this.f35628f9, hOf.f35628f9) && Intrinsics.areEqual(this.sVU, hOf.sVU);
    }

    @Override // com.incognia.internal.cQM, java.lang.Throwable
    public final Throwable getCause() {
        return this.sVU;
    }

    public final int hashCode() {
        int hashCode = this.f35628f9.hashCode() * 31;
        Throwable th2 = this.sVU;
        return hashCode + (th2 == null ? 0 : th2.hashCode());
    }
}
