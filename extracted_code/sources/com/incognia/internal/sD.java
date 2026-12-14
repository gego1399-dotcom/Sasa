package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class sD {

    /* renamed from: W, reason: collision with root package name */
    public final long f38068W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38069b;

    /* renamed from: f9, reason: collision with root package name */
    public Long f38070f9;

    public sD(String str, long j10) {
        this.f38069b = str;
        this.f38068W = j10;
        this.f38070f9 = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sD)) {
            return false;
        }
        sD sDVar = (sD) obj;
        return Intrinsics.areEqual(this.f38069b, sDVar.f38069b) && this.f38068W == sDVar.f38068W && Intrinsics.areEqual(this.f38070f9, sDVar.f38070f9);
    }

    public final int hashCode() {
        int b7 = lci.b(this.f38068W, this.f38069b.hashCode() * 31, 31);
        Long l10 = this.f38070f9;
        return b7 + (l10 == null ? 0 : l10.hashCode());
    }

    public sD(String str, long j10, Long l10) {
        this.f38069b = str;
        this.f38068W = j10;
        this.f38070f9 = l10;
    }
}
