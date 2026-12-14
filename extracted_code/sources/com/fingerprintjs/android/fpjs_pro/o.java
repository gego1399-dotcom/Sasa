package com.fingerprintjs.android.fpjs_pro;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f26917a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26918b;

    public o(String str, String str2) {
        this.f26917a = str;
        this.f26918b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f26917a, oVar.f26917a) && Intrinsics.areEqual(this.f26918b, oVar.f26918b);
    }

    public final int hashCode() {
        return this.f26918b.hashCode() + (this.f26917a.hashCode() * 31);
    }

    public final String toString() {
        return A.B.o("Country(code=", this.f26917a, ", name=", this.f26918b, ")");
    }
}
