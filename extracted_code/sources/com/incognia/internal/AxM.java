package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AxM {

    /* renamed from: W, reason: collision with root package name */
    public final FYk f35180W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35181b;

    /* renamed from: f9, reason: collision with root package name */
    public final r4 f35182f9;
    public final O0s sVU;

    public AxM(G1 g12, FYk fYk, r4 r4Var) {
        String b7 = g12.b();
        O0s o0s = new O0s(g12);
        this.f35181b = b7;
        this.f35180W = fYk;
        this.f35182f9 = r4Var;
        this.sVU = o0s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AxM)) {
            return false;
        }
        AxM axM = (AxM) obj;
        return Intrinsics.areEqual(this.f35181b, axM.f35181b) && Intrinsics.areEqual(this.f35180W, axM.f35180W) && Intrinsics.areEqual(this.f35182f9, axM.f35182f9) && Intrinsics.areEqual(this.sVU, axM.sVU);
    }

    public final int hashCode() {
        return this.sVU.hashCode() + ((this.f35182f9.hashCode() + ((this.f35180W.hashCode() + (this.f35181b.hashCode() * 31)) * 31)) * 31);
    }
}
