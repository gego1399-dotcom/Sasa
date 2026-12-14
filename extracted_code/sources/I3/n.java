package i3;

import C2.AbstractC0209b;
import C2.C0217j;
import C2.I;
import C2.K;
import C2.L;
import C2.P;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import com.google.android.gms.internal.auth.AbstractC2083t;
import hd.J;
import hd.l0;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import z2.C5382h;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class n implements InterfaceC3664H {

    /* renamed from: a, reason: collision with root package name */
    public J f46778a;

    /* renamed from: b, reason: collision with root package name */
    public androidx.media3.common.b f46779b;

    /* renamed from: c, reason: collision with root package name */
    public long f46780c;

    /* renamed from: d, reason: collision with root package name */
    public long f46781d;

    /* renamed from: e, reason: collision with root package name */
    public int f46782e;

    /* renamed from: f, reason: collision with root package name */
    public Executor f46783f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f46784g;

    public n(s sVar, Context context) {
        this.f46784g = sVar;
        P.N(context);
        hd.F f6 = J.f46228b;
        this.f46778a = l0.f46302e;
        this.f46781d = -9223372036854775807L;
        this.f46783f = s.f46786r;
    }

    @Override // i3.InterfaceC3664H
    public final void a(t tVar) {
        this.f46784g.f46791e.f46698j = tVar;
    }

    @Override // i3.InterfaceC3664H
    public final void b(long j10) {
        this.f46780c = j10;
    }

    @Override // i3.InterfaceC3664H
    public final void c() {
        long j10 = this.f46781d;
        s sVar = this.f46784g;
        if (sVar.f46799o >= j10) {
            sVar.f46791e.c();
            sVar.f46800p = true;
        }
    }

    @Override // i3.InterfaceC3664H
    public final void d(androidx.media3.common.b bVar, long j10, int i10, List list) {
        P4.y.x(false);
        this.f46778a = J.D(list);
        this.f46779b = bVar;
        this.f46784g.f46800p = false;
        C5387m a2 = bVar.a();
        C5382h c5382h = bVar.f21784D;
        if (c5382h == null || !c5382h.d()) {
            c5382h = C5382h.f58888h;
        }
        a2.f58903C = c5382h;
        a2.a();
        throw null;
    }

    @Override // i3.InterfaceC3664H
    public final void e(List list) {
        if (this.f46778a.equals(list)) {
            return;
        }
        this.f46778a = J.D(list);
        androidx.media3.common.b bVar = this.f46779b;
        if (bVar == null) {
            return;
        }
        C5387m a2 = bVar.a();
        C5382h c5382h = bVar.f21784D;
        if (c5382h == null || !c5382h.d()) {
            c5382h = C5382h.f58888h;
        }
        a2.f58903C = c5382h;
        a2.a();
        throw null;
    }

    @Override // i3.InterfaceC3664H
    public final boolean f(boolean z5) {
        return this.f46784g.f46791e.f46689a.b(false);
    }

    @Override // i3.InterfaceC3664H
    public final boolean g(long j10, C3672h c3672h) {
        int i10;
        P4.y.x(false);
        long j11 = j10 + this.f46780c;
        s sVar = this.f46784g;
        long b7 = sVar.f46795i.b(j11);
        if (b7 != -9223372036854775807L) {
            long j12 = sVar.f46794h;
            if (j12 != -9223372036854775807L && b7 < j12 && (i10 = this.f46782e) < 2) {
                this.f46782e = i10 + 1;
                C3675k c3675k = c3672h.f46715c;
                T2.l lVar = c3672h.f46713a;
                int i11 = c3672h.f46714b;
                Trace.beginSection("dropVideoBuffer");
                lVar.k(i11);
                Trace.endSection();
                c3675k.R0(0, 1);
                return true;
            }
        }
        int i12 = sVar.f46801q;
        if (i12 == -1 || i12 != 0) {
            return false;
        }
        throw null;
    }

    @Override // i3.InterfaceC3664H
    public final void h() {
    }

    @Override // i3.InterfaceC3664H
    public final boolean i(androidx.media3.common.b bVar) {
        boolean z5 = true;
        P4.y.x(!false);
        s sVar = this.f46784g;
        P4.y.x(sVar.n == 0);
        C5382h c5382h = bVar.f21784D;
        if (c5382h == null || !c5382h.d()) {
            c5382h = C5382h.f58888h;
        }
        int i10 = c5382h.f58891c;
        if (i10 == 7) {
            try {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 < 34 && i11 >= 33 && AbstractC2083t.B("EGL_EXT_gl_colorspace_bt2020_pq")) {
                    I i12 = sVar.f46792f;
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    sVar.f46797k = i12.a(myLooper, null);
                    sVar.f46788b.a();
                    throw null;
                }
            } catch (C0217j e10) {
                throw new C3663G(e10, bVar);
            }
        }
        if (i10 == 6) {
            if (Build.VERSION.SDK_INT < 33 || !AbstractC2083t.B("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z5 = false;
            }
        } else if (i10 == 7) {
            z5 = AbstractC2083t.B("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z5 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            AbstractC0209b.g("PlaybackVidGraphWrapper", "Color transfer " + i10 + " is not supported. Falling back to OpenGl tone mapping.");
            C5382h c5382h2 = C5382h.f58888h;
            I i122 = sVar.f46792f;
            Looper myLooper2 = Looper.myLooper();
            myLooper2.getClass();
            sVar.f46797k = i122.a(myLooper2, null);
            sVar.f46788b.a();
            throw null;
        }
        if (i10 == 2 || i10 == 10) {
            C5382h c5382h3 = C5382h.f58888h;
        }
        I i1222 = sVar.f46792f;
        Looper myLooper22 = Looper.myLooper();
        myLooper22.getClass();
        sVar.f46797k = i1222.a(myLooper22, null);
        sVar.f46788b.a();
        throw null;
    }

    @Override // i3.InterfaceC3664H
    public final boolean isInitialized() {
        return false;
    }

    @Override // i3.InterfaceC3664H
    public final boolean j() {
        return false;
    }

    @Override // i3.InterfaceC3664H
    public final void k() {
        s sVar = this.f46784g;
        if (sVar.f46796j.h() == 0) {
            sVar.f46791e.k();
            return;
        }
        L l10 = new L();
        if (sVar.f46796j.h() <= 0) {
            sVar.f46796j = l10;
        } else {
            ((r) sVar.f46796j.e()).getClass();
            throw null;
        }
    }

    @Override // i3.InterfaceC3664H
    public final Surface l() {
        P4.y.x(false);
        throw null;
    }

    @Override // i3.InterfaceC3664H
    public final void m() {
        s sVar = this.f46784g;
        if (sVar.f46790d) {
            sVar.f46791e.m();
        }
    }

    @Override // i3.InterfaceC3664H
    public final void n() {
        s sVar = this.f46784g;
        if (sVar.f46790d) {
            sVar.f46791e.n();
        }
    }

    @Override // i3.InterfaceC3664H
    public final void o(int i10) {
        this.f46784g.f46791e.o(i10);
    }

    @Override // i3.InterfaceC3664H
    public final void p(Surface surface, C2.A a2) {
        s sVar = this.f46784g;
        Pair pair = sVar.f46798l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((C2.A) sVar.f46798l.second).equals(a2)) {
            return;
        }
        sVar.f46798l = Pair.create(surface, a2);
        int i10 = a2.f2234a;
    }

    @Override // i3.InterfaceC3664H
    public final void q(float f6) {
        s sVar = this.f46784g;
        sVar.f46795i.d(f6);
        sVar.f46791e.q(f6);
    }

    @Override // i3.InterfaceC3664H
    public final void r() {
        int i10 = C2.A.f2233c.f2234a;
        this.f46784g.f46798l = null;
    }

    @Override // i3.InterfaceC3664H
    public final void release() {
        s sVar = this.f46784g;
        if (sVar.n == 2) {
            return;
        }
        K k10 = sVar.f46797k;
        if (k10 != null) {
            k10.f2281a.removeCallbacksAndMessages(null);
        }
        sVar.f46798l = null;
        sVar.n = 2;
    }

    @Override // i3.InterfaceC3664H
    public final void s(boolean z5) {
        this.f46781d = -9223372036854775807L;
        s sVar = this.f46784g;
        C3667c c3667c = sVar.f46791e;
        if (sVar.n == 1) {
            sVar.m++;
            c3667c.s(z5);
            while (sVar.f46796j.h() > 1) {
                sVar.f46796j.e();
            }
            if (sVar.f46796j.h() == 1) {
                ((r) sVar.f46796j.e()).getClass();
                throw null;
            }
            sVar.f46799o = -9223372036854775807L;
            if (z5) {
                sVar.f46800p = false;
            }
            K k10 = sVar.f46797k;
            k10.getClass();
            k10.c(new Ye.p(16, sVar));
        }
    }

    @Override // i3.InterfaceC3664H
    public final void t(long j10, long j11) {
        this.f46784g.f46791e.t(j10 + this.f46780c, j11);
    }

    @Override // i3.InterfaceC3664H
    public final void u(boolean z5) {
        s sVar = this.f46784g;
        if (sVar.f46790d) {
            sVar.f46791e.u(z5);
        }
    }

    @Override // i3.InterfaceC3664H
    public final void v(C3671g c3671g) {
        this.f46783f = md.D.f51784a;
    }
}
