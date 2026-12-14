package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class mqI {

    /* renamed from: W, reason: collision with root package name */
    public final Integer f37711W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37712b;

    public mqI(String str, Integer num) {
        this.f37712b = str;
        this.f37711W = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mqI)) {
            return false;
        }
        mqI mqi = (mqI) obj;
        return Intrinsics.areEqual(this.f37712b, mqi.f37712b) && Intrinsics.areEqual(this.f37711W, mqi.f37711W);
    }

    public final int hashCode() {
        String str = this.f37712b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f37711W;
        return hashCode + (num != null ? num.hashCode() : 0);
    }
}
