package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class xkS implements L46 {

    /* renamed from: W, reason: collision with root package name */
    public final oBS f38639W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f38640b;

    public xkS(ArrayList arrayList, oBS obs) {
        this.f38640b = arrayList;
        this.f38639W = obs;
    }

    public final boolean b(String str) {
        ArrayList arrayList = this.f38640b;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (Intrinsics.areEqual(((sD) obj).f38069b, str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xkS)) {
            return false;
        }
        xkS xks = (xkS) obj;
        return Intrinsics.areEqual(this.f38640b, xks.f38640b) && Intrinsics.areEqual(this.f38639W, xks.f38639W);
    }

    public final int hashCode() {
        return this.f38639W.hashCode() + (this.f38640b.hashCode() * 31);
    }
}
