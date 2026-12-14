package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TOS {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f36466b;

    public TOS(ArrayList arrayList) {
        this.f36466b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TOS) && Intrinsics.areEqual(this.f36466b, ((TOS) obj).f36466b);
    }

    public final int hashCode() {
        return this.f36466b.hashCode();
    }
}
