package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GNY {

    /* renamed from: W, reason: collision with root package name */
    public final boolean f35555W;

    /* renamed from: b, reason: collision with root package name */
    public final zKA f35556b;

    public GNY(zKA zka, boolean z5) {
        this.f35556b = zka;
        this.f35555W = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GNY)) {
            return false;
        }
        GNY gny = (GNY) obj;
        return Intrinsics.areEqual(this.f35556b, gny.f35556b) && this.f35555W == gny.f35555W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f35556b.hashCode() * 31;
        boolean z5 = this.f35555W;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        return hashCode + i10;
    }
}
