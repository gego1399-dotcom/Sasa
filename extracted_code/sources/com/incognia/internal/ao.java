package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ao {

    /* renamed from: W, reason: collision with root package name */
    public final NnB f36906W;

    /* renamed from: b, reason: collision with root package name */
    public final k7Q f36907b;

    public ao(k7Q k7q, NnB nnB) {
        this.f36907b = k7q;
        this.f36906W = nnB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ao)) {
            return false;
        }
        ao aoVar = (ao) obj;
        return Intrinsics.areEqual(this.f36907b, aoVar.f36907b) && Intrinsics.areEqual(this.f36906W, aoVar.f36906W);
    }

    public final int hashCode() {
        k7Q k7q = this.f36907b;
        int hashCode = (k7q == null ? 0 : k7q.hashCode()) * 31;
        NnB nnB = this.f36906W;
        return hashCode + (nnB != null ? nnB.hashCode() : 0);
    }
}
