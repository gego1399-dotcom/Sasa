package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class dz {

    /* renamed from: J, reason: collision with root package name */
    public final String f37133J;
    public final String PqK;

    /* renamed from: R, reason: collision with root package name */
    public final Uxa f37134R;

    /* renamed from: V, reason: collision with root package name */
    public final Boolean f37135V;

    /* renamed from: W, reason: collision with root package name */
    public final long f37136W;

    /* renamed from: b, reason: collision with root package name */
    public final long f37137b;

    /* renamed from: f9, reason: collision with root package name */
    public final int f37138f9;
    public final long gmP;
    public final s9t olU;
    public final int sVU;

    public dz(long j10, long j11, int i10, int i11, long j12, String str, String str2, Boolean bool, s9t s9tVar, Uxa uxa) {
        this.f37137b = j10;
        this.f37136W = j11;
        this.f37138f9 = i10;
        this.sVU = i11;
        this.gmP = j12;
        this.f37133J = str;
        this.PqK = str2;
        this.f37135V = bool;
        this.olU = s9tVar;
        this.f37134R = uxa;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz)) {
            return false;
        }
        dz dzVar = (dz) obj;
        return this.f37137b == dzVar.f37137b && this.f37136W == dzVar.f37136W && this.f37138f9 == dzVar.f37138f9 && this.sVU == dzVar.sVU && this.gmP == dzVar.gmP && Intrinsics.areEqual(this.f37133J, dzVar.f37133J) && Intrinsics.areEqual(this.PqK, dzVar.PqK) && Intrinsics.areEqual(this.f37135V, dzVar.f37135V) && Intrinsics.areEqual(this.olU, dzVar.olU) && Intrinsics.areEqual(this.f37134R, dzVar.f37134R);
    }

    public final int hashCode() {
        int b7 = lci.b(this.gmP, ZnG.b(this.sVU, ZnG.b(this.f37138f9, lci.b(this.f37136W, Long.hashCode(this.f37137b) * 31, 31), 31), 31), 31);
        String str = this.f37133J;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.PqK;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f37135V;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        s9t s9tVar = this.olU;
        int hashCode4 = (hashCode3 + (s9tVar == null ? 0 : s9tVar.hashCode())) * 31;
        Uxa uxa = this.f37134R;
        return hashCode4 + (uxa != null ? uxa.hashCode() : 0);
    }
}
