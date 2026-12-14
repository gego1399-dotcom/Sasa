package Uj;

import bk.C1535g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class g0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16318c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f16319d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(h0 h0Var, int i10) {
        super(0);
        this.f16318c = i10;
        this.f16319d = h0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16318c) {
            case 0:
                return K0.c.h(this.f16319d, true);
            default:
                h0 h0Var = this.f16319d;
                dk.J g8 = h0Var.x().n().g();
                return g8 == null ? Ck.n.f(h0Var.x().n(), C1535g.f23178a) : g8;
        }
    }
}
