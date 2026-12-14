package ee;

import de.C2957h;
import le.r;

/* renamed from: ee.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3208f extends AbstractC3206d {

    /* renamed from: d, reason: collision with root package name */
    public final r f44077d;

    public C3208f(C3207e c3207e, C2957h c2957h, r rVar) {
        super(1, c3207e, c2957h);
        this.f44077d = rVar;
    }

    @Override // ee.AbstractC3206d
    public final AbstractC3206d a(le.c cVar) {
        C2957h c2957h = this.f44071c;
        boolean isEmpty = c2957h.isEmpty();
        r rVar = this.f44077d;
        C3207e c3207e = this.f44070b;
        return isEmpty ? new C3208f(c3207e, C2957h.f42393d, rVar.B0(cVar)) : new C3208f(c3207e, c2957h.A(), rVar);
    }

    public final String toString() {
        return String.format("Overwrite { path=%s, source=%s, snapshot=%s }", this.f44071c, this.f44070b, this.f44077d);
    }
}
