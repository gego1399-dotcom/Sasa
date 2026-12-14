package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.d f24541a;

    public x(com.braze.models.response.d responseError) {
        Intrinsics.d(responseError, "responseError");
        this.f24541a = responseError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && Intrinsics.areEqual(this.f24541a, ((x) obj).f24541a);
    }

    public final int hashCode() {
        return this.f24541a.hashCode();
    }

    public final String toString() {
        return "ServerResponseErrorEvent(responseError=" + this.f24541a + ")";
    }
}
