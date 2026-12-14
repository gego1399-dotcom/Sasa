package F2;

import C2.P;
import android.os.SystemClock;
import hd.l0;
import java.util.ArrayList;

/* renamed from: F2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0370c implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4812a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4813b = new ArrayList(1);

    /* renamed from: c, reason: collision with root package name */
    public int f4814c;

    /* renamed from: d, reason: collision with root package name */
    public l f4815d;

    public AbstractC0370c(boolean z5) {
        this.f4812a = z5;
    }

    public final void a(int i10) {
        l lVar = this.f4815d;
        String str = P.f2293a;
        for (int i11 = 0; i11 < this.f4814c; i11++) {
            F f6 = (F) this.f4813b.get(i11);
            boolean z5 = this.f4812a;
            g3.g gVar = (g3.g) f6;
            synchronized (gVar) {
                l0 l0Var = g3.g.f45146p;
                if (z5 && (lVar.f4850i & 8) != 8) {
                    gVar.f45160i += i10;
                }
            }
        }
    }

    public final void e() {
        l lVar = this.f4815d;
        String str = P.f2293a;
        for (int i10 = 0; i10 < this.f4814c; i10++) {
            F f6 = (F) this.f4813b.get(i10);
            boolean z5 = this.f4812a;
            g3.g gVar = (g3.g) f6;
            synchronized (gVar) {
                try {
                    l0 l0Var = g3.g.f45146p;
                    if (z5 && (lVar.f4850i & 8) != 8) {
                        P4.y.x(gVar.f45158g > 0);
                        gVar.f45155d.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        int i11 = (int) (elapsedRealtime - gVar.f45159h);
                        gVar.f45161j += i11;
                        long j10 = gVar.f45162k;
                        long j11 = gVar.f45160i;
                        gVar.f45162k = j10 + j11;
                        if (i11 > 0) {
                            gVar.f45157f.a((j11 * 8000.0f) / i11, (int) Math.sqrt(j11));
                            if (gVar.f45161j < 2000) {
                                if (gVar.f45162k >= 524288) {
                                }
                                gVar.e(i11, gVar.f45160i, gVar.f45163l);
                                gVar.f45159h = elapsedRealtime;
                                gVar.f45160i = 0L;
                            }
                            gVar.f45163l = (long) gVar.f45157f.b();
                            gVar.e(i11, gVar.f45160i, gVar.f45163l);
                            gVar.f45159h = elapsedRealtime;
                            gVar.f45160i = 0L;
                        }
                        gVar.f45158g--;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f4815d = null;
    }

    public final void g() {
        for (int i10 = 0; i10 < this.f4814c; i10++) {
            ((F) this.f4813b.get(i10)).getClass();
        }
    }

    public final void h(l lVar) {
        this.f4815d = lVar;
        for (int i10 = 0; i10 < this.f4814c; i10++) {
            F f6 = (F) this.f4813b.get(i10);
            boolean z5 = this.f4812a;
            g3.g gVar = (g3.g) f6;
            synchronized (gVar) {
                try {
                    l0 l0Var = g3.g.f45146p;
                    if (z5 && (lVar.f4850i & 8) != 8) {
                        if (gVar.f45158g == 0) {
                            gVar.f45155d.getClass();
                            gVar.f45159h = SystemClock.elapsedRealtime();
                        }
                        gVar.f45158g++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // F2.InterfaceC0375h
    public final void o(F f6) {
        f6.getClass();
        ArrayList arrayList = this.f4813b;
        if (arrayList.contains(f6)) {
            return;
        }
        arrayList.add(f6);
        this.f4814c++;
    }
}
