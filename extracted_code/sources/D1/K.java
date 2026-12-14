package d1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final E f41641a;

    /* renamed from: b, reason: collision with root package name */
    public final E f41642b;

    /* renamed from: c, reason: collision with root package name */
    public final E f41643c;

    /* renamed from: d, reason: collision with root package name */
    public final E f41644d;

    public K(E e10, E e11, E e12, E e13) {
        this.f41641a = e10;
        this.f41642b = e11;
        this.f41643c = e12;
        this.f41644d = e13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof K)) {
            return false;
        }
        K k10 = (K) obj;
        return Intrinsics.areEqual(this.f41641a, k10.f41641a) && Intrinsics.areEqual(this.f41642b, k10.f41642b) && Intrinsics.areEqual(this.f41643c, k10.f41643c) && Intrinsics.areEqual(this.f41644d, k10.f41644d);
    }

    public final int hashCode() {
        E e10 = this.f41641a;
        int hashCode = (e10 != null ? e10.hashCode() : 0) * 31;
        E e11 = this.f41642b;
        int hashCode2 = (hashCode + (e11 != null ? e11.hashCode() : 0)) * 31;
        E e12 = this.f41643c;
        int hashCode3 = (hashCode2 + (e12 != null ? e12.hashCode() : 0)) * 31;
        E e13 = this.f41644d;
        return hashCode3 + (e13 != null ? e13.hashCode() : 0);
    }
}
