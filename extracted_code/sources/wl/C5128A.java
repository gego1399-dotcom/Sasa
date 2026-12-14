package wl;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5128A extends C5159k0 {

    /* renamed from: l, reason: collision with root package name */
    public final ul.j f57127l;
    public final Lazy m;

    public C5128A(String str, int i10) {
        super(str, null, i10);
        this.f57127l = ul.j.f56472k;
        this.m = LazyKt.lazy(new ug.q0(i10, str, this, 1));
    }

    @Override // wl.C5159k0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        return serialDescriptor.l() == ul.j.f56472k && Intrinsics.areEqual(this.f57217a, serialDescriptor.h()) && Intrinsics.areEqual(AbstractC5155i0.b(this), AbstractC5155i0.b(serialDescriptor));
    }

    @Override // wl.C5159k0, kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor g(int i10) {
        return ((SerialDescriptor[]) this.m.getValue())[i10];
    }

    @Override // wl.C5159k0
    public final int hashCode() {
        int hashCode = this.f57217a.hashCode();
        R1.Y y6 = new R1.Y(this);
        int i10 = 1;
        while (y6.hasNext()) {
            int i11 = i10 * 31;
            String str = (String) y6.next();
            i10 = i11 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i10;
    }

    @Override // wl.C5159k0, kotlinx.serialization.descriptors.SerialDescriptor
    public final P4.y l() {
        return this.f57127l;
    }

    @Override // wl.C5159k0
    public final String toString() {
        return CollectionsKt.T(new al.t(3, this), ", ", this.f57217a.concat("("), ")", null, 56);
    }
}
