package com.google.firebase.internal;

import com.google.android.gms.common.internal.Objects;

/* loaded from: classes3.dex */
public class InternalTokenResult {

    /* renamed from: a, reason: collision with root package name */
    public final String f33035a;

    public InternalTokenResult(String str) {
        this.f33035a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof InternalTokenResult) {
            return Objects.equal(this.f33035a, ((InternalTokenResult) obj).f33035a);
        }
        return false;
    }

    public String getToken() {
        return this.f33035a;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33035a);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("token", this.f33035a).toString();
    }
}
