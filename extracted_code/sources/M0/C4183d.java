package m0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C4183d extends AbstractC4182c {

    /* renamed from: d, reason: collision with root package name */
    public final p0.e f51575d;

    /* renamed from: e, reason: collision with root package name */
    public Object f51576e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f51577f;

    /* renamed from: g, reason: collision with root package name */
    public int f51578g;

    public C4183d(p0.e eVar, AbstractC4190k[] abstractC4190kArr) {
        super(eVar.f53786b, abstractC4190kArr);
        this.f51575d = eVar;
        this.f51578g = eVar.f53788d;
    }

    public final void c(int i10, C4189j c4189j, Object obj, int i11) {
        int i12 = i11 * 5;
        AbstractC4190k[] abstractC4190kArr = this.f51572a;
        if (i12 <= 30) {
            int G5 = 1 << K0.c.G(i10, i12);
            if (c4189j.h(G5)) {
                abstractC4190kArr[i11].a(Integer.bitCount(c4189j.f51586a) * 2, c4189j.f(G5), c4189j.f51589d);
                this.f51573b = i11;
                return;
            }
            int t9 = c4189j.t(G5);
            C4189j s6 = c4189j.s(t9);
            abstractC4190kArr[i11].a(Integer.bitCount(c4189j.f51586a) * 2, t9, c4189j.f51589d);
            c(i10, s6, obj, i11 + 1);
            return;
        }
        AbstractC4190k abstractC4190k = abstractC4190kArr[i11];
        Object[] objArr = c4189j.f51589d;
        abstractC4190k.a(objArr.length, 0, objArr);
        while (true) {
            AbstractC4190k abstractC4190k2 = abstractC4190kArr[i11];
            if (Intrinsics.areEqual(abstractC4190k2.f51590a[abstractC4190k2.f51592c], obj)) {
                this.f51573b = i11;
                return;
            } else {
                abstractC4190kArr[i11].f51592c += 2;
            }
        }
    }

    @Override // m0.AbstractC4182c, java.util.Iterator
    public final Object next() {
        if (this.f51575d.f53788d != this.f51578g) {
            throw new ConcurrentModificationException();
        }
        if (!this.f51574c) {
            throw new NoSuchElementException();
        }
        AbstractC4190k abstractC4190k = this.f51572a[this.f51573b];
        this.f51576e = abstractC4190k.f51590a[abstractC4190k.f51592c];
        this.f51577f = true;
        return super.next();
    }

    @Override // m0.AbstractC4182c, java.util.Iterator
    public final void remove() {
        if (!this.f51577f) {
            throw new IllegalStateException();
        }
        boolean z5 = this.f51574c;
        p0.e eVar = this.f51575d;
        if (!z5) {
            A.c(eVar).remove(this.f51576e);
        } else {
            if (!z5) {
                throw new NoSuchElementException();
            }
            AbstractC4190k abstractC4190k = this.f51572a[this.f51573b];
            Object obj = abstractC4190k.f51590a[abstractC4190k.f51592c];
            A.c(eVar).remove(this.f51576e);
            c(obj != null ? obj.hashCode() : 0, eVar.f53786b, obj, 0);
        }
        this.f51576e = null;
        this.f51577f = false;
        this.f51578g = eVar.f53788d;
    }
}
