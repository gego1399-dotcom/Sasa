package com.fingerprintjs.android.fpjs_pro;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f26914a;

    public m(String str) {
        this.f26914a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.areEqual(this.f26914a, ((m) obj).f26914a);
    }

    public final int hashCode() {
        return this.f26914a.hashCode();
    }

    public final String toString() {
        return A.B.m("City(name=", this.f26914a, ")");
    }
}
