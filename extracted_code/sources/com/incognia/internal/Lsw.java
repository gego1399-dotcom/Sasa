package com.incognia.internal;

import java.net.SocketTimeoutException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Lsw extends cQM {

    /* renamed from: f9, reason: collision with root package name */
    public final String f35876f9;
    public final SocketTimeoutException sVU;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Lsw(java.lang.String r3, java.net.SocketTimeoutException r4) {
        /*
            r2 = this;
            java.lang.String r0 = "Network Exception: Network timeout URL: "
            java.lang.String r1 = " Cause: "
            java.lang.StringBuilder r0 = Rh.C.v(r0, r3, r1)
            java.lang.String r1 = r4.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            r2.<init>(r0, r4, r1)
            r2.f35876f9 = r3
            r2.sVU = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Lsw.<init>(java.lang.String, java.net.SocketTimeoutException):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lsw)) {
            return false;
        }
        Lsw lsw = (Lsw) obj;
        return Intrinsics.areEqual(this.f35876f9, lsw.f35876f9) && Intrinsics.areEqual(this.sVU, lsw.sVU);
    }

    @Override // com.incognia.internal.cQM, java.lang.Throwable
    public final Throwable getCause() {
        return this.sVU;
    }

    public final int hashCode() {
        int hashCode = this.f35876f9.hashCode() * 31;
        SocketTimeoutException socketTimeoutException = this.sVU;
        return hashCode + (socketTimeoutException == null ? 0 : socketTimeoutException.hashCode());
    }
}
