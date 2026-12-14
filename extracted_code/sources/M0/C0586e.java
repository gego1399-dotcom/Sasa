package M0;

import Q0.InterfaceC0716w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y.C5245C;
import y.C5248F;
import y.C5276t;

/* renamed from: M0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0586e {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0716w f9981a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9982b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9983c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9984d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9985e;

    /* renamed from: f, reason: collision with root package name */
    public final C5248F f9986f = new C5248F();

    /* renamed from: g, reason: collision with root package name */
    public final C0595n f9987g = new C0595n();

    /* renamed from: h, reason: collision with root package name */
    public final C5245C f9988h = new C5245C(10);

    public C0586e(InterfaceC0716w interfaceC0716w) {
        this.f9981a = interfaceC0716w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    public final void a(long j10, List list, boolean z5) {
        int i10;
        C0594m c0594m;
        C0594m c0594m2;
        C5245C c5245c = this.f9988h;
        c5245c.a();
        int size = list.size();
        C0595n c0595n = this.f9987g;
        C0595n c0595n2 = c0595n;
        boolean z6 = true;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC4836q abstractC4836q = (AbstractC4836q) list.get(i11);
            if (abstractC4836q.n) {
                abstractC4836q.m = new C0585d(0, this, abstractC4836q);
                if (z6) {
                    j0.e eVar = c0595n2.f10009a;
                    ?? r14 = eVar.f49735a;
                    int i12 = eVar.f49737c;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            c0594m2 = 0;
                            break;
                        }
                        c0594m2 = r14[i13];
                        if (Intrinsics.areEqual(((C0594m) c0594m2).f10001c, abstractC4836q)) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    c0594m = c0594m2;
                    if (c0594m != null) {
                        c0594m.f10007i = true;
                        c0594m.f10002d.a(j10);
                        Object d7 = c5245c.d(j10);
                        if (d7 == null) {
                            d7 = new C5248F();
                            c5245c.g(j10, d7);
                        }
                        ((C5248F) d7).g(c0594m);
                        c0595n2 = c0594m;
                    } else {
                        z6 = false;
                    }
                }
                c0594m = new C0594m(abstractC4836q);
                c0594m.f10002d.a(j10);
                Object d8 = c5245c.d(j10);
                if (d8 == null) {
                    d8 = new C5248F();
                    c5245c.g(j10, d8);
                }
                ((C5248F) d8).g(c0594m);
                c0595n2.f10009a.b(c0594m);
                c0595n2 = c0594m;
            }
        }
        if (!z5) {
            return;
        }
        long[] jArr = c5245c.f57837b;
        Object[] objArr = c5245c.f57838c;
        long[] jArr2 = c5245c.f57836a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j11 = jArr2[i14];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8;
                int i16 = 8 - ((~(i14 - length)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((255 & j11) < 128) {
                        int i18 = (i14 << 3) + i17;
                        long j12 = jArr[i18];
                        C5248F c5248f = (C5248F) objArr[i18];
                        j0.e eVar2 = c0595n.f10009a;
                        i10 = i15;
                        Object[] objArr2 = eVar2.f49735a;
                        int i19 = eVar2.f49737c;
                        for (int i20 = 0; i20 < i19; i20++) {
                            ((C0594m) objArr2[i20]).f(j12, c5248f);
                        }
                    } else {
                        i10 = i15;
                    }
                    j11 >>= i10;
                    i17++;
                    i15 = i10;
                }
                if (i16 != i15) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    public final boolean b(R6.p pVar, boolean z5) {
        C5276t c5276t = (C5276t) pVar.f13781c;
        InterfaceC0716w interfaceC0716w = this.f9981a;
        C0595n c0595n = this.f9987g;
        boolean a2 = c0595n.a(c5276t, interfaceC0716w, pVar, z5);
        j0.e eVar = c0595n.f10009a;
        if (!a2) {
            return false;
        }
        boolean z6 = true;
        this.f9982b = true;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            z10 = ((C0594m) objArr[i11]).e(pVar, z5) || z10;
        }
        Object[] objArr2 = eVar.f49735a;
        int i12 = eVar.f49737c;
        boolean z11 = false;
        for (int i13 = 0; i13 < i12; i13++) {
            z11 = ((C0594m) objArr2[i13]).d(pVar) || z11;
        }
        c0595n.b(pVar);
        if (!z11 && !z10) {
            z6 = false;
        }
        this.f9982b = false;
        if (this.f9985e) {
            this.f9985e = false;
            C5248F c5248f = this.f9986f;
            int i14 = c5248f.f57894b;
            for (int i15 = 0; i15 < i14; i15++) {
                d((AbstractC4836q) c5248f.b(i15));
            }
            c5248f.i();
        }
        if (this.f9983c) {
            this.f9983c = false;
            c();
        }
        if (this.f9984d) {
            this.f9984d = false;
            c0595n.f10009a.g();
        }
        return z6;
    }

    public final void c() {
        if (this.f9982b) {
            this.f9983c = true;
            return;
        }
        C0595n c0595n = this.f9987g;
        j0.e eVar = c0595n.f10009a;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((C0594m) objArr[i11]).c();
        }
        if (this.f9984d) {
            this.f9984d = true;
        } else {
            c0595n.f10009a.g();
        }
    }

    public final void d(AbstractC4836q abstractC4836q) {
        if (this.f9982b) {
            this.f9985e = true;
            this.f9986f.g(abstractC4836q);
            return;
        }
        C0595n c0595n = this.f9987g;
        C5248F c5248f = c0595n.f10010b;
        c5248f.i();
        c5248f.g(c0595n);
        while (c5248f.e()) {
            C0595n c0595n2 = (C0595n) c5248f.k(c5248f.f57894b - 1);
            int i10 = 0;
            while (true) {
                j0.e eVar = c0595n2.f10009a;
                if (i10 < eVar.f49737c) {
                    C0594m c0594m = (C0594m) eVar.f49735a[i10];
                    if (Intrinsics.areEqual(c0594m.f10001c, abstractC4836q)) {
                        c0595n2.f10009a.m(c0594m);
                        c0594m.c();
                    } else {
                        c5248f.g(c0594m);
                        i10++;
                    }
                }
            }
        }
    }
}
