package A;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4824e;

/* loaded from: classes3.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4824e f60a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f61b;

    /* renamed from: c, reason: collision with root package name */
    public final B.A f62c;

    public O(InterfaceC4824e interfaceC4824e, Function1 function1, B.A a2) {
        this.f60a = interfaceC4824e;
        this.f61b = function1;
        this.f62c = a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        return Intrinsics.areEqual(this.f60a, o3.f60a) && Intrinsics.areEqual(this.f61b, o3.f61b) && Intrinsics.areEqual(this.f62c, o3.f62c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f62c.hashCode() + ((this.f61b.hashCode() + (this.f60a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f60a + ", size=" + this.f61b + ", animationSpec=" + this.f62c + ", clip=true)";
    }
}
