package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.d f24517a;

    public f0(com.braze.triggers.events.d triggerEvent) {
        Intrinsics.d(triggerEvent, "triggerEvent");
        this.f24517a = triggerEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && Intrinsics.areEqual(this.f24517a, ((f0) obj).f24517a);
    }

    public final int hashCode() {
        return this.f24517a.hashCode();
    }

    public final String toString() {
        return "TriggerEventEvent(triggerEvent=" + this.f24517a + ")";
    }
}
