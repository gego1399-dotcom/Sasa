package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class jW {

    /* renamed from: W, reason: collision with root package name */
    public final NnB f37484W;

    /* renamed from: b, reason: collision with root package name */
    public final BGx f37485b;

    public jW(BGx bGx) {
        this.f37485b = bGx;
        this.f37484W = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jW)) {
            return false;
        }
        jW jWVar = (jW) obj;
        return Intrinsics.areEqual(this.f37485b, jWVar.f37485b) && Intrinsics.areEqual(this.f37484W, jWVar.f37484W);
    }

    public final int hashCode() {
        int hashCode = this.f37485b.hashCode() * 31;
        NnB nnB = this.f37484W;
        return hashCode + (nnB == null ? 0 : nnB.hashCode());
    }

    public jW(BGx bGx, NnB nnB) {
        this.f37485b = bGx;
        this.f37484W = nnB;
    }
}
