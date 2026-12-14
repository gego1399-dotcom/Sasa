package P;

import F.R0;
import S0.AbstractC0880o;
import T0.c1;
import a0.C1067V;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: P.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0678w implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11973a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11974b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11975c;

    public /* synthetic */ C0678w(int i10, Object obj, Object obj2) {
        this.f11973a = i10;
        this.f11974b = obj;
        this.f11975c = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(M0.A a2, Continuation continuation) {
        switch (this.f11973a) {
            case 0:
                Object d7 = R0.d(a2, new C0677v((InterfaceC3475b0) this.f11974b, (Function1) this.f11975c, 1), continuation);
                if (d7 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object k10 = dl.J.k(new L(a2, (i0) this.f11974b, (C1067V) this.f11975c, (Continuation) null, 0), continuation);
                if (k10 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                M0.O o3 = (M0.O) a2;
                o3.getClass();
                c1 c1Var = AbstractC0880o.g(o3).f20972z;
                E6.m mVar = new E6.m();
                mVar.f4071b = c1Var;
                Object p10 = K0.c.p(a2, new X.a((R6.p) this.f11974b, mVar, (i0) this.f11975c, null), continuation);
                if (p10 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
