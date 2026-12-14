package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final JSONArray f24525a;

    public i(JSONArray featureFlagsData) {
        Intrinsics.d(featureFlagsData, "featureFlagsData");
        this.f24525a = featureFlagsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.areEqual(this.f24525a, ((i) obj).f24525a);
    }

    public final int hashCode() {
        return this.f24525a.hashCode();
    }

    public final String toString() {
        return "FeatureFlagsReceivedEvent(featureFlagsData=" + this.f24525a + ")";
    }
}
