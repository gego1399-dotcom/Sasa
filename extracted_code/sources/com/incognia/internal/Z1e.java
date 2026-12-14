package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Z1e {

    /* renamed from: W, reason: collision with root package name */
    public final long f36814W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36815b;

    public Z1e(String str, long j10) {
        this.f36815b = str;
        this.f36814W = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z1e)) {
            return false;
        }
        Z1e z1e = (Z1e) obj;
        return Intrinsics.areEqual(this.f36815b, z1e.f36815b) && this.f36814W == z1e.f36814W;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36814W) + (this.f36815b.hashCode() * 31);
    }
}
