package Qk;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0720a extends AbstractC0736q {

    /* renamed from: b, reason: collision with root package name */
    public final F f13015b;

    /* renamed from: c, reason: collision with root package name */
    public final F f13016c;

    public C0720a(F delegate, F abbreviation) {
        Intrinsics.d(delegate, "delegate");
        Intrinsics.d(abbreviation, "abbreviation");
        this.f13015b = delegate;
        this.f13016c = abbreviation;
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return new C0720a(this.f13015b.E(newAttributes), this.f13016c);
    }

    @Override // Qk.AbstractC0736q
    public final F H() {
        return this.f13015b;
    }

    @Override // Qk.AbstractC0736q
    public final AbstractC0736q J(F f6) {
        return new C0720a(f6, this.f13016c);
    }

    @Override // Qk.F
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final C0720a B(boolean z5) {
        return new C0720a(this.f13015b.B(z5), this.f13016c.B(z5));
    }

    @Override // Qk.AbstractC0736q, Qk.AbstractC0744z
    /* renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C0720a z(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F type = this.f13015b;
        Intrinsics.d(type, "type");
        F type2 = this.f13016c;
        Intrinsics.d(type2, "type");
        return new C0720a(type, type2);
    }
}
