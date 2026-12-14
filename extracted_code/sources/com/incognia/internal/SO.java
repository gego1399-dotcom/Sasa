package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SO {

    /* renamed from: W, reason: collision with root package name */
    public final Long f36388W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f36389b;

    public SO(Long l10, Long l11) {
        this.f36389b = l10;
        this.f36388W = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SO)) {
            return false;
        }
        SO so = (SO) obj;
        return Intrinsics.areEqual(this.f36389b, so.f36389b) && Intrinsics.areEqual(this.f36388W, so.f36388W);
    }

    public final int hashCode() {
        Long l10 = this.f36389b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f36388W;
        return hashCode + (l11 != null ? l11.hashCode() : 0);
    }
}
