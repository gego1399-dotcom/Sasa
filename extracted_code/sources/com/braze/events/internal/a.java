package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f24496a;

    public a(JSONObject bannersData) {
        Intrinsics.d(bannersData, "bannersData");
        this.f24496a = bannersData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.f24496a, ((a) obj).f24496a);
    }

    public final int hashCode() {
        return this.f24496a.hashCode();
    }

    public final String toString() {
        return "BannersReceivedEvent(bannersData=" + this.f24496a + ")";
    }
}
