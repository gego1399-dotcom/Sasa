package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.i f24526a;

    public k(com.braze.requests.i request) {
        Intrinsics.d(request, "request");
        this.f24526a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.areEqual(this.f24526a, ((k) obj).f24526a);
    }

    public final int hashCode() {
        return this.f24526a.hashCode();
    }

    public final String toString() {
        return "FeatureFlagsRequestSuccessEvent(request=" + this.f24526a + ")";
    }
}
