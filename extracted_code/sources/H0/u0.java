package h0;

import dl.C3027D;
import dl.InterfaceC3028E;
import j6.C3927b;
import s0.AbstractC4760c;
import s0.C4761d;

/* loaded from: classes3.dex */
public final class u0 extends Aj.a implements InterfaceC3028E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4761d f45959a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f45960b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(C4761d c4761d, v0 v0Var) {
        super(C3027D.f42929a);
        this.f45959a = c4761d;
        this.f45960b = v0Var;
    }

    @Override // dl.InterfaceC3028E
    public final void handleException(Aj.k kVar, Throwable th2) {
        C4761d c4761d = this.f45959a;
        v0 v0Var = this.f45960b;
        AbstractC4760c.a(th2, new C3927b(10, c4761d, v0Var));
        InterfaceC3028E interfaceC3028E = (InterfaceC3028E) v0Var.f45962a.get(C3027D.f42929a);
        if (interfaceC3028E == null) {
            throw th2;
        }
        interfaceC3028E.handleException(kVar, th2);
    }
}
