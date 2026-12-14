package ee;

import de.C2951b;
import de.C2957h;
import le.r;

/* renamed from: ee.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3205c extends AbstractC3206d {

    /* renamed from: d, reason: collision with root package name */
    public final C2951b f44068d;

    public C3205c(C3207e c3207e, C2957h c2957h, C2951b c2951b) {
        super(2, c3207e, c2957h);
        this.f44068d = c2951b;
    }

    @Override // ee.AbstractC3206d
    public final AbstractC3206d a(le.c cVar) {
        C2957h c2957h = this.f44071c;
        boolean isEmpty = c2957h.isEmpty();
        C2951b c2951b = this.f44068d;
        C3207e c3207e = this.f44070b;
        if (!isEmpty) {
            if (c2957h.x().equals(cVar)) {
                return new C3205c(c3207e, c2957h.A(), c2951b);
            }
            return null;
        }
        C2951b t9 = c2951b.t(new C2957h(cVar));
        ge.d dVar = t9.f42370a;
        if (dVar.isEmpty()) {
            return null;
        }
        Object obj = dVar.f45321a;
        return ((r) obj) != null ? new C3208f(c3207e, C2957h.f42393d, (r) obj) : new C3205c(c3207e, C2957h.f42393d, t9);
    }

    public final String toString() {
        return "Merge { path=" + this.f44071c + ", source=" + this.f44070b + ", children=" + this.f44068d + " }";
    }
}
