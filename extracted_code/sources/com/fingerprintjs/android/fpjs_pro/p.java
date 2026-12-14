package com.fingerprintjs.android.fpjs_pro;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f26919a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26920b;

    public p(String str, String str2) {
        this.f26919a = str;
        this.f26920b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f26919a, pVar.f26919a) && Intrinsics.areEqual(this.f26920b, pVar.f26920b);
    }

    public final int hashCode() {
        return this.f26920b.hashCode() + (this.f26919a.hashCode() * 31);
    }

    public final String toString() {
        return A.B.o("Subdivisions(isoCode=", this.f26919a, ", name=", this.f26920b, ")");
    }
}
