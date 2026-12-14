package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class uR2 {

    /* renamed from: W, reason: collision with root package name */
    public final long f38263W;

    /* renamed from: b, reason: collision with root package name */
    public final long f38264b;

    /* renamed from: f9, reason: collision with root package name */
    public final qWe f38265f9;

    public uR2(long j10, long j11, qWe qwe) {
        this.f38264b = j10;
        this.f38263W = j11;
        this.f38265f9 = qwe;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uR2)) {
            return false;
        }
        uR2 ur2 = (uR2) obj;
        return this.f38264b == ur2.f38264b && this.f38263W == ur2.f38263W && Intrinsics.areEqual(this.f38265f9, ur2.f38265f9);
    }

    public final int hashCode() {
        int b7 = lci.b(this.f38263W, Long.hashCode(this.f38264b) * 31, 31);
        qWe qwe = this.f38265f9;
        return b7 + (qwe == null ? 0 : qwe.hashCode());
    }
}
