package com.checkout.risk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i extends j {

    /* renamed from: a, reason: collision with root package name */
    public final String f26611a;

    public i(String requestId) {
        Intrinsics.d(requestId, "requestId");
        this.f26611a = requestId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.areEqual(this.f26611a, ((i) obj).f26611a);
    }

    public final int hashCode() {
        return this.f26611a.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("Success(requestId="), this.f26611a, ')');
    }
}
