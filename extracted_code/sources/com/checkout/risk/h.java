package com.checkout.risk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h extends j {

    /* renamed from: a, reason: collision with root package name */
    public final String f26610a;

    public h(String str) {
        this.f26610a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.areEqual(this.f26610a, ((h) obj).f26610a);
    }

    public final int hashCode() {
        return this.f26610a.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("Failure(description="), this.f26610a, ')');
    }
}
