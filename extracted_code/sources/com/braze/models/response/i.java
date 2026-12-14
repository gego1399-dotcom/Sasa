package com.braze.models.response;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i implements d {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.n f24918a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24919b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24920c;

    public i(com.braze.requests.n originalRequest, int i10, String str) {
        Intrinsics.d(originalRequest, "originalRequest");
        this.f24918a = originalRequest;
        this.f24919b = i10;
        this.f24920c = str;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f24918a, iVar.f24918a) && this.f24919b == iVar.f24919b && Intrinsics.areEqual(this.f24920c, iVar.f24920c);
    }

    public final int hashCode() {
        int e10 = B.e(this.f24919b, this.f24918a.hashCode() * 31, 31);
        String str = this.f24920c;
        return e10 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "{code = " + this.f24919b + ", reason = " + this.f24920c + "}";
    }
}
