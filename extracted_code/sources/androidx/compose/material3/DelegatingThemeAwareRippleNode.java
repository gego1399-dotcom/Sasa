package androidx.compose.material3;

import A0.InterfaceC0077v;
import G.j;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.InterfaceC0878m;
import S0.o0;
import d0.C2817b;
import e0.C3112h1;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/DelegatingThemeAwareRippleNode;", "LS0/p;", "LS0/m;", "LS0/o0;", "LA0/v;", "color", "LA0/v;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
final class DelegatingThemeAwareRippleNode extends AbstractC0881p implements InterfaceC0878m, o0 {
    private final InterfaceC0077v color;

    /* renamed from: q, reason: collision with root package name */
    public final j f20840q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f20841r;

    /* renamed from: s, reason: collision with root package name */
    public final float f20842s;

    /* renamed from: t, reason: collision with root package name */
    public C2817b f20843t;

    public DelegatingThemeAwareRippleNode(j jVar, boolean z5, float f6, C3112h1 c3112h1) {
        this.f20840q = jVar;
        this.f20841r = z5;
        this.f20842s = f6;
        this.color = c3112h1;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        AbstractC0882q.p(this, new b(this, 1));
    }

    @Override // S0.o0
    public final void D() {
        AbstractC0882q.p(this, new b(this, 1));
    }
}
