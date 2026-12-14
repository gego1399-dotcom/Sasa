package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class s8 {

    /* renamed from: W, reason: collision with root package name */
    public final long f38053W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38054b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f38055f9;
    public final long sVU;

    public s8(String str, long j10, long j11, long j12) {
        this.f38054b = str;
        this.f38053W = j10;
        this.f38055f9 = j11;
        this.sVU = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s8)) {
            return false;
        }
        s8 s8Var = (s8) obj;
        return Intrinsics.areEqual(this.f38054b, s8Var.f38054b) && this.f38053W == s8Var.f38053W && this.f38055f9 == s8Var.f38055f9 && this.sVU == s8Var.sVU;
    }

    public final int hashCode() {
        return Long.hashCode(this.sVU) + lci.b(this.f38055f9, lci.b(this.f38053W, this.f38054b.hashCode() * 31, 31), 31);
    }
}
