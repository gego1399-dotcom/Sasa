package Q0;

import A.C0038g;
import S0.I0;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class f0 extends AbstractC4836q implements S0.C, I0 {

    /* renamed from: o, reason: collision with root package name */
    public RunnableC0711q f12613o;

    /* renamed from: p, reason: collision with root package name */
    public final C0038g f12614p;

    public f0(RunnableC0711q runnableC0711q) {
        this.f12613o = runnableC0711q;
        this.f12614p = new C0038g(5, this, runnableC0711q);
    }

    @Override // S0.C
    public final N c(O o3, L l10, long j10) {
        b0 L10 = l10.L(j10);
        return o3.l0(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, this.f12614p, new A.J(L10, 4));
    }

    @Override // S0.I0
    public final Object g() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }
}
