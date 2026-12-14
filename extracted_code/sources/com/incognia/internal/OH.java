package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OH {

    /* renamed from: W, reason: collision with root package name */
    public final NnB f36085W;

    /* renamed from: b, reason: collision with root package name */
    public final k7Q f36086b;

    public OH(k7Q k7q, NnB nnB) {
        this.f36086b = k7q;
        this.f36085W = nnB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OH)) {
            return false;
        }
        OH oh2 = (OH) obj;
        return Intrinsics.areEqual(this.f36086b, oh2.f36086b) && Intrinsics.areEqual(this.f36085W, oh2.f36085W);
    }

    public final int hashCode() {
        k7Q k7q = this.f36086b;
        int hashCode = (k7q == null ? 0 : k7q.hashCode()) * 31;
        NnB nnB = this.f36085W;
        return hashCode + (nnB != null ? nnB.hashCode() : 0);
    }
}
