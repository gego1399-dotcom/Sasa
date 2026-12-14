package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.a f24499a;

    public c(com.braze.requests.a request) {
        Intrinsics.d(request, "request");
        this.f24499a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.areEqual(this.f24499a, ((c) obj).f24499a);
    }

    public final int hashCode() {
        return this.f24499a.hashCode();
    }

    public final String toString() {
        return "BannersRequestSuccessEvent(request=" + this.f24499a + ")";
    }
}
