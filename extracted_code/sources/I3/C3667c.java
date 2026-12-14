package i3;

import C2.I;
import C2.L;
import I2.C0493k;
import android.view.Surface;
import com.google.firebase.messaging.ExecutorC2638h;
import dc.C2912h0;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import z2.C5387m;
import z2.c0;

/* renamed from: i3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3667c implements InterfaceC3664H {

    /* renamed from: a, reason: collision with root package name */
    public final u f46689a;

    /* renamed from: b, reason: collision with root package name */
    public final v f46690b;

    /* renamed from: c, reason: collision with root package name */
    public final C3657A f46691c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f46692d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f46693e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.media3.common.b f46694f;

    /* renamed from: g, reason: collision with root package name */
    public long f46695g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC3662F f46696h;

    /* renamed from: i, reason: collision with root package name */
    public Executor f46697i;

    /* renamed from: j, reason: collision with root package name */
    public t f46698j;

    public C3667c(u uVar, v vVar, I i10) {
        this.f46689a = uVar;
        this.f46690b = vVar;
        uVar.f46813l = i10;
        this.f46691c = new C3657A(new C2912h0(this), uVar, vVar);
        this.f46692d = new ArrayDeque();
        this.f46694f = new androidx.media3.common.b(new C5387m());
        this.f46695g = -9223372036854775807L;
        this.f46696h = InterfaceC3662F.f46685a;
        this.f46697i = new ExecutorC2638h(1);
        this.f46698j = new C3665a();
    }

    @Override // i3.InterfaceC3664H
    public final void a(t tVar) {
        this.f46698j = tVar;
    }

    @Override // i3.InterfaceC3664H
    public final void b(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // i3.InterfaceC3664H
    public final void c() {
        C3657A c3657a = this.f46691c;
        if (c3657a.f46670h == -9223372036854775807L) {
            c3657a.f46670h = Long.MIN_VALUE;
            c3657a.f46671i = Long.MIN_VALUE;
        }
        c3657a.f46672j = c3657a.f46670h;
    }

    @Override // i3.InterfaceC3664H
    public final void d(androidx.media3.common.b bVar, long j10, int i10, List list) {
        P4.y.x(list.isEmpty());
        int i11 = bVar.u;
        int i12 = bVar.f21815v;
        androidx.media3.common.b bVar2 = this.f46694f;
        int i13 = bVar2.u;
        C3657A c3657a = this.f46691c;
        if (i11 != i13 || i12 != bVar2.f21815v) {
            L l10 = c3657a.f46666d;
            long j11 = c3657a.f46670h;
            l10.a(j11 == -9223372036854775807L ? 0L : j11 + 1, new c0(i11, i12));
        }
        float f6 = bVar.f21818y;
        if (f6 != this.f46694f.f21818y) {
            this.f46689a.f(f6);
        }
        this.f46694f = bVar;
        if (j10 != this.f46695g) {
            if (c3657a.f46668f.f2374d == 0) {
                c3657a.f46664b.e(i10);
                c3657a.f46674l = j10;
            } else {
                L l11 = c3657a.f46667e;
                long j12 = c3657a.f46670h;
                l11.a(j12 == -9223372036854775807L ? -4611686018427387904L : j12 + 1, Long.valueOf(j10));
            }
            this.f46695g = j10;
        }
    }

    @Override // i3.InterfaceC3664H
    public final void e(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // i3.InterfaceC3664H
    public final boolean f(boolean z5) {
        return this.f46689a.b(z5);
    }

    @Override // i3.InterfaceC3664H
    public final boolean g(long j10, C3672h c3672h) {
        this.f46692d.add(c3672h);
        C3657A c3657a = this.f46691c;
        C2.r rVar = c3657a.f46668f;
        int i10 = rVar.f2374d;
        long[] jArr = (long[]) rVar.f2376f;
        if (i10 == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i11 = rVar.f2372b;
            int i12 = length2 - i11;
            System.arraycopy(jArr, i11, jArr2, 0, i12);
            System.arraycopy((long[]) rVar.f2376f, 0, jArr2, i12, i11);
            rVar.f2372b = 0;
            rVar.f2373c = rVar.f2374d - 1;
            rVar.f2376f = jArr2;
            rVar.f2375e = length - 1;
        }
        int i13 = (rVar.f2373c + 1) & rVar.f2375e;
        rVar.f2373c = i13;
        ((long[]) rVar.f2376f)[i13] = j10;
        rVar.f2374d++;
        c3657a.f46670h = j10;
        c3657a.f46672j = -9223372036854775807L;
        this.f46697i.execute(new Ye.p(15, this));
        return true;
    }

    @Override // i3.InterfaceC3664H
    public final void h() {
        throw new UnsupportedOperationException();
    }

    @Override // i3.InterfaceC3664H
    public final boolean i(androidx.media3.common.b bVar) {
        return true;
    }

    @Override // i3.InterfaceC3664H
    public final boolean isInitialized() {
        return true;
    }

    @Override // i3.InterfaceC3664H
    public final boolean j() {
        C3657A c3657a = this.f46691c;
        long j10 = c3657a.f46672j;
        return j10 != -9223372036854775807L && c3657a.f46671i == j10;
    }

    @Override // i3.InterfaceC3664H
    public final void k() {
        u uVar = this.f46689a;
        if (uVar.f46806e == 0) {
            uVar.f46806e = 1;
        }
    }

    @Override // i3.InterfaceC3664H
    public final Surface l() {
        Surface surface = this.f46693e;
        surface.getClass();
        return surface;
    }

    @Override // i3.InterfaceC3664H
    public final void m() {
        this.f46690b.c();
        u uVar = this.f46689a;
        uVar.f46805d = false;
        uVar.f46810i = -9223372036854775807L;
        z zVar = uVar.f46803b;
        zVar.f46826d = false;
        w wVar = zVar.f46825c;
        if (wVar != null) {
            wVar.c();
        }
        zVar.a();
    }

    @Override // i3.InterfaceC3664H
    public final void n() {
        this.f46690b.c();
        this.f46689a.d();
    }

    @Override // i3.InterfaceC3664H
    public final void o(int i10) {
        z zVar = this.f46689a.f46803b;
        if (zVar.f46832j == i10) {
            return;
        }
        zVar.f46832j = i10;
        zVar.d(true);
    }

    @Override // i3.InterfaceC3664H
    public final void p(Surface surface, C2.A a2) {
        this.f46693e = surface;
        this.f46689a.g(surface);
    }

    @Override // i3.InterfaceC3664H
    public final void q(float f6) {
        this.f46689a.h(f6);
    }

    @Override // i3.InterfaceC3664H
    public final void r() {
        this.f46693e = null;
        this.f46689a.g(null);
    }

    @Override // i3.InterfaceC3664H
    public final void release() {
    }

    @Override // i3.InterfaceC3664H
    public final void s(boolean z5) {
        if (z5) {
            u uVar = this.f46689a;
            uVar.f46803b.b();
            uVar.f46809h = -9223372036854775807L;
            uVar.f46807f = -9223372036854775807L;
            uVar.f46806e = Math.min(uVar.f46806e, 1);
            uVar.f46810i = -9223372036854775807L;
        }
        this.f46690b.c();
        C3657A c3657a = this.f46691c;
        L l10 = c3657a.f46666d;
        C2.r rVar = c3657a.f46668f;
        rVar.f2372b = 0;
        rVar.f2373c = -1;
        rVar.f2374d = 0;
        c3657a.f46670h = -9223372036854775807L;
        c3657a.f46671i = -9223372036854775807L;
        c3657a.f46672j = -9223372036854775807L;
        L l11 = c3657a.f46667e;
        if (l11.h() > 0) {
            P4.y.k(l11.h() > 0);
            while (l11.h() > 1) {
                l11.e();
            }
            Object e10 = l11.e();
            e10.getClass();
            c3657a.f46674l = ((Long) e10).longValue();
        }
        if (l10.h() > 0) {
            P4.y.k(l10.h() > 0);
            while (l10.h() > 1) {
                l10.e();
            }
            Object e11 = l10.e();
            e11.getClass();
            l10.a(0L, (c0) e11);
        }
        this.f46692d.clear();
    }

    @Override // i3.InterfaceC3664H
    public final void t(long j10, long j11) {
        try {
            this.f46691c.a(j10, j11);
        } catch (C0493k e10) {
            throw new C3663G(e10, this.f46694f);
        }
    }

    @Override // i3.InterfaceC3664H
    public final void u(boolean z5) {
        this.f46689a.c(z5);
    }

    @Override // i3.InterfaceC3664H
    public final void v(C3671g c3671g) {
        this.f46696h = c3671g;
        this.f46697i = md.D.f51784a;
    }
}
