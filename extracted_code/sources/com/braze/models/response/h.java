package com.braze.models.response;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h implements d {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.n f24914a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24915b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24916c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24917d;

    public h(com.braze.requests.n originalRequest, int i10, String str, String str2) {
        Intrinsics.d(originalRequest, "originalRequest");
        this.f24914a = originalRequest;
        this.f24915b = i10;
        this.f24916c = str;
        this.f24917d = str2;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f24917d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f24914a, hVar.f24914a) && this.f24915b == hVar.f24915b && Intrinsics.areEqual(this.f24916c, hVar.f24916c) && Intrinsics.areEqual(this.f24917d, hVar.f24917d);
    }

    public final int hashCode() {
        int e10 = B.e(this.f24915b, this.f24914a.hashCode() * 31, 31);
        String str = this.f24916c;
        int hashCode = (e10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f24917d;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        int i10 = this.f24915b;
        String str = this.f24916c;
        String str2 = this.f24917d;
        StringBuilder sb2 = new StringBuilder("{code = ");
        sb2.append(i10);
        sb2.append(", reason = ");
        sb2.append(str);
        sb2.append(", message = ");
        return B.q(sb2, str2, "}");
    }
}
