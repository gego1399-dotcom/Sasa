package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.m f24501a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.models.response.m f24502b;

    public d(com.braze.models.response.m oldConfig, com.braze.models.response.m newConfig) {
        Intrinsics.d(oldConfig, "oldConfig");
        Intrinsics.d(newConfig, "newConfig");
        this.f24501a = oldConfig;
        this.f24502b = newConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f24501a, dVar.f24501a) && Intrinsics.areEqual(this.f24502b, dVar.f24502b);
    }

    public final int hashCode() {
        return this.f24502b.hashCode() + (this.f24501a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfigChangeEvent(oldConfig=" + this.f24501a + ", newConfig=" + this.f24502b + ")";
    }
}
