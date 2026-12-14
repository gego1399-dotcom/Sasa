package C0;

import A0.AbstractC0073q;
import A0.C0064h;
import A0.C0065i;
import A0.C0067k;
import A0.C0070n;
import A0.C0076u;
import A0.InterfaceC0074s;
import A0.M;
import android.graphics.Paint;
import android.graphics.Shader;
import com.google.android.gms.auth.api.signin.internal.i;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import q1.t;

/* loaded from: classes3.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final a f2200a;

    /* renamed from: b, reason: collision with root package name */
    public final i f2201b;

    /* renamed from: c, reason: collision with root package name */
    public C0065i f2202c;

    /* renamed from: d, reason: collision with root package name */
    public C0065i f2203d;

    public b() {
        t tVar = t.f54259a;
        a aVar = new a();
        aVar.f2196a = c.f2204a;
        aVar.f2197b = tVar;
        aVar.f2198c = f.f2205a;
        aVar.f2199d = 0L;
        this.f2200a = aVar;
        this.f2201b = new i(this);
    }

    public static C0065i a(b bVar, long j10, e eVar, float f6, int i10) {
        C0065i e10 = bVar.e(eVar);
        Paint paint = (Paint) e10.f304b;
        if (f6 != 1.0f) {
            j10 = C0076u.b(C0076u.d(j10) * f6, j10);
        }
        if (!C0076u.c(M.c(paint.getColor()), j10)) {
            e10.i(j10);
        }
        if (((Shader) e10.f305c) != null) {
            e10.l(null);
        }
        if (!Intrinsics.areEqual((C0070n) e10.f306d, null)) {
            e10.j(null);
        }
        if (e10.f303a != i10) {
            e10.h(i10);
        }
        if (paint.isFilterBitmap()) {
            return e10;
        }
        e10.k(1);
        return e10;
    }

    @Override // C0.d
    public final void H(long j10, long j11, long j12, long j13, e eVar) {
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j11 & 4294967295L);
        this.f2200a.f2198c.p(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), a(this, j10, eVar, 1.0f, 3));
    }

    @Override // C0.d
    public final void K(C0064h c0064h, long j10, long j11, long j12, float f6, C0070n c0070n, int i10) {
        this.f2200a.f2198c.c(c0064h, j10, j11, j12, b(null, g.f2206a, f6, c0070n, 3, i10));
    }

    @Override // C0.d
    public final void R(long j10, float f6, float f10, long j11, long j12, e eVar) {
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j11 & 4294967295L);
        this.f2200a.f2198c.d(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i11), f6, f10, a(this, j10, eVar, 1.0f, 3));
    }

    @Override // C0.d
    public final void T(long j10, float f6, long j11, e eVar) {
        this.f2200a.f2198c.t(f6, j11, a(this, j10, eVar, 1.0f, 3));
    }

    public final C0065i b(AbstractC0073q abstractC0073q, e eVar, float f6, C0070n c0070n, int i10, int i11) {
        C0065i e10 = e(eVar);
        Paint paint = (Paint) e10.f304b;
        if (abstractC0073q != null) {
            abstractC0073q.a(f6, d(), e10);
        } else {
            if (((Shader) e10.f305c) != null) {
                e10.l(null);
            }
            long c2 = M.c(paint.getColor());
            long j10 = C0076u.f320b;
            if (!C0076u.c(c2, j10)) {
                e10.i(j10);
            }
            if (paint.getAlpha() / 255.0f != f6) {
                e10.g(f6);
            }
        }
        if (!Intrinsics.areEqual((C0070n) e10.f306d, c0070n)) {
            e10.j(c0070n);
        }
        if (e10.f303a != i10) {
            e10.h(i10);
        }
        if (paint.isFilterBitmap() == i11) {
            return e10;
        }
        e10.k(i11);
        return e10;
    }

    public final void c(C0064h c0064h, C0070n c0070n) {
        this.f2200a.f2198c.s(c0064h, b(null, g.f2206a, 1.0f, c0070n, 3, 1));
    }

    public final C0065i e(e eVar) {
        if (Intrinsics.areEqual(eVar, g.f2206a)) {
            C0065i c0065i = this.f2202c;
            if (c0065i != null) {
                return c0065i;
            }
            C0065i g8 = M.g();
            g8.p(0);
            this.f2202c = g8;
            return g8;
        }
        if (!(eVar instanceof h)) {
            throw new NoWhenBranchMatchedException();
        }
        C0065i c0065i2 = this.f2203d;
        if (c0065i2 == null) {
            c0065i2 = M.g();
            c0065i2.p(1);
            this.f2203d = c0065i2;
        }
        Paint paint = (Paint) c0065i2.f304b;
        float strokeWidth = paint.getStrokeWidth();
        h hVar = (h) eVar;
        float f6 = hVar.f2207a;
        if (strokeWidth != f6) {
            c0065i2.o(f6);
        }
        int e10 = c0065i2.e();
        int i10 = hVar.f2209c;
        if (e10 != i10) {
            c0065i2.m(i10);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f10 = hVar.f2208b;
        if (strokeMiter != f10) {
            paint.setStrokeMiter(f10);
        }
        int f11 = c0065i2.f();
        int i11 = hVar.f2210d;
        if (f11 != i11) {
            c0065i2.n(i11);
        }
        if (!Intrinsics.areEqual(null, null)) {
            paint.setPathEffect(null);
        }
        return c0065i2;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f2200a.f2196a.f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f2200a.f2196a.getDensity();
    }

    @Override // C0.d
    public final t getLayoutDirection() {
        return this.f2200a.f2197b;
    }

    @Override // C0.d
    public final i j0() {
        return this.f2201b;
    }

    @Override // C0.d
    public final void n(C0067k c0067k, long j10, e eVar) {
        this.f2200a.f2198c.e(c0067k, a(this, j10, eVar, 1.0f, 3));
    }

    @Override // C0.d
    public final void p(long j10, long j11, long j12, float f6) {
        InterfaceC0074s interfaceC0074s = this.f2200a.f2198c;
        C0065i c0065i = this.f2203d;
        if (c0065i == null) {
            c0065i = M.g();
            c0065i.p(1);
            this.f2203d = c0065i;
        }
        Paint paint = (Paint) c0065i.f304b;
        if (!C0076u.c(M.c(paint.getColor()), j10)) {
            c0065i.i(j10);
        }
        if (((Shader) c0065i.f305c) != null) {
            c0065i.l(null);
        }
        if (!Intrinsics.areEqual((C0070n) c0065i.f306d, null)) {
            c0065i.j(null);
        }
        if (c0065i.f303a != 3) {
            c0065i.h(3);
        }
        if (paint.getStrokeWidth() != f6) {
            c0065i.o(f6);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (c0065i.e() != 0) {
            c0065i.m(0);
        }
        if (c0065i.f() != 0) {
            c0065i.n(0);
        }
        if (!Intrinsics.areEqual(null, null)) {
            paint.setPathEffect(null);
        }
        if (!paint.isFilterBitmap()) {
            c0065i.k(1);
        }
        interfaceC0074s.q(j11, j12, c0065i);
    }

    @Override // C0.d
    public final void t0(long j10, long j11, long j12, float f6, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f2200a.f2198c.o(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (4294967295L & j12)) + Float.intBitsToFloat(i12), a(this, j10, g.f2206a, f6, i10));
    }

    @Override // C0.d
    public final void w0(C0067k c0067k, AbstractC0073q abstractC0073q, float f6, e eVar, int i10) {
        this.f2200a.f2198c.e(c0067k, b(abstractC0073q, eVar, f6, null, i10, 1));
    }
}
