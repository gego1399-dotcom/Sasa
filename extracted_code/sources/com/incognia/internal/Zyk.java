package com.incognia.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Zyk {

    /* renamed from: W, reason: collision with root package name */
    public final String f36869W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f36870b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f36871f9;
    public final LinkedHashMap sVU;

    public Zyk(ArrayList arrayList, String str, String str2, LinkedHashMap linkedHashMap) {
        this.f36870b = arrayList;
        this.f36869W = str;
        this.f36871f9 = str2;
        this.sVU = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Zyk)) {
            return false;
        }
        Zyk zyk = (Zyk) obj;
        return Intrinsics.areEqual(this.f36870b, zyk.f36870b) && Intrinsics.areEqual(this.f36869W, zyk.f36869W) && Intrinsics.areEqual(this.f36871f9, zyk.f36871f9) && Intrinsics.areEqual(this.sVU, zyk.sVU);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f36870b;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        String str = this.f36869W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36871f9;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LinkedHashMap linkedHashMap = this.sVU;
        return hashCode3 + (linkedHashMap != null ? linkedHashMap.hashCode() : 0);
    }
}
