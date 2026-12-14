package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zVT {

    /* renamed from: W, reason: collision with root package name */
    public final List f38741W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38742b;

    public zVT(String str, List list) {
        this.f38742b = str;
        this.f38741W = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zVT)) {
            return false;
        }
        zVT zvt = (zVT) obj;
        return Intrinsics.areEqual(this.f38742b, zvt.f38742b) && Intrinsics.areEqual(this.f38741W, zvt.f38741W);
    }

    public final int hashCode() {
        int hashCode = this.f38742b.hashCode() * 31;
        List list = this.f38741W;
        return hashCode + (list == null ? 0 : list.hashCode());
    }
}
