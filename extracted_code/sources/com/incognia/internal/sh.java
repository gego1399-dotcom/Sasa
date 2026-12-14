package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class sh {

    /* renamed from: W, reason: collision with root package name */
    public final long f38104W;

    /* renamed from: b, reason: collision with root package name */
    public final int f38105b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f38106f9;

    public sh(int i10, long j10, String str) {
        this.f38105b = i10;
        this.f38104W = j10;
        this.f38106f9 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh)) {
            return false;
        }
        sh shVar = (sh) obj;
        return this.f38105b == shVar.f38105b && this.f38104W == shVar.f38104W && Intrinsics.areEqual(this.f38106f9, shVar.f38106f9);
    }

    public final int hashCode() {
        int b7 = lci.b(this.f38104W, Integer.hashCode(this.f38105b) * 31, 31);
        String str = this.f38106f9;
        return b7 + (str == null ? 0 : str.hashCode());
    }
}
