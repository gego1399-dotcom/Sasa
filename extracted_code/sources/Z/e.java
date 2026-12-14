package Z;

import P.W;
import Rh.C;
import d1.C2830a;
import d1.D;
import d1.M;
import d1.r;
import h1.InterfaceC3529h;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import q1.C4631c;
import q1.InterfaceC4633e;
import q1.t;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f18993a;

    /* renamed from: b, reason: collision with root package name */
    public M f18994b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC3529h f18995c;

    /* renamed from: d, reason: collision with root package name */
    public int f18996d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f18997e;

    /* renamed from: f, reason: collision with root package name */
    public int f18998f;

    /* renamed from: g, reason: collision with root package name */
    public int f18999g;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC4633e f19001i;

    /* renamed from: j, reason: collision with root package name */
    public C2830a f19002j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f19003k;

    /* renamed from: l, reason: collision with root package name */
    public long f19004l;
    public b m;
    public r n;

    /* renamed from: o, reason: collision with root package name */
    public t f19005o;

    /* renamed from: s, reason: collision with root package name */
    public long f19009s;

    /* renamed from: h, reason: collision with root package name */
    public long f19000h = a.f18966a;

    /* renamed from: p, reason: collision with root package name */
    public long f19006p = AbstractC4632d.h(0, 0, 0, 0);

    /* renamed from: q, reason: collision with root package name */
    public int f19007q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f19008r = -1;

    public e(String str, M m, InterfaceC3529h interfaceC3529h, int i10, boolean z5, int i11, int i12) {
        this.f18993a = str;
        this.f18994b = m;
        this.f18995c = interfaceC3529h;
        this.f18996d = i10;
        this.f18997e = z5;
        this.f18998f = i11;
        this.f18999g = i12;
        long j10 = 0;
        this.f19004l = (j10 & 4294967295L) | (j10 << 32);
    }

    public static long f(e eVar, long j10, t tVar) {
        M m = eVar.f18994b;
        b bVar = eVar.m;
        InterfaceC4633e interfaceC4633e = eVar.f19001i;
        Intrinsics.checkNotNull(interfaceC4633e);
        b B10 = io.sentry.config.a.B(bVar, tVar, m, interfaceC4633e, eVar.f18995c);
        eVar.m = B10;
        return B10.a(eVar.f18999g, j10);
    }

    public final int a(int i10, t tVar) {
        int i11 = this.f19007q;
        int i12 = this.f19008r;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long a2 = AbstractC4632d.a(0, i10, 0, Integer.MAX_VALUE);
        if (this.f18999g > 1) {
            a2 = f(this, a2, tVar);
        }
        r e10 = e(tVar);
        long n = im.c.n(a2, this.f18997e, this.f18996d, e10.g());
        boolean z5 = this.f18997e;
        int i13 = this.f18996d;
        int i14 = this.f18998f;
        int o3 = W.o(new C2830a((l1.d) e10, ((z5 || !(i13 == 2 || i13 == 4 || i13 == 5)) && i14 >= 1) ? i14 : 1, i13, n).b());
        int i15 = C4631c.i(a2);
        if (o3 < i15) {
            o3 = i15;
        }
        this.f19007q = i10;
        this.f19008r = o3;
        return o3;
    }

    public final boolean b(long j10, t tVar) {
        r rVar;
        this.f19009s = (this.f19009s << 2) | 3;
        boolean z5 = true;
        long f6 = this.f18999g > 1 ? f(this, j10, tVar) : j10;
        C2830a c2830a = this.f19002j;
        boolean z6 = false;
        if (c2830a != null && (rVar = this.n) != null && !rVar.a() && tVar == this.f19005o && (C4631c.b(f6, this.f19006p) || (C4631c.h(f6) == C4631c.h(this.f19006p) && C4631c.j(f6) == C4631c.j(this.f19006p) && C4631c.g(f6) >= c2830a.b() && !c2830a.f41657d.f43890d))) {
            if (!C4631c.b(f6, this.f19006p)) {
                C2830a c2830a2 = this.f19002j;
                Intrinsics.checkNotNull(c2830a2);
                this.f19004l = AbstractC4632d.d(f6, (W.o(Math.min(c2830a2.f41654a.f51196i.c(), c2830a2.d())) << 32) | (W.o(c2830a2.b()) & 4294967295L));
                if (this.f18996d == 3 || (((int) (r12 >> 32)) >= c2830a2.d() && ((int) (4294967295L & r12)) >= c2830a2.b())) {
                    z5 = false;
                }
                this.f19003k = z5;
                this.f19006p = f6;
            }
            return false;
        }
        r e10 = e(tVar);
        long n = im.c.n(f6, this.f18997e, this.f18996d, e10.g());
        boolean z10 = this.f18997e;
        int i10 = this.f18996d;
        int i11 = this.f18998f;
        C2830a c2830a3 = new C2830a((l1.d) e10, ((z10 || !(i10 == 2 || i10 == 4 || i10 == 5)) && i11 >= 1) ? i11 : 1, i10, n);
        this.f19006p = f6;
        this.f19004l = AbstractC4632d.d(f6, (W.o(c2830a3.b()) & 4294967295L) | (W.o(c2830a3.d()) << 32));
        if (this.f18996d != 3 && (((int) (r1 >> 32)) < c2830a3.d() || ((int) (r1 & 4294967295L)) < c2830a3.b())) {
            z6 = true;
        }
        this.f19003k = z6;
        this.f19002j = c2830a3;
        return true;
    }

    public final void c() {
        this.f19002j = null;
        this.n = null;
        this.f19005o = null;
        this.f19007q = -1;
        this.f19008r = -1;
        this.f19006p = AbstractC4632d.h(0, 0, 0, 0);
        long j10 = 0;
        this.f19004l = (j10 & 4294967295L) | (j10 << 32);
        this.f19003k = false;
    }

    public final void d(InterfaceC4633e interfaceC4633e) {
        long j10;
        InterfaceC4633e interfaceC4633e2 = this.f19001i;
        if (interfaceC4633e != null) {
            int i10 = a.f18967b;
            j10 = a.a(interfaceC4633e.getDensity(), interfaceC4633e.f0());
        } else {
            j10 = a.f18966a;
        }
        if (interfaceC4633e2 == null) {
            this.f19001i = interfaceC4633e;
            this.f19000h = j10;
        } else if (interfaceC4633e == null || this.f19000h != j10) {
            this.f19001i = interfaceC4633e;
            this.f19000h = j10;
            this.f19009s = (this.f19009s << 2) | 1;
            c();
        }
    }

    public final r e(t tVar) {
        r rVar = this.n;
        if (rVar == null || tVar != this.f19005o || rVar.a()) {
            this.f19005o = tVar;
            String str = this.f18993a;
            M h6 = D.h(this.f18994b, tVar);
            List emptyList = CollectionsKt.emptyList();
            InterfaceC4633e interfaceC4633e = this.f19001i;
            Intrinsics.checkNotNull(interfaceC4633e);
            rVar = new l1.d(str, h6, emptyList, CollectionsKt.emptyList(), this.f18995c, interfaceC4633e);
        }
        this.n = rVar;
        return rVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb2.append(this.f19002j != null ? "<paragraph>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) a.b(this.f19000h));
        sb2.append(", history=");
        return C.l(this.f19009s, ", constraints=$)", sb2);
    }
}
