package com.incognia.internal;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HIN {

    /* renamed from: W, reason: collision with root package name */
    public final LinkedHashSet f35618W;

    /* renamed from: b, reason: collision with root package name */
    public final Set f35619b;

    /* renamed from: f9, reason: collision with root package name */
    public final LinkedHashSet f35620f9;
    public final NEA sVU;

    public HIN(Set set, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, NEA nea) {
        this.f35619b = set;
        this.f35618W = linkedHashSet;
        this.f35620f9 = linkedHashSet2;
        this.sVU = nea;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HIN)) {
            return false;
        }
        HIN hin = (HIN) obj;
        return Intrinsics.areEqual(this.f35619b, hin.f35619b) && Intrinsics.areEqual(this.f35618W, hin.f35618W) && Intrinsics.areEqual(this.f35620f9, hin.f35620f9) && Intrinsics.areEqual(this.sVU, hin.sVU);
    }

    public final int hashCode() {
        return this.sVU.hashCode() + ((this.f35620f9.hashCode() + ((this.f35618W.hashCode() + (this.f35619b.hashCode() * 31)) * 31)) * 31);
    }
}
