package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class xK {

    /* renamed from: W, reason: collision with root package name */
    public final String f38615W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f38616b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f38617f9;
    public final XD sVU;

    public xK(Long l10, String str, long j10, XD xd) {
        this.f38616b = l10;
        this.f38615W = str;
        this.f38617f9 = j10;
        this.sVU = xd;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xK)) {
            return false;
        }
        xK xKVar = (xK) obj;
        return Intrinsics.areEqual(this.f38616b, xKVar.f38616b) && Intrinsics.areEqual(this.f38615W, xKVar.f38615W) && this.f38617f9 == xKVar.f38617f9 && Intrinsics.areEqual(this.sVU, xKVar.sVU);
    }

    public final int hashCode() {
        Long l10 = this.f38616b;
        return this.sVU.hashCode() + lci.b(this.f38617f9, VpS.b(this.f38615W, (l10 == null ? 0 : l10.hashCode()) * 31, 31), 31);
    }
}
