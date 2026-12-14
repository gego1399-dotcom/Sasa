package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TL {

    /* renamed from: W, reason: collision with root package name */
    public final String f36458W;

    /* renamed from: b, reason: collision with root package name */
    public final List f36459b;

    public TL(List list, String str, int i10) {
        list = (i10 & 1) != 0 ? null : list;
        str = (i10 & 2) != 0 ? null : str;
        this.f36459b = list;
        this.f36458W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TL)) {
            return false;
        }
        TL tl = (TL) obj;
        return Intrinsics.areEqual(this.f36459b, tl.f36459b) && Intrinsics.areEqual(this.f36458W, tl.f36458W);
    }

    public final int hashCode() {
        List list = this.f36459b;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.f36458W;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
