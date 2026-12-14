package Z2;

import C2.P;
import C3.h;
import E3.n;
import E3.x;
import E3.y;
import F2.InterfaceC0375h;
import I2.W;
import I2.v0;
import L2.l;
import a3.C1119a;
import a3.C1120b;
import a3.C1121c;
import android.net.Uri;
import android.os.SystemClock;
import c3.C1558b;
import d3.AbstractC2855f;
import d3.C2854e;
import d3.C2860k;
import d3.InterfaceC2859j;
import d3.m;
import f3.t;
import g3.q;
import hd.l0;
import io.sentry.util.g;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kc.d;
import x5.f;

/* loaded from: classes3.dex */
public final class a implements InterfaceC2859j {

    /* renamed from: a, reason: collision with root package name */
    public final q f19111a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19112b;

    /* renamed from: c, reason: collision with root package name */
    public final C2854e[] f19113c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0375h f19114d;

    /* renamed from: e, reason: collision with root package name */
    public t f19115e;

    /* renamed from: f, reason: collision with root package name */
    public C1121c f19116f;

    /* renamed from: g, reason: collision with root package name */
    public int f19117g;

    /* renamed from: h, reason: collision with root package name */
    public C1558b f19118h;

    public a(q qVar, C1121c c1121c, int i10, t tVar, InterfaceC0375h interfaceC0375h, g gVar, boolean z5) {
        y[] yVarArr;
        this.f19111a = qVar;
        this.f19116f = c1121c;
        this.f19112b = i10;
        this.f19115e = tVar;
        this.f19114d = interfaceC0375h;
        C1120b c1120b = c1121c.f19764f[i10];
        this.f19113c = new C2854e[tVar.length()];
        for (int i11 = 0; i11 < this.f19113c.length; i11++) {
            int f6 = tVar.f(i11);
            androidx.media3.common.b bVar = c1120b.f19754j[f6];
            if (bVar.f21812r != null) {
                C1119a c1119a = c1121c.f19763e;
                c1119a.getClass();
                yVarArr = c1119a.f19744c;
            } else {
                yVarArr = null;
            }
            y[] yVarArr2 = yVarArr;
            int i12 = c1120b.f19745a;
            int i13 = i12 == 2 ? 4 : 0;
            long j10 = c1120b.f19747c;
            long j11 = c1121c.f19765g;
            this.f19113c[i11] = new C2854e(new n(gVar, !z5 ? 35 : 3, null, new x(f6, i12, j10, -9223372036854775807L, j11, j11, bVar, 0, yVarArr2, i13, null, null), l0.f46302e, null), c1120b.f19745a, bVar);
        }
    }

    @Override // d3.InterfaceC2859j
    public final void a() {
        C1558b c1558b = this.f19118h;
        if (c1558b != null) {
            throw c1558b;
        }
        this.f19111a.a();
    }

    @Override // d3.InterfaceC2859j
    public final long b(long j10, v0 v0Var) {
        C1120b c1120b = this.f19116f.f19764f[this.f19112b];
        int f6 = P.f(c1120b.f19757o, j10, true);
        long[] jArr = c1120b.f19757o;
        long j11 = jArr[f6];
        return v0Var.a(j10, j11, (j11 >= j10 || f6 >= c1120b.f19755k - 1) ? j11 : jArr[f6 + 1]);
    }

    @Override // d3.InterfaceC2859j
    public final void c(W w6, long j10, List list, Dc.c cVar) {
        List list2;
        int a2;
        long c2;
        if (this.f19118h != null) {
            return;
        }
        C1120b[] c1120bArr = this.f19116f.f19764f;
        int i10 = this.f19112b;
        C1120b c1120b = c1120bArr[i10];
        int i11 = c1120b.f19755k;
        long[] jArr = c1120b.f19757o;
        if (i11 == 0) {
            cVar.f3497b = !r4.f19762d;
            return;
        }
        if (list.isEmpty()) {
            a2 = P.f(jArr, j10, true);
            list2 = list;
        } else {
            list2 = list;
            a2 = (int) (((m) list2.get(list.size() - 1)).a() - this.f19117g);
            if (a2 < 0) {
                this.f19118h = new C1558b();
                return;
            }
        }
        if (a2 >= c1120b.f19755k) {
            cVar.f3497b = !this.f19116f.f19762d;
            return;
        }
        long j11 = w6.f7108a;
        long j12 = j10 - j11;
        C1121c c1121c = this.f19116f;
        if (c1121c.f19762d) {
            C1120b c1120b2 = c1121c.f19764f[i10];
            int i12 = c1120b2.f19755k - 1;
            c2 = (c1120b2.c(i12) + c1120b2.f19757o[i12]) - j11;
        } else {
            c2 = -9223372036854775807L;
        }
        int length = this.f19115e.length();
        d3.n[] nVarArr = new d3.n[length];
        for (int i13 = 0; i13 < length; i13++) {
            this.f19115e.f(i13);
            nVarArr[i13] = new l(c1120b, a2);
        }
        this.f19115e.b(j11, j12, c2, list2, nVarArr);
        long j13 = jArr[a2];
        long c4 = c1120b.c(a2) + j13;
        long j14 = list.isEmpty() ? j10 : -9223372036854775807L;
        int i14 = this.f19117g + a2;
        int d7 = this.f19115e.d();
        C2854e c2854e = this.f19113c[d7];
        Uri a10 = c1120b.a(this.f19115e.f(d7), a2);
        SystemClock.elapsedRealtime();
        androidx.media3.common.b s6 = this.f19115e.s();
        int t9 = this.f19115e.t();
        Object j15 = this.f19115e.j();
        Map map = Collections.EMPTY_MAP;
        P4.y.s(a10, "The uri must be set.");
        cVar.f3498c = new C2860k(this.f19114d, new F2.l(a10, 0L, 1, null, map, 0L, -1L, null, 0), s6, t9, j15, j13, c4, j14, -9223372036854775807L, i14, 1, j13, c2854e);
    }

    @Override // d3.InterfaceC2859j
    public final boolean d(long j10, AbstractC2855f abstractC2855f, List list) {
        if (this.f19118h != null) {
            return false;
        }
        return this.f19115e.m(j10, abstractC2855f, list);
    }

    @Override // d3.InterfaceC2859j
    public final boolean e(AbstractC2855f abstractC2855f, boolean z5, h hVar, f fVar) {
        g3.h s6 = d.s(this.f19115e);
        fVar.getClass();
        S3.f f6 = f.f(s6, hVar);
        if (!z5 || f6 == null || f6.f14990b != 2) {
            return false;
        }
        t tVar = this.f19115e;
        return tVar.h(tVar.c(abstractC2855f.f41767d), f6.f14989a);
    }

    @Override // d3.InterfaceC2859j
    public final int f(long j10, List list) {
        return (this.f19118h != null || this.f19115e.length() < 2) ? list.size() : this.f19115e.q(j10, list);
    }

    @Override // d3.InterfaceC2859j
    public final void g(AbstractC2855f abstractC2855f) {
    }

    @Override // d3.InterfaceC2859j
    public final void release() {
        for (C2854e c2854e : this.f19113c) {
            c2854e.f41754a.release();
        }
    }
}
