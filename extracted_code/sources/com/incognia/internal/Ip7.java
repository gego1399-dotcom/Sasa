package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Ip7 {

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f35710W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f35711b;

    public Ip7(ArrayList arrayList, ArrayList arrayList2) {
        this.f35711b = arrayList;
        this.f35710W = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ip7)) {
            return false;
        }
        Ip7 ip7 = (Ip7) obj;
        return Intrinsics.areEqual(this.f35711b, ip7.f35711b) && Intrinsics.areEqual(this.f35710W, ip7.f35710W);
    }

    public final int hashCode() {
        int hashCode = this.f35711b.hashCode() * 31;
        ArrayList arrayList = this.f35710W;
        return hashCode + (arrayList == null ? 0 : arrayList.hashCode());
    }
}
