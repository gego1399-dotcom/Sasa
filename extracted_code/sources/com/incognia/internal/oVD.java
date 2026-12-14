package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class oVD {

    /* renamed from: W, reason: collision with root package name */
    public final long f37810W;

    /* renamed from: b, reason: collision with root package name */
    public final long f37811b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f37812f9;
    public final String sVU;

    public oVD(long j10, long j11, Long l10, String str) {
        this.f37811b = j10;
        this.f37810W = j11;
        this.f37812f9 = l10;
        this.sVU = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oVD)) {
            return false;
        }
        oVD ovd = (oVD) obj;
        return this.f37811b == ovd.f37811b && this.f37810W == ovd.f37810W && Intrinsics.areEqual(this.f37812f9, ovd.f37812f9) && Intrinsics.areEqual(this.sVU, ovd.sVU);
    }

    public final int hashCode() {
        int b7 = lci.b(this.f37810W, Long.hashCode(this.f37811b) * 31, 31);
        Long l10 = this.f37812f9;
        return this.sVU.hashCode() + ((b7 + (l10 == null ? 0 : l10.hashCode())) * 31);
    }
}
