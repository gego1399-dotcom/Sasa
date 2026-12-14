package com.braze.events.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f24524a;

    public h0(List triggeredActions) {
        Intrinsics.d(triggeredActions, "triggeredActions");
        this.f24524a = triggeredActions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && Intrinsics.areEqual(this.f24524a, ((h0) obj).f24524a);
    }

    public final int hashCode() {
        return this.f24524a.hashCode();
    }

    public final String toString() {
        return "TriggeredActionsReceivedEvent(triggeredActions=" + this.f24524a + ")";
    }
}
