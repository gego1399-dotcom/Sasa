package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a1 {

    /* renamed from: W, reason: collision with root package name */
    public final Integer f36874W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36875b;

    public a1(String str, Integer num) {
        this.f36875b = str;
        this.f36874W = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.areEqual(this.f36875b, a1Var.f36875b) && Intrinsics.areEqual(this.f36874W, a1Var.f36874W);
    }

    public final int hashCode() {
        String str = this.f36875b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f36874W;
        return hashCode + (num != null ? num.hashCode() : 0);
    }
}
