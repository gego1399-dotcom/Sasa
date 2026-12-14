package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GW {

    /* renamed from: J, reason: collision with root package name */
    public final Integer f35573J;

    /* renamed from: W, reason: collision with root package name */
    public final Integer f35574W;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f35575b;

    /* renamed from: f9, reason: collision with root package name */
    public final Integer f35576f9;
    public final Integer gmP;
    public final Integer sVU;

    public GW(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.f35575b = num;
        this.f35574W = num2;
        this.f35576f9 = num3;
        this.sVU = num4;
        this.gmP = num5;
        this.f35573J = num6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GW)) {
            return false;
        }
        GW gw = (GW) obj;
        return Intrinsics.areEqual(this.f35575b, gw.f35575b) && Intrinsics.areEqual(this.f35574W, gw.f35574W) && Intrinsics.areEqual(this.f35576f9, gw.f35576f9) && Intrinsics.areEqual(this.sVU, gw.sVU) && Intrinsics.areEqual(this.gmP, gw.gmP) && Intrinsics.areEqual(this.f35573J, gw.f35573J);
    }

    public final int hashCode() {
        Integer num = this.f35575b;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f35574W;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f35576f9;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.sVU;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.gmP;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f35573J;
        return hashCode5 + (num6 != null ? num6.hashCode() : 0);
    }
}
