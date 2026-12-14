package com.fingerprintjs.android.fpjs_pro;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final String f26865a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26866b;

    public A(String str, String str2) {
        this.f26865a = str;
        this.f26866b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return Intrinsics.areEqual(this.f26865a, a2.f26865a) && Intrinsics.areEqual(this.f26866b, a2.f26866b);
    }

    public final int hashCode() {
        return this.f26866b.hashCode() + (this.f26865a.hashCode() * 31);
    }

    public final String toString() {
        return A.B.o("Timestamp(global=", this.f26865a, ", subscription=", this.f26866b, ")");
    }
}
