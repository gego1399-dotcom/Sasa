package com.incognia.internal;

import java.util.Map;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class P6 {

    /* renamed from: b, reason: collision with root package name */
    public final Map f36182b;

    public P6(Map map) {
        this.f36182b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P6) && Intrinsics.areEqual(this.f36182b, ((P6) obj).f36182b);
    }

    public final int hashCode() {
        return this.f36182b.hashCode();
    }

    public P6() {
        this.f36182b = t.f50853a;
    }
}
