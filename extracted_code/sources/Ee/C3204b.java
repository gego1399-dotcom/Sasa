package ee;

import de.C2957h;
import ge.k;

/* renamed from: ee.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3204b extends AbstractC3206d {
    public C3204b(C3207e c3207e, C2957h c2957h) {
        super(4, c3207e, c2957h);
        k.b("Can't have a listen complete from a user source", !(c3207e.f44074a == 1));
    }

    @Override // ee.AbstractC3206d
    public final AbstractC3206d a(le.c cVar) {
        C2957h c2957h = this.f44071c;
        boolean isEmpty = c2957h.isEmpty();
        C3207e c3207e = this.f44070b;
        return isEmpty ? new C3204b(c3207e, C2957h.f42393d) : new C3204b(c3207e, c2957h.A());
    }

    public final String toString() {
        return "ListenComplete { path=" + this.f44071c + ", source=" + this.f44070b + " }";
    }
}
