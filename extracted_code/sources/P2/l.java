package P2;

import C2.P;
import F2.F;
import F2.InterfaceC0374g;
import Fi.N;
import L6.E;
import P4.y;
import a4.C1123a;
import android.net.Uri;
import android.os.Looper;
import c3.AbstractC1557a;
import c3.C1550C;
import c3.InterfaceC1548A;
import c3.i0;
import hd.J;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import z2.AbstractC5399z;
import z2.C5393t;
import z2.C5394u;
import z2.C5395v;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class l extends AbstractC1557a {

    /* renamed from: h, reason: collision with root package name */
    public final c f12114h;

    /* renamed from: i, reason: collision with root package name */
    public final N f12115i;

    /* renamed from: j, reason: collision with root package name */
    public final C1123a f12116j;

    /* renamed from: k, reason: collision with root package name */
    public final O2.i f12117k;

    /* renamed from: l, reason: collision with root package name */
    public final x5.f f12118l;
    public final boolean m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final R2.c f12119o;

    /* renamed from: p, reason: collision with root package name */
    public final long f12120p;

    /* renamed from: q, reason: collision with root package name */
    public C5394u f12121q;

    /* renamed from: r, reason: collision with root package name */
    public F f12122r;

    /* renamed from: s, reason: collision with root package name */
    public C5398y f12123s;

    static {
        AbstractC5399z.a("media3.exoplayer.hls");
    }

    public l(C5398y c5398y, N n, c cVar, C1123a c1123a, O2.i iVar, x5.f fVar, R2.c cVar2, long j10, boolean z5, int i10) {
        this.f12123s = c5398y;
        this.f12121q = c5398y.f58973c;
        this.f12115i = n;
        this.f12114h = cVar;
        this.f12116j = c1123a;
        this.f12117k = iVar;
        this.f12118l = fVar;
        this.f12119o = cVar2;
        this.f12120p = j10;
        this.m = z5;
        this.n = i10;
    }

    public static R2.g x(long j10, List list) {
        R2.g gVar = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            R2.g gVar2 = (R2.g) list.get(i10);
            long j11 = gVar2.f13308e;
            if (j11 > j10 || !gVar2.f13299l) {
                if (j11 > j10) {
                    break;
                }
            } else {
                gVar = gVar2;
            }
        }
        return gVar;
    }

    @Override // c3.AbstractC1557a
    public final InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10) {
        O2.e a2 = a(c1550c);
        O2.e eVar = new O2.e(this.f23384d.f11048c, 0, c1550c);
        F f6 = this.f12122r;
        J2.i iVar = this.f23387g;
        iVar.getClass();
        return new k(this.f12114h, this.f12119o, this.f12115i, f6, this.f12117k, eVar, this.f12118l, a2, bVar, this.f12116j, this.m, this.n, iVar);
    }

    @Override // c3.AbstractC1557a
    public final synchronized C5398y i() {
        return this.f12123s;
    }

    @Override // c3.AbstractC1557a
    public final void k() {
        R2.c cVar = this.f12119o;
        g3.p pVar = cVar.f13253g;
        if (pVar != null) {
            pVar.a();
        }
        Uri uri = cVar.f13257k;
        if (uri != null) {
            R2.b bVar = (R2.b) cVar.f13250d.get(uri);
            bVar.f13235b.a();
            IOException iOException = bVar.f13243j;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // c3.AbstractC1557a
    public final void m(F f6) {
        this.f12122r = f6;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        J2.i iVar = this.f23387g;
        iVar.getClass();
        O2.i iVar2 = this.f12117k;
        iVar2.b(myLooper, iVar);
        iVar2.a();
        O2.e a2 = a(null);
        C5395v c5395v = i().f58972b;
        c5395v.getClass();
        Uri uri = c5395v.f58964a;
        R2.c cVar = this.f12119o;
        cVar.getClass();
        cVar.f13254h = P.q(null);
        cVar.f13252f = a2;
        cVar.f13255i = this;
        Map map = Collections.EMPTY_MAP;
        y.s(uri, "The uri must be set.");
        g3.s sVar = new g3.s(((InterfaceC0374g) cVar.f13247a.f5207b).a(), new F2.l(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, cVar.f13248b.D());
        y.x(cVar.f13253g == null);
        g3.p pVar = new g3.p("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        cVar.f13253g = pVar;
        pVar.f(sVar, cVar, cVar.f13249c.h(sVar.f45191c));
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        k kVar = (k) interfaceC1548A;
        kVar.f12094b.f13251e.remove(kVar);
        for (q qVar : kVar.f12110t) {
            if (qVar.f12142D) {
                for (p pVar : qVar.f12181v) {
                    pVar.k();
                    N n = pVar.f23422h;
                    if (n != null) {
                        n.y(pVar.f23419e);
                        pVar.f23422h = null;
                        pVar.f23421g = null;
                    }
                }
            }
            i iVar = qVar.f12166d;
            R2.b bVar = (R2.b) iVar.f12056g.f13250d.get(iVar.f12054e[iVar.f12065r.r()]);
            if (bVar != null) {
                bVar.f13244k = false;
            }
            iVar.n = null;
            qVar.f12172j.e(qVar);
            qVar.f12178r.removeCallbacksAndMessages(null);
            qVar.f12146H = true;
            qVar.f12179s.clear();
        }
        kVar.f12107q = null;
    }

    @Override // c3.AbstractC1557a
    public final void s() {
        R2.c cVar = this.f12119o;
        cVar.f13257k = null;
        cVar.f13258l = null;
        cVar.f13256j = null;
        cVar.n = -9223372036854775807L;
        cVar.f13253g.e(null);
        cVar.f13253g = null;
        HashMap hashMap = cVar.f13250d;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((R2.b) it.next()).f13235b.e(null);
        }
        cVar.f13254h.removeCallbacksAndMessages(null);
        cVar.f13254h = null;
        hashMap.clear();
        this.f12117k.release();
    }

    @Override // c3.AbstractC1557a
    public final synchronized void w(C5398y c5398y) {
        this.f12123s = c5398y;
    }

    public final void y(R2.l lVar) {
        long j10;
        i0 i0Var;
        long j11;
        long j12;
        long j13;
        boolean z5 = lVar.f13330p;
        boolean z6 = lVar.f13323g;
        J j14 = lVar.f13332r;
        long j15 = lVar.u;
        long j16 = lVar.f13321e;
        int i10 = lVar.f13320d;
        long j17 = lVar.f13324h;
        long e02 = z5 ? P.e0(j17) : -9223372036854775807L;
        long j18 = (i10 == 2 || i10 == 1) ? e02 : -9223372036854775807L;
        R2.c cVar = this.f12119o;
        cVar.f13256j.getClass();
        E e10 = new E(11);
        long j19 = 0;
        if (cVar.m) {
            R2.k kVar = lVar.f13335v;
            long j20 = j17 - cVar.n;
            boolean z10 = lVar.f13329o;
            long j21 = z10 ? j20 + j15 : -9223372036854775807L;
            long Q7 = lVar.f13330p ? P.Q(P.D(this.f12120p)) - (j17 + j15) : 0L;
            long j22 = this.f12121q.f58959a;
            if (j22 != -9223372036854775807L) {
                j12 = P.Q(j22);
            } else {
                if (j16 != -9223372036854775807L) {
                    j11 = j15 - j16;
                } else {
                    j11 = kVar.f13318d;
                    if (j11 == -9223372036854775807L || lVar.n == -9223372036854775807L) {
                        j11 = kVar.f13317c;
                        if (j11 == -9223372036854775807L) {
                            j11 = 3 * lVar.m;
                        }
                    }
                }
                j12 = j11 + Q7;
            }
            long j23 = j15 + Q7;
            long k10 = P.k(j12, Q7, j23);
            C5394u c5394u = i().f58973c;
            boolean z11 = c5394u.f58962d == -3.4028235E38f && c5394u.f58963e == -3.4028235E38f && kVar.f13317c == -9223372036854775807L && kVar.f13318d == -9223372036854775807L;
            C5393t a2 = this.f12121q.a();
            a2.f58954a = P.e0(k10);
            a2.f58957d = z11 ? 1.0f : this.f12121q.f58962d;
            a2.f58958e = z11 ? 1.0f : this.f12121q.f58963e;
            C5394u c5394u2 = new C5394u(a2);
            this.f12121q = c5394u2;
            if (j16 == -9223372036854775807L) {
                j16 = j23 - P.Q(c5394u2.f58959a);
            }
            if (z6) {
                j19 = j16;
            } else {
                R2.g x10 = x(j16, lVar.f13333s);
                if (x10 != null) {
                    j13 = x10.f13308e;
                } else if (!j14.isEmpty()) {
                    R2.i iVar = (R2.i) j14.get(P.d(j14, Long.valueOf(j16), true));
                    R2.g x11 = x(j16, iVar.m);
                    j13 = x11 != null ? x11.f13308e : iVar.f13308e;
                }
                j19 = j13;
            }
            i0Var = new i0(j18, e02, j21, lVar.u, j20, j19, true, !z10, i10 == 2 && lVar.f13322f, e10, i(), this.f12121q);
        } else {
            if (j16 == -9223372036854775807L || j14.isEmpty()) {
                j10 = 0;
            } else {
                if (!z6 && j16 != j15) {
                    j16 = ((R2.i) j14.get(P.d(j14, Long.valueOf(j16), true))).f13308e;
                }
                j10 = j16;
            }
            long j24 = lVar.u;
            i0Var = new i0(j18, e02, j24, j24, 0L, j10, true, false, true, e10, i(), null);
        }
        n(i0Var);
    }
}
