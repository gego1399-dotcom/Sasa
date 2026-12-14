package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.n f24518a;

    public g(com.braze.requests.n request) {
        Intrinsics.d(request, "request");
        this.f24518a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.areEqual(this.f24518a, ((g) obj).f24518a);
    }

    public final int hashCode() {
        return this.f24518a.hashCode();
    }

    public final String toString() {
        return "DispatchSucceededEvent(request=" + this.f24518a + ")";
    }
}
