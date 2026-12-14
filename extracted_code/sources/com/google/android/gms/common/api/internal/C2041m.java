package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;

/* renamed from: com.google.android.gms.common.api.internal.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2041m {

    /* renamed from: a, reason: collision with root package name */
    public final ApiKey f28900a;

    /* renamed from: b, reason: collision with root package name */
    public final Feature f28901b;

    public /* synthetic */ C2041m(ApiKey apiKey, Feature feature) {
        this.f28900a = apiKey;
        this.f28901b = feature;
    }

    public final /* synthetic */ ApiKey a() {
        return this.f28900a;
    }

    public final /* synthetic */ Feature b() {
        return this.f28901b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2041m) {
            C2041m c2041m = (C2041m) obj;
            if (Objects.equal(this.f28900a, c2041m.f28900a) && Objects.equal(this.f28901b, c2041m.f28901b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f28900a, this.f28901b);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("key", this.f28900a).add("feature", this.f28901b).toString();
    }
}
