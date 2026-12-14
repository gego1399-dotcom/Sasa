package Qk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class H extends r {

    /* renamed from: c, reason: collision with root package name */
    public final M f12986c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(F f6, M attributes) {
        super(f6);
        Intrinsics.d(attributes, "attributes");
        this.f12986c = attributes;
    }

    @Override // Qk.AbstractC0736q
    public final AbstractC0736q J(F f6) {
        return new H(f6, this.f12986c);
    }

    @Override // Qk.AbstractC0736q, Qk.AbstractC0744z
    public final M w() {
        return this.f12986c;
    }
}
