package i3;

import C2.L;
import C2.P;
import android.os.SystemClock;
import android.os.Trace;
import dc.C2912h0;
import java.util.NoSuchElementException;
import z2.C5387m;
import z2.c0;

/* renamed from: i3.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3657A {

    /* renamed from: a, reason: collision with root package name */
    public final C2912h0 f46663a;

    /* renamed from: b, reason: collision with root package name */
    public final u f46664b;

    /* renamed from: c, reason: collision with root package name */
    public final Hh.G f46665c = new Hh.G();

    /* renamed from: d, reason: collision with root package name */
    public final L f46666d = new L();

    /* renamed from: e, reason: collision with root package name */
    public final L f46667e = new L();

    /* renamed from: f, reason: collision with root package name */
    public final C2.r f46668f;

    /* renamed from: g, reason: collision with root package name */
    public final v f46669g;

    /* renamed from: h, reason: collision with root package name */
    public long f46670h;

    /* renamed from: i, reason: collision with root package name */
    public long f46671i;

    /* renamed from: j, reason: collision with root package name */
    public long f46672j;

    /* renamed from: k, reason: collision with root package name */
    public c0 f46673k;

    /* renamed from: l, reason: collision with root package name */
    public long f46674l;

    public C3657A(C2912h0 c2912h0, u uVar, v vVar) {
        this.f46663a = c2912h0;
        this.f46664b = uVar;
        this.f46669g = vVar;
        C2.r rVar = new C2.r();
        int highestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        rVar.f2372b = 0;
        rVar.f2373c = -1;
        rVar.f2374d = 0;
        rVar.f2376f = new long[highestOneBit];
        rVar.f2375e = highestOneBit - 1;
        this.f46668f = rVar;
        this.f46670h = -9223372036854775807L;
        this.f46673k = c0.f58876d;
        this.f46671i = -9223372036854775807L;
        this.f46672j = -9223372036854775807L;
    }

    public final void a(long j10, long j11) {
        final C2912h0 c2912h0 = this.f46663a;
        C3667c c3667c = (C3667c) c2912h0.f42120c;
        while (true) {
            C2.r rVar = this.f46668f;
            int i10 = rVar.f2374d;
            if (i10 == 0) {
                return;
            }
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            long j12 = ((long[]) rVar.f2376f)[rVar.f2372b];
            Long l10 = (Long) this.f46667e.f(j12);
            u uVar = this.f46664b;
            if (l10 != null && l10.longValue() != this.f46674l) {
                this.f46674l = l10.longValue();
                uVar.e(2);
            }
            long j13 = this.f46674l;
            u uVar2 = this.f46664b;
            Hh.G g8 = this.f46665c;
            int a2 = uVar2.a(j12, j10, j11, j13, false, false, g8);
            if (a2 != 5 && a2 != 4) {
                this.f46669g.a(j12, g8.f6528a);
            }
            if (a2 == 0 || a2 == 1) {
                this.f46671i = j12;
                boolean z5 = a2 == 0;
                long g9 = rVar.g();
                c0 c0Var = (c0) this.f46666d.f(g9);
                if (c0Var != null && !c0Var.equals(c0.f58876d) && !c0Var.equals(this.f46673k)) {
                    this.f46673k = c0Var;
                    C5387m c5387m = new C5387m();
                    c5387m.f58932t = c0Var.f58877a;
                    c5387m.u = c0Var.f58878b;
                    c5387m.m = z2.E.p("video/raw");
                    c2912h0.f42119b = new androidx.media3.common.b(c5387m);
                    c3667c.f46697i.execute(new T2.p(29, c2912h0, c0Var));
                }
                long nanoTime = z5 ? System.nanoTime() : g8.f6529b;
                boolean z6 = uVar.f46806e != 3;
                uVar.f46806e = 3;
                uVar.f46813l.getClass();
                uVar.f46808g = P.Q(SystemClock.elapsedRealtime());
                if (z6 && c3667c.f46693e != null) {
                    final int i11 = 0;
                    c3667c.f46697i.execute(new Runnable() { // from class: i3.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    ((C3667c) c2912h0.f42120c).f46696h.a();
                                    break;
                                default:
                                    ((C3667c) c2912h0.f42120c).f46696h.b();
                                    break;
                            }
                        }
                    });
                }
                androidx.media3.common.b bVar = (androidx.media3.common.b) c2912h0.f42119b;
                c3667c.f46698j.d(g9, nanoTime, bVar == null ? new androidx.media3.common.b(new C5387m()) : bVar, null);
                C3672h c3672h = (C3672h) c3667c.f46692d.remove();
                c3672h.f46715c.M0(c3672h.f46713a, c3672h.f46714b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.f46671i = j12;
                rVar.g();
                final int i12 = 1;
                c3667c.f46697i.execute(new Runnable() { // from class: i3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                ((C3667c) c2912h0.f42120c).f46696h.a();
                                break;
                            default:
                                ((C3667c) c2912h0.f42120c).f46696h.b();
                                break;
                        }
                    }
                });
                C3672h c3672h2 = (C3672h) c3667c.f46692d.remove();
                C3675k c3675k = c3672h2.f46715c;
                T2.l lVar = c3672h2.f46713a;
                int i13 = c3672h2.f46714b;
                Trace.beginSection("dropVideoBuffer");
                lVar.k(i13);
                Trace.endSection();
                c3675k.R0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 != 5) {
                        throw new IllegalStateException(String.valueOf(a2));
                    }
                    return;
                }
                this.f46671i = j12;
            }
        }
    }
}
