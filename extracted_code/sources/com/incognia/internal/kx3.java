package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class kx3 extends Oe5 {

    /* renamed from: W, reason: collision with root package name */
    public final String f37581W;

    public kx3(String str) {
        super(Rh.C.p("Data Exception: error obtaining ", str));
        this.f37581W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kx3) && Intrinsics.areEqual(this.f37581W, ((kx3) obj).f37581W);
    }

    public final int hashCode() {
        return this.f37581W.hashCode();
    }
}
