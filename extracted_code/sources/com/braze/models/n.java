package com.braze.models;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n extends p {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n() {
        /*
            r6 = this;
            com.braze.models.q r1 = new com.braze.models.q
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r2 = "randomUUID(...)"
            kotlin.jvm.internal.Intrinsics.c(r0, r2)
            r1.<init>(r0)
            double r2 = com.braze.support.DateTimeUtils.nowInSecondsPrecise()
            r5 = 0
            r4 = 0
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.models.n.<init>():void");
    }

    @Override // com.braze.models.p
    public final Double e() {
        return this.f24885c;
    }

    @Override // com.braze.models.p
    public final String toString() {
        return "\nMutableSession(sessionId=" + f() + ", startTime=" + g() + ", endTime=" + this.f24885c + ", isSealed=" + h() + ", duration=" + d() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q sessionId, double d7, Double d8, boolean z5) {
        super(sessionId, d7, d8, z5);
        Intrinsics.d(sessionId, "sessionId");
    }
}
