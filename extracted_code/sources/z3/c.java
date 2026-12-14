package z3;

import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class c implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final float f58983a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58984b;

    public c(float f6, int i10) {
        this.f58983a = f6;
        this.f58984b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f58983a == cVar.f58983a && this.f58984b == cVar.f58984b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f58983a).hashCode() + 527) * 31) + this.f58984b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f58983a + ", svcTemporalLayerCount=" + this.f58984b;
    }
}
