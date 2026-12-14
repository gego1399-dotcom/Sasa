package com.google.android.gms.maps.model;

import Rh.C;
import lc.C4151b;

/* loaded from: classes3.dex */
public final class CustomCap extends Cap {

    /* renamed from: d, reason: collision with root package name */
    public final C4151b f30707d;

    /* renamed from: e, reason: collision with root package name */
    public final float f30708e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CustomCap(lc.C4151b r4, float r5) {
        /*
            r3 = this;
            java.lang.String r0 = "bitmapDescriptor must not be null"
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r4, r0)
            lc.b r0 = (lc.C4151b) r0
            r1 = 0
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1a
            r1 = 3
            java.lang.Float r2 = java.lang.Float.valueOf(r5)
            r3.<init>(r1, r0, r2)
            r3.f30707d = r4
            r3.f30708e = r5
            return
        L1a:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "refWidth must be positive"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.maps.model.CustomCap.<init>(lc.b, float):void");
    }

    @Override // com.google.android.gms.maps.model.Cap
    public final String toString() {
        StringBuilder v10 = C.v("[CustomCap: bitmapDescriptor=", String.valueOf(this.f30707d), " refWidth=");
        v10.append(this.f30708e);
        v10.append("]");
        return v10.toString();
    }
}
