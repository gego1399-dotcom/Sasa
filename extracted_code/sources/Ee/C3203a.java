package ee;

import de.C2957h;
import ge.k;

/* renamed from: ee.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3203a extends AbstractC3206d {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f44066d;

    /* renamed from: e, reason: collision with root package name */
    public final ge.d f44067e;

    public C3203a(C2957h c2957h, ge.d dVar, boolean z5) {
        super(3, C3207e.f44072d, c2957h);
        this.f44067e = dVar;
        this.f44066d = z5;
    }

    @Override // ee.AbstractC3206d
    public final AbstractC3206d a(le.c cVar) {
        C2957h c2957h = this.f44071c;
        boolean isEmpty = c2957h.isEmpty();
        boolean z5 = this.f44066d;
        ge.d dVar = this.f44067e;
        if (!isEmpty) {
            k.b("operationForChild called for unrelated child.", c2957h.x().equals(cVar));
            return new C3203a(c2957h.A(), dVar, z5);
        }
        if (dVar.f45321a != null) {
            k.b("affectedTree should not have overlapping affected paths.", dVar.f45322b.isEmpty());
            return this;
        }
        return new C3203a(C2957h.f42393d, dVar.B(new C2957h(cVar)), z5);
    }

    public final String toString() {
        return "AckUserWrite { path=" + this.f44071c + ", revert=" + this.f44066d + ", affectedTree=" + this.f44067e + " }";
    }
}
