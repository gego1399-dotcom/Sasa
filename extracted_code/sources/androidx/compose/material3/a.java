package androidx.compose.material3;

import A0.C0076u;
import A0.InterfaceC0077v;
import S0.AbstractC0882q;
import e0.AbstractC3109g1;
import e0.C3103e1;
import e0.W;

/* loaded from: classes3.dex */
public final class a implements InterfaceC0077v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DelegatingThemeAwareRippleNode f20845a;

    public a(DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode) {
        this.f20845a = delegatingThemeAwareRippleNode;
    }

    @Override // A0.InterfaceC0077v
    public final long a() {
        InterfaceC0077v interfaceC0077v;
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.f20845a;
        interfaceC0077v = delegatingThemeAwareRippleNode.color;
        long a2 = interfaceC0077v.a();
        if (a2 != 16) {
            return a2;
        }
        C3103e1 c3103e1 = (C3103e1) AbstractC0882q.e(delegatingThemeAwareRippleNode, AbstractC3109g1.f43599b);
        if (c3103e1 != null) {
            long j10 = c3103e1.f43574a;
            if (j10 != 16) {
                return j10;
            }
        }
        return ((C0076u) AbstractC0882q.e(delegatingThemeAwareRippleNode, W.f43478a)).f328a;
    }
}
