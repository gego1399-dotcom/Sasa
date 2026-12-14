package com.incognia.internal;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class k7Q {

    /* renamed from: W, reason: collision with root package name */
    public final String f37526W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37527b;

    /* renamed from: f9, reason: collision with root package name */
    public final LinkedHashMap f37528f9;
    public final String gmP;
    public final String sVU;

    public k7Q(String str, String str2, LinkedHashMap linkedHashMap, String str3, String str4) {
        this.f37527b = str;
        this.f37526W = str2;
        this.f37528f9 = linkedHashMap;
        this.sVU = str3;
        this.gmP = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7Q)) {
            return false;
        }
        k7Q k7q = (k7Q) obj;
        return Intrinsics.areEqual(this.f37527b, k7q.f37527b) && Intrinsics.areEqual(this.f37526W, k7q.f37526W) && Intrinsics.areEqual(this.f37528f9, k7q.f37528f9) && Intrinsics.areEqual(this.sVU, k7q.sVU) && Intrinsics.areEqual(this.gmP, k7q.gmP);
    }

    public final int hashCode() {
        String str = this.f37527b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37526W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LinkedHashMap linkedHashMap = this.f37528f9;
        int hashCode3 = (hashCode2 + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31;
        String str3 = this.sVU;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.gmP;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
