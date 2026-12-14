package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class XOw {

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f36716W;

    /* renamed from: b, reason: collision with root package name */
    public final List f36717b;

    public XOw(List list, Boolean bool) {
        this.f36717b = list;
        this.f36716W = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XOw)) {
            return false;
        }
        XOw xOw = (XOw) obj;
        return Intrinsics.areEqual(this.f36717b, xOw.f36717b) && Intrinsics.areEqual(this.f36716W, xOw.f36716W);
    }

    public final int hashCode() {
        List list = this.f36717b;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.f36716W;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }
}
