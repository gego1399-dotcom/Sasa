package A6;

import A.B;
import C2.L;
import R1.RunnableC0756f0;
import R6.n;
import Vl.A;
import android.opengl.Matrix;
import c5.C1582a;
import c5.C1584c;
import c5.C1585d;
import de.AbstractC2955f;
import de.C2957h;
import de.N;
import de.p;
import ge.k;
import ge.l;
import io.sentry.B0;
import io.sentry.N0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import le.i;
import le.j;
import le.m;
import le.o;
import le.r;
import le.s;
import le.t;
import le.v;
import le.w;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public boolean f654a;

    /* renamed from: b, reason: collision with root package name */
    public Object f655b;

    /* renamed from: c, reason: collision with root package name */
    public Object f656c;

    /* renamed from: d, reason: collision with root package name */
    public Object f657d;

    public c(int i10) {
        switch (i10) {
            case 6:
                this.f655b = null;
                this.f656c = B0.AUTO;
                this.f654a = false;
                this.f657d = "manual";
                break;
            case 7:
                this.f655b = new float[16];
                this.f656c = new float[16];
                this.f657d = new L();
                break;
            default:
                this.f655b = new Object();
                this.f656c = new ArrayList();
                this.f657d = new ArrayList();
                this.f654a = true;
                break;
        }
    }

    public static void U(ie.f fVar) {
        if (fVar.e() && fVar.c() && fVar.d()) {
            if (!fVar.d() || fVar.f47150b == 0) {
                throw new IllegalArgumentException("Can't combine startAt(), startAfter(), endAt(), endBefore(), and limit(). Use limitToFirst() or limitToLast() instead");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        if (x8.AbstractC5192a.H(r5.f47151c) != false) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void W(ie.f r5) {
        /*
            le.k r0 = r5.f47155g
            le.m r1 = le.m.f51409a
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "Cannot get index end value if start has not been set"
            java.lang.String r2 = "Cannot get index start value if start has not been set"
            if (r0 == 0) goto L86
            boolean r0 = r5.e()
            java.lang.String r3 = "You must use startAt(String value), startAfter(String value), endAt(String value), endBefore(String value) or equalTo(String value) in combination with orderByKey(). Other type of values or using the version with 2 parameters is not supported"
            if (r0 == 0) goto L4b
            boolean r0 = r5.e()
            if (r0 == 0) goto L45
            le.r r0 = r5.f47151c
            boolean r2 = r5.e()
            if (r2 == 0) goto L3d
            le.c r2 = r5.f47152d
            le.c r4 = le.c.f51389b
            if (r2 == 0) goto L2b
            goto L2c
        L2b:
            r2 = r4
        L2c:
            boolean r2 = com.google.android.gms.common.internal.Objects.equal(r2, r4)
            if (r2 == 0) goto L37
            boolean r0 = r0 instanceof le.v
            if (r0 == 0) goto L37
            goto L4b
        L37:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r3)
            throw r5
        L3d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot get index start name if start has not been set"
            r5.<init>(r0)
            throw r5
        L45:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r2)
            throw r5
        L4b:
            boolean r0 = r5.c()
            if (r0 == 0) goto Lce
            boolean r0 = r5.c()
            if (r0 == 0) goto L80
            le.r r0 = r5.f47153e
            boolean r1 = r5.c()
            if (r1 == 0) goto L78
            le.c r5 = r5.f47154f
            le.c r1 = le.c.f51390c
            if (r5 == 0) goto L66
            goto L67
        L66:
            r5 = r1
        L67:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L72
            boolean r5 = r0 instanceof le.v
            if (r5 == 0) goto L72
            goto Lce
        L72:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r3)
            throw r5
        L78:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot get index end name if start has not been set"
            r5.<init>(r0)
            throw r5
        L80:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r1)
            throw r5
        L86:
            le.k r0 = r5.f47155g
            le.t r3 = le.t.f51419a
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto Lce
            boolean r0 = r5.e()
            if (r0 == 0) goto Lab
            boolean r0 = r5.e()
            if (r0 == 0) goto La5
            le.r r0 = r5.f47151c
            boolean r0 = x8.AbstractC5192a.H(r0)
            if (r0 == 0) goto Lc0
            goto Lab
        La5:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r2)
            throw r5
        Lab:
            boolean r0 = r5.c()
            if (r0 == 0) goto Lce
            boolean r0 = r5.c()
            if (r0 == 0) goto Lc8
            le.r r5 = r5.f47153e
            boolean r5 = x8.AbstractC5192a.H(r5)
            if (r5 == 0) goto Lc0
            goto Lce
        Lc0:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "When using orderByPriority(), values provided to startAt(), startAfter(), endAt(), endBefore(), or equalTo() must be valid priorities."
            r5.<init>(r0)
            throw r5
        Lc8:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r1)
            throw r5
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A6.c.W(ie.f):void");
    }

    public static void d(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f6 = fArr2[10];
        float f10 = fArr2[8];
        float sqrt = (float) Math.sqrt((f10 * f10) + (f6 * f6));
        float f11 = fArr2[10] / sqrt;
        fArr[0] = f11;
        float f12 = fArr2[8];
        fArr[2] = f12 / sqrt;
        fArr[8] = (-f12) / sqrt;
        fArr[10] = f11;
    }

    public c A() {
        V();
        ie.f a2 = ((ie.f) this.f657d).a();
        a2.f47155g = m.f51409a;
        W(a2);
        return new c((p) this.f655b, (C2957h) this.f656c, a2, true);
    }

    public c B() {
        V();
        ie.f a2 = ((ie.f) this.f657d).a();
        a2.f47155g = t.f51419a;
        W(a2);
        return new c((p) this.f655b, (C2957h) this.f656c, a2, true);
    }

    public c C() {
        V();
        p pVar = (p) this.f655b;
        C2957h c2957h = (C2957h) this.f656c;
        ie.f a2 = ((ie.f) this.f657d).a();
        a2.f47155g = w.f51424a;
        return new c(pVar, c2957h, a2, true);
    }

    public void D(AbstractC2955f abstractC2955f) {
        N n = N.f42364b;
        synchronized (n.f42365a) {
            try {
                List list = (List) n.f42365a.get(abstractC2955f);
                if (list != null && !list.isEmpty()) {
                    if (abstractC2955f.e().c()) {
                        HashSet hashSet = new HashSet();
                        for (int size = list.size() - 1; size >= 0; size--) {
                            AbstractC2955f abstractC2955f2 = (AbstractC2955f) list.get(size);
                            if (!hashSet.contains(abstractC2955f2.e())) {
                                hashSet.add(abstractC2955f2.e());
                                abstractC2955f2.h();
                            }
                        }
                    } else {
                        ((AbstractC2955f) list.get(0)).h();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ((p) this.f655b).q(new Yd.m(this, abstractC2955f, 0));
    }

    public void E(String str) {
        this.f657d = str;
    }

    public void F(N0 n02) {
        this.f655b = n02;
    }

    public void G() {
        this.f654a = true;
    }

    public c H(double d7) {
        return O(d7, "[MAX_KEY]");
    }

    public c I(double d7, String str) {
        return R(ge.h.b(str), new i(Double.valueOf(d7), j.f51404e));
    }

    public c J(String str) {
        return ((ie.f) this.f657d).f47155g.equals(m.f51409a) ? Q(ge.h.b(str), null) : Q(str, "[MAX_KEY]");
    }

    public c K(String str, String str2) {
        if (((ie.f) this.f657d).f47155g.equals(m.f51409a)) {
            str = ge.h.b(str);
        }
        return R(ge.h.b(str2), str != null ? new v(str, j.f51404e) : j.f51404e);
    }

    public c L(String str, boolean z5) {
        return R(ge.h.b(str), new le.a(Boolean.valueOf(z5), j.f51404e));
    }

    public c M(boolean z5) {
        return S("[MAX_KEY]", z5);
    }

    public c N(double d7) {
        return O(d7, null);
    }

    public c O(double d7, String str) {
        return R(str, new i(Double.valueOf(d7), j.f51404e));
    }

    public c P(String str) {
        return Q(str, null);
    }

    public c Q(String str, String str2) {
        return R(str2, str != null ? new v(str, j.f51404e) : j.f51404e);
    }

    public c R(String str, r rVar) {
        ie.f fVar = (ie.f) this.f657d;
        l.b(str);
        if (!rVar.F0() && !rVar.isEmpty()) {
            throw new IllegalArgumentException("Can only use simple values for startAt() and startAfter()");
        }
        if (fVar.e()) {
            throw new IllegalArgumentException("Can't call startAt(), startAfte(), or equalTo() multiple times");
        }
        le.c b7 = str != null ? str.equals("[MIN_NAME]") ? le.c.f51389b : str.equals("[MAX_KEY]") ? le.c.f51390c : le.c.b(str) : null;
        k.c(rVar.F0() || rVar.isEmpty());
        k.c(!(rVar instanceof o));
        ie.f a2 = fVar.a();
        a2.f47151c = rVar;
        a2.f47152d = b7;
        U(a2);
        W(a2);
        k.c(a2.f());
        return new c((p) this.f655b, (C2957h) this.f656c, a2, this.f654a);
    }

    public c S(String str, boolean z5) {
        return R(str, new le.a(Boolean.valueOf(z5), j.f51404e));
    }

    public c T(boolean z5) {
        return S(null, z5);
    }

    public void V() {
        if (this.f654a) {
            throw new IllegalArgumentException("You can't combine multiple orderBy calls!");
        }
    }

    public void a() {
        e.a((e) this.f657d, this, false);
    }

    public void b(AbstractC2955f abstractC2955f) {
        N n = N.f42364b;
        synchronized (n.f42365a) {
            try {
                List list = (List) n.f42365a.get(abstractC2955f);
                if (list == null) {
                    list = new ArrayList();
                    n.f42365a.put(abstractC2955f, list);
                }
                list.add(abstractC2955f);
                if (!abstractC2955f.e().c()) {
                    AbstractC2955f a2 = abstractC2955f.a(ie.g.a(abstractC2955f.e().f47157a));
                    List list2 = (List) n.f42365a.get(a2);
                    if (list2 == null) {
                        list2 = new ArrayList();
                        n.f42365a.put(a2, list2);
                    }
                    list2.add(abstractC2955f);
                }
                boolean z5 = true;
                abstractC2955f.f42392c = true;
                k.c(!abstractC2955f.f42390a.get());
                if (abstractC2955f.f42391b != null) {
                    z5 = false;
                }
                k.c(z5);
                abstractC2955f.f42391b = n;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ((p) this.f655b).q(new Yd.m(this, abstractC2955f, 1));
    }

    public void c(boolean z5) {
        C1585d c1585d = (C1585d) this.f657d;
        synchronized (c1585d) {
            try {
                if (this.f654a) {
                    throw new IllegalStateException("editor is closed");
                }
                if (Intrinsics.areEqual(((C1582a) this.f655b).f23544g, this)) {
                    C1585d.a(c1585d, this, z5);
                }
                this.f654a = true;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public c e(double d7) {
        return f(d7, null);
    }

    public c f(double d7, String str) {
        return i(str, new i(Double.valueOf(d7), j.f51404e));
    }

    public c g(String str) {
        return h(str, null);
    }

    public c h(String str, String str2) {
        return i(str2, str != null ? new v(str, j.f51404e) : j.f51404e);
    }

    public c i(String str, r rVar) {
        ie.f fVar = (ie.f) this.f657d;
        l.b(str);
        if (!rVar.F0() && !rVar.isEmpty()) {
            throw new IllegalArgumentException("Can only use simple values for endAt()");
        }
        le.c b7 = str != null ? le.c.b(str) : null;
        if (fVar.c()) {
            throw new IllegalArgumentException("Can't call endAt() or equalTo() multiple times");
        }
        k.c(rVar.F0() || rVar.isEmpty());
        k.c(!(rVar instanceof o));
        ie.f a2 = fVar.a();
        a2.f47153e = rVar;
        a2.f47154f = b7;
        U(a2);
        W(a2);
        k.c(a2.f());
        return new c((p) this.f655b, (C2957h) this.f656c, a2, this.f654a);
    }

    public c j(String str, boolean z5) {
        return i(str, new le.a(Boolean.valueOf(z5), j.f51404e));
    }

    public c k(boolean z5) {
        return j(null, z5);
    }

    public c l(double d7) {
        return f(d7, "[MIN_NAME]");
    }

    public c m(double d7, String str) {
        return i(ge.h.a(str), new i(Double.valueOf(d7), j.f51404e));
    }

    public c n(String str) {
        return ((ie.f) this.f657d).f47155g.equals(m.f51409a) ? h(ge.h.a(str), null) : h(str, "[MIN_NAME]");
    }

    public c o(String str, String str2) {
        if (((ie.f) this.f657d).f47155g.equals(m.f51409a)) {
            str = ge.h.a(str);
        }
        return i(ge.h.a(str2), str != null ? new v(str, j.f51404e) : j.f51404e);
    }

    public c p(String str, boolean z5) {
        return i(ge.h.a(str), new le.a(Boolean.valueOf(z5), j.f51404e));
    }

    public c q(boolean z5) {
        return j("[MIN_NAME]", z5);
    }

    public A r(int i10) {
        A a2;
        C1585d c1585d = (C1585d) this.f657d;
        synchronized (c1585d) {
            if (this.f654a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.f656c)[i10] = true;
            Object obj = ((C1582a) this.f655b).f23541d.get(i10);
            C1584c c1584c = c1585d.f23565p;
            A a10 = (A) obj;
            if (!c1584c.f(a10)) {
                n5.f.a(c1584c.k(a10));
            }
            a2 = (A) obj;
        }
        return a2;
    }

    public C4881q s() {
        p pVar = (p) this.f655b;
        pVar.getClass();
        C4874j c4874j = new C4874j();
        pVar.q(new RunnableC0756f0(pVar, this, c4874j, pVar, 6, false));
        return c4874j.f55147a;
    }

    public File t() {
        File file;
        synchronized (((e) this.f657d)) {
            try {
                d dVar = (d) this.f655b;
                if (dVar.f663f != this) {
                    throw new IllegalStateException();
                }
                if (!dVar.f662e) {
                    ((boolean[]) this.f656c)[0] = true;
                }
                file = dVar.f661d[0];
                ((e) this.f657d).f665a.mkdirs();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return file;
    }

    public String u() {
        return (String) this.f657d;
    }

    public ie.g v() {
        return new ie.g((C2957h) this.f656c, (ie.f) this.f657d);
    }

    public void w(boolean z5) {
        C2957h c2957h = (C2957h) this.f656c;
        if (!c2957h.isEmpty() && c2957h.x().equals(le.c.f51392e)) {
            throw new Yd.d("Can't call keepSynced() on .info paths.");
        }
        ((p) this.f655b).q(new n(z5, 2, this));
    }

    public c x(int i10) {
        ie.f fVar = (ie.f) this.f657d;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Limit must be a positive integer!");
        }
        if (fVar.d()) {
            throw new IllegalArgumentException("Can't call limitToLast on query with previously set limit!");
        }
        p pVar = (p) this.f655b;
        C2957h c2957h = (C2957h) this.f656c;
        ie.f a2 = fVar.a();
        a2.f47149a = Integer.valueOf(i10);
        a2.f47150b = 1;
        return new c(pVar, c2957h, a2, this.f654a);
    }

    public c y(int i10) {
        ie.f fVar = (ie.f) this.f657d;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Limit must be a positive integer!");
        }
        if (fVar.d()) {
            throw new IllegalArgumentException("Can't call limitToLast on query with previously set limit!");
        }
        p pVar = (p) this.f655b;
        C2957h c2957h = (C2957h) this.f656c;
        ie.f a2 = fVar.a();
        a2.f47149a = Integer.valueOf(i10);
        a2.f47150b = 2;
        return new c(pVar, c2957h, a2, this.f654a);
    }

    public c z(String str) {
        if (str.equals("$key") || str.equals(".key")) {
            throw new IllegalArgumentException(B.m("Can't use '", str, "' as path, please use orderByKey() instead!"));
        }
        if (str.equals("$priority") || str.equals(".priority")) {
            throw new IllegalArgumentException(B.m("Can't use '", str, "' as path, please use orderByPriority() instead!"));
        }
        if (str.equals("$value") || str.equals(".value")) {
            throw new IllegalArgumentException(B.m("Can't use '", str, "' as path, please use orderByValue() instead!"));
        }
        l.c(str);
        V();
        C2957h c2957h = new C2957h(str);
        if (c2957h.size() == 0) {
            throw new IllegalArgumentException("Can't use empty path, use orderByValue() instead!");
        }
        s sVar = new s(c2957h);
        p pVar = (p) this.f655b;
        C2957h c2957h2 = (C2957h) this.f656c;
        ie.f a2 = ((ie.f) this.f657d).a();
        a2.f47155g = sVar;
        return new c(pVar, c2957h2, a2, true);
    }

    public c(p pVar, C2957h c2957h, ie.f fVar, boolean z5) {
        this.f655b = pVar;
        this.f656c = c2957h;
        this.f657d = fVar;
        this.f654a = z5;
        k.b("Validation of queries failed.", fVar.f());
    }

    public c(p pVar, C2957h c2957h) {
        this.f655b = pVar;
        this.f656c = c2957h;
        this.f657d = ie.f.f47148i;
        this.f654a = false;
    }

    public c(C1585d c1585d, C1582a c1582a) {
        this.f657d = c1585d;
        this.f655b = c1582a;
        this.f656c = new boolean[2];
    }

    public c(e eVar, d dVar) {
        this.f657d = eVar;
        this.f655b = dVar;
        this.f656c = dVar.f662e ? null : new boolean[eVar.f671g];
    }
}
