package com.incognia.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XOD {

    /* renamed from: J, reason: collision with root package name */
    public final List f36710J;
    public final List PqK;

    /* renamed from: R, reason: collision with root package name */
    public final List f36711R;

    /* renamed from: V, reason: collision with root package name */
    public final List f36712V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f36713W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f36714b;

    /* renamed from: f9, reason: collision with root package name */
    public final ArrayList f36715f9;
    public final ArrayList gmP;
    public final Boolean olU;
    public final Boolean sVU;

    public XOD(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Boolean bool, ArrayList arrayList4, List list, List list2, List list3, Boolean bool2, List list4) {
        this.f36714b = arrayList;
        this.f36713W = arrayList2;
        this.f36715f9 = arrayList3;
        this.sVU = bool;
        this.gmP = arrayList4;
        this.f36710J = list;
        this.PqK = list2;
        this.f36712V = list3;
        this.olU = bool2;
        this.f36711R = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XOD)) {
            return false;
        }
        XOD xod = (XOD) obj;
        return Intrinsics.areEqual(this.f36714b, xod.f36714b) && Intrinsics.areEqual(this.f36713W, xod.f36713W) && Intrinsics.areEqual(this.f36715f9, xod.f36715f9) && Intrinsics.areEqual(this.sVU, xod.sVU) && Intrinsics.areEqual(this.gmP, xod.gmP) && Intrinsics.areEqual(this.f36710J, xod.f36710J) && Intrinsics.areEqual(this.PqK, xod.PqK) && Intrinsics.areEqual(this.f36712V, xod.f36712V) && Intrinsics.areEqual(this.olU, xod.olU) && Intrinsics.areEqual(this.f36711R, xod.f36711R);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f36714b;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList arrayList2 = this.f36713W;
        int hashCode2 = (hashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList arrayList3 = this.f36715f9;
        int hashCode3 = (hashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        Boolean bool = this.sVU;
        int hashCode4 = (this.gmP.hashCode() + ((hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31)) * 31;
        List list = this.f36710J;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.PqK;
        int hashCode6 = (hashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.f36712V;
        int hashCode7 = (hashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool2 = this.olU;
        int hashCode8 = (hashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List list4 = this.f36711R;
        return hashCode8 + (list4 != null ? list4.hashCode() : 0);
    }
}
