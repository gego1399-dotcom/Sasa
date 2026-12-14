package ug;

import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f55825a;

    /* renamed from: b, reason: collision with root package name */
    public final List f55826b;

    public x0(String str, List list) {
        this.f55825a = str;
        this.f55826b = list;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55825a, this.f55826b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), x0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        x0 x0Var = (x0) obj;
        return r0.r.f(this.f55825a, x0Var.f55825a) && r0.r.f(this.f55826b, x0Var.f55826b);
    }

    public final int hashCode() {
        return r0.r.g(this.f55826b) + ((r0.r.g(this.f55825a) + (x0.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UniversalBleService(uuid=");
        sb2.append(this.f55825a);
        sb2.append(", characteristics=");
        return AbstractC3533l.k(sb2, this.f55826b, ')');
    }
}
