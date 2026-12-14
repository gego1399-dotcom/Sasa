package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.n f24516a;

    public f(com.braze.requests.n request) {
        Intrinsics.d(request, "request");
        this.f24516a = request;
        request.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.areEqual(this.f24516a, ((f) obj).f24516a);
    }

    public final int hashCode() {
        return this.f24516a.hashCode();
    }

    public final String toString() {
        return "DispatchFailedEvent(request=" + this.f24516a + ")";
    }
}
