package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CS {

    /* renamed from: W, reason: collision with root package name */
    public final String f35243W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35244b;

    /* renamed from: f9, reason: collision with root package name */
    public final Boolean f35245f9;

    public CS(String str, String str2, Boolean bool) {
        this.f35244b = str;
        this.f35243W = str2;
        this.f35245f9 = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CS)) {
            return false;
        }
        CS cs = (CS) obj;
        return Intrinsics.areEqual(this.f35244b, cs.f35244b) && Intrinsics.areEqual(this.f35243W, cs.f35243W) && Intrinsics.areEqual(this.f35245f9, cs.f35245f9);
    }

    public final int hashCode() {
        String str = this.f35244b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f35243W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f35245f9;
        return hashCode2 + (bool != null ? bool.hashCode() : 0);
    }
}
