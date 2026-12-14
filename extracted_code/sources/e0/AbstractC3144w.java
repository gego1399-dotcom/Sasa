package e0;

import A0.C0076u;
import g0.AbstractC3330e;
import h0.C3507s;
import h0.InterfaceC3500o;

/* renamed from: e0.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3144w {

    /* renamed from: a, reason: collision with root package name */
    public static final I.c0 f43781a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f43782b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f43783c;

    static {
        float f6 = 24;
        float f10 = 8;
        f43781a = new I.c0(f6, f10, f6, f10);
        float f11 = 16;
        androidx.compose.foundation.layout.b.a(f11, f10, f6, f10);
        float f12 = 12;
        androidx.compose.foundation.layout.b.a(f12, f10, f12, f10);
        androidx.compose.foundation.layout.b.a(f12, f10, f11, f10);
        f43782b = 58;
        f43783c = 40;
        float f13 = AbstractC3330e.f44906a;
    }

    public static C3142v a(long j10, long j11, long j12, long j13, InterfaceC3500o interfaceC3500o) {
        N n = (N) ((C3507s) interfaceC3500o).j(P.f43390a);
        C3142v c3142v = n.f43333K;
        if (c3142v == null) {
            float f6 = AbstractC3330e.f44906a;
            C3142v c3142v2 = new C3142v(P.c(n, 26), P.c(n, AbstractC3330e.f44912g), C0076u.b(0.12f, P.c(n, AbstractC3330e.f44907b)), C0076u.b(0.38f, P.c(n, AbstractC3330e.f44909d)));
            n.f43333K = c3142v2;
            c3142v = c3142v2;
        }
        return new C3142v(j10 != 16 ? j10 : c3142v.f43768a, j11 != 16 ? j11 : c3142v.f43769b, j12 != 16 ? j12 : c3142v.f43770c, j13 != 16 ? j13 : c3142v.f43771d);
    }
}
