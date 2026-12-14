package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class rx4 {

    /* renamed from: b, reason: collision with root package name */
    public final Integer f38039b;

    public rx4(Integer num) {
        this.f38039b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rx4) && Intrinsics.areEqual(this.f38039b, ((rx4) obj).f38039b);
    }

    public final int hashCode() {
        Integer num = this.f38039b;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "GooglePlayServicesInfo(googlePlayServicesVersion=" + this.f38039b + ')';
    }
}
