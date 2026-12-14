package Z;

import d1.D;
import d1.M;
import h1.InterfaceC3529h;
import q1.AbstractC4632d;
import q1.C4631c;
import q1.C4634f;
import q1.t;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static b f18968h;

    /* renamed from: a, reason: collision with root package name */
    public final t f18969a;

    /* renamed from: b, reason: collision with root package name */
    public final M f18970b;

    /* renamed from: c, reason: collision with root package name */
    public final C4634f f18971c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3529h f18972d;

    /* renamed from: e, reason: collision with root package name */
    public final M f18973e;

    /* renamed from: f, reason: collision with root package name */
    public float f18974f = Float.NaN;

    /* renamed from: g, reason: collision with root package name */
    public float f18975g = Float.NaN;

    public b(t tVar, M m, C4634f c4634f, InterfaceC3529h interfaceC3529h) {
        this.f18969a = tVar;
        this.f18970b = m;
        this.f18971c = c4634f;
        this.f18972d = interfaceC3529h;
        this.f18973e = D.h(m, tVar);
    }

    public final long a(int i10, long j10) {
        int i11;
        float f6 = this.f18975g;
        float f10 = this.f18974f;
        if (Float.isNaN(f6) || Float.isNaN(f10)) {
            String str = c.f18976a;
            long b7 = AbstractC4632d.b(0, 0, 15);
            M m = this.f18973e;
            C4634f c4634f = this.f18971c;
            float b8 = D.a(str, m, b7, c4634f, this.f18972d, null, 1, 96).b();
            float b10 = D.a(c.f18977b, this.f18973e, AbstractC4632d.b(0, 0, 15), c4634f, this.f18972d, null, 2, 96).b() - b8;
            this.f18975g = b8;
            this.f18974f = b10;
            f10 = b10;
            f6 = b8;
        }
        if (i10 != 1) {
            int round = Math.round((f10 * (i10 - 1)) + f6);
            i11 = round >= 0 ? round : 0;
            int g8 = C4631c.g(j10);
            if (i11 > g8) {
                i11 = g8;
            }
        } else {
            i11 = C4631c.i(j10);
        }
        return AbstractC4632d.a(C4631c.j(j10), C4631c.h(j10), i11, C4631c.g(j10));
    }
}
