package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s1p {

    /* renamed from: W, reason: collision with root package name */
    public final String f38044W;

    /* renamed from: b, reason: collision with root package name */
    public final List f38045b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f38046f9;
    public final Integer sVU;

    public s1p(List list, String str, String str2, Integer num) {
        this.f38045b = list;
        this.f38044W = str;
        this.f38046f9 = str2;
        this.sVU = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1p)) {
            return false;
        }
        s1p s1pVar = (s1p) obj;
        return Intrinsics.areEqual(this.f38045b, s1pVar.f38045b) && Intrinsics.areEqual(this.f38044W, s1pVar.f38044W) && Intrinsics.areEqual(this.f38046f9, s1pVar.f38046f9) && Intrinsics.areEqual(this.sVU, s1pVar.sVU);
    }

    public final int hashCode() {
        List list = this.f38045b;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.f38044W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38046f9;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.sVU;
        return hashCode3 + (num != null ? num.hashCode() : 0);
    }
}
