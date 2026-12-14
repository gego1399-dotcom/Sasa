package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class C3K {

    /* renamed from: W, reason: collision with root package name */
    public final Long f35221W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35222b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f35223f9;
    public final Long sVU;

    public C3K(String str, Long l10, Long l11, Long l12) {
        this.f35222b = str;
        this.f35221W = l10;
        this.f35223f9 = l11;
        this.sVU = l12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3K)) {
            return false;
        }
        C3K c3k = (C3K) obj;
        return Intrinsics.areEqual(this.f35222b, c3k.f35222b) && Intrinsics.areEqual(this.f35221W, c3k.f35221W) && Intrinsics.areEqual(this.f35223f9, c3k.f35223f9) && Intrinsics.areEqual(this.sVU, c3k.sVU);
    }

    public final int hashCode() {
        int hashCode = this.f35222b.hashCode() * 31;
        Long l10 = this.f35221W;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f35223f9;
        int hashCode3 = (hashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.sVU;
        return hashCode3 + (l12 != null ? l12.hashCode() : 0);
    }
}
