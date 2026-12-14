package com.braze.models.response;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f24897a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.requests.n f24898b;

    public e(String str, com.braze.requests.n originalRequest) {
        Intrinsics.d(originalRequest, "originalRequest");
        this.f24897a = str;
        this.f24898b = originalRequest;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f24897a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f24897a, eVar.f24897a) && Intrinsics.areEqual(this.f24898b, eVar.f24898b);
    }

    public final int hashCode() {
        String str = this.f24897a;
        return this.f24898b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "InvalidApiKeyError(errorMessage=" + this.f24897a + ", originalRequest=" + this.f24898b + ")";
    }
}
