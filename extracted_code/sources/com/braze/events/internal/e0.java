package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f24514a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.models.k f24515b;

    public e0(String campaignId, com.braze.models.k pushClickEvent) {
        Intrinsics.d(campaignId, "campaignId");
        Intrinsics.d(pushClickEvent, "pushClickEvent");
        this.f24514a = campaignId;
        this.f24515b = pushClickEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.areEqual(this.f24514a, e0Var.f24514a) && Intrinsics.areEqual(this.f24515b, e0Var.f24515b);
    }

    public final int hashCode() {
        return this.f24515b.hashCode() + (this.f24514a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggerEligiblePushClickEvent(campaignId=" + this.f24514a + ", pushClickEvent=" + this.f24515b + ")";
    }
}
