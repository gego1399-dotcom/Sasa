package B;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final Float f1057a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0171y f1058b;

    public O(Float f6, InterfaceC0171y interfaceC0171y) {
        this.f1057a = f6;
        this.f1058b = interfaceC0171y;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        return Intrinsics.areEqual(o3.f1057a, this.f1057a) && Intrinsics.areEqual(o3.f1058b, this.f1058b);
    }

    public final int hashCode() {
        return this.f1058b.hashCode() + A.B.e(0, this.f1057a.hashCode() * 31, 31);
    }
}
