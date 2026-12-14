package E;

import Kj.n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import t0.C4834o;

/* loaded from: classes3.dex */
public final class d implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f3605a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f3606b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f3607c;

    public d(Function2 function2, n nVar, Function0 function0) {
        this.f3605a = function2;
        this.f3606b = nVar;
        this.f3607c = function0;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        c cVar = (c) obj;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= ((C3507s) interfaceC3500o).f(cVar) ? 4 : 2;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 19) != 18)) {
            String str = (String) this.f3605a.invoke(c3507s, 0);
            if (StringsKt.G1(str)) {
                H.b.c("Label must not be blank");
            }
            g.c(str, cVar, C4834o.f54997a, this.f3606b, this.f3607c, c3507s, (intValue << 6) & 896);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
