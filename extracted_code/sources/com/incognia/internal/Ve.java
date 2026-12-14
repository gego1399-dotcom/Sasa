package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Ve {

    /* renamed from: J, reason: collision with root package name */
    public final Integer f36578J;
    public final Integer PqK;

    /* renamed from: V, reason: collision with root package name */
    public final ArrayList f36579V;

    /* renamed from: W, reason: collision with root package name */
    public final String f36580W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36581b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f36582f9;
    public final int gmP;
    public final Integer olU;
    public final int sVU;

    public Ve(String str, String str2, String str3, int i10, int i11, Integer num, Integer num2, ArrayList arrayList, Integer num3) {
        this.f36581b = str;
        this.f36580W = str2;
        this.f36582f9 = str3;
        this.sVU = i10;
        this.gmP = i11;
        this.f36578J = num;
        this.PqK = num2;
        this.f36579V = arrayList;
        this.olU = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ve)) {
            return false;
        }
        Ve ve2 = (Ve) obj;
        return Intrinsics.areEqual(this.f36581b, ve2.f36581b) && Intrinsics.areEqual(this.f36580W, ve2.f36580W) && Intrinsics.areEqual(this.f36582f9, ve2.f36582f9) && this.sVU == ve2.sVU && this.gmP == ve2.gmP && Intrinsics.areEqual(this.f36578J, ve2.f36578J) && Intrinsics.areEqual(this.PqK, ve2.PqK) && Intrinsics.areEqual(this.f36579V, ve2.f36579V) && Intrinsics.areEqual(this.olU, ve2.olU);
    }

    public final int hashCode() {
        String str = this.f36581b;
        int b7 = VpS.b(this.f36580W, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f36582f9;
        int b8 = ZnG.b(this.gmP, ZnG.b(this.sVU, (b7 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        Integer num = this.f36578J;
        int hashCode = (b8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.PqK;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        ArrayList arrayList = this.f36579V;
        int hashCode3 = (hashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Integer num3 = this.olU;
        return hashCode3 + (num3 != null ? num3.hashCode() : 0);
    }
}
