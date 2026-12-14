package c3;

import z2.C5377c;
import z2.C5398y;

/* renamed from: c3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1578w extends z2.Q {

    /* renamed from: b, reason: collision with root package name */
    public final C5398y f23524b;

    public C1578w(C5398y c5398y) {
        this.f23524b = c5398y;
    }

    @Override // z2.Q
    public final int b(Object obj) {
        return obj == C1577v.f23521e ? 0 : -1;
    }

    @Override // z2.Q
    public final z2.O f(int i10, z2.O o3, boolean z5) {
        o3.h(z5 ? 0 : null, z5 ? C1577v.f23521e : null, 0, -9223372036854775807L, 0L, C5377c.f58872c, true);
        return o3;
    }

    @Override // z2.Q
    public final int h() {
        return 1;
    }

    @Override // z2.Q
    public final Object l(int i10) {
        return C1577v.f23521e;
    }

    @Override // z2.Q
    public final z2.P m(int i10, z2.P p10, long j10) {
        Object obj = z2.P.f58790q;
        p10.b(this.f23524b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0L);
        p10.f58802k = true;
        return p10;
    }

    @Override // z2.Q
    public final int o() {
        return 1;
    }
}
