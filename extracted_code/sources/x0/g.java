package x0;

import A0.A;
import y.C5248F;
import y.P;

/* loaded from: classes3.dex */
public final class g implements A {

    /* renamed from: a, reason: collision with root package name */
    public C5248F f57315a;

    /* renamed from: b, reason: collision with root package name */
    public A f57316b;

    @Override // A0.A
    public final D0.c a() {
        A a2 = this.f57316b;
        if (a2 == null) {
            P0.a.b("GraphicsContext not provided");
        }
        D0.c a10 = a2.a();
        C5248F c5248f = this.f57315a;
        if (c5248f != null) {
            c5248f.g(a10);
            return a10;
        }
        Object[] objArr = P.f57895a;
        C5248F c5248f2 = new C5248F(1);
        c5248f2.g(a10);
        this.f57315a = c5248f2;
        return a10;
    }

    @Override // A0.A
    public final void b(D0.c cVar) {
        A a2 = this.f57316b;
        if (a2 != null) {
            a2.b(cVar);
        }
    }

    public final void c() {
        C5248F c5248f = this.f57315a;
        if (c5248f != null) {
            Object[] objArr = c5248f.f57893a;
            int i10 = c5248f.f57894b;
            for (int i11 = 0; i11 < i10; i11++) {
                b((D0.c) objArr[i11]);
            }
            c5248f.i();
        }
    }
}
