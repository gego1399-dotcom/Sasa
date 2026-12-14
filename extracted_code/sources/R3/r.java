package R3;

import C2.AbstractC0211d;
import C2.C0210c;
import C2.P;
import java.util.Collections;
import z2.C5382h;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class r implements h {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f13647a;

    /* renamed from: b, reason: collision with root package name */
    public String f13648b;

    /* renamed from: c, reason: collision with root package name */
    public k3.F f13649c;

    /* renamed from: d, reason: collision with root package name */
    public q f13650d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13651e;

    /* renamed from: l, reason: collision with root package name */
    public long f13658l;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f13652f = new boolean[3];

    /* renamed from: g, reason: collision with root package name */
    public final v f13653g = new v(32);

    /* renamed from: h, reason: collision with root package name */
    public final v f13654h = new v(33);

    /* renamed from: i, reason: collision with root package name */
    public final v f13655i = new v(34);

    /* renamed from: j, reason: collision with root package name */
    public final v f13656j = new v(39);

    /* renamed from: k, reason: collision with root package name */
    public final v f13657k = new v(40);
    public long m = -9223372036854775807L;
    public final C2.y n = new C2.y();

    public r(com.google.android.gms.auth.api.signin.internal.i iVar) {
        this.f13647a = iVar;
    }

    @Override // R3.h
    public final void a(C2.y yVar) {
        int i10;
        this.f13649c.getClass();
        String str = P.f2293a;
        while (yVar.a() > 0) {
            int i11 = yVar.f2400b;
            int i12 = yVar.f2401c;
            byte[] bArr = yVar.f2399a;
            this.f13658l += yVar.a();
            this.f13649c.c(yVar.a(), yVar);
            while (i11 < i12) {
                int b7 = D2.r.b(bArr, i11, i12, this.f13652f);
                if (b7 == i12) {
                    g(i11, i12, bArr);
                    return;
                }
                int i13 = (bArr[b7 + 3] & 126) >> 1;
                if (b7 <= 0 || bArr[b7 - 1] != 0) {
                    i10 = 3;
                } else {
                    b7--;
                    i10 = 4;
                }
                int i14 = b7;
                int i15 = i10;
                int i16 = i14 - i11;
                if (i16 > 0) {
                    g(i11, i14, bArr);
                }
                int i17 = i12 - i14;
                long j10 = this.f13658l - i17;
                b(i17, i16 < 0 ? -i16 : 0, j10, this.m);
                h(i17, i13, j10, this.m);
                i11 = i14 + i15;
            }
        }
    }

    public final void b(int i10, int i11, long j10, long j11) {
        C0210c c0210c = (C0210c) this.f13647a.f28679d;
        q qVar = this.f13650d;
        boolean z5 = this.f13651e;
        if (qVar.f13644j && qVar.f13641g) {
            qVar.m = qVar.f13637c;
            qVar.f13644j = false;
        } else if (qVar.f13642h || qVar.f13641g) {
            if (z5 && qVar.f13643i) {
                qVar.a(i10 + ((int) (j10 - qVar.f13636b)));
            }
            qVar.f13645k = qVar.f13636b;
            qVar.f13646l = qVar.f13639e;
            qVar.m = qVar.f13637c;
            qVar.f13643i = true;
        }
        if (!this.f13651e) {
            v vVar = this.f13653g;
            vVar.b(i11);
            v vVar2 = this.f13654h;
            vVar2.b(i11);
            v vVar3 = this.f13655i;
            vVar3.b(i11);
            if (vVar.f13710c && vVar2.f13710c && vVar3.f13710c) {
                String str = this.f13648b;
                int i12 = vVar.f13712e;
                byte[] bArr = new byte[vVar2.f13712e + i12 + vVar3.f13712e];
                System.arraycopy(vVar.f13711d, 0, bArr, 0, i12);
                System.arraycopy(vVar2.f13711d, 0, bArr, vVar.f13712e, vVar2.f13712e);
                System.arraycopy(vVar3.f13711d, 0, bArr, vVar.f13712e + vVar2.f13712e, vVar3.f13712e);
                D2.n i13 = D2.r.i(vVar2.f13711d, 3, vVar2.f13712e, null);
                D2.k kVar = i13.f3193b;
                String b7 = kVar != null ? AbstractC0211d.b(kVar.f3179a, kVar.f3180b, kVar.f3181c, kVar.f3182d, kVar.f3183e, kVar.f3184f) : null;
                C5387m c5387m = new C5387m();
                c5387m.f58915a = str;
                c5387m.f58926l = z2.E.p("video/mp2t");
                c5387m.m = z2.E.p("video/hevc");
                c5387m.f58924j = b7;
                c5387m.f58932t = i13.f3196e;
                c5387m.u = i13.f3197f;
                c5387m.f58933v = i13.f3198g;
                c5387m.f58934w = i13.f3199h;
                c5387m.f58903C = new C5382h(i13.f3202k, i13.f3203l, i13.m, i13.f3194c + 8, i13.f3195d + 8, null);
                c5387m.f58937z = i13.f3200i;
                c5387m.f58927o = i13.f3201j;
                c5387m.f58904D = i13.f3192a + 1;
                c5387m.f58928p = Collections.singletonList(bArr);
                androidx.media3.common.b bVar = new androidx.media3.common.b(c5387m);
                this.f13649c.b(bVar);
                int i14 = bVar.f21810p;
                P4.y.x(i14 != -1);
                c0210c.e(i14);
                this.f13651e = true;
            }
        }
        v vVar4 = this.f13656j;
        boolean b8 = vVar4.b(i11);
        C2.y yVar = this.n;
        if (b8) {
            yVar.K(D2.r.m(vVar4.f13712e, vVar4.f13711d), vVar4.f13711d);
            yVar.N(5);
            c0210c.a(j11, yVar);
        }
        v vVar5 = this.f13657k;
        if (vVar5.b(i11)) {
            yVar.K(D2.r.m(vVar5.f13712e, vVar5.f13711d), vVar5.f13711d);
            yVar.N(5);
            c0210c.a(j11, yVar);
        }
    }

    @Override // R3.h
    public final void c() {
        this.f13658l = 0L;
        this.m = -9223372036854775807L;
        D2.r.a(this.f13652f);
        this.f13653g.c();
        this.f13654h.c();
        this.f13655i.c();
        this.f13656j.c();
        this.f13657k.c();
        ((C0210c) this.f13647a.f28679d).b(0);
        q qVar = this.f13650d;
        if (qVar != null) {
            qVar.f13640f = false;
            qVar.f13641g = false;
            qVar.f13642h = false;
            qVar.f13643i = false;
            qVar.f13644j = false;
        }
    }

    @Override // R3.h
    public final void d(boolean z5) {
        this.f13649c.getClass();
        String str = P.f2293a;
        if (z5) {
            ((C0210c) this.f13647a.f28679d).b(0);
            b(0, 0, this.f13658l, this.m);
            h(0, 48, this.f13658l, this.m);
        }
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        f6.d();
        this.f13648b = f6.f13472e;
        f6.d();
        k3.F B10 = pVar.B(f6.f13471d, 2);
        this.f13649c = B10;
        this.f13650d = new q(B10);
        this.f13647a.u(pVar, f6);
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.m = j10;
    }

    public final void g(int i10, int i11, byte[] bArr) {
        q qVar = this.f13650d;
        if (qVar.f13640f) {
            int i12 = qVar.f13638d;
            int i13 = (i10 + 2) - i12;
            if (i13 < i11) {
                qVar.f13641g = (bArr[i13] & 128) != 0;
                qVar.f13640f = false;
            } else {
                qVar.f13638d = (i11 - i10) + i12;
            }
        }
        if (!this.f13651e) {
            this.f13653g.a(i10, i11, bArr);
            this.f13654h.a(i10, i11, bArr);
            this.f13655i.a(i10, i11, bArr);
        }
        this.f13656j.a(i10, i11, bArr);
        this.f13657k.a(i10, i11, bArr);
    }

    public final void h(int i10, int i11, long j10, long j11) {
        q qVar = this.f13650d;
        boolean z5 = this.f13651e;
        qVar.f13641g = false;
        qVar.f13642h = false;
        qVar.f13639e = j11;
        qVar.f13638d = 0;
        qVar.f13636b = j10;
        if (i11 >= 32 && i11 != 40) {
            if (qVar.f13643i && !qVar.f13644j) {
                if (z5) {
                    qVar.a(i10);
                }
                qVar.f13643i = false;
            }
            if ((32 <= i11 && i11 <= 35) || i11 == 39) {
                qVar.f13642h = !qVar.f13644j;
                qVar.f13644j = true;
            }
        }
        boolean z6 = i11 >= 16 && i11 <= 21;
        qVar.f13637c = z6;
        qVar.f13640f = z6 || i11 <= 9;
        if (!this.f13651e) {
            this.f13653g.d(i11);
            this.f13654h.d(i11);
            this.f13655i.d(i11);
        }
        this.f13656j.d(i11);
        this.f13657k.d(i11);
    }
}
