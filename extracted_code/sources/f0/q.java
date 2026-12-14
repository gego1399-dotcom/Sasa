package f0;

import e0.AbstractC3120k0;
import e0.C3095c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4827h;
import t0.C4828i;

/* loaded from: classes3.dex */
public final class q implements u1.u {

    /* renamed from: a, reason: collision with root package name */
    public final long f44376a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4633e f44377b;

    /* renamed from: c, reason: collision with root package name */
    public final int f44378c;

    /* renamed from: d, reason: collision with root package name */
    public final C3095c f44379d;

    /* renamed from: e, reason: collision with root package name */
    public final C3233a f44380e;

    /* renamed from: f, reason: collision with root package name */
    public final C3233a f44381f;

    /* renamed from: g, reason: collision with root package name */
    public final M f44382g;

    /* renamed from: h, reason: collision with root package name */
    public final M f44383h;

    /* renamed from: i, reason: collision with root package name */
    public final C3234b f44384i;

    /* renamed from: j, reason: collision with root package name */
    public final C3234b f44385j;

    /* renamed from: k, reason: collision with root package name */
    public final C3234b f44386k;

    /* renamed from: l, reason: collision with root package name */
    public final N f44387l;
    public final N m;

    public q(long j10, InterfaceC4633e interfaceC4633e, C3095c c3095c) {
        int F5 = interfaceC4633e.F(AbstractC3120k0.f43660a);
        this.f44376a = j10;
        this.f44377b = interfaceC4633e;
        this.f44378c = F5;
        this.f44379d = c3095c;
        int F8 = interfaceC4633e.F(Float.intBitsToFloat((int) (j10 >> 32)));
        C4827h c4827h = C4822c.m;
        this.f44380e = new C3233a(c4827h, c4827h, F8);
        C4827h c4827h2 = C4822c.f54983o;
        this.f44381f = new C3233a(c4827h2, c4827h2, F8);
        this.f44382g = new M(AbstractC4820a.f54968c);
        this.f44383h = new M(AbstractC4820a.f54969d);
        int F10 = interfaceC4633e.F(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        C4828i c4828i = C4822c.f54980j;
        C4828i c4828i2 = C4822c.f54982l;
        this.f44384i = new C3234b(c4828i, c4828i2, F10);
        this.f44385j = new C3234b(c4828i2, c4828i, F10);
        this.f44386k = new C3234b(C4822c.f54981k, c4828i, F10);
        this.f44387l = new N(c4828i, F5);
        this.m = new N(c4828i2, F5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f44376a == qVar.f44376a && Intrinsics.areEqual(this.f44377b, qVar.f44377b) && this.f44378c == qVar.f44378c && Intrinsics.areEqual(this.f44379d, qVar.f44379d);
    }

    public final int hashCode() {
        return this.f44379d.hashCode() + A.B.e(this.f44378c, (this.f44377b.hashCode() + (Long.hashCode(this.f44376a) * 31)) * 31, 31);
    }

    @Override // u1.u
    public final long n(q1.p pVar, long j10, q1.t tVar, long j11) {
        q1.p pVar2;
        long j12;
        char c2;
        int i10;
        int i11;
        char c4 = ' ';
        int i12 = (int) (j10 >> 32);
        int i13 = 0;
        List listOf = CollectionsKt.listOf(this.f44380e, this.f44381f, ((int) (pVar.a() >> 32)) < i12 / 2 ? this.f44382g : this.f44383h);
        int size = listOf.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                pVar2 = pVar;
                j12 = j10;
                c2 = c4;
                i10 = 0;
                break;
            }
            w wVar = (w) listOf.get(i14);
            int i15 = (int) (j11 >> c4);
            int i16 = size;
            c2 = c4;
            j12 = j10;
            int i17 = i14;
            pVar2 = pVar;
            i10 = wVar.a(pVar2, j12, i15, tVar);
            if (i17 == CollectionsKt.O(listOf) || (i10 >= 0 && i15 + i10 <= i12)) {
                break;
            }
            i14 = i17 + 1;
            size = i16;
            c4 = c2;
        }
        int i18 = (int) (j12 & 4294967295L);
        List listOf2 = CollectionsKt.listOf(this.f44384i, this.f44385j, this.f44386k, ((int) (pVar2.a() & 4294967295L)) < i18 / 2 ? this.f44387l : this.m);
        int size2 = listOf2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            int i20 = (int) (j11 & 4294967295L);
            int a2 = ((x) listOf2.get(i19)).a(pVar2, j12, i20);
            if (i19 == CollectionsKt.O(listOf2) || (a2 >= (i11 = this.f44378c) && i20 + a2 <= i18 - i11)) {
                i13 = a2;
                break;
            }
        }
        long j13 = (i10 << c2) | (i13 & 4294967295L);
        this.f44379d.invoke(pVar2, q1.q.b(j13, j11));
        return j13;
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) q1.k.a(this.f44376a)) + ", density=" + this.f44377b + ", verticalMargin=" + this.f44378c + ", onPositionCalculated=" + this.f44379d + ')';
    }
}
