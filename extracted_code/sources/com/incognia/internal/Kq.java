package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Kq {

    /* renamed from: W, reason: collision with root package name */
    public final Integer f35815W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f35816b;

    /* renamed from: f9, reason: collision with root package name */
    public final Integer f35817f9;
    public final Boolean sVU;

    public Kq(ArrayList arrayList, Integer num, Integer num2, Boolean bool) {
        this.f35816b = arrayList;
        this.f35815W = num;
        this.f35817f9 = num2;
        this.sVU = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kq)) {
            return false;
        }
        Kq kq = (Kq) obj;
        return Intrinsics.areEqual(this.f35816b, kq.f35816b) && Intrinsics.areEqual(this.f35815W, kq.f35815W) && Intrinsics.areEqual(this.f35817f9, kq.f35817f9) && Intrinsics.areEqual(this.sVU, kq.sVU);
    }

    public final int hashCode() {
        return this.sVU.hashCode() + ((this.f35817f9.hashCode() + ((this.f35815W.hashCode() + (this.f35816b.hashCode() * 31)) * 31)) * 31);
    }
}
