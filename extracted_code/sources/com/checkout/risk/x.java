package com.checkout.risk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f26636a;

    /* renamed from: b, reason: collision with root package name */
    public final y f26637b;

    public x(String publicKey, y yVar) {
        Intrinsics.d(publicKey, "publicKey");
        this.f26636a = publicKey;
        this.f26637b = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.areEqual(this.f26636a, xVar.f26636a) && this.f26637b == xVar.f26637b && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        return (this.f26637b.hashCode() + (this.f26636a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "RiskConfig(publicKey=" + this.f26636a + ", environment=" + this.f26637b + ", framesOptions=null)";
    }
}
