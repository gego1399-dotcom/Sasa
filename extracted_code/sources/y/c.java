package Y;

import P.A;
import P.Z;
import S0.AbstractC0880o;
import T0.C0933v0;
import T0.S0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import y0.q;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f18518b;

    public /* synthetic */ c(e eVar, int i10) {
        this.f18517a = i10;
        this.f18518b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f18517a;
        e eVar = this.f18518b;
        switch (i10) {
            case 0:
                AbstractC0880o.d(eVar);
                break;
            case 1:
                eVar.f18525v.j(true);
                break;
            case 2:
                eVar.f18525v.f(true);
                break;
            case 3:
                eVar.f18525v.h();
                break;
            case 4:
                AbstractC0880o.d(eVar);
                break;
            case 5:
                eVar.f18525v.q();
                break;
            case 6:
                A a2 = eVar.f18523s.f11769w;
                a2.f11592b.f11765r.F(eVar.f18526w.f46616e);
                Unit unit = Unit.INSTANCE;
                break;
            default:
                Z z5 = eVar.f18523s;
                q qVar = eVar.f18527x;
                if (z5.b()) {
                    S0 s02 = z5.f11752c;
                    if (s02 != null) {
                        ((C0933v0) s02).b();
                    }
                } else {
                    q.b(qVar);
                }
                break;
        }
        return Boolean.TRUE;
    }
}
