package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.f f24500a;

    public c0(com.braze.requests.f request) {
        Intrinsics.d(request, "request");
        this.f24500a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && Intrinsics.areEqual(this.f24500a, ((c0) obj).f24500a);
    }

    public final int hashCode() {
        return this.f24500a.hashCode();
    }

    public final String toString() {
        return "TriggerDispatchCompletedEvent(request=" + this.f24500a + ")";
    }
}
