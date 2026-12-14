package L2;

import F2.D;
import W2.C1029f;
import W2.C1030g;
import W2.E;
import W2.r;
import W2.s;
import W2.t;
import W2.v;
import W2.w;
import W2.x;
import android.net.Uri;
import c3.C1575t;
import c3.c0;
import h3.AbstractC3545b;
import hd.J;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* loaded from: classes3.dex */
public final class h implements g3.i, c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9586a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9587b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f9586a = i10;
        this.f9587b = obj;
    }

    private final void b(g3.l lVar, long j10, long j11, boolean z5) {
    }

    @Override // c3.c0
    public void a() {
        t tVar = (t) this.f9587b;
        tVar.f17422b.post(new W2.q(tVar, 1));
    }

    public void c(v vVar) {
        t tVar = (t) this.f9587b;
        if (!(vVar instanceof w) || tVar.f17439v) {
            tVar.f17432l = vVar;
        } else {
            t.j(tVar);
        }
    }

    public void d(long j10, J j11) {
        C1029f c1029f;
        ArrayList arrayList = new ArrayList(j11.size());
        for (int i10 = 0; i10 < j11.size(); i10++) {
            String path = ((E) j11.get(i10)).f17272c.getPath();
            path.getClass();
            arrayList.add(path);
        }
        for (int i11 = 0; i11 < ((t) this.f9587b).f17426f.size(); i11++) {
            if (!arrayList.contains(((r) ((t) this.f9587b).f17426f.get(i11)).f17412b.f17331b.f17448b.getPath())) {
                x xVar = (x) ((t) this.f9587b).f17427g.f17407b;
                xVar.m = false;
                xVar.x();
                if (((t) this.f9587b).m()) {
                    t tVar = (t) this.f9587b;
                    tVar.f17435q = true;
                    tVar.n = -9223372036854775807L;
                    tVar.m = -9223372036854775807L;
                    tVar.f17433o = -9223372036854775807L;
                }
            }
        }
        for (int i12 = 0; i12 < j11.size(); i12++) {
            E e10 = (E) j11.get(i12);
            t tVar2 = (t) this.f9587b;
            Uri uri = e10.f17272c;
            ArrayList arrayList2 = tVar2.f17425e;
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList2.size()) {
                    c1029f = null;
                    break;
                }
                if (!((s) arrayList2.get(i13)).f17418d) {
                    r rVar = ((s) arrayList2.get(i13)).f17415a;
                    if (rVar.f17412b.f17331b.f17448b.equals(uri)) {
                        c1029f = rVar.f17412b;
                        break;
                    }
                }
                i13++;
            }
            if (c1029f != null) {
                long j12 = e10.f17270a;
                if (j12 != -9223372036854775807L) {
                    C1030g c1030g = c1029f.f17337h;
                    c1030g.getClass();
                    if (!c1030g.f17349h) {
                        c1029f.f17337h.f17350i = j12;
                    }
                }
                int i14 = e10.f17271b;
                C1030g c1030g2 = c1029f.f17337h;
                c1030g2.getClass();
                if (!c1030g2.f17349h) {
                    c1029f.f17337h.f17351j = i14;
                }
                if (((t) this.f9587b).m()) {
                    t tVar3 = (t) this.f9587b;
                    if (tVar3.n == tVar3.m) {
                        long j13 = e10.f17270a;
                        c1029f.f17340k = j10;
                        c1029f.f17341l = j13;
                    }
                }
            }
        }
        if (!((t) this.f9587b).m()) {
            t tVar4 = (t) this.f9587b;
            long j14 = tVar4.f17433o;
            if (j14 == -9223372036854775807L || !tVar4.f17439v) {
                return;
            }
            tVar4.f(j14);
            ((t) this.f9587b).f17433o = -9223372036854775807L;
            return;
        }
        t tVar5 = (t) this.f9587b;
        long j15 = tVar5.n;
        long j16 = tVar5.m;
        if (j15 == j16) {
            tVar5.n = -9223372036854775807L;
            tVar5.m = -9223372036854775807L;
        } else {
            tVar5.n = -9223372036854775807L;
            tVar5.f(j16);
        }
    }

    public void f(String str, IOException iOException) {
        ((t) this.f9587b).f17431k = iOException == null ? new IOException(str) : new IOException(str, iOException);
    }

    @Override // g3.i
    public final g3.j o(g3.l lVar, long j10, long j11, IOException iOException, int i10) {
        switch (this.f9586a) {
            case 0:
                g3.s sVar = (g3.s) lVar;
                i iVar = (i) this.f9587b;
                O2.e eVar = iVar.f9611q;
                long j12 = sVar.f45189a;
                F2.l lVar2 = sVar.f45190b;
                D d7 = sVar.f45192d;
                eVar.g(new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b), sVar.f45191c, iOException, true);
                iVar.m.getClass();
                iVar.A(iOException);
                break;
            case 1:
                C1029f c1029f = (C1029f) lVar;
                t tVar = (t) this.f9587b;
                if (!tVar.f17437s) {
                    tVar.f17431k = iOException;
                } else if (iOException.getCause() instanceof BindException) {
                    int i11 = tVar.u;
                    tVar.u = i11 + 1;
                    if (i11 < 3) {
                        break;
                    }
                } else {
                    tVar.f17432l = new v(c1029f.f17331b.f17448b.toString(), iOException);
                }
                break;
            default:
                ((e) this.f9587b).f9574a.A(iOException);
                break;
        }
        return g3.p.f45184e;
    }

    @Override // g3.i
    public final void p(g3.l lVar, long j10, long j11, boolean z5) {
        switch (this.f9586a) {
            case 0:
                ((i) this.f9587b).z((g3.s) lVar, j10, j11);
                break;
            case 1:
                break;
        }
    }

    @Override // g3.i
    public final void t(g3.l lVar, long j10, long j11) {
        boolean z5;
        switch (this.f9586a) {
            case 0:
                g3.s sVar = (g3.s) lVar;
                i iVar = (i) this.f9587b;
                long j12 = sVar.f45189a;
                F2.l lVar2 = sVar.f45190b;
                D d7 = sVar.f45192d;
                C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
                iVar.m.getClass();
                iVar.f9611q.d(c1575t, sVar.f45191c);
                iVar.f9598K = ((Long) sVar.f45194f).longValue() - j10;
                iVar.B(true);
                return;
            case 1:
                C1029f c1029f = (C1029f) lVar;
                t tVar = (t) this.f9587b;
                long s6 = tVar.s();
                ArrayList arrayList = tVar.f17425e;
                if (s6 == 0) {
                    if (tVar.f17439v) {
                        return;
                    }
                    t.j(tVar);
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList.size()) {
                        s sVar2 = (s) arrayList.get(i10);
                        if (sVar2.f17415a.f17412b == c1029f) {
                            sVar2.a();
                        } else {
                            i10++;
                        }
                    }
                }
                tVar.f17424d.f17394o = 1;
                return;
            default:
                e eVar = (e) this.f9587b;
                synchronized (AbstractC3545b.f46135b) {
                    z5 = AbstractC3545b.f46136c;
                }
                if (z5) {
                    eVar.b();
                    return;
                } else {
                    eVar.f9574a.A(new IOException(new ConcurrentModificationException()));
                    return;
                }
        }
    }
}
