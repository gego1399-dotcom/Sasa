package com.fingerprintjs.android.fpjs_pro;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f26915a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26916b;

    public n(String str, String str2) {
        this.f26915a = str;
        this.f26916b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f26915a, nVar.f26915a) && Intrinsics.areEqual(this.f26916b, nVar.f26916b);
    }

    public final int hashCode() {
        return this.f26916b.hashCode() + (this.f26915a.hashCode() * 31);
    }

    public final String toString() {
        return A.B.o("Continent(code=", this.f26915a, ", name=", this.f26916b, ")");
    }
}
