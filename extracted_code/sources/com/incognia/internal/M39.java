package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class M39 {

    /* renamed from: W, reason: collision with root package name */
    public final int f35884W;

    /* renamed from: b, reason: collision with root package name */
    public final long f35885b;

    /* renamed from: f9, reason: collision with root package name */
    public final List f35886f9;

    public M39(int i10, long j10) {
        this.f35885b = j10;
        this.f35884W = i10;
        this.f35886f9 = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M39)) {
            return false;
        }
        M39 m39 = (M39) obj;
        return this.f35885b == m39.f35885b && this.f35884W == m39.f35884W && Intrinsics.areEqual(this.f35886f9, m39.f35886f9);
    }

    public final int hashCode() {
        int b7 = ZnG.b(this.f35884W, Long.hashCode(this.f35885b) * 31, 31);
        List list = this.f35886f9;
        return b7 + (list == null ? 0 : list.hashCode());
    }

    public M39(long j10, int i10, List list) {
        this.f35885b = j10;
        this.f35884W = i10;
        this.f35886f9 = list;
    }
}
