package de;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public le.r f42451a = null;

    /* renamed from: b, reason: collision with root package name */
    public HashMap f42452b = null;

    public final void a(C2957h c2957h, M m) {
        le.r rVar = this.f42451a;
        if (rVar != null) {
            p pVar = (p) m.f42363c;
            le.r i10 = pVar.n.i(c2957h, new ArrayList());
            ((ArrayList) m.f42362b).addAll(pVar.n.g(c2957h, im.c.L(rVar, new L(i10), (HashMap) m.f42361a)));
            pVar.p(pVar.a(c2957h, -9));
            return;
        }
        HashMap hashMap = this.f42452b;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((u) entry.getValue()).a(c2957h.r((le.c) entry.getKey()), m);
            }
        }
    }

    public final boolean b(C2957h c2957h) {
        if (c2957h.isEmpty()) {
            this.f42451a = null;
            this.f42452b = null;
            return true;
        }
        le.r rVar = this.f42451a;
        if (rVar != null) {
            if (!rVar.F0()) {
                le.f fVar = (le.f) this.f42451a;
                this.f42451a = null;
                fVar.n(new t(this, c2957h), false);
                return b(c2957h);
            }
        } else {
            if (this.f42452b == null) {
                return true;
            }
            le.c x10 = c2957h.x();
            C2957h A9 = c2957h.A();
            if (this.f42452b.containsKey(x10) && ((u) this.f42452b.get(x10)).b(A9)) {
                this.f42452b.remove(x10);
            }
            if (this.f42452b.isEmpty()) {
                this.f42452b = null;
                return true;
            }
        }
        return false;
    }

    public final void c(C2957h c2957h, le.r rVar) {
        if (c2957h.isEmpty()) {
            this.f42451a = rVar;
            this.f42452b = null;
            return;
        }
        le.r rVar2 = this.f42451a;
        if (rVar2 != null) {
            this.f42451a = rVar2.o(c2957h, rVar);
            return;
        }
        if (this.f42452b == null) {
            this.f42452b = new HashMap();
        }
        le.c x10 = c2957h.x();
        if (!this.f42452b.containsKey(x10)) {
            this.f42452b.put(x10, new u());
        }
        ((u) this.f42452b.get(x10)).c(c2957h.A(), rVar);
    }
}
