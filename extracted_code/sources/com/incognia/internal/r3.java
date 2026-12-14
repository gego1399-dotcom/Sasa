package com.incognia.internal;

import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class r3 {
    public final String DOu;

    /* renamed from: E, reason: collision with root package name */
    public final Integer f37980E;
    public final Bundle IB;

    /* renamed from: J, reason: collision with root package name */
    public final List f37981J;

    /* renamed from: L, reason: collision with root package name */
    public final String f37982L;

    /* renamed from: P, reason: collision with root package name */
    public final String f37983P;
    public final List PqK;
    public final String Qs;

    /* renamed from: R, reason: collision with root package name */
    public final String f37984R;

    /* renamed from: V, reason: collision with root package name */
    public final List f37985V;

    /* renamed from: W, reason: collision with root package name */
    public final long f37986W;

    /* renamed from: Y, reason: collision with root package name */
    public final List f37987Y;

    /* renamed from: b, reason: collision with root package name */
    public final long f37988b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f37989f9;
    public final List gmP;

    /* renamed from: n9, reason: collision with root package name */
    public final String f37990n9;
    public final Integer olU;
    public final boolean sVU;

    public r3(long j10, long j11, long j12, boolean z5, List list, List list2, List list3, List list4, Integer num, String str, String str2, Bundle bundle, String str3, Integer num2, String str4, List list5, String str5, String str6) {
        this.f37988b = j10;
        this.f37986W = j11;
        this.f37989f9 = j12;
        this.sVU = z5;
        this.gmP = list;
        this.f37981J = list2;
        this.PqK = list3;
        this.f37985V = list4;
        this.olU = num;
        this.f37984R = str;
        this.DOu = str2;
        this.IB = bundle;
        this.Qs = str3;
        this.f37980E = num2;
        this.f37990n9 = str4;
        this.f37987Y = list5;
        this.f37983P = str5;
        this.f37982L = str6;
    }

    public final boolean b() {
        List list;
        if (Build.VERSION.SDK_INT < 29 || (list = this.gmP) == null || ((list instanceof Collection) && list.isEmpty())) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ServiceInfo) it.next()).getForegroundServiceType() == 32) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) obj;
        return this.f37988b == r3Var.f37988b && this.f37986W == r3Var.f37986W && this.f37989f9 == r3Var.f37989f9 && this.sVU == r3Var.sVU && Intrinsics.areEqual(this.gmP, r3Var.gmP) && Intrinsics.areEqual(this.f37981J, r3Var.f37981J) && Intrinsics.areEqual(this.PqK, r3Var.PqK) && Intrinsics.areEqual(this.f37985V, r3Var.f37985V) && Intrinsics.areEqual(this.olU, r3Var.olU) && Intrinsics.areEqual(this.f37984R, r3Var.f37984R) && Intrinsics.areEqual(this.DOu, r3Var.DOu) && Intrinsics.areEqual(this.IB, r3Var.IB) && Intrinsics.areEqual(this.Qs, r3Var.Qs) && Intrinsics.areEqual(this.f37980E, r3Var.f37980E) && Intrinsics.areEqual(this.f37990n9, r3Var.f37990n9) && Intrinsics.areEqual(this.f37987Y, r3Var.f37987Y) && Intrinsics.areEqual(this.f37983P, r3Var.f37983P) && Intrinsics.areEqual(this.f37982L, r3Var.f37982L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int b7 = lci.b(this.f37989f9, lci.b(this.f37986W, Long.hashCode(this.f37988b) * 31, 31), 31);
        boolean z5 = this.sVU;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        int i11 = (b7 + i10) * 31;
        List list = this.gmP;
        int hashCode = (i11 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f37981J;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.PqK;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.f37985V;
        int hashCode4 = (hashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.olU;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f37984R;
        int hashCode6 = (hashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.DOu;
        int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Bundle bundle = this.IB;
        int hashCode8 = (hashCode7 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        String str3 = this.Qs;
        int hashCode9 = (hashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.f37980E;
        int hashCode10 = (hashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.f37990n9;
        int hashCode11 = (hashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list5 = this.f37987Y;
        int hashCode12 = (hashCode11 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str5 = this.f37983P;
        int hashCode13 = (hashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f37982L;
        return hashCode13 + (str6 != null ? str6.hashCode() : 0);
    }
}
