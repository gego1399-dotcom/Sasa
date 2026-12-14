package P;

import d1.C2836g;
import h0.C3497m0;
import h0.C3513y;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class A implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f11592b;

    public /* synthetic */ A(Z z5, int i10) {
        this.f11591a = i10;
        this.f11592b = z5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f11591a) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((H0) this.f11592b.f11764q).setValue(bool);
                return Unit.INSTANCE;
            case 1:
                Z z5 = this.f11592b;
                InterfaceC3475b0 interfaceC3475b0 = z5.f11767t;
                i1.w wVar = (i1.w) obj;
                String str = wVar.f46637a.f41673b;
                C2836g c2836g = z5.f11759j;
                if (!Intrinsics.areEqual(str, c2836g != null ? c2836g.f41673b : null)) {
                    ((H0) z5.f11760k).setValue(O.f11680a);
                    if (((Boolean) ((H0) interfaceC3475b0).getValue()).booleanValue()) {
                        ((H0) interfaceC3475b0).setValue(Boolean.FALSE);
                    } else {
                        ((H0) z5.f11766s).setValue(Boolean.FALSE);
                    }
                }
                long j10 = d1.L.f41645b;
                z5.f(j10);
                z5.e(j10);
                z5.u.invoke(wVar);
                C3497m0 c3497m0 = z5.f11751b;
                C3513y c3513y = c3497m0.f45843a;
                if (c3513y != null) {
                    c3513y.s(c3497m0, null);
                }
                return Unit.INSTANCE;
            case 2:
                this.f11592b.f11765r.F(((i1.j) obj).f46610a);
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(this.f11592b.f11765r.F(((i1.j) obj).f46610a));
        }
    }
}
