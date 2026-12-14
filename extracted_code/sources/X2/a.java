package X2;

import C2.P;
import C2.x;
import C2.y;
import W2.l;
import java.math.RoundingMode;
import k3.F;
import k3.p;

/* loaded from: classes3.dex */
public final class a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f18152a;

    /* renamed from: b, reason: collision with root package name */
    public final x f18153b = new x();

    /* renamed from: c, reason: collision with root package name */
    public final int f18154c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18155d;

    /* renamed from: e, reason: collision with root package name */
    public final int f18156e;

    /* renamed from: f, reason: collision with root package name */
    public final int f18157f;

    /* renamed from: g, reason: collision with root package name */
    public long f18158g;

    /* renamed from: h, reason: collision with root package name */
    public F f18159h;

    /* renamed from: i, reason: collision with root package name */
    public long f18160i;

    public a(l lVar) {
        this.f18152a = lVar;
        this.f18154c = lVar.f17374b;
        String str = (String) lVar.f17376d.get("mode");
        str.getClass();
        if (za.f.O(str, "AAC-hbr")) {
            this.f18155d = 13;
            this.f18156e = 3;
        } else {
            if (!za.f.O(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.f18155d = 6;
            this.f18156e = 2;
        }
        this.f18157f = this.f18156e + this.f18155d;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18158g = j10;
        this.f18160i = j11;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 1);
        this.f18159h = B10;
        B10.b(this.f18152a.f17375c);
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        this.f18159h.getClass();
        short w6 = yVar.w();
        int i11 = w6 / this.f18157f;
        long O6 = kc.d.O(this.f18154c, this.f18160i, j10, this.f18158g);
        x xVar = this.f18153b;
        xVar.p(yVar);
        int i12 = this.f18156e;
        int i13 = this.f18155d;
        if (i11 == 1) {
            int i14 = xVar.i(i13);
            xVar.t(i12);
            this.f18159h.c(yVar.a(), yVar);
            if (z5) {
                this.f18159h.d(O6, 1, i14, 0, null);
                return;
            }
            return;
        }
        yVar.N((w6 + 7) / 8);
        long j11 = O6;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = xVar.i(i13);
            xVar.t(i12);
            this.f18159h.c(i16, yVar);
            this.f18159h.d(j11, 1, i16, 0, null);
            j11 += P.Z(i11, 1000000L, this.f18154c, RoundingMode.DOWN);
        }
    }

    @Override // X2.i
    public final void d(long j10) {
        this.f18158g = j10;
    }
}
