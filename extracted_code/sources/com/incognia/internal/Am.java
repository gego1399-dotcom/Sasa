package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Am {

    /* renamed from: W, reason: collision with root package name */
    public final long f35167W;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f35168b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f35169f9;

    public Am(JSONObject jSONObject, long j10, long j11) {
        this.f35168b = jSONObject;
        this.f35167W = j10;
        this.f35169f9 = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Am)) {
            return false;
        }
        Am am2 = (Am) obj;
        return Intrinsics.areEqual(this.f35168b, am2.f35168b) && this.f35167W == am2.f35167W && this.f35169f9 == am2.f35169f9;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35169f9) + lci.b(this.f35167W, this.f35168b.hashCode() * 31, 31);
    }
}
