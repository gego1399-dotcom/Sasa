package ie;

import com.google.android.recaptcha.internal.I7;
import dc.C2914i0;
import de.C2951b;
import de.C2957h;
import de.M;
import ge.k;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import je.InterfaceC3940a;
import je.InterfaceC3941b;
import le.l;
import le.m;
import le.r;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final i f47165b = new i(0);

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3941b f47166a;

    public j(InterfaceC3941b interfaceC3941b) {
        this.f47166a = interfaceC3941b;
    }

    public final I7 a(I7 i72, C2957h c2957h, C2951b c2951b, I7 i73, r rVar, boolean z5, Ih.g gVar) {
        I7 i74;
        le.c cVar;
        I7 i75 = i72;
        C2951b c2951b2 = c2951b;
        N1.b bVar = (N1.b) i75.f31783b;
        if (((l) bVar.f10485c).f51406a.isEmpty() && !bVar.f10483a) {
            return i75;
        }
        k.b("Can't have a merge that is an overwrite", ((r) c2951b2.f42370a.f45321a) == null);
        if (!c2957h.isEmpty()) {
            c2951b2 = C2951b.f42369b.n(c2957h, c2951b2);
        }
        r rVar2 = ((l) bVar.f10485c).f51406a;
        c2951b2.getClass();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : c2951b2.f42370a.f45322b) {
            hashMap.put((le.c) entry.getKey(), new C2951b((ge.d) entry.getValue()));
        }
        loop1: while (true) {
            i74 = i75;
            for (Map.Entry entry2 : hashMap.entrySet()) {
                cVar = (le.c) entry2.getKey();
                if (rVar2.n0(cVar)) {
                    break;
                }
            }
            i75 = b(i74, new C2957h(cVar), ((C2951b) entry2.getValue()).r(rVar2.B0(cVar)), i73, rVar, z5, gVar);
        }
        for (Map.Entry entry3 : hashMap.entrySet()) {
            le.c cVar2 = (le.c) entry3.getKey();
            boolean z6 = !bVar.b(cVar2) && ((r) ((C2951b) entry3.getValue()).f42370a.f45321a) == null;
            if (!rVar2.n0(cVar2) && !z6) {
                i74 = b(i74, new C2957h(cVar2), ((C2951b) entry3.getValue()).r(rVar2.B0(cVar2)), i73, rVar, z5, gVar);
            }
        }
        return i74;
    }

    public final I7 b(I7 i72, C2957h c2957h, r rVar, I7 i73, r rVar2, boolean z5, Ih.g gVar) {
        C2957h c2957h2;
        l n;
        N1.b bVar = (N1.b) i72.f31783b;
        l lVar = (l) bVar.f10485c;
        InterfaceC3941b interfaceC3941b = this.f47166a;
        if (!z5) {
            interfaceC3941b = interfaceC3941b.c();
        }
        InterfaceC3941b interfaceC3941b2 = interfaceC3941b;
        boolean z6 = true;
        if (c2957h.isEmpty()) {
            n = interfaceC3941b2.i(lVar, new l(rVar, interfaceC3941b2.getIndex()), null);
        } else {
            if (!interfaceC3941b2.q() || bVar.f10484b) {
                le.c x10 = c2957h.x();
                c2957h2 = c2957h;
                if (!bVar.c(c2957h2) && c2957h2.size() > 1) {
                    return i72;
                }
                C2957h A9 = c2957h2.A();
                r o3 = lVar.f51406a.B0(x10).o(A9, rVar);
                n = x10.equals(le.c.f51391d) ? interfaceC3941b2.n(lVar, o3) : interfaceC3941b2.h((l) bVar.f10485c, x10, o3, A9, f47165b, null);
                if (!bVar.f10483a && !c2957h2.isEmpty()) {
                    z6 = false;
                }
                I7 i74 = new I7((N1.b) i72.f31782a, new N1.b(n, z6, interfaceC3941b2.q()));
                return d(i74, c2957h, i73, new C2914i0(i73, i74, rVar2, 7), gVar);
            }
            k.b("An empty path should have been caught in the other branch", !c2957h.isEmpty());
            le.c x11 = c2957h.x();
            n = interfaceC3941b2.i(lVar, lVar.r(x11, lVar.f51406a.B0(x11).o(c2957h.A(), rVar)), null);
        }
        c2957h2 = c2957h;
        if (!bVar.f10483a) {
            z6 = false;
        }
        I7 i742 = new I7((N1.b) i72.f31782a, new N1.b(n, z6, interfaceC3941b2.q()));
        return d(i742, c2957h, i73, new C2914i0(i73, i742, rVar2, 7), gVar);
    }

    public final I7 c(I7 i72, C2957h c2957h, r rVar, I7 i73, r rVar2, Ih.g gVar) {
        InterfaceC3941b interfaceC3941b;
        N1.b bVar;
        r r5;
        r rVar3;
        r rVar4;
        N1.b bVar2 = (N1.b) i72.f31782a;
        boolean z5 = bVar2.f10483a;
        l lVar = (l) bVar2.f10485c;
        C2914i0 c2914i0 = new C2914i0(i73, i72, rVar2, 7);
        boolean isEmpty = c2957h.isEmpty();
        InterfaceC3941b interfaceC3941b2 = this.f47166a;
        if (isEmpty) {
            return i72.M(interfaceC3941b2.i(lVar, new l(rVar, interfaceC3941b2.getIndex()), gVar), true, interfaceC3941b2.q());
        }
        le.c x10 = c2957h.x();
        le.c cVar = le.c.f51391d;
        if (x10.equals(cVar)) {
            return i72.M(interfaceC3941b2.n(lVar, rVar), z5, bVar2.f10484b);
        }
        C2957h A9 = c2957h.A();
        r B02 = ((l) bVar2.f10485c).f51406a.B0(x10);
        if (A9.isEmpty()) {
            rVar4 = rVar;
            interfaceC3941b = interfaceC3941b2;
        } else {
            if (bVar2.b(x10)) {
                r5 = lVar.f51406a.B0(x10);
                interfaceC3941b = interfaceC3941b2;
            } else {
                if (rVar2 != null) {
                    interfaceC3941b = interfaceC3941b2;
                    bVar = new N1.b(new l(rVar2, m.f51409a), true, false);
                } else {
                    interfaceC3941b = interfaceC3941b2;
                    bVar = (N1.b) i72.f31783b;
                }
                r5 = i73.r(x10, bVar);
            }
            if (r5 == null) {
                rVar3 = le.j.f51404e;
            } else if (A9.w().equals(cVar) && r5.p0(A9.y()).isEmpty()) {
                rVar4 = r5;
            } else {
                rVar3 = r5.o(A9, rVar);
            }
            rVar4 = rVar3;
        }
        if (B02.equals(rVar4)) {
            return i72;
        }
        return i72.M(interfaceC3941b.h((l) bVar2.f10485c, x10, rVar4, A9, c2914i0, gVar), z5, interfaceC3941b.q());
    }

    public final I7 d(I7 i72, C2957h c2957h, I7 i73, InterfaceC3940a interfaceC3940a, Ih.g gVar) {
        r r5;
        r a2;
        N1.b bVar = (N1.b) i72.f31782a;
        l lVar = (l) bVar.f10485c;
        N1.b bVar2 = (N1.b) i72.f31783b;
        l lVar2 = (l) bVar2.f10485c;
        if (i73.K(c2957h) != null) {
            return i72;
        }
        boolean isEmpty = c2957h.isEmpty();
        InterfaceC3941b interfaceC3941b = this.f47166a;
        if (isEmpty) {
            k.b("If change path is empty, we must have complete server data", bVar2.f10483a);
            if (bVar2.f10484b) {
                r A9 = i72.A();
                if (!(A9 instanceof le.f)) {
                    A9 = le.j.f51404e;
                }
                a2 = i73.s(A9);
            } else {
                a2 = ((M) i73.f31783b).a((C2957h) i73.f31782a, i72.A(), Collections.EMPTY_LIST, false);
            }
            lVar = interfaceC3941b.i((l) bVar.f10485c, new l(a2, interfaceC3941b.getIndex()), gVar);
        } else {
            le.c x10 = c2957h.x();
            if (x10.equals(le.c.f51391d)) {
                k.b("Can't have a priority with additional path components", c2957h.size() == 1);
                r t9 = i73.t(c2957h, lVar.f51406a, lVar2.f51406a);
                if (t9 != null) {
                    lVar = interfaceC3941b.n(lVar, t9);
                }
            } else {
                C2957h A10 = c2957h.A();
                if (bVar.b(x10)) {
                    r rVar = lVar2.f51406a;
                    r rVar2 = lVar.f51406a;
                    r rVar3 = lVar.f51406a;
                    r t10 = i73.t(c2957h, rVar2, rVar);
                    r5 = t10 != null ? rVar3.B0(x10).o(A10, t10) : rVar3.B0(x10);
                } else {
                    r5 = i73.r(x10, bVar2);
                }
                r rVar4 = r5;
                if (rVar4 != null) {
                    lVar = interfaceC3941b.h((l) bVar.f10485c, x10, rVar4, A10, interfaceC3940a, gVar);
                }
            }
        }
        return i72.M(lVar, bVar.f10483a || c2957h.isEmpty(), interfaceC3941b.q());
    }
}
