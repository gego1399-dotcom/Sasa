package Qk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class r extends AbstractC0736q {

    /* renamed from: b, reason: collision with root package name */
    public final F f13051b;

    public r(F f6) {
        this.f13051b = f6;
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        return z5 == y() ? this : this.f13051b.B(z5).E(w());
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return newAttributes != w() ? new H(this, newAttributes) : this;
    }

    @Override // Qk.AbstractC0736q
    public final F H() {
        return this.f13051b;
    }
}
