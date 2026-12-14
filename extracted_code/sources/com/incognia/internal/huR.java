package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class huR {
    public final s9t DOu;

    /* renamed from: J, reason: collision with root package name */
    public final String f37365J;
    public final String PqK;

    /* renamed from: R, reason: collision with root package name */
    public final MOB f37366R;

    /* renamed from: V, reason: collision with root package name */
    public final Boolean f37367V;

    /* renamed from: W, reason: collision with root package name */
    public final long f37368W;

    /* renamed from: b, reason: collision with root package name */
    public final long f37369b;

    /* renamed from: f9, reason: collision with root package name */
    public final int f37370f9;
    public final long gmP;
    public final String olU;
    public final int sVU;

    public huR(long j10, long j11, int i10, int i11, long j12, String str, String str2, Boolean bool, String str3, MOB mob, s9t s9tVar) {
        this.f37369b = j10;
        this.f37368W = j11;
        this.f37370f9 = i10;
        this.sVU = i11;
        this.gmP = j12;
        this.f37365J = str;
        this.PqK = str2;
        this.f37367V = bool;
        this.olU = str3;
        this.f37366R = mob;
        this.DOu = s9tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof huR)) {
            return false;
        }
        huR hur = (huR) obj;
        return this.f37369b == hur.f37369b && this.f37368W == hur.f37368W && this.f37370f9 == hur.f37370f9 && this.sVU == hur.sVU && this.gmP == hur.gmP && Intrinsics.areEqual(this.f37365J, hur.f37365J) && Intrinsics.areEqual(this.PqK, hur.PqK) && Intrinsics.areEqual(this.f37367V, hur.f37367V) && Intrinsics.areEqual(this.olU, hur.olU) && Intrinsics.areEqual(this.f37366R, hur.f37366R) && Intrinsics.areEqual(this.DOu, hur.DOu);
    }

    public final int hashCode() {
        int b7 = lci.b(this.gmP, ZnG.b(this.sVU, ZnG.b(this.f37370f9, lci.b(this.f37368W, Long.hashCode(this.f37369b) * 31, 31), 31), 31), 31);
        String str = this.f37365J;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.PqK;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f37367V;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.olU;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MOB mob = this.f37366R;
        int hashCode5 = (hashCode4 + (mob == null ? 0 : mob.hashCode())) * 31;
        s9t s9tVar = this.DOu;
        return hashCode5 + (s9tVar != null ? s9tVar.hashCode() : 0);
    }
}
