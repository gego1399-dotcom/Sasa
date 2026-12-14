package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.b f24537a;

    public r(com.braze.requests.b request) {
        Intrinsics.d(request, "request");
        this.f24537a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.areEqual(this.f24537a, ((r) obj).f24537a);
    }

    public final int hashCode() {
        return this.f24537a.hashCode();
    }

    public final String toString() {
        return "RequestDispatchStartedEvent(request=" + this.f24537a + ")";
    }
}
