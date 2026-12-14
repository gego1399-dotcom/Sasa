package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.b f24519a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.actions.a f24520b;

    public g0(com.braze.triggers.events.b originalTriggerEvent, com.braze.triggers.actions.a failedTriggeredAction) {
        Intrinsics.d(originalTriggerEvent, "originalTriggerEvent");
        Intrinsics.d(failedTriggeredAction, "failedTriggeredAction");
        this.f24519a = originalTriggerEvent;
        this.f24520b = failedTriggeredAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual(this.f24519a, g0Var.f24519a) && Intrinsics.areEqual(this.f24520b, g0Var.f24520b);
    }

    public final int hashCode() {
        return this.f24520b.hashCode() + (this.f24519a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggeredActionRetryEvent(originalTriggerEvent=" + this.f24519a + ", failedTriggeredAction=" + this.f24520b + ")";
    }
}
