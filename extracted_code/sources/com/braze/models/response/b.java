package com.braze.models.response;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f24891a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.requests.n f24892b;

    public b(String str, com.braze.requests.n originalRequest) {
        Intrinsics.d(originalRequest, "originalRequest");
        this.f24891a = str;
        this.f24892b = originalRequest;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f24891a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f24891a, bVar.f24891a) && Intrinsics.areEqual(this.f24892b, bVar.f24892b);
    }

    public final int hashCode() {
        String str = this.f24891a;
        return this.f24892b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "BasicResponseError(errorMessage=" + this.f24891a + ", originalRequest=" + this.f24892b + ")";
    }
}
