package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n52 {

    /* renamed from: W, reason: collision with root package name */
    public final NnB f37719W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37720b;

    public n52(String str, NnB nnB) {
        this.f37720b = str;
        this.f37719W = nnB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n52)) {
            return false;
        }
        n52 n52Var = (n52) obj;
        return Intrinsics.areEqual(this.f37720b, n52Var.f37720b) && Intrinsics.areEqual(this.f37719W, n52Var.f37719W);
    }

    public final int hashCode() {
        return this.f37719W.hashCode() + (this.f37720b.hashCode() * 31);
    }
}
