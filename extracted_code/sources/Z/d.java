package Z;

import P.W;
import d1.C2836g;
import d1.C2843n;
import d1.D;
import d1.I;
import d1.J;
import d1.M;
import h1.InterfaceC3529h;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import q1.C4631c;
import q1.InterfaceC4633e;
import q1.t;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public C2836g f18978a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC3529h f18979b;

    /* renamed from: c, reason: collision with root package name */
    public int f18980c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f18981d;

    /* renamed from: e, reason: collision with root package name */
    public int f18982e;

    /* renamed from: f, reason: collision with root package name */
    public int f18983f;

    /* renamed from: g, reason: collision with root package name */
    public List f18984g;

    /* renamed from: h, reason: collision with root package name */
    public b f18985h;

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC4633e f18987j;

    /* renamed from: k, reason: collision with root package name */
    public M f18988k;

    /* renamed from: l, reason: collision with root package name */
    public Km.f f18989l;
    public t m;
    public J n;

    /* renamed from: q, reason: collision with root package name */
    public long f18992q;

    /* renamed from: i, reason: collision with root package name */
    public long f18986i = a.f18966a;

    /* renamed from: o, reason: collision with root package name */
    public int f18990o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f18991p = -1;

    public d(C2836g c2836g, M m, InterfaceC3529h interfaceC3529h, int i10, boolean z5, int i11, int i12, List list) {
        this.f18978a = c2836g;
        this.f18979b = interfaceC3529h;
        this.f18980c = i10;
        this.f18981d = z5;
        this.f18982e = i11;
        this.f18983f = i12;
        this.f18984g = list;
        this.f18988k = m;
    }

    public final int a(int i10, t tVar) {
        int i11 = this.f18990o;
        int i12 = this.f18991p;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long a2 = AbstractC4632d.a(0, i10, 0, Integer.MAX_VALUE);
        if (this.f18983f > 1) {
            b bVar = this.f18985h;
            M m = this.f18988k;
            InterfaceC4633e interfaceC4633e = this.f18987j;
            Intrinsics.checkNotNull(interfaceC4633e);
            b B10 = io.sentry.config.a.B(bVar, tVar, m, interfaceC4633e, this.f18979b);
            this.f18985h = B10;
            a2 = B10.a(this.f18983f, a2);
        }
        int o3 = W.o(b(a2, tVar).f41693e);
        int i13 = C4631c.i(a2);
        if (o3 < i13) {
            o3 = i13;
        }
        this.f18990o = i10;
        this.f18991p = o3;
        return o3;
    }

    public final C2843n b(long j10, t tVar) {
        Km.f e10 = e(tVar);
        long n = im.c.n(j10, this.f18981d, this.f18980c, e10.g());
        boolean z5 = this.f18981d;
        int i10 = this.f18980c;
        int i11 = this.f18982e;
        return new C2843n(e10, n, ((z5 || !(i10 == 2 || i10 == 4 || i10 == 5)) && i11 >= 1) ? i11 : 1, i10);
    }

    public final boolean c(long j10, t tVar) {
        this.f18992q = (this.f18992q << 2) | 3;
        if (this.f18983f > 1) {
            b bVar = this.f18985h;
            M m = this.f18988k;
            InterfaceC4633e interfaceC4633e = this.f18987j;
            Intrinsics.checkNotNull(interfaceC4633e);
            b B10 = io.sentry.config.a.B(bVar, tVar, m, interfaceC4633e, this.f18979b);
            this.f18985h = B10;
            j10 = B10.a(this.f18983f, j10);
        }
        J j11 = this.n;
        if (j11 != null) {
            C2843n c2843n = j11.f41636b;
            I i10 = j11.f41635a;
            if (!c2843n.f41689a.a()) {
                t tVar2 = i10.f41632h;
                long j12 = i10.f41634j;
                if (tVar == tVar2 && (C4631c.b(j10, j12) || (C4631c.h(j10) == C4631c.h(j12) && C4631c.j(j10) == C4631c.j(j12) && C4631c.g(j10) >= c2843n.f41693e && !c2843n.f41691c))) {
                    J j13 = this.n;
                    Intrinsics.checkNotNull(j13);
                    if (C4631c.b(j10, j13.f41635a.f41634j)) {
                        return false;
                    }
                    J j14 = this.n;
                    Intrinsics.checkNotNull(j14);
                    this.n = f(tVar, j10, j14.f41636b);
                    return true;
                }
            }
        }
        this.n = f(tVar, j10, b(j10, tVar));
        return true;
    }

    public final void d(InterfaceC4633e interfaceC4633e) {
        long j10;
        InterfaceC4633e interfaceC4633e2 = this.f18987j;
        if (interfaceC4633e != null) {
            int i10 = a.f18967b;
            j10 = a.a(interfaceC4633e.getDensity(), interfaceC4633e.f0());
        } else {
            j10 = a.f18966a;
        }
        if (interfaceC4633e2 == null) {
            this.f18987j = interfaceC4633e;
            this.f18986i = j10;
        } else if (interfaceC4633e == null || this.f18986i != j10) {
            this.f18987j = interfaceC4633e;
            this.f18986i = j10;
            this.f18992q = (this.f18992q << 2) | 1;
            this.f18989l = null;
            this.n = null;
            this.f18991p = -1;
            this.f18990o = -1;
        }
    }

    public final Km.f e(t tVar) {
        Km.f fVar = this.f18989l;
        if (fVar == null || tVar != this.m || fVar.a()) {
            this.m = tVar;
            C2836g c2836g = this.f18978a;
            M h6 = D.h(this.f18988k, tVar);
            InterfaceC4633e interfaceC4633e = this.f18987j;
            Intrinsics.checkNotNull(interfaceC4633e);
            InterfaceC3529h interfaceC3529h = this.f18979b;
            List list = this.f18984g;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            fVar = new Km.f(c2836g, h6, list, interfaceC4633e, interfaceC3529h);
        }
        this.f18989l = fVar;
        return fVar;
    }

    public final J f(t tVar, long j10, C2843n c2843n) {
        float min = Math.min(c2843n.f41689a.g(), c2843n.f41692d);
        C2836g c2836g = this.f18978a;
        M m = this.f18988k;
        List list = this.f18984g;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        int i10 = this.f18982e;
        boolean z5 = this.f18981d;
        int i11 = this.f18980c;
        InterfaceC4633e interfaceC4633e = this.f18987j;
        Intrinsics.checkNotNull(interfaceC4633e);
        return new J(new I(c2836g, m, list, i10, z5, i11, interfaceC4633e, tVar, this.f18979b, j10), c2843n, AbstractC4632d.d(j10, (W.o(min) << 32) | (W.o(c2843n.f41693e) & 4294967295L)));
    }

    public final String toString() {
        I i10;
        StringBuilder sb2 = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object obj = "null";
        sb2.append(this.n != null ? "<TextLayoutResult>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) a.b(this.f18986i));
        sb2.append(", history=");
        sb2.append(this.f18992q);
        sb2.append(", constraints=");
        J j10 = this.n;
        if (j10 != null && (i10 = j10.f41635a) != null) {
            obj = new C4631c(i10.f41634j);
        }
        sb2.append(obj);
        sb2.append(')');
        return sb2.toString();
    }
}
