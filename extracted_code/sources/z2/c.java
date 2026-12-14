package Z2;

import C2.P;
import F2.D;
import F2.F;
import F2.InterfaceC0374g;
import F2.InterfaceC0375h;
import F2.v;
import O2.e;
import P4.y;
import R6.p;
import a3.C1120b;
import a3.C1121c;
import a4.C1123a;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import c3.AbstractC1557a;
import c3.C1550C;
import c3.C1575t;
import c3.InterfaceC1548A;
import c3.InterfaceC1581z;
import c3.i0;
import d3.C2858i;
import de.C2960k;
import g3.i;
import g3.j;
import g3.l;
import g3.o;
import g3.q;
import g3.r;
import g3.s;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import x5.f;
import z2.AbstractC5399z;
import z2.C5395v;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class c extends AbstractC1557a implements i {

    /* renamed from: h, reason: collision with root package name */
    public final boolean f19131h;

    /* renamed from: i, reason: collision with root package name */
    public final Uri f19132i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC0374g f19133j;

    /* renamed from: k, reason: collision with root package name */
    public final p f19134k;

    /* renamed from: l, reason: collision with root package name */
    public final C1123a f19135l;
    public final O2.i m;
    public final f n;

    /* renamed from: o, reason: collision with root package name */
    public final long f19136o;

    /* renamed from: p, reason: collision with root package name */
    public final e f19137p;

    /* renamed from: q, reason: collision with root package name */
    public final r f19138q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f19139r;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC0375h f19140s;

    /* renamed from: t, reason: collision with root package name */
    public g3.p f19141t;
    public q u;

    /* renamed from: v, reason: collision with root package name */
    public F f19142v;

    /* renamed from: w, reason: collision with root package name */
    public long f19143w;

    /* renamed from: x, reason: collision with root package name */
    public C1121c f19144x;

    /* renamed from: y, reason: collision with root package name */
    public Handler f19145y;

    /* renamed from: z, reason: collision with root package name */
    public C5398y f19146z;

    static {
        AbstractC5399z.a("media3.exoplayer.smoothstreaming");
    }

    public c(C5398y c5398y, InterfaceC0374g interfaceC0374g, r rVar, p pVar, C1123a c1123a, O2.i iVar, f fVar, long j10) {
        this.f19146z = c5398y;
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        Uri uri = c5395v.f58964a;
        this.f19144x = null;
        if (uri.equals(Uri.EMPTY)) {
            uri = null;
        } else {
            String path = uri.getPath();
            if (path != null) {
                Matcher matcher = P.f2299g.matcher(path);
                if (matcher.matches() && matcher.group(1) == null) {
                    uri = Uri.withAppendedPath(uri, "Manifest");
                }
            }
        }
        this.f19132i = uri;
        this.f19133j = interfaceC0374g;
        this.f19138q = rVar;
        this.f19134k = pVar;
        this.f19135l = c1123a;
        this.m = iVar;
        this.n = fVar;
        this.f19136o = j10;
        this.f19137p = a(null);
        this.f19131h = false;
        this.f19139r = new ArrayList();
    }

    @Override // c3.AbstractC1557a
    public final InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10) {
        e a2 = a(c1550c);
        e eVar = new e(this.f23384d.f11048c, 0, c1550c);
        b bVar2 = new b(this.f19144x, this.f19134k, this.f19142v, this.f19135l, this.m, eVar, this.n, a2, this.u, bVar);
        this.f19139r.add(bVar2);
        return bVar2;
    }

    @Override // g3.i
    public final void e(l lVar, long j10, long j11, int i10) {
        C1575t c1575t;
        s sVar = (s) lVar;
        if (i10 == 0) {
            long j12 = sVar.f45189a;
            c1575t = new C1575t(j10, sVar.f45190b);
        } else {
            long j13 = sVar.f45189a;
            F2.l lVar2 = sVar.f45190b;
            D d7 = sVar.f45192d;
            c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        }
        this.f19137p.h(c1575t, sVar.f45191c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i10);
    }

    @Override // c3.AbstractC1557a
    public final synchronized C5398y i() {
        return this.f19146z;
    }

    @Override // c3.AbstractC1557a
    public final void k() {
        this.u.a();
    }

    @Override // c3.AbstractC1557a
    public final void m(F f6) {
        this.f19142v = f6;
        Looper myLooper = Looper.myLooper();
        J2.i iVar = this.f23387g;
        iVar.getClass();
        O2.i iVar2 = this.m;
        iVar2.b(myLooper, iVar);
        iVar2.a();
        if (this.f19131h) {
            this.u = new C2960k(17);
            x();
            return;
        }
        this.f19140s = this.f19133j.a();
        g3.p pVar = new g3.p("SsMediaSource");
        this.f19141t = pVar;
        this.u = pVar;
        this.f19145y = P.q(null);
        y();
    }

    @Override // g3.i
    public final j o(l lVar, long j10, long j11, IOException iOException, int i10) {
        long min;
        s sVar = (s) lVar;
        long j12 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        int i11 = sVar.f45191c;
        this.n.getClass();
        for (Throwable th2 = iOException; th2 != null; th2 = th2.getCause()) {
            if ((th2 instanceof z2.F) || (th2 instanceof FileNotFoundException) || (th2 instanceof v) || (th2 instanceof o) || ((th2 instanceof F2.i) && ((F2.i) th2).f4826a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i10 - 1) * 1000, 5000);
        j jVar = min == -9223372036854775807L ? g3.p.f45185f : new j(0, min);
        this.f19137p.g(c1575t, i11, iOException, !jVar.a());
        return jVar;
    }

    @Override // g3.i
    public final void p(l lVar, long j10, long j11, boolean z5) {
        s sVar = (s) lVar;
        long j12 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.n.getClass();
        this.f19137p.c(c1575t, sVar.f45191c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        b bVar = (b) interfaceC1548A;
        for (C2858i c2858i : bVar.m) {
            c2858i.B(null);
        }
        bVar.f19129k = null;
        this.f19139r.remove(interfaceC1548A);
    }

    @Override // c3.AbstractC1557a
    public final void s() {
        this.f19144x = this.f19131h ? this.f19144x : null;
        this.f19140s = null;
        this.f19143w = 0L;
        g3.p pVar = this.f19141t;
        if (pVar != null) {
            pVar.e(null);
            this.f19141t = null;
        }
        Handler handler = this.f19145y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f19145y = null;
        }
        this.m.release();
    }

    @Override // g3.i
    public final void t(l lVar, long j10, long j11) {
        s sVar = (s) lVar;
        long j12 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.n.getClass();
        this.f19137p.d(c1575t, sVar.f45191c);
        this.f19144x = (C1121c) sVar.f45194f;
        this.f19143w = j10 - j11;
        x();
        if (this.f19144x.f19762d) {
            this.f19145y.postDelayed(new Ye.p(1, this), Math.max(0L, (this.f19143w + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // c3.AbstractC1557a
    public final synchronized void w(C5398y c5398y) {
        this.f19146z = c5398y;
    }

    public final void x() {
        i0 i0Var;
        boolean z5;
        C1120b[] c1120bArr;
        boolean z6 = false;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f19139r;
            if (i10 >= arrayList.size()) {
                break;
            }
            b bVar = (b) arrayList.get(i10);
            C1121c c1121c = this.f19144x;
            bVar.f19130l = c1121c;
            for (C2858i c2858i : bVar.m) {
                a aVar = (a) c2858i.f41782e;
                C1120b[] c1120bArr2 = aVar.f19116f.f19764f;
                int i11 = aVar.f19112b;
                C1120b c1120b = c1120bArr2[i11];
                int i12 = c1120b.f19755k;
                long[] jArr = c1120b.f19757o;
                C1120b c1120b2 = c1121c.f19764f[i11];
                if (i12 == 0 || c1120b2.f19755k == 0) {
                    aVar.f19117g += i12;
                } else {
                    int i13 = i12 - 1;
                    long c2 = c1120b.c(i13) + jArr[i13];
                    long j10 = c1120b2.f19757o[0];
                    if (c2 <= j10) {
                        aVar.f19117g += i12;
                    } else {
                        aVar.f19117g = P.f(jArr, j10, true) + aVar.f19117g;
                    }
                }
                aVar.f19116f = c1121c;
            }
            InterfaceC1581z interfaceC1581z = bVar.f19129k;
            interfaceC1581z.getClass();
            interfaceC1581z.j(bVar);
            i10++;
        }
        C1120b[] c1120bArr3 = this.f19144x.f19764f;
        int length = c1120bArr3.length;
        long j11 = Long.MIN_VALUE;
        int i14 = 0;
        long j12 = Long.MAX_VALUE;
        while (i14 < length) {
            C1120b c1120b3 = c1120bArr3[i14];
            int i15 = c1120b3.f19755k;
            long[] jArr2 = c1120b3.f19757o;
            if (i15 > 0) {
                z5 = z6;
                c1120bArr = c1120bArr3;
                j12 = Math.min(j12, jArr2[z5 ? 1 : 0]);
                int i16 = c1120b3.f19755k - 1;
                j11 = Math.max(j11, c1120b3.c(i16) + jArr2[i16]);
            } else {
                z5 = z6;
                c1120bArr = c1120bArr3;
            }
            i14++;
            z6 = z5;
            c1120bArr3 = c1120bArr;
        }
        if (j12 == Long.MAX_VALUE) {
            long j13 = this.f19144x.f19762d ? -9223372036854775807L : 0L;
            C1121c c1121c2 = this.f19144x;
            boolean z10 = c1121c2.f19762d;
            i0Var = new i0(j13, 0L, 0L, 0L, true, z10, z10, c1121c2, i());
        } else {
            C1121c c1121c3 = this.f19144x;
            if (c1121c3.f19762d) {
                long j14 = c1121c3.f19766h;
                if (j14 != -9223372036854775807L && j14 > 0) {
                    j12 = Math.max(j12, j11 - j14);
                }
                long j15 = j12;
                long j16 = j11 - j15;
                long Q7 = j16 - P.Q(this.f19136o);
                if (Q7 < 5000000) {
                    Q7 = Math.min(5000000L, j16 / 2);
                }
                i0Var = new i0(-9223372036854775807L, j16, j15, Q7, true, true, true, this.f19144x, i());
            } else {
                long j17 = c1121c3.f19765g;
                if (j17 == -9223372036854775807L) {
                    j17 = j11 - j12;
                }
                long j18 = j17;
                long j19 = j12;
                i0Var = new i0(-9223372036854775807L, -9223372036854775807L, j19 + j18, j18, j19, 0L, true, false, false, this.f19144x, i(), null);
            }
        }
        n(i0Var);
    }

    public final void y() {
        if (this.f19141t.c()) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.f19132i;
        y.s(uri, "The uri must be set.");
        s sVar = new s(this.f19140s, new F2.l(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, this.f19138q);
        this.f19141t.f(sVar, this, this.n.h(sVar.f45191c));
    }
}
