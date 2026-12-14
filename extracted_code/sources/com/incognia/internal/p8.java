package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p8 {
    public final Boolean DOu;

    /* renamed from: J, reason: collision with root package name */
    public final Boolean f37837J;
    public final Boolean PqK;

    /* renamed from: R, reason: collision with root package name */
    public final Integer f37838R;

    /* renamed from: V, reason: collision with root package name */
    public final Boolean f37839V;

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f37840W;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f37841b;

    /* renamed from: f9, reason: collision with root package name */
    public final Boolean f37842f9;
    public final Boolean gmP;
    public final Boolean olU;
    public final Boolean sVU;

    public p8(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Integer num, Boolean bool10) {
        this.f37841b = bool;
        this.f37840W = bool2;
        this.f37842f9 = bool3;
        this.sVU = bool4;
        this.gmP = bool5;
        this.f37837J = bool6;
        this.PqK = bool7;
        this.f37839V = bool8;
        this.olU = bool9;
        this.f37838R = num;
        this.DOu = bool10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p8)) {
            return false;
        }
        p8 p8Var = (p8) obj;
        return Intrinsics.areEqual(this.f37841b, p8Var.f37841b) && Intrinsics.areEqual(this.f37840W, p8Var.f37840W) && Intrinsics.areEqual(this.f37842f9, p8Var.f37842f9) && Intrinsics.areEqual(this.sVU, p8Var.sVU) && Intrinsics.areEqual(this.gmP, p8Var.gmP) && Intrinsics.areEqual(this.f37837J, p8Var.f37837J) && Intrinsics.areEqual(this.PqK, p8Var.PqK) && Intrinsics.areEqual(this.f37839V, p8Var.f37839V) && Intrinsics.areEqual(this.olU, p8Var.olU) && Intrinsics.areEqual(this.f37838R, p8Var.f37838R) && Intrinsics.areEqual(this.DOu, p8Var.DOu);
    }

    public final int hashCode() {
        Boolean bool = this.f37841b;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f37840W;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f37842f9;
        int hashCode3 = (hashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.sVU;
        int hashCode4 = (hashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.gmP;
        int hashCode5 = (hashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.f37837J;
        int hashCode6 = (hashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.PqK;
        int hashCode7 = (hashCode6 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.f37839V;
        int hashCode8 = (hashCode7 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.olU;
        int hashCode9 = (hashCode8 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Integer num = this.f37838R;
        int hashCode10 = (hashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool10 = this.DOu;
        return hashCode10 + (bool10 != null ? bool10.hashCode() : 0);
    }
}
