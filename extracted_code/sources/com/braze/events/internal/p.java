package com.braze.events.internal;

import A.B;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final long f24535a;

    public p(long j10) {
        this.f24535a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f24535a == ((p) obj).f24535a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24535a);
    }

    public final String toString() {
        return B.l("PushMaxRequestSuccessEvent(lastUpdateTime=", this.f24535a, ")");
    }
}
