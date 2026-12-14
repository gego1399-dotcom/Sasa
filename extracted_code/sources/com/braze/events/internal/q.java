package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.b f24536a;

    public q(com.braze.requests.b request) {
        Intrinsics.d(request, "request");
        this.f24536a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.areEqual(this.f24536a, ((q) obj).f24536a);
    }

    public final int hashCode() {
        return this.f24536a.hashCode();
    }

    public final String toString() {
        return "RequestDispatchCompletedEvent(request=" + this.f24536a + ")";
    }
}
