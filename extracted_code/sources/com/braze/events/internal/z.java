package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.models.p f24543a;

    public z(com.braze.models.p sealedSession) {
        Intrinsics.d(sealedSession, "sealedSession");
        this.f24543a = sealedSession;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Intrinsics.areEqual(this.f24543a, ((z) obj).f24543a);
    }

    public final int hashCode() {
        return this.f24543a.hashCode();
    }

    public final String toString() {
        return "SessionSealedEvent(sealedSession=" + this.f24543a + ")";
    }
}
