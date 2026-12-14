package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b2 {

    /* renamed from: W, reason: collision with root package name */
    public final List f36927W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36928b;

    /* renamed from: f9, reason: collision with root package name */
    public final List f36929f9;
    public final List sVU;

    public b2(String str, List list, List list2, List list3) {
        this.f36928b = str;
        this.f36927W = list;
        this.f36929f9 = list2;
        this.sVU = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Intrinsics.areEqual(this.f36928b, b2Var.f36928b) && Intrinsics.areEqual(this.f36927W, b2Var.f36927W) && Intrinsics.areEqual(this.f36929f9, b2Var.f36929f9) && Intrinsics.areEqual(this.sVU, b2Var.sVU);
    }

    public final int hashCode() {
        String str = this.f36928b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.f36927W;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f36929f9;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.sVU;
        return hashCode3 + (list3 != null ? list3.hashCode() : 0);
    }
}
