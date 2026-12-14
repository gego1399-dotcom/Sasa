package Qk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class I extends AbstractC0736q implements d0 {

    /* renamed from: b, reason: collision with root package name */
    public final F f12987b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0744z f12988c;

    public I(F delegate, AbstractC0744z enhancement) {
        Intrinsics.d(delegate, "delegate");
        Intrinsics.d(enhancement, "enhancement");
        this.f12987b = delegate;
        this.f12988c = enhancement;
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        e0 B10 = AbstractC0722c.B(this.f12987b.B(z5), this.f12988c.A().B(z5));
        Intrinsics.b(B10, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (F) B10;
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        e0 B10 = AbstractC0722c.B(this.f12987b.E(newAttributes), this.f12988c);
        Intrinsics.b(B10, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (F) B10;
    }

    @Override // Qk.AbstractC0736q
    public final F H() {
        return this.f12987b;
    }

    @Override // Qk.AbstractC0736q
    public final AbstractC0736q J(F f6) {
        return new I(f6, this.f12988c);
    }

    @Override // Qk.AbstractC0736q, Qk.AbstractC0744z
    /* renamed from: K, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final I D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F type = this.f12987b;
        Intrinsics.d(type, "type");
        AbstractC0744z type2 = this.f12988c;
        Intrinsics.d(type2, "type");
        return new I(type, type2);
    }

    @Override // Qk.d0
    public final AbstractC0744z d() {
        return this.f12988c;
    }

    @Override // Qk.d0
    public final e0 s() {
        return this.f12987b;
    }

    @Override // Qk.F
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f12988c + ")] " + this.f12987b;
    }
}
