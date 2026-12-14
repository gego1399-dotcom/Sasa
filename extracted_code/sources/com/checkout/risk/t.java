package com.checkout.risk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class t extends u {

    /* renamed from: a, reason: collision with root package name */
    public final String f26627a;

    public t(String deviceSessionId) {
        Intrinsics.d(deviceSessionId, "deviceSessionId");
        this.f26627a = deviceSessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.areEqual(this.f26627a, ((t) obj).f26627a);
    }

    public final int hashCode() {
        return this.f26627a.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("Success(deviceSessionId="), this.f26627a, ')');
    }
}
