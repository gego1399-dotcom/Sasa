package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Ye8 {

    /* renamed from: J, reason: collision with root package name */
    public final Integer f36795J;
    public final Integer PqK;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f36796W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f36797b;

    /* renamed from: f9, reason: collision with root package name */
    public final ArrayList f36798f9;
    public final String gmP;
    public final ArrayList sVU;

    public Ye8(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, String str, Integer num, Integer num2) {
        this.f36797b = arrayList;
        this.f36796W = arrayList2;
        this.f36798f9 = arrayList3;
        this.sVU = arrayList4;
        this.gmP = str;
        this.f36795J = num;
        this.PqK = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ye8)) {
            return false;
        }
        Ye8 ye8 = (Ye8) obj;
        return Intrinsics.areEqual(this.f36797b, ye8.f36797b) && Intrinsics.areEqual(this.f36796W, ye8.f36796W) && Intrinsics.areEqual(this.f36798f9, ye8.f36798f9) && Intrinsics.areEqual(this.sVU, ye8.sVU) && Intrinsics.areEqual(this.gmP, ye8.gmP) && Intrinsics.areEqual(this.f36795J, ye8.f36795J) && Intrinsics.areEqual(this.PqK, ye8.PqK);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f36797b;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList arrayList2 = this.f36796W;
        int hashCode2 = (hashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList arrayList3 = this.f36798f9;
        int hashCode3 = (hashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        ArrayList arrayList4 = this.sVU;
        int hashCode4 = (hashCode3 + (arrayList4 == null ? 0 : arrayList4.hashCode())) * 31;
        String str = this.gmP;
        int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f36795J;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.PqK;
        return hashCode6 + (num2 != null ? num2.hashCode() : 0);
    }
}
