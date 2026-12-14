package O;

import q1.InterfaceC4633e;
import q1.i;

/* loaded from: classes3.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final float f10998a;

    public d(float f6) {
        this.f10998a = f6;
    }

    @Override // O.b
    public final float a(long j10, InterfaceC4633e interfaceC4633e) {
        return interfaceC4633e.i0(this.f10998a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && i.a(this.f10998a, ((d) obj).f10998a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f10998a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f10998a + ".dp)";
    }
}
