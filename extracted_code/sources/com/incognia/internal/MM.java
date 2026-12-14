package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MM {

    /* renamed from: J, reason: collision with root package name */
    public final String f35901J;
    public final String PqK;

    /* renamed from: V, reason: collision with root package name */
    public final Integer f35902V;

    /* renamed from: W, reason: collision with root package name */
    public final int f35903W;

    /* renamed from: b, reason: collision with root package name */
    public final int f35904b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f35905f9;
    public final boolean gmP;
    public final Boolean olU;
    public final boolean sVU;

    public MM(int i10, int i11, long j10, boolean z5, boolean z6, String str, String str2, Integer num, Boolean bool) {
        this.f35904b = i10;
        this.f35903W = i11;
        this.f35905f9 = j10;
        this.sVU = z5;
        this.gmP = z6;
        this.f35901J = str;
        this.PqK = str2;
        this.f35902V = num;
        this.olU = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MM)) {
            return false;
        }
        MM mm2 = (MM) obj;
        return this.f35904b == mm2.f35904b && this.f35903W == mm2.f35903W && this.f35905f9 == mm2.f35905f9 && this.sVU == mm2.sVU && this.gmP == mm2.gmP && Intrinsics.areEqual(this.f35901J, mm2.f35901J) && Intrinsics.areEqual(this.PqK, mm2.PqK) && Intrinsics.areEqual(this.f35902V, mm2.f35902V) && Intrinsics.areEqual(this.olU, mm2.olU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int b7 = lci.b(this.f35905f9, ZnG.b(this.f35903W, Integer.hashCode(this.f35904b) * 31, 31), 31);
        boolean z5 = this.sVU;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        int i11 = (b7 + i10) * 31;
        boolean z6 = this.gmP;
        int i12 = (i11 + (z6 ? 1 : z6 ? 1 : 0)) * 31;
        String str = this.f35901J;
        int hashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.PqK;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f35902V;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.olU;
        return hashCode3 + (bool != null ? bool.hashCode() : 0);
    }
}
