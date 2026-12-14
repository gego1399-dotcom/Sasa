package com.braze.events.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final List f24527a;

    public l(List geofencesList) {
        Intrinsics.d(geofencesList, "geofencesList");
        this.f24527a = geofencesList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.areEqual(this.f24527a, ((l) obj).f24527a);
    }

    public final int hashCode() {
        return this.f24527a.hashCode();
    }

    public final String toString() {
        return "GeofencesReceivedEvent(geofencesList=" + this.f24527a + ")";
    }
}
