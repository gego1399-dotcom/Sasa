package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.enums.e f24533a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.enums.e f24534b;

    public o(com.braze.enums.e oldNetworkLevel, com.braze.enums.e newNetworkLevel) {
        Intrinsics.d(oldNetworkLevel, "oldNetworkLevel");
        Intrinsics.d(newNetworkLevel, "newNetworkLevel");
        this.f24533a = oldNetworkLevel;
        this.f24534b = newNetworkLevel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f24533a == oVar.f24533a && this.f24534b == oVar.f24534b;
    }

    public final int hashCode() {
        return this.f24534b.hashCode() + (this.f24533a.hashCode() * 31);
    }

    public final String toString() {
        return "NetworkLevelChangeEvent(oldNetworkLevel=" + this.f24533a + ", newNetworkLevel=" + this.f24534b + ")";
    }
}
