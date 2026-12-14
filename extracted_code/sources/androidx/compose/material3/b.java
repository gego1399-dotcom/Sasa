package androidx.compose.material3;

import B.P0;
import G.j;
import S0.AbstractC0882q;
import d0.AbstractC2825j;
import d0.C2817b;
import e0.AbstractC3106f1;
import e0.AbstractC3109g1;
import e0.C3103e1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class b extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20846c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DelegatingThemeAwareRippleNode f20847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode, int i10) {
        super(0);
        this.f20846c = i10;
        this.f20847d = delegatingThemeAwareRippleNode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f20846c;
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.f20847d;
        switch (i10) {
            case 0:
                return AbstractC3106f1.f43586a;
            default:
                if (((C3103e1) AbstractC0882q.e(delegatingThemeAwareRippleNode, AbstractC3109g1.f43599b)) == null) {
                    C2817b c2817b = delegatingThemeAwareRippleNode.f20843t;
                    if (c2817b != null) {
                        delegatingThemeAwareRippleNode.L0(c2817b);
                    }
                } else if (delegatingThemeAwareRippleNode.f20843t == null) {
                    a aVar = new a(delegatingThemeAwareRippleNode);
                    b bVar = new b(delegatingThemeAwareRippleNode, 0);
                    j jVar = delegatingThemeAwareRippleNode.f20840q;
                    boolean z5 = delegatingThemeAwareRippleNode.f20841r;
                    float f6 = delegatingThemeAwareRippleNode.f20842s;
                    P0 p02 = AbstractC2825j.f41572a;
                    C2817b c2817b2 = new C2817b(jVar, z5, f6, aVar, bVar);
                    delegatingThemeAwareRippleNode.K0(c2817b2);
                    delegatingThemeAwareRippleNode.f20843t = c2817b2;
                }
                return Unit.INSTANCE;
        }
    }
}
