package com.incognia.internal;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Mh {

    /* renamed from: J, reason: collision with root package name */
    public final int f35946J;
    public final double PqK;

    /* renamed from: R, reason: collision with root package name */
    public final Integer f35947R;

    /* renamed from: V, reason: collision with root package name */
    public final int f35948V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f35949W;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f35950b;

    /* renamed from: f9, reason: collision with root package name */
    public final int f35951f9;
    public final int gmP;
    public final String olU;
    public final int sVU;

    public Mh(boolean z5, boolean z6, int i10, int i11, int i12, int i13, double d7, int i14, String str, Integer num) {
        this.f35950b = z5;
        this.f35949W = z6;
        this.f35951f9 = i10;
        this.sVU = i11;
        this.gmP = i12;
        this.f35946J = i13;
        this.PqK = d7;
        this.f35948V = i14;
        this.olU = str;
        this.f35947R = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mh)) {
            return false;
        }
        Mh mh2 = (Mh) obj;
        return this.f35950b == mh2.f35950b && this.f35949W == mh2.f35949W && this.f35951f9 == mh2.f35951f9 && this.sVU == mh2.sVU && this.gmP == mh2.gmP && this.f35946J == mh2.f35946J && Double.compare(this.PqK, mh2.PqK) == 0 && this.f35948V == mh2.f35948V && Intrinsics.areEqual(this.olU, mh2.olU) && Intrinsics.areEqual(this.f35947R, mh2.f35947R);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public final int hashCode() {
        boolean z5 = this.f35950b;
        ?? r02 = z5;
        if (z5) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z6 = this.f35949W;
        int b7 = ZnG.b(this.f35948V, AbstractC0032a.b(this.PqK, ZnG.b(this.f35946J, ZnG.b(this.gmP, ZnG.b(this.sVU, ZnG.b(this.f35951f9, (i10 + (z6 ? 1 : z6 ? 1 : 0)) * 31, 31), 31), 31), 31), 31), 31);
        String str = this.olU;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f35947R;
        return hashCode + (num != null ? num.hashCode() : 0);
    }
}
