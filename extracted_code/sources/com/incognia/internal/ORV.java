package com.incognia.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ORV {

    /* renamed from: W, reason: collision with root package name */
    public final List f36097W;

    /* renamed from: b, reason: collision with root package name */
    public final List f36098b;

    public ORV(List list, List list2) {
        this.f36098b = list;
        this.f36097W = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ORV)) {
            return false;
        }
        ORV orv = (ORV) obj;
        return Intrinsics.areEqual(this.f36098b, orv.f36098b) && Intrinsics.areEqual(this.f36097W, orv.f36097W);
    }

    public final int hashCode() {
        return this.f36097W.hashCode() + (this.f36098b.hashCode() * 31);
    }

    public ORV() {
        List emptyList = CollectionsKt.emptyList();
        List emptyList2 = CollectionsKt.emptyList();
        this.f36098b = emptyList;
        this.f36097W = emptyList2;
    }
}
