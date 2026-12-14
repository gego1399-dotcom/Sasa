package wl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes.dex */
public abstract class Z implements SerialDescriptor {

    /* renamed from: a, reason: collision with root package name */
    public final String f57188a;

    /* renamed from: b, reason: collision with root package name */
    public final SerialDescriptor f57189b;

    /* renamed from: c, reason: collision with root package name */
    public final SerialDescriptor f57190c;

    public Z(String str, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2) {
        this.f57188a = str;
        this.f57189b = serialDescriptor;
        this.f57190c = serialDescriptor2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String name) {
        Intrinsics.d(name, "name");
        Integer o12 = kotlin.text.p.o1(name);
        if (o12 != null) {
            return o12.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return 2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z5 = (Z) obj;
        return Intrinsics.areEqual(this.f57188a, z5.f57188a) && Intrinsics.areEqual(this.f57189b, z5.f57189b) && Intrinsics.areEqual(this.f57190c, z5.f57190c);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List f(int i10) {
        if (i10 >= 0) {
            return CollectionsKt.emptyList();
        }
        throw new IllegalArgumentException(A.B.q(j0.f.l(i10, "Illegal index ", ", "), this.f57188a, " expects only non-negative indices").toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor g(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(A.B.q(j0.f.l(i10, "Illegal index ", ", "), this.f57188a, " expects only non-negative indices").toString());
        }
        int i11 = i10 % 2;
        if (i11 == 0) {
            return this.f57189b;
        }
        if (i11 == 1) {
            return this.f57190c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.f57188a;
    }

    public final int hashCode() {
        return this.f57190c.hashCode() + ((this.f57189b.hashCode() + (this.f57188a.hashCode() * 31)) * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(A.B.q(j0.f.l(i10, "Illegal index ", ", "), this.f57188a, " expects only non-negative indices").toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final P4.y l() {
        return ul.k.m;
    }

    public final String toString() {
        return this.f57188a + '(' + this.f57189b + ", " + this.f57190c + ')';
    }
}
