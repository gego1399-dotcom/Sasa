package ug;

import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class A0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f55502a;

    /* renamed from: b, reason: collision with root package name */
    public final List f55503b;

    /* renamed from: c, reason: collision with root package name */
    public final List f55504c;

    public A0(List list, List list2, List list3) {
        this.f55502a = list;
        this.f55503b = list2;
        this.f55504c = list3;
    }

    public final List a() {
        return this.f55504c;
    }

    public final List b() {
        return this.f55503b;
    }

    public final List c() {
        return this.f55502a;
    }

    public final List d() {
        return CollectionsKt.listOf(this.f55502a, this.f55503b, this.f55504c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), A0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        A0 a02 = (A0) obj;
        return r0.r.f(this.f55502a, a02.f55502a) && r0.r.f(this.f55503b, a02.f55503b) && r0.r.f(this.f55504c, a02.f55504c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55504c) + ((r0.r.g(this.f55503b) + ((r0.r.g(this.f55502a) + (A0.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UniversalScanFilter(withServices=");
        sb2.append(this.f55502a);
        sb2.append(", withNamePrefix=");
        sb2.append(this.f55503b);
        sb2.append(", withManufacturerData=");
        return AbstractC3533l.k(sb2, this.f55504c, ')');
    }
}
