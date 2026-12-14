package c3;

import O4.C0650q;
import java.io.IOException;
import java.util.Objects;

/* renamed from: c3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1566j implements InterfaceC1556I, O2.f {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23468a;

    /* renamed from: b, reason: collision with root package name */
    public O2.e f23469b;

    /* renamed from: c, reason: collision with root package name */
    public O2.e f23470c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1568l f23471d;

    public C1566j(AbstractC1568l abstractC1568l, Object obj) {
        this.f23471d = abstractC1568l;
        this.f23469b = abstractC1568l.a(null);
        this.f23470c = new O2.e(abstractC1568l.f23384d.f11048c, 0, null);
        this.f23468a = obj;
    }

    @Override // c3.InterfaceC1556I
    public final void a(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y) {
        if (g(i10, c1550c)) {
            O2.e eVar = this.f23469b;
            C1580y h6 = h(c1580y, c1550c);
            eVar.getClass();
            eVar.a(new C1553F(eVar, c1575t, h6, 1));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void b(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y) {
        if (g(i10, c1550c)) {
            O2.e eVar = this.f23469b;
            C1580y h6 = h(c1580y, c1550c);
            eVar.getClass();
            eVar.a(new C1553F(eVar, c1575t, h6, 0));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void c(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y, int i11) {
        if (g(i10, c1550c)) {
            O2.e eVar = this.f23469b;
            C1580y h6 = h(c1580y, c1550c);
            eVar.getClass();
            eVar.a(new C1552E(eVar, c1575t, h6, i11));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void d(int i10, C1550C c1550c, C1580y c1580y) {
        if (g(i10, c1550c)) {
            O2.e eVar = this.f23469b;
            C1580y h6 = h(c1580y, c1550c);
            eVar.getClass();
            eVar.a(new Ag.b(19, eVar, h6));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void e(int i10, C1550C c1550c, C1580y c1580y) {
        if (g(i10, c1550c)) {
            O2.e eVar = this.f23469b;
            C1580y h6 = h(c1580y, c1550c);
            C1550C c1550c2 = eVar.f11047b;
            c1550c2.getClass();
            eVar.a(new C0650q(eVar, c1550c2, h6, 1));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void f(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y, IOException iOException, boolean z5) {
        if (g(i10, c1550c)) {
            O2.e eVar = this.f23469b;
            C1580y h6 = h(c1580y, c1550c);
            eVar.getClass();
            eVar.a(new C1554G(eVar, c1575t, h6, iOException, z5));
        }
    }

    public final boolean g(int i10, C1550C c1550c) {
        C1550C c1550c2;
        Object obj = this.f23468a;
        AbstractC1568l abstractC1568l = this.f23471d;
        if (c1550c != null) {
            c1550c2 = abstractC1568l.x(obj, c1550c);
            if (c1550c2 == null) {
                return false;
            }
        } else {
            c1550c2 = null;
        }
        int z5 = abstractC1568l.z(i10, obj);
        O2.e eVar = this.f23469b;
        if (eVar.f11046a != z5 || !Objects.equals(eVar.f11047b, c1550c2)) {
            this.f23469b = new O2.e(abstractC1568l.f23383c.f11048c, z5, c1550c2);
        }
        O2.e eVar2 = this.f23470c;
        if (eVar2.f11046a == z5 && Objects.equals(eVar2.f11047b, c1550c2)) {
            return true;
        }
        this.f23470c = new O2.e(abstractC1568l.f23384d.f11048c, z5, c1550c2);
        return true;
    }

    public final C1580y h(C1580y c1580y, C1550C c1550c) {
        long j10 = c1580y.f23536f;
        AbstractC1568l abstractC1568l = this.f23471d;
        Object obj = this.f23468a;
        long y6 = abstractC1568l.y(j10, obj);
        long j11 = c1580y.f23537g;
        long y10 = abstractC1568l.y(j11, obj);
        return (y6 == j10 && y10 == j11) ? c1580y : new C1580y(c1580y.f23531a, c1580y.f23532b, c1580y.f23533c, c1580y.f23534d, c1580y.f23535e, y6, y10);
    }
}
