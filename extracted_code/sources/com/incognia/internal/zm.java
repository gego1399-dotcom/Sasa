package com.incognia.internal;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zm {

    /* renamed from: W, reason: collision with root package name */
    public final double f38770W;

    /* renamed from: b, reason: collision with root package name */
    public final double f38771b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f38772f9;

    public zm(double d7, double d8, Long l10) {
        this.f38771b = d7;
        this.f38770W = d8;
        this.f38772f9 = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm)) {
            return false;
        }
        zm zmVar = (zm) obj;
        return Double.compare(this.f38771b, zmVar.f38771b) == 0 && Double.compare(this.f38770W, zmVar.f38770W) == 0 && Intrinsics.areEqual(this.f38772f9, zmVar.f38772f9);
    }

    public final int hashCode() {
        int b7 = AbstractC0032a.b(this.f38770W, Double.hashCode(this.f38771b) * 31, 31);
        Long l10 = this.f38772f9;
        return b7 + (l10 == null ? 0 : l10.hashCode());
    }
}
