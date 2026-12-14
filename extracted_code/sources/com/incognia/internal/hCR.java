package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class hCR {

    /* renamed from: W, reason: collision with root package name */
    public final Long f37318W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f37319b;

    public hCR(Long l10, Long l11) {
        this.f37319b = l10;
        this.f37318W = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hCR)) {
            return false;
        }
        hCR hcr = (hCR) obj;
        return Intrinsics.areEqual(this.f37319b, hcr.f37319b) && Intrinsics.areEqual(this.f37318W, hcr.f37318W);
    }

    public final int hashCode() {
        Long l10 = this.f37319b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f37318W;
        return hashCode + (l11 != null ? l11.hashCode() : 0);
    }
}
