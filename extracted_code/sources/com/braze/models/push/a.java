package com.braze.models.push;

import com.braze.models.outgoing.event.b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a extends b {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(java.lang.String r8, long r9) {
        /*
            r7 = this;
            java.lang.String r0 = "campaignId"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            com.braze.enums.d r2 = com.braze.enums.d.f24422H
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "cid"
            org.json.JSONObject r3 = r0.put(r1, r8)
            java.lang.String r8 = "put(...)"
            kotlin.jvm.internal.Intrinsics.c(r3, r8)
            double r4 = (double) r9
            r6 = 8
            r1 = r7
            r1.<init>(r2, r3, r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.models.push.a.<init>(java.lang.String, long):void");
    }

    public final String f() {
        String string = this.f24852b.getString("cid");
        Intrinsics.c(string, "getString(...)");
        return string;
    }
}
