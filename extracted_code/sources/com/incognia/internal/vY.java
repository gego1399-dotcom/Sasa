package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class vY {

    /* renamed from: W, reason: collision with root package name */
    public final boolean f38347W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38348b;

    /* renamed from: f9, reason: collision with root package name */
    public final boolean f38349f9;
    public final boolean gmP;
    public final boolean sVU;

    public vY(String str, boolean z5, boolean z6, boolean z10, boolean z11) {
        this.f38348b = str;
        this.f38347W = z5;
        this.f38349f9 = z6;
        this.sVU = z10;
        this.gmP = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vY)) {
            return false;
        }
        vY vYVar = (vY) obj;
        return Intrinsics.areEqual(this.f38348b, vYVar.f38348b) && this.f38347W == vYVar.f38347W && this.f38349f9 == vYVar.f38349f9 && this.sVU == vYVar.sVU && this.gmP == vYVar.gmP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.f38348b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z5 = this.f38347W;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        int i11 = (hashCode + i10) * 31;
        boolean z6 = this.f38349f9;
        int i12 = z6;
        if (z6 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        boolean z10 = this.sVU;
        int i14 = z10;
        if (z10 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        boolean z11 = this.gmP;
        return i15 + (z11 ? 1 : z11 ? 1 : 0);
    }

    public /* synthetic */ vY(String str, boolean z5, boolean z6, boolean z10, int i10) {
        this(str, (i10 & 2) != 0 ? false : z5, (i10 & 4) != 0 ? true : z6, (i10 & 8) != 0 ? false : z10, false);
    }
}
