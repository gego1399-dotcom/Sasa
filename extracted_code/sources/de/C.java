package de;

import ee.C3203a;
import fe.InterfaceC3305b;
import ge.InterfaceC3372a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class C implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f42330a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f42331b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f42332c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3372a f42333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F f42334e;

    public C(F f6, boolean z5, long j10, boolean z6, InterfaceC3372a interfaceC3372a) {
        this.f42334e = f6;
        this.f42330a = z5;
        this.f42331b = j10;
        this.f42332c = z6;
        this.f42333d = interfaceC3372a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        I i10;
        I i11;
        boolean z5;
        F f6 = this.f42334e;
        M m = f6.f42341b;
        InterfaceC3305b interfaceC3305b = f6.f42346g;
        boolean z6 = this.f42330a;
        long j10 = this.f42331b;
        if (z6) {
            interfaceC3305b.p(j10);
        }
        Iterator it = ((ArrayList) m.f42362b).iterator();
        while (true) {
            i10 = null;
            if (!it.hasNext()) {
                i11 = null;
                break;
            }
            i11 = (I) it.next();
            if (i11.f42350a == j10) {
                break;
            }
        }
        Iterator it2 = ((ArrayList) m.f42362b).iterator();
        boolean z10 = false;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            I i13 = (I) it2.next();
            if (i13.f42350a == j10) {
                i10 = i13;
                break;
            }
            i12++;
        }
        ge.k.b("removeWrite called with nonexistent writeId", i10 != null);
        ((ArrayList) m.f42362b).remove(i10);
        i10.getClass();
        C2957h c2957h = i10.f42351b;
        boolean z11 = true;
        boolean z12 = false;
        for (int size = ((ArrayList) m.f42362b).size() - 1; z11 && size >= 0; size--) {
            I i14 = (I) ((ArrayList) m.f42362b).get(size);
            i14.getClass();
            C2957h c2957h2 = i14.f42351b;
            if (size >= i12) {
                if (!i14.c()) {
                    Iterator it3 = i14.a().f42370a.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z5 = false;
                            break;
                        }
                        if (c2957h2.n((C2957h) ((Map.Entry) it3.next()).getKey()).t(c2957h)) {
                            z5 = true;
                            break;
                        }
                    }
                } else {
                    z5 = c2957h2.t(c2957h);
                }
                if (z5) {
                    z11 = false;
                }
            }
            if (c2957h.t(c2957h2)) {
                z12 = true;
            }
        }
        if (z11) {
            if (z12) {
                m.f42361a = M.b((ArrayList) m.f42362b, M.f42360d, C2957h.f42393d);
                if (((ArrayList) m.f42362b).size() > 0) {
                    m.f42363c = Long.valueOf(((I) j0.f.d(1, (ArrayList) m.f42362b)).f42350a);
                } else {
                    m.f42363c = -1L;
                }
            } else if (i10.c()) {
                C2951b c2951b = (C2951b) m.f42361a;
                c2951b.getClass();
                m.f42361a = c2957h.isEmpty() ? C2951b.f42369b : new C2951b(c2951b.f42370a.A(c2957h, ge.d.f45320d));
            } else {
                Iterator it4 = i10.a().f42370a.iterator();
                while (it4.hasNext()) {
                    C2957h c2957h3 = (C2957h) ((Map.Entry) it4.next()).getKey();
                    C2951b c2951b2 = (C2951b) m.f42361a;
                    C2957h n = c2957h.n(c2957h3);
                    c2951b2.getClass();
                    m.f42361a = n.isEmpty() ? C2951b.f42369b : new C2951b(c2951b2.f42370a.A(n, ge.d.f45320d));
                }
            }
            z10 = true;
        }
        i11.getClass();
        C2957h c2957h4 = i11.f42351b;
        boolean z13 = this.f42332c;
        if (!z13) {
            HashMap v10 = im.c.v(this.f42333d);
            if (i11.c()) {
                interfaceC3305b.j(c2957h4, im.c.L(i11.b(), new K(f6, c2957h4), v10));
            } else {
                interfaceC3305b.d(c2957h4, im.c.K(i11.a(), f6, c2957h4, v10));
            }
        }
        if (!z10) {
            return Collections.EMPTY_LIST;
        }
        ge.d dVar = ge.d.f45320d;
        if (i11.c()) {
            dVar = dVar.z(C2957h.f42393d, Boolean.TRUE);
        } else {
            Iterator it5 = i11.a().f42370a.iterator();
            while (it5.hasNext()) {
                dVar = dVar.z((C2957h) ((Map.Entry) it5.next()).getKey(), Boolean.TRUE);
            }
        }
        return F.a(f6, new C3203a(c2957h4, dVar, z13));
    }
}
