package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.f f24503a;

    public d0(com.braze.requests.f request) {
        Intrinsics.d(request, "request");
        this.f24503a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && Intrinsics.areEqual(this.f24503a, ((d0) obj).f24503a);
    }

    public final int hashCode() {
        return this.f24503a.hashCode();
    }

    public final String toString() {
        return "TriggerDispatchStartedEvent(request=" + this.f24503a + ")";
    }
}
