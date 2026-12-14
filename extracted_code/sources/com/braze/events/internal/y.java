package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.models.n f24542a;

    public y(com.braze.models.n session) {
        Intrinsics.d(session, "session");
        this.f24542a = session;
        if (session.f24886d) {
            throw new IllegalArgumentException("Session created events cannot be created with already sealed sessions.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && Intrinsics.areEqual(this.f24542a, ((y) obj).f24542a);
    }

    public final int hashCode() {
        return this.f24542a.hashCode();
    }

    public final String toString() {
        return "SessionCreatedEvent(session=" + this.f24542a + ")";
    }
}
