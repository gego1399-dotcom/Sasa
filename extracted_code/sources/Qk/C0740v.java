package Qk;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0740v extends AbstractC0738t implements d0 {

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0738t f13056d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0744z f13057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0740v(AbstractC0738t origin, AbstractC0744z enhancement) {
        super(origin.f13054b, origin.f13055c);
        Intrinsics.d(origin, "origin");
        Intrinsics.d(enhancement, "enhancement");
        this.f13056d = origin;
        this.f13057e = enhancement;
    }

    @Override // Qk.e0
    public final e0 B(boolean z5) {
        return AbstractC0722c.B(this.f13056d.B(z5), this.f13057e.A().B(z5));
    }

    @Override // Qk.e0
    public final e0 D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0738t type = this.f13056d;
        Intrinsics.d(type, "type");
        AbstractC0744z type2 = this.f13057e;
        Intrinsics.d(type2, "type");
        return new C0740v(type, type2);
    }

    @Override // Qk.e0
    public final e0 E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return AbstractC0722c.B(this.f13056d.E(newAttributes), this.f13057e);
    }

    @Override // Qk.AbstractC0738t
    public final F F() {
        return this.f13056d.F();
    }

    @Override // Qk.AbstractC0738t
    public final String G(Bk.t tVar, Bk.t tVar2) {
        Bk.z zVar = tVar2.f2121d;
        return ((Boolean) zVar.m.getValue(zVar, Bk.z.f2143W[11])).booleanValue() ? tVar.Y(this.f13057e) : this.f13056d.G(tVar, tVar2);
    }

    @Override // Qk.d0
    public final AbstractC0744z d() {
        return this.f13057e;
    }

    @Override // Qk.d0
    public final e0 s() {
        return this.f13056d;
    }

    @Override // Qk.AbstractC0738t
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f13057e + ")] " + this.f13056d;
    }

    @Override // Qk.AbstractC0744z
    /* renamed from: z */
    public final AbstractC0744z D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0738t type = this.f13056d;
        Intrinsics.d(type, "type");
        AbstractC0744z type2 = this.f13057e;
        Intrinsics.d(type2, "type");
        return new C0740v(type, type2);
    }
}
