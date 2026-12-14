package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class N6W {

    /* renamed from: W, reason: collision with root package name */
    public final int f35970W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35971b;

    public N6W(String str, int i10) {
        this.f35971b = str;
        this.f35970W = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N6W)) {
            return false;
        }
        N6W n6w = (N6W) obj;
        return Intrinsics.areEqual(this.f35971b, n6w.f35971b) && this.f35970W == n6w.f35970W;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35970W) + (this.f35971b.hashCode() * 31);
    }
}
