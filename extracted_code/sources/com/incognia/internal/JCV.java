package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JCV {

    /* renamed from: W, reason: collision with root package name */
    public final String f35725W;

    /* renamed from: b, reason: collision with root package name */
    public final double f35726b;

    /* renamed from: f9, reason: collision with root package name */
    public final Integer f35727f9;
    public final Double sVU;

    public JCV(double d7, String str, Integer num, Double d8) {
        this.f35726b = d7;
        this.f35725W = str;
        this.f35727f9 = num;
        this.sVU = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JCV)) {
            return false;
        }
        JCV jcv = (JCV) obj;
        return Double.compare(this.f35726b, jcv.f35726b) == 0 && Intrinsics.areEqual(this.f35725W, jcv.f35725W) && Intrinsics.areEqual(this.f35727f9, jcv.f35727f9) && Intrinsics.areEqual(this.sVU, jcv.sVU);
    }

    public final int hashCode() {
        int hashCode = Double.hashCode(this.f35726b) * 31;
        String str = this.f35725W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f35727f9;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d7 = this.sVU;
        return hashCode3 + (d7 != null ? d7.hashCode() : 0);
    }
}
