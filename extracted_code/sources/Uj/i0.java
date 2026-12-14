package Uj;

import bk.C1535g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class i0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16325c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f16326d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(j0 j0Var, int i10) {
        super(0);
        this.f16325c = i10;
        this.f16326d = j0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16325c) {
            case 0:
                return K0.c.h(this.f16326d, false);
            default:
                j0 j0Var = this.f16326d;
                dk.K h6 = j0Var.x().n().h();
                return h6 == null ? Ck.n.g(j0Var.x().n(), C1535g.f23178a) : h6;
        }
    }
}
